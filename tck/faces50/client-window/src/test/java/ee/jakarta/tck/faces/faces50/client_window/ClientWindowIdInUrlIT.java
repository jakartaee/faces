/*
 * Copyright (c) Contributors to the Eclipse Foundation.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * https://www.eclipse.org/legal/epl-2.0, or the Apache License, Version 2.0
 * which is available at https://www.apache.org/licenses/LICENSE-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the Eclipse
 * Public License v. 2.0 are satisfied: GPL-2.0 with Classpath-exception-2.0 which
 * is available at https://openjdk.java.net/legal/gplv2+ce.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0 or Apache-2.0
 */
package ee.jakarta.tck.faces.faces50.client_window;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.net.URLEncoder;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import ee.jakarta.tck.faces.util.selenium.BaseITNG;
import ee.jakarta.tck.faces.util.selenium.WebPage;

class ClientWindowIdInUrlIT extends BaseITNG {

    /** Closes the string literal of the h:button click handler, sets a marker which survives the navigation, and reopens the literal. */
    private static final String PAYLOAD = "x';localStorage.setItem('xss','executed');'";

    /**
     * In URL client window mode the client window id comes from the request. The URL which h:button navigates to carries that id, and it must stay a value
     * within that URL: the click handler must not contain the id as is, the click must still reach the outcome, and no script of the id may run.
     */
    @Test
    void testClientWindowIdFromRequestCannotBreakOutOfButtonUrl() {
        WebPage page = getPage("clientWindowIdButton.xhtml?jfwid=" + URLEncoder.encode(PAYLOAD, UTF_8));
        page.executeScript("localStorage.removeItem('xss')");
        WebElement button = page.findElement(By.id("button"));
        String handler = button.getDomAttribute("onclick");
        if (handler == null || handler.isEmpty()) {
            handler = page.getBehaviorScript(button);
        }

        assertNotNull(handler, "h:button has a click handler");
        assertFalse(handler.contains(PAYLOAD), handler);

        page.guardHttp(button::click);

        assertEquals("target", page.findElement(By.id("target")).getText());
        assertNull(page.executeScript("return localStorage.getItem('xss')"), "script of the client window id must not run");
    }

}
