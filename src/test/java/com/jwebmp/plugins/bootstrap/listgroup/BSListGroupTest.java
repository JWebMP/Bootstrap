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
package com.jwebmp.plugins.bootstrap.listgroup;

import com.jwebmp.plugins.bootstrap.listgroup.parts.BSListGroupButtonItem;
import com.jwebmp.plugins.bootstrap.listgroup.parts.BSListGroupLinkItem;
import com.jwebmp.plugins.bootstrap.listgroup.parts.BSListGroupListItem;
import org.junit.jupiter.api.Test;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;
import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSListGroupTest {

    public BSListGroupTest() {}

    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    public void testSomeMethod() {
        BSListGroup group = new BSListGroup();
        assertEquals("<ul class=\"list-group\"></ul>", group.toString(true));

        group.add(new BSListGroupListItem("List Item").setActive());
        String html = group.toString(true);
        assertRootHasClass(html, "list-group");
        assertContains(html, "<li class=\"list-group-item active\">List Item</li>");

        group.add(new BSListGroupLinkItem(STRING_HASH, "link item"));
        html = group.toString(true);
        assertContains(html, "<a class=\"list-group-item list-group-item-action\" href=\"#\">link item</a>");

        group.add((BSListGroupButtonItem) new BSListGroupButtonItem().setText("button"));
        html = group.toString(true);
        assertContains(html, "<button class=\"list-group-item list-group-item-action\">button</button>");
        assertEquals(3, count(html, "class=\"list-group-item"), "three items rendered");
    }

    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    public void testButtonItemContextualStyles() {
        BSListGroup group = new BSListGroup();
        group.add(((BSListGroupButtonItem) new BSListGroupButtonItem().setText("a")).setSuccess());
        group.add(((BSListGroupButtonItem) new BSListGroupButtonItem().setText("b")).setDanger());
        group.add(((BSListGroupButtonItem) new BSListGroupButtonItem().setText("c")).setWarning());
        group.add(((BSListGroupButtonItem) new BSListGroupButtonItem().setText("d")).setInfo());
        String html = group.toString(true);
        assertHasClass(html, "list-group-item-success", "list-group-item-danger", "list-group-item-warning", "list-group-item-info");
        assertEquals(4, count(html, "list-group-item-action"), html);
    }

    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    public void testLinkItemContextualStyles() {
        BSListGroup group = new BSListGroup();
        group.add(((BSListGroupLinkItem) new BSListGroupLinkItem(STRING_HASH, "").setText("a")).setSuccess());
        group.add(((BSListGroupLinkItem) new BSListGroupLinkItem(STRING_HASH, "").setText("b")).setDanger());
        String html = group.toString(true);
        assertHasClass(html, "list-group-item-success", "list-group-item-danger");
        assertLacksClass(html, "list-group-item-warning", "list-group-item-info");
        assertEquals(2, count(html, "href=\"#\""), html);
    }

    @Test
    public void testPlainListItemHasNoContextualClass() {
        String html = new BSListGroupListItem<>("Plain").toString(true);
        assertRootHasClass(html, "list-group-item");
        assertRootLacksClass(html, "active", "disabled", "list-group-item-action", "list-group-item-success");
    }

    @Test
    public void testDisabledItem() {
        String html = new BSListGroupListItem<>("Off").setDisabled().toString(true);
        assertRootHasClass(html, "list-group-item", "disabled");
    }

    @Test
    public void testFactoryMethodsAddItems() {
        BSListGroup<?> group = new BSListGroup<>();
        group.addListItem("one");
        group.addLinkItem("two");
        group.addButtonItem("three");
        String html = group.toString(true);
        assertContains(html, "<li class=\"list-group-item\">one</li>", ">two</a>", ">three</button>");
    }
}
