/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
