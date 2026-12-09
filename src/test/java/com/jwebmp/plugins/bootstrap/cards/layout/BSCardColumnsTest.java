package com.jwebmp.plugins.bootstrap.cards.layout;

import com.jwebmp.plugins.bootstrap.BSSizes;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCardColumnsTest {

    @Test
    void render() {
        BSCardColumns<?> columns = new BSCardColumns<>();
        columns.getBreakpointColumnCount().put(BSSizes.ExtraLarge, 5);
        columns.getBreakpointColumnCount().put(BSSizes.Medium, 4);

        assertEquals("<div class=\"card-columns\"></div>", columns.toString(0));

        String css = columns.renderCss(0, true, true, false).toString();
        assertContains(
                css,
                "@include media-breakpoint-only(xl) {column-count: 5;}",
                "@include media-breakpoint-only(md) {column-count: 4;}");
        assertNotContains(css, "media-breakpoint-only(sm)", "media-breakpoint-only(lg)");
    }

    @Test
    void noBreakpointsRendersNoColumnCount() {
        BSCardColumns<?> columns = new BSCardColumns<>();
        assertTrue(columns.getBreakpointColumnCount().isEmpty());
        assertNotContains(columns.renderCss(0, true, true, false).toString(), "column-count");
    }
}
