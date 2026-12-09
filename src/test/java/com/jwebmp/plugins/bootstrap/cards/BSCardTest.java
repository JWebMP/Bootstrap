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
package com.jwebmp.plugins.bootstrap.cards;

import com.jwebmp.plugins.bootstrap.cards.parts.BSCardBody;
import com.jwebmp.plugins.bootstrap.cards.parts.BSCardHeader;
import com.jwebmp.plugins.bootstrap.options.*;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSCardTest {

    public BSCardTest() {}

    @Test
    public void testPlainCardOnlyHasCardClass() {
        String html = new BSCard<>().toString(true);
        assertEquals("<div class=\"card\"></div>", html);
    }

    @Test
    public void testSomeMethod() {
        BSCard<?> card = new BSCard<>();
        card.add(new BSCardBody<>());
        card.add(new BSCardHeader<>("THis is a card header"));
        String html = card.toString(true);

        assertRootHasClass(html, "card");
        assertHasClass(html, "card-body", "card-header");
        assertContains(html, "THis is a card header");
        assertTrue(html.indexOf("card-body") < html.indexOf("card-header"), "children keep insertion order");
    }

    @Test
    public void testSetStyle() {
        BSCard<?> card = new BSCard<>();
        card.addMargin(BSMarginOptions.MarginBottom_3);
        card.addPadding(BSPaddingOptions.PaddingTop_3);
        card.addBackground(BSBackgroundOptions.Bg_Primary);
        String html = card.toString(true);

        assertRootHasClass(html, "card", "mb-3", "pt-3", "bg-primary");
        assertRootLacksClass(html, "bg-danger", "text-white");
    }

    @Test
    public void testSetBorder() {
        BSCard<?> card = new BSCard<>();
        card.addBorder(BSBorderOptions.Rounded_Bottom);
        card.addBorder(BSBorderOptions.Border_Success);
        card.addForeground(BSColoursOptions.Text_White);
        String html = card.toString(true);

        assertRootHasClass(html, "card", "rounded-bottom", "border-success", "text-white");
        assertRootLacksClass(html, "border-danger", "bg-primary");
    }

    @Test
    public void testRemoveClassRemovesStyle() {
        BSCard<?> card = new BSCard<>();
        card.addBackground(BSBackgroundOptions.Bg_Primary);
        card.removeClass(BSBackgroundOptions.Bg_Primary);
        assertRootLacksClass(card.toString(true), "bg-primary");
        assertRootHasClass(card.toString(true), "card");
    }
}
