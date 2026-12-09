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
