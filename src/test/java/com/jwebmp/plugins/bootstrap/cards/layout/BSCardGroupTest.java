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

class BSCardGroupTest {

    @Test
    void addCard() {
        BSCardGroup<?> group = new BSCardGroup<>();
        group.addCard();
        String html = group.toString(0);
        assertRootHasClass(html, "card-group");
        assertEquals(1, count(html, "<div class=\"card\">"), html);
    }

    @Test
    void emptyGroupHasNoCards() {
        assertEquals("<div class=\"card-group\"></div>", new BSCardGroup<>().toString(0));
    }
}
