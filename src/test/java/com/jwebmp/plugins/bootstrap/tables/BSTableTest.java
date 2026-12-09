package com.jwebmp.plugins.bootstrap.tables;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSTableTest {

    @Test
    void plainTable() {
        assertEquals("<table class=\"table\"></table>", new BSTable<>().toString(0));
    }

    @Test
    void darkAndLightVariants() {
        String dark = new BSTableDark<>().toString(0);
        assertRootHasClass(dark, "table", "table-dark");
        assertRootLacksClass(dark, "table-light");

        String light = new BSTableLight<>().toString(0);
        assertRootHasClass(light, "table", "table-light");
        assertRootLacksClass(light, "table-dark");
    }
}
