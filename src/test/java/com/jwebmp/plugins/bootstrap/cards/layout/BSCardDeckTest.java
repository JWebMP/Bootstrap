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

package com.jwebmp.plugins.bootstrap.cards.layout;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCardDeckTest {

    @Test
    void asMe() {
        BSCardDeck<?> deck = new BSCardDeck<>();
        deck.addCard();
        String html = deck.toString(0);
        assertRootHasClass(html, "card-deck");
        assertEquals(1, count(html, "<div class=\"card\">"), html);
    }

    @Test
    void emptyDeckHasNoCards() {
        String html = new BSCardDeck<>().toString(0);
        assertEquals("<div class=\"card-deck\"></div>", html);
    }

    @Test
    void eachAddCardAddsOneCard() {
        BSCardDeck<?> deck = new BSCardDeck<>();
        deck.addCard();
        deck.addCard();
        deck.addCard();
        assertEquals(3, count(deck.toString(0), "class=\"card\""));
    }
}
