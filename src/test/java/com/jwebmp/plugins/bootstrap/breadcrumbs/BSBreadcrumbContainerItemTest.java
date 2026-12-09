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
package com.jwebmp.plugins.bootstrap.breadcrumbs;

import org.junit.jupiter.api.Test;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;
import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSBreadcrumbContainerItemTest {

    public BSBreadcrumbContainerItemTest() {}

    @Test
    public void testGetCrumbLink() {
        String html = new BSBreadCrumbItem<>().toString(true);
        assertEquals("<li class=\"breadcrumb-item\"></li>", html);
    }

    @Test
    public void testSetCrumbLink() {
        BSBreadCrumbItem<?> crumbs = new BSBreadCrumbItem<>(new BSBreadCrumbLink<>(STRING_HASH));
        String html = crumbs.toString(true);
        assertRootHasClass(html, "breadcrumb-item");
        assertRootLacksClass(html, "active");
        assertContains(html, "<a href=\"#\">");

        crumbs.setActive(true);
        assertRootHasClass(crumbs.toString(true), "breadcrumb-item", "active");
    }

    @Test
    public void testActiveCanBeRemoved() {
        BSBreadCrumbItem<?> crumb = new BSBreadCrumbItem<>();
        crumb.setActive(true);
        assertRootHasClass(crumb.toString(true), "active");
        crumb.setActive(false);
        assertRootLacksClass(crumb.toString(true), "active");
        assertRootHasClass(crumb.toString(true), "breadcrumb-item");
    }
}
