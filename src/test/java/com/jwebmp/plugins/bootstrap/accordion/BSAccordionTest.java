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
package com.jwebmp.plugins.bootstrap.accordion;

import com.jwebmp.core.base.html.Button;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSAccordionTest {

    public BSAccordionTest() {}

    @Test
    public void testHtml() {
        BSAccordion<?> accordion = new BSAccordion<>();
        accordion.setID("test");

        accordion.addPanel(
                "static-1",
                new BSAccordionPanelHeader<>().addTitle(new Button<>("Title 1")),
                new BSAccordionPanelContent<>().add("Content 1"),
                true);

        String html = accordion.toString(true);
        assertContains(
                html,
                "<div id=\"test\" ngbAccordion>",
                "<div ngbAccordionItem>",
                "<h2 ngbAccordionItem>",
                "<button ngbAccordionButton type=\"button\">Title 1</button>",
                "<div ngbAccordionCollapse>",
                "<div ngbAccordionBody>",
                "<ng-template>",
                "<p>Content 1</p>");
        assertTrue(html.indexOf("Title 1") < html.indexOf("Content 1"), "header precedes content");
    }

    @Test
    public void testEmptyAccordionHasNoItems() {
        BSAccordion<?> accordion = new BSAccordion<>();
        accordion.setID("empty");
        assertEquals("<div id=\"empty\" ngbAccordion></div>", accordion.toString(true));
    }

    @Test
    public void testEachPanelAddsOneItem() {
        BSAccordion<?> accordion = new BSAccordion<>();
        accordion.setID("multi");
        for (int i = 1; i <= 3; i++) {
            accordion.addPanel(
                    "static-" + i,
                    new BSAccordionPanelHeader<>().addTitle(new Button<>("Title " + i)),
                    new BSAccordionPanelContent<>().add("Content " + i),
                    i == 1);
        }
        String html = accordion.toString(true);
        assertEquals(3, count(html, "<div ngbAccordionItem>"), html);
        assertEquals(3, count(html, "ngbAccordionBody"), html);
        assertContains(html, "Title 1", "Title 2", "Title 3", "Content 3");
    }
}
