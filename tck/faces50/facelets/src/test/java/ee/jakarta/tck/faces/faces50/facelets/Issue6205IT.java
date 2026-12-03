/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */
package ee.jakarta.tck.faces.faces50.facelets;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import ee.jakarta.tck.faces.util.selenium.BaseITNG;

/**
 * The default of a composite attribute resolves {@code #{cc}} against the composite which declares the attribute. This holds also when the metadata of that
 * composite is first built while it is nested in another composite, since the metadata is cached per application. Each test therefore uses its own pair of
 * composites, and its page is the first to use the inner one.
 *
 * @see <a href="https://github.com/eclipse-ee4j/mojarra/issues/6205">issue 6205</a>
 */
class Issue6205IT extends BaseITNG {

    @FindBy(id = "form:outer:inner:label")
    private WebElement label;

    @FindBy(id = "form:outer:inner:ownId")
    private WebElement ownId;

    /**
     * The default resolves a property of the backing component of the declaring composite.
     */
    @Test
    void testDefaultResolvesBackingComponentOfDeclaringComposite() {
        getPage("issue6205-label.xhtml");
        assertEquals("default label", label.getText());
    }

    /**
     * The default resolves the id of the declaring composite.
     */
    @Test
    void testDefaultResolvesIdOfDeclaringComposite() {
        getPage("issue6205-ownId.xhtml");
        assertEquals("inner", ownId.getText());
    }

}
