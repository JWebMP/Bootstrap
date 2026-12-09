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

package com.jwebmp.plugins.bootstrap.alerts;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSAlertsHeadingTest {

    private static final String MESSAGE =
            "Aww yeah, you successfully read this important alert message. This example text is going to run a bit"
                    + " longer so that you can see how spacing within an alert works with this kind of content.";

    @Test
    public void testBSAlertHeading() {
        BSAlerts<?> alert = new BSAlertsTest();
        alert.add(MESSAGE);

        String html = alert.toString(0);
        assertContains(
                html,
                "<div *ngFor=\"let alert of data?.out\">",
                "<ngb-alert",
                "[type]=\"alert.type\"",
                "[dismissible]=\"false\"",
                "{{alert.message}}",
                "<p>" + MESSAGE + "</p>");
    }

    @Test
    public void testEmptyAlertsHasNoParagraph() {
        BSAlerts<?> alert = new BSAlertsTest();
        String html = alert.toString(0);
        assertContains(html, "*ngFor", "<ngb-alert");
        assertNotContains(html, "<p>");
    }
}
