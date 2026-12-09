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

package com.jwebmp.plugins.bootstrap.cards.prebuilt;

import com.jwebmp.plugins.bootstrap.cards.parts.BSCardImageTop;
import com.jwebmp.plugins.bootstrap.cards.parts.BSCardLink;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

public class DefaultCardTest {

    @Test
    public void testPlainCardHasNoSections() {
        String html = new DefaultCardImpl().toString(0);
        assertEquals("<div class=\"card\"></div>", html);
    }

    @Test
    public void testHeader() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setHeaderText("This is a header");
        String html = impl.toString(0);
        assertRootHasClass(html, "card");
        assertHasClass(html, "card-header");
        assertContains(html, "This is a header");
        assertNotContains(html, "card-footer", "card-body");
    }

    @Test
    public void testFooter() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setFooterText("This is a footer");
        String html = impl.toString(0);
        assertHasClass(html, "card-footer", "text-muted");
        assertContains(html, "<p>This is a footer</p>");
        assertNotContains(html, "card-header");
    }

    @Test
    public void testCardTitle() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setCardTitle("title");
        String html = impl.toString(0);
        assertContains(html, "<div class=\"card-body\">", "<h4 class=\"card-title\">title</h4>");
        assertNotContains(html, "card-subtitle");
    }

    @Test
    public void testCardSubTitle() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setCardSubTitle("title");
        String html = impl.toString(0);
        assertContains(html, "<h6 class=\"card-subtitle text-muted\">title</h6>");
        assertNotContains(html, "card-title");
    }

    @Test
    public void testCardAndSubTitle() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setCardTitle("title");
        impl.setCardSubTitle("sub title");
        String html = impl.toString(0);
        assertContains(html, "<h4 class=\"card-title\">title</h4>", "<h6 class=\"card-subtitle text-muted\">sub title</h6>");
        assertTrue(html.indexOf("card-title") < html.indexOf("card-subtitle"), "title precedes subtitle");
        assertEquals(1, count(html, "card-body"), "title and subtitle share one body");
    }

    @Test
    public void testCardImageTop() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setCardImageTop(new BSCardImageTop<>("imageUrl"));
        impl.setCardTitle("title");
        impl.setCardSubTitle("sub title");
        String html = impl.toString(0);
        assertContains(html, "<img class=\"card-img-top\" src=\"imageUrl\"/>");
        assertTrue(html.indexOf("card-img-top") < html.indexOf("card-body"), "image sits above the body");
    }

    @Test
    public void testCardLinks() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.getCardLinks().add(new BSCardLink<>("toAddress"));
        String html = impl.toString(0);
        assertContains(html, "<a class=\"card-link\" href=\"toAddress\"></a>");
        assertTrue(html.indexOf("card-body") < html.indexOf("card-link"), "links live in the body");
    }

    @Test
    public void testToCardLinks() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.setCardImageTop(new BSCardImageTop<>("imageUrl"));
        impl.setCardTitle("title");
        impl.setCardSubTitle("sub title");
        impl.getCardLinks().add(new BSCardLink<>("toAddress"));
        impl.setHeaderText("This is a header");
        impl.setFooterText("This is a footer");
        String html = impl.toString(0);

        assertHasClass(html, "card-header", "card-img-top", "card-body", "card-title", "card-subtitle", "card-link", "card-footer");
        int header = html.indexOf("card-header");
        int body = html.indexOf("card-body");
        int footer = html.indexOf("card-footer");
        assertTrue(header < body && body < footer, "header, body, footer must be ordered: " + html);
    }

    @Test
    public void testToCardBody() {
        DefaultCardImpl impl = new DefaultCardImpl();
        impl.getCardBody().add("TestBody");
        String html = impl.toString(0);
        assertContains(html, "<div class=\"card-body\">", "<p>TestBody</p>");
    }

    public static class DefaultCardImpl extends DefaultCard<DefaultCardImpl> {}
}
