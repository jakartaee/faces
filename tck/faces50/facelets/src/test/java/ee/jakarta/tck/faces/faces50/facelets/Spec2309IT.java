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

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;

import ee.jakarta.tck.faces.util.selenium.BaseITNG;
import ee.jakarta.tck.faces.util.selenium.WebPage;

/**
 * The <code>class</code> attribute of a component tag is an alias of its <code>styleClass</code> attribute.
 *
 * @see https://github.com/jakartaee/faces/issues/2309
 */
class Spec2309IT extends BaseITNG {

    private static final String STANDARD = "standard";
    private static final String CUSTOM = "custom";
    private static final String CUSTOM_PROPERTY = "customProperty";

    /**
     * The value of the <code>class</code> attribute is applied as <code>styleClass</code>, whether it is a literal or an expression, and whether the component
     * has a property of that name or not.
     */
    @ParameterizedTest
    @ValueSource(strings = { STANDARD, CUSTOM, CUSTOM_PROPERTY })
    void testClassIsAppliedAsStyleClass(String component) {
        WebPage page = getPage("spec2309.xhtml");

        assertStyleClass("foo", page, component + "Literal");
        assertStyleClass("foo", page, component + "Expression");
    }

    /**
     * The <code>class</code> attribute takes precedence over the <code>styleClass</code> attribute of the same tag, regardless of their order.
     */
    @ParameterizedTest
    @ValueSource(strings = { STANDARD, CUSTOM, CUSTOM_PROPERTY })
    void testClassTakesPrecedenceOverStyleClass(String component) {
        WebPage page = getPage("spec2309.xhtml");

        assertStyleClass("foo", page, component + "ClassFirst");
        assertStyleClass("foo", page, component + "ClassLast");
    }

    /**
     * A composite component refers to the value as <code>#{cc.attrs.styleClass}</code> as well as <code>#{cc.attrs['class']}</code>, whichever of both names
     * its interface declares, if any, and whichever of both the using page specifies.
     */
    @ParameterizedTest
    @ValueSource(strings = { "styleClassDeclared", "classDeclared", "nothingDeclared" })
    void testCompositeComponentAttribute(String composite) {
        WebPage page = getPage("spec2309Composite.xhtml");

        assertCompositeStyleClass("foo", page, composite + "Literal");
        assertCompositeStyleClass("foo", page, composite + "Expression");
        assertCompositeStyleClass("foo", page, composite + "ByStyleClass");
        assertCompositeStyleClass("foo", page, composite + "ClassFirst");
        assertCompositeStyleClass("foo", page, composite + "ClassLast");
    }

    /**
     * The default value of a composite component attribute declared as <code>class</code> applies when the using page does not specify the attribute, also when
     * the interface declares a <code>styleClass</code> attribute before or after it.
     */
    @ParameterizedTest
    @ValueSource(strings = { "classDefault", "classDefaultFirst", "classDefaultLast" })
    void testCompositeComponentAttributeDefault(String composite) {
        WebPage page = getPage("spec2309Composite.xhtml");

        assertCompositeStyleClass("default", page, composite);
        assertCompositeStyleClass("foo", page, composite + "Overridden");
    }

    private static void assertCompositeStyleClass(String expected, WebPage page, String id) {
        assertStyleClass(expected, page, id + ":styleClass");
        assertStyleClass(expected, page, id + ":class");
    }

    private static void assertStyleClass(String expected, WebPage page, String id) {
        assertEquals(expected, page.findElement(By.id(id)).getDomAttribute("class"), id);
    }

}
