package com.jwebmp.plugins.bootstrap.buttons.checkbox;

import com.jwebmp.plugins.bootstrap.buttons.checkbox.styles.BSCheckBoxDanger;
import com.jwebmp.plugins.bootstrap.buttons.checkbox.styles.BSCheckBoxDark;
import com.jwebmp.plugins.bootstrap.buttons.checkbox.styles.BSCheckBoxInfo;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCheckBoxTest {

    @Test
    void preConfigure() {
        String html = new BSCheckBox<>().toString(0);
        assertRootHasClass(html, "btn-group", "btn-group-toggle");
        assertContains(html, "data-bs-toggle=\"buttons\"", "<label class=\"btn\">", "type=\"checkbox\"");
        assertEquals(1, count(html, "<input"), html);
    }

    @Test
    void testDanger() {
        String html = new BSCheckBoxDanger<>().toString(0);
        assertContains(html, "<label class=\"btn btn-danger\">", "type=\"checkbox\"");
        assertLacksClass(html, "btn-dark", "btn-info");
    }

    @Test
    void testDark() {
        String html = new BSCheckBoxDark<>().toString(0);
        assertContains(html, "<label class=\"btn btn-dark\">");
        assertLacksClass(html, "btn-danger", "btn-info");
    }

    @Test
    void testInfo() {
        String html = new BSCheckBoxInfo<>().toString(0);
        assertContains(html, "<label class=\"btn btn-info\">");
        assertLacksClass(html, "btn-danger", "btn-dark");
    }

    @Test
    void plainCheckBoxHasNoColourClass() {
        assertLacksClass(new BSCheckBox<>().toString(0), "btn-danger", "btn-dark", "btn-info", "btn-primary");
    }
}
