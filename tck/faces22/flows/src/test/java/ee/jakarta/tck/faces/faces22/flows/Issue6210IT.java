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

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;

import ee.jakarta.tck.faces.util.selenium.BaseITNG;
import ee.jakarta.tck.faces.util.selenium.WebPage;

/**
 * A flow navigation case built with RedirectBuilder.includeViewParams() redirects with the view parameters of the target view, the same as an implicit outcome
 * with includeViewParams=true.
 *
 * @see <a href="https://github.com/eclipse-ee4j/mojarra/issues/6210">issue 6210</a>
 */
class Issue6210IT extends BaseITNG {

    @ParameterizedTest
    @ValueSource(strings = { "form:builder", "form:implicit" })
    void testRedirectIncludesViewParams(String id) {
        WebPage page = getPage("issue6210-start.xhtml");
        page.guardHttp(page.findElement(By.id("form:enterF2"))::click);

        page.guardHttp(page.findElement(By.id(id))::click);

        assertEquals("[kept]", page.findElement(By.id("v")).getText());
    }

}
