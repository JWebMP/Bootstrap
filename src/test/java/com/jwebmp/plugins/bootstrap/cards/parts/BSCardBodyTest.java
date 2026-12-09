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

package com.jwebmp.plugins.bootstrap.cards.parts;

import com.jwebmp.core.base.html.attributes.HeaderTypes;
import com.jwebmp.plugins.bootstrap.buttons.BSButtonOptions;
import com.jwebmp.plugins.bootstrap.buttons.BSButtonSizeOptions;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCardBodyTest {

    @Test
    void emptyBodyHasOnlyCardBodyClass() {
        assertEquals("<div class=\"card-body\"></div>", new BSCardBody<>().toString(0));
    }

    @Test
    void addTitle() {
        BSCardBody<?> body = new BSCardBody<>();
        body.addTitle(HeaderTypes.H5, "Test Body Title");
        String html = body.toString(0);
        assertRootHasClass(html, "card-body");
        assertContains(html, "<h5 class=\"card-title\">Test Body Title</h5>");
    }

    @Test
    void addTitleUsesRequestedHeaderLevel() {
        BSCardBody<?> body = new BSCardBody<>();
        body.addTitle(HeaderTypes.H2, "Bigger");
        assertContains(body.toString(0), "<h2 class=\"card-title\">Bigger</h2>");
    }

    @Test
    void addSubtitleTitle() {
        BSCardBody<?> body = new BSCardBody<>();
        BSCardSubtitle<?> sub = body.addSubtitle(HeaderTypes.H3, "Test Body Sub Title");
        assertNotNull(sub);
        String html = body.toString(0);
        assertContains(html, "<h3 class=\"card-subtitle text-muted\">Test Body Sub Title</h3>");

        BSCardBody<?> body2 = new BSCardBody<>();
        body2.addSubtitle("Test Body Sub Title 2");
        String html2 = body2.toString(0);
        assertContains(html2, "card-subtitle", "Test Body Sub Title 2");
        assertEquals(1, count(html2, "card-subtitle"), html2);
    }

    @Test
    void addText() {
        BSCardBody<?> body = new BSCardBody<>();
        body.addText("Test Body Text");
        assertContains(body.toString(0), "<p class=\"card-text\">Test Body Text</p>");
    }

    @Test
    void addButtonLink() {
        BSCardBody<?> body = new BSCardBody<>();
        body.addButtonLink("Test Button Link");
        String html = body.toString(0);
        assertContains(html, "<a class=\"card-link\">Test Button Link</a>");
        assertLacksClass(html, "btn-danger", "btn-block");
    }

    @Test
    void addButtonLink1() {
        BSCardBody<?> body = new BSCardBody<>();
        body.addButtonLink("Test Button Link", BSButtonOptions.Btn_Danger, BSButtonSizeOptions.Btn_Block);
        String html = body.toString(0);
        assertContains(html, "Test Button Link");
        assertHasClass(html, "card-link", "btn-danger", "btn-block");
    }

    @Test
    void addBlockQuote() {
        BSCardBody<?> body = new BSCardBody<>();
        body.addBlockQuote("Test Quote", (String) null);
        String html = body.toString(0);
        assertContains(html, "<blockquote class=\"blockquote\">", "<p>Test Quote</p>");
        assertNotContains(html, "blockquote-footer");

        BSCardBody<?> body2 = new BSCardBody<>();
        body2.addBlockQuote("Test Quote", new BSCardBlockQuoteFooter<>().setText("Footer"));
        String html2 = body2.toString(0);
        assertContains(html2, "<p>Test Quote</p>", "<footer class=\"blockquote-footer\">Footer</footer>");
    }
}
