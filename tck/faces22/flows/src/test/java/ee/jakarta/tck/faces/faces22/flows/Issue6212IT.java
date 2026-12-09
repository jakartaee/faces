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
package ee.jakarta.tck.faces.faces22.flows;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;

import ee.jakarta.tck.faces.util.selenium.BaseITNG;
import ee.jakarta.tck.faces.util.selenium.WebPage;

/**
 * An outcome with includeViewParams=true or faces-include-view-params=true includes the view parameters of the target view, and leaves the flag itself out of
 * the target URL. See section "Default NavigationHandler Algorithm" of the Jakarta Faces specification.
 *
 * @see <a href="https://github.com/eclipse-ee4j/mojarra/issues/6212">issue 6212</a>
 */
class Issue6212IT extends BaseITNG {

    @ParameterizedTest
    @ValueSource(strings = { "includeViewParamsLink", "facesIncludeViewParamsLink", "form:includeViewParams", "form:facesIncludeViewParams", "form:both" })
    void testTargetUrlIncludesViewParams(String id) {
        WebPage page = getPage("issue6212-start.xhtml");

        page.guardHttp(page.findElement(By.id(id))::click);

        assertEquals("[kept]", page.findElement(By.id("v")).getText());
        String url = page.getCurrentUrl();
        assertAll(
            () -> assertFalse(url.contains("faces-redirect"), url),
            () -> assertFalse(url.contains("faces-include-view-params"), url),
            () -> assertFalse(url.contains("includeViewParams"), url)
        );
    }

    /**
     * A parameter whose name only contains the flag name is an ordinary parameter of the target URL.
     */
    @Test
    void testParameterContainingFlagIsNoFlag() {
        WebPage page = getPage("issue6212-start.xhtml");

        page.guardHttp(page.findElement(By.id("prefixLink"))::click);

        assertEquals("[]", page.findElement(By.id("v")).getText());
        assertTrue(page.getCurrentUrl().contains("xfaces-include-view-params=true"), page.getCurrentUrl());
    }

    /**
     * A flag with another value than true does not include the view parameters, and is left out of the target URL.
     */
    @ParameterizedTest
    @ValueSource(strings = { "suffixLink", "falseLink" })
    void testFlagWithOtherValueIsNotSet(String id) {
        WebPage page = getPage("issue6212-start.xhtml");

        page.guardHttp(page.findElement(By.id(id))::click);

        assertEquals("[]", page.findElement(By.id("v")).getText());
        assertFalse(page.getCurrentUrl().contains("faces-include-view-params"), page.getCurrentUrl());
    }

}
