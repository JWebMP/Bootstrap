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
