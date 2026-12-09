/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.jwebmp.plugins.bootstrap.navbar;

import com.jwebmp.plugins.bootstrap.BSSizes;
import com.jwebmp.plugins.bootstrap.navbar.enumerations.*;
import com.jwebmp.plugins.bootstrap.options.*;
import org.junit.jupiter.api.*;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSNavBarTest {

    private static BSNavBar<?> themed() {
        BSNavBar<?> navBar = new BSNavBar<>();
        navBar.setNavBarTheme(BSNavBarColourSchemes.Navbar_Light);
        navBar.addBackground(BSBackgroundOptions.Bg_Primary);
        return navBar;
    }

    @Test
    void testEmptyNavBarShell() {
        String html = new BSNavBar<>().toString(0);
        assertTrue(html.startsWith("<nav"), html);
        assertRootHasClass(html, "navbar");
        assertRootLacksClass(html, "navbar-light", "navbar-dark", "bg-primary");
        assertContains(html, "role=\"navigation\"", "<div class=\"container-fluid\">", "collapse navbar-collapse", "[ngbCollapse]=\"isMenuCollapsed\"");
        assertNotContains(html, "navbar-brand", "navbar-text", "<img");
    }

    @Test
    void testText() {
        BSNavBar<?> navBar = themed();
        navBar.addBrand("New Brand");
        String html = navBar.toString(0);
        assertRootHasClass(html, "navbar", "navbar-light", "bg-primary");
        assertContains(html, "<a class=\"navbar-brand\" href=\"#\">New Brand</a>");
        assertNotContains(html, "<img");
    }

    @Test
    void testImage() {
        BSNavBar<?> navBar = themed();
        navBar.addBrand(null, "ImageUrl");
        String html = navBar.toString(0);
        assertContains(html, "<img", "src=\"ImageUrl\"", "class=\"d-inline-block align-top\"");
        assertContains(html, "<a class=\"navbar-brand\" href=\"#\">");
    }

    @Test
    void testBoth() {
        BSNavBar<?> navBar = themed();
        navBar.addBrand("New Brand", "ImageUrl");
        String html = navBar.toString(0);
        assertContains(html, "src=\"ImageUrl\"", "New Brand");
        assertTrue(html.indexOf("<img") < html.indexOf("New Brand"), "image precedes the brand text");
        assertEquals(1, count(html, "navbar-brand"), html);
    }

    @Test
    void testHeader() {
        BSNavBar<?> navBar = themed();
        navBar.addHeaderText("Header Text");
        String html = navBar.toString(0);
        assertContains(html, "<span class=\"mb-0 h1\">Header Text</span>");
        assertTrue(html.indexOf("navbar-collapse") < html.indexOf("Header Text"), "header text lives in the collapsable area");
    }

    @Test
    void testFormInline() {
        BSNavBar<?> navBar = themed();
        navBar.addForm().createTextInput("form.binding", "Form Binding");
        String html = navBar.toString(0);
        assertContains(html, "<form", "no-validation");
        assertHasClass(html, "form-inline");
        assertTrue(html.indexOf("navbar-collapse") < html.indexOf("<form"), "form is placed inside the collapsable area");
    }

    @Test
    void testText2() {
        BSNavBar<?> navBar = themed();
        navBar.addText("This is inline text");
        assertContains(navBar.toString(0), "<span class=\"navbar-text\">This is inline text</span>");
    }

    @Test
    void testCollapseBreakpointAndPositioning() {
        BSNavBar<?> navBar = new BSNavBar<>();
        navBar.setCollapseWhen(BSSizes.Large).addPositioning(BSNavBarPositioning.Fixed_Top).setColourTheme(BSNavBarColourSchemes.Navbar_Dark);
        String html = navBar.toString(0);
        assertRootHasClass(html, "navbar", "navbar-expand-lg", "fixed-top", "navbar-dark");
        assertRootLacksClass(html, "navbar-expand-md", "navbar-light");
    }

    @Test
    void testCustomCollapseFieldName() {
        BSNavBar<?> navBar = new BSNavBar<>("menuIsCollapsed");
        assertContains(navBar.toString(0), "[ngbCollapse]=\"menuIsCollapsed\"");
        assertEquals("menuIsCollapsed", navBar.getCollapsedFieldName());
        assertTrue(navBar.fields().get(0).contains("menuIsCollapsed"), navBar.fields().toString());
    }
}
