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
