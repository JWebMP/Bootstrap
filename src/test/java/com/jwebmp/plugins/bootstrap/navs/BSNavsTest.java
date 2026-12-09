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
package com.jwebmp.plugins.bootstrap.navs;

import com.jwebmp.plugins.bootstrap.navs.parts.*;
import com.jwebmp.plugins.bootstrap.options.*;
import org.junit.jupiter.api.*;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSNavsTest {

    public BSNavsTest() {}

    private static BSNavItem<?> item(int id, String link, String content) {
        return new BSNavItem<>(id).setLinkItem(new BSNavLink<>(link)).setContent(new BSNavContent<>().add(content));
    }

    @Test
    public void testSomeMethod() {
        BSNavs<?> nav = new BSNavs<>();
        nav.setActiveId("active");
        nav.setHorizontalAlignment(BSAlignmentHorizontalOptions.Align_Center);
        nav.addTab(item(1, "One", "Stuff that goes into a tab"));
        nav.addTab(item(2, "Two", "Stuff that goes into a tab 2"));
        String html = nav.toString(true);

        assertTrue(html.startsWith("<ul"), html);
        assertContains(html, "ngbNav", "[(activeId)]=\"active\"", "[orientation]=\"'horizontal'\"", "[animation]=\"false\"", "[destroyOnHide]=\"false\"");
        assertRootHasClass(html, "nav-tabs", "justify-content-center");
        assertContains(html, "[ngbNavItem]=\"1\"", "[ngbNavItem]=\"2\"", "<a ngbNavLink>One</a>", "<a ngbNavLink>Two</a>", "ngbNavContent");
        assertEquals(2, count(html, "<li [ngbNavItem]"), html);
        assertTrue(html.indexOf("Stuff that goes into a tab</p>") < html.indexOf("Stuff that goes into a tab 2"), "tabs keep insertion order");
    }

    @Test
    public void testEmptyNavHasNoItemsAndNoActiveId() {
        String html = new BSNavs<>().toString(true);
        assertRootHasClass(html, "nav-tabs");
        assertContains(html, "ngbNav");
        assertNotContains(html, "ngbNavItem", "activeId", "justify-content-center");
    }

    @Test
    public void testAnimationAndDestroyOnHide() {
        BSNavs<?> nav = new BSNavs<>();
        nav.setAnimation(true).setDestroyOnHide(true);
        assertTrue(nav.isAnimation());
        assertTrue(nav.isDestroyOnHide());
        assertContains(nav.toString(true), "[animation]=\"true\"", "[destroyOnHide]=\"true\"");
    }

    @Test
    public void testPillsReplaceTabs() {
        BSNavs<?> nav = new BSNavs<>();
        nav.setPills(true);
        String html = nav.toString(true);
        assertTrue(nav.isPills());
        assertRootHasClass(html, "nav-pills");
        assertRootLacksClass(html, "nav-tabs");
    }

    @Test
    public void testVertical() {
        BSNavs<?> nav = new BSNavs<>();
        nav.setVertical(true);
        assertTrue(nav.isVertical());
        assertContains(nav.toString(true), "[orientation]=\"'vertical'\"");
    }
}
