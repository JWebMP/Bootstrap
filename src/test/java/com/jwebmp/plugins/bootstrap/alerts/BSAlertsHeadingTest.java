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
