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
