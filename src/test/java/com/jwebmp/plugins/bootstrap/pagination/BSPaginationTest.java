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
package com.jwebmp.plugins.bootstrap.pagination;

import com.jwebmp.core.base.html.Span;
import com.jwebmp.plugins.bootstrap.pagination.options.BSPaginationAlignmentOptions;
import com.jwebmp.plugins.bootstrap.pagination.options.BSPaginationSizingOptions;
import com.jwebmp.plugins.bootstrap.pagination.parts.BSPaginationLink;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSPaginationTest {

    public BSPaginationTest() {}

    @Test
    public void testSomeMethod() {
        BSPagination<?> page = new BSPagination<>();
        BSPaginationLink<?> link = page.createPageLink("AriaLabel");
        link.add(new Span<>("&laquo;"));
        link.getListItem().setDisabled();
        String html = page.toString(true);

        assertTrue(html.startsWith("<nav"), html);
        assertContains(html, "<ul class=\"pagination\">", "<li class=\"page-item disabled\"", "aria-label=\"AriaLabel\"", "class=\"page-link\"", "<span>&laquo;</span>");
        assertEquals(1, count(html, "page-item"), html);
        assertNotContains(html, "pagination-sm", "pagination-lg", "justify-content");
    }

    @Test
    public void testEnabledLinkIsNotDisabled() {
        BSPagination<?> page = new BSPagination<>();
        page.createPageLink("Next");
        String html = page.toString(true);
        assertContains(html, "<li class=\"page-item\">", "aria-label=\"Next\"");
        assertNotContains(html, "disabled");
    }

    @Test
    public void testEmptyPaginationHasNoList() {
        assertEquals("<nav></nav>", new BSPagination<>().toString(true));
    }

    @Test
    public void testSizes() {
        BSPagination<?> page = new BSPagination<>(BSPaginationSizingOptions.Pagination_Sm);
        page.createPageLink("AriaLabel").getListItem().setDisabled();
        String html = page.toString(true);
        assertContains(html, "<ul class=\"pagination pagination-sm\">");
        assertNotContains(html, "pagination-lg");
    }

    @Test
    public void testAlignment() {
        BSPagination<?> page = new BSPagination<>(
                BSPaginationSizingOptions.Pagination_Lg, BSPaginationAlignmentOptions.Justify_Content_Center);
        page.createPageLink("AriaLabel");
        String html = page.toString(true);
        assertContains(html, "<ul class=\"pagination pagination-lg justify-content-center\">");
        assertNotContains(html, "pagination-sm");
    }

    @Test
    public void testMultipleLinksKeepOrder() {
        BSPagination<?> page = new BSPagination<>();
        page.createPageLink("First");
        page.createPageLink("Second");
        page.createPageLink("Third");
        String html = page.toString(true);
        assertEquals(3, count(html, "class=\"page-item"), html);
        assertTrue(html.indexOf("First") < html.indexOf("Second") && html.indexOf("Second") < html.indexOf("Third"));
    }
}
