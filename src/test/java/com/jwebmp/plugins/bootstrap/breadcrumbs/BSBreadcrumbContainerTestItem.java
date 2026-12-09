/*
 * The MIT License
 *
 * Copyright 2017 GedMarc.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package com.jwebmp.plugins.bootstrap.breadcrumbs;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSBreadcrumbContainerTestItem {

    public BSBreadcrumbContainerTestItem() {}

    @Test
    public void testPreConfigure() {
        BSBreadcrumbContainer<?> crumbs = new BSBreadcrumbContainer<>();
        BSBreadCrumbItem<?> crumb = new BSBreadCrumbItem<>();

        crumbs.add(crumb);
        String container = crumbs.toString(true);
        assertTrue(container.startsWith("<ol"), container);
        assertRootHasClass(container, "breadcrumb");
        assertEquals(1, count(container, "breadcrumb-item"), container);

        BSBreadCrumb<?> crumby = new BSBreadCrumb<>();
        crumby.addBreadCrumb(crumb);
        String nav = crumby.toString(0);
        assertContains(nav, "<nav", "aria-label=\"breadcrumbs\"", "<ol class=\"breadcrumb\">", "breadcrumb-item");
    }

    @Test
    public void testEmptyBreadcrumbHasNoItems() {
        String nav = new BSBreadCrumb<>().toString(0);
        assertContains(nav, "<ol class=\"breadcrumb\">");
        assertNotContains(nav, "breadcrumb-item");
    }

    @Test
    public void testAddBreadCrumbItemWithTextAndActive() {
        BSBreadCrumb<?> crumby = new BSBreadCrumb<>();
        crumby.addBreadCrumbItem("Home", false, "/home");
        crumby.addBreadCrumbItem("Current", true, "/current");
        String nav = crumby.toString(0);
        assertEquals(2, count(nav, "breadcrumb-item"), nav);
        assertContains(nav, "Home", "Current", "href=\"/home\"", "href=\"/current\"");
        assertEquals(1, count(nav, "breadcrumb-item active"), nav);
    }
}
