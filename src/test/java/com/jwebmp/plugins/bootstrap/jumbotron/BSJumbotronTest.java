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
package com.jwebmp.plugins.bootstrap.jumbotron;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSJumbotronTest {

    public BSJumbotronTest() {}

    @Test
    public void testSomeMethod() {
        String html = new BSJumbotron<>(BSJumbotronOptions.Jumbotron).toString(true);
        assertEquals("<div class=\"jumbotron\"></div>", html);
    }

    @Test
    public void testDefaultConstructorStillCarriesJumbotronClass() {
        assertEquals("<div class=\"jumbotron\"></div>", new BSJumbotron<>().toString(true));
    }

    @Test
    public void testExtraOptionsAreAdded() {
        String html = new BSJumbotron<>(BSJumbotronOptions.Jumbotron, BSJumbotronOptions.Jumbotron_fluid)
                .toString(true);
        assertRootHasClass(html, "jumbotron", "jumbotron-fluid");
    }

    @Test
    public void testTextConstructor() {
        String html = new BSJumbotron<>("Hello").toString(true);
        assertRootHasClass(html, "jumbotron");
        assertContains(html, "Hello");
        assertRootLacksClass(html, "jumbotron-fluid");
    }
}
