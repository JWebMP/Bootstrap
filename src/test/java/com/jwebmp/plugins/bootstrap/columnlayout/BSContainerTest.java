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
package com.jwebmp.plugins.bootstrap.columnlayout;

import com.jwebmp.plugins.bootstrap.containers.BSColumn;
import com.jwebmp.plugins.bootstrap.containers.BSContainer;
import com.jwebmp.plugins.bootstrap.containers.BSRow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static com.jwebmp.plugins.bootstrap.options.BSContainerOptions.*;

/**
 * @author GedMarc
 */
public class BSContainerTest {

    public BSContainerTest() {}

    @Test
    public void testNewInstance() {
        BSContainer<?> plain = BSContainer.newInstance(Container);
        Assertions.assertEquals("<div class=\"container\"></div>", plain.toString(0));

        BSContainer<?> fluid = BSContainer.newInstance(Container_Fluid);
        Assertions.assertEquals("<div class=\"container-fluid\"></div>", fluid.toString(0));
    }

    @Test
    public void testContainer() {
        BSContainer<?> b = new BSContainer<>();
        b.setID("id");
        Assertions.assertEquals("<div class=\"container-fluid\" id=\"id\"></div>", b.toString(true));
        b.setContainerType(Container);
        Assertions.assertEquals("<div class=\"container\" id=\"id\"></div>", b.toString(true));

        b.add(BSRow.newInstance().add(BSColumn.newInstance()));
        String html = b.toString(0);
        assertRootHasClass(html, "container");
        assertHasClass(html, "row", "col");
        Assertions.assertTrue(html.indexOf("container") < html.indexOf("row"));
        Assertions.assertTrue(html.indexOf("row") < html.indexOf("col"));
    }

    @Test
    public void testSetContainerTypeSwapsBackAndForthWithoutAccumulating() {
        BSContainer<?> b = new BSContainer<>();
        b.setContainerType(Container);
        assertRootHasClass(b.toString(0), "container");
        assertRootLacksClass(b.toString(0), "container-fluid");

        b.setContainerType(Container_Fluid);
        assertRootHasClass(b.toString(0), "container-fluid");
        assertRootLacksClass(b.toString(0), "container");
        Assertions.assertEquals(1, rootClasses(b.toString(0)).size(), "exactly one container class remains");
    }

    @Test
    public void testAddRowAppliesCustomClasses() {
        BSContainer<?> b = new BSContainer<>();
        var row = b.addRow("justify-content-center", "mt-2");
        assertRootHasClass(row.toString(0), "row", "justify-content-center", "mt-2");

        var plainRow = b.addRow();
        assertRootHasClass(plainRow.toString(0), "row");
        assertRootLacksClass(plainRow.toString(0), "justify-content-center");
    }
}
