package com.jwebmp.plugins.bootstrap.alerts;

import com.jwebmp.plugins.bootstrap.BSColourTypes;
import com.jwebmp.plugins.bootstrap.alerts.styles.*;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSAlertVariantsTest {

    @Test
    void defaultAlertIsInfoAndNotDismissible() {
        String html = new BSAlert<>("hello").toString(0);
        assertContains(html, "<ngb-alert", "[type]=\"'info'\"", "[dismissible]=\"false\"", ">hello</ngb-alert>");
    }

    @Test
    void variantsRenderTheirColourType() {
        assertContains(new BSAlertDanger<>("x").toString(0), "[type]=\"'danger'\"");
        assertContains(new BSAlertSuccess<>("x").toString(0), "[type]=\"'success'\"");
        assertContains(new BSAlertWarning<>("x").toString(0), "[type]=\"'warning'\"");
        assertContains(new BSAlertPrimary<>("x").toString(0), "[type]=\"'primary'\"");
        assertContains(new BSAlertSecondary<>("x").toString(0), "[type]=\"'secondary'\"");
        assertContains(new BSAlertDark<>("x").toString(0), "[type]=\"'dark'\"");
        assertContains(new BSAlertLight<>("x").toString(0), "[type]=\"'light'\"");
        assertContains(new BSAlertInfo<>("x").toString(0), "[type]=\"'info'\"");
    }

    @Test
    void variantDoesNotLeakOtherTypes() {
        String html = new BSAlertDanger<>("x").toString(0);
        assertNotContains(html, "'info'", "'success'", "'warning'");
    }

    @Test
    void dismissibleCanBeToggledOnAndOff() {
        BSAlert<?> alert = new BSAlertSuccess<>("x").setDismissible(true);
        assertTrue(alert.isDismissible());
        assertContains(alert.toString(0), "[dismissible]=\"true\"");

        BSAlert<?> off = new BSAlertSuccess<>("x").setDismissible(true).setDismissible(false);
        assertFalse(off.isDismissible());
        assertContains(off.toString(0), "[dismissible]=\"false\"");
    }

    @Test
    void explicitTypeOverridesDefault() {
        BSAlert<?> alert = new BSAlert<>("x").setType(BSColourTypes.Warning);
        assertEquals(BSColourTypes.Warning, alert.getType());
        assertContains(alert.toString(0), "[type]=\"'warning'\"");
    }

    @Test
    void bindRendersAngularInterpolation() {
        String html = new BSAlert<>().bind("message").toString(0);
        assertContains(html, "{{message}}");
    }

    @Test
    void emptyAlertHasNoTextContent() {
        String html = new BSAlert<>().toString(0);
        assertTrue(html.endsWith("></ngb-alert>"), html);
    }
}
