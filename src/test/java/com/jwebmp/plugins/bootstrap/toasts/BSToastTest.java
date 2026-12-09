package com.jwebmp.plugins.bootstrap.toasts;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSToastTest {

    @Test
    void defaultToastIsAnAssertiveAlert() {
        String html = new BSToast<>().toString(0);
        assertRootHasClass(html, "toast");
        assertContains(html, "role=\"alert\"", "aria-live=\"assertive\"", "aria-atomic=\"true\"");
        assertNotContains(html, "data-bs-autohide", "data-bs-delay", "toast-header", "toast-body");
    }

    @Test
    void autoHideAndDelay() {
        String html = new BSToast<>().setAutoHide(false).setShowDelay(500).toString(0);
        assertContains(html, "data-bs-autohide=\"false\"", "data-bs-delay=\"500\"");
        assertContains(new BSToast<>().setAutoHide(true).toString(0), "data-bs-autohide=\"true\"");
    }

    @Test
    void headerAndBodyAreRenderedInOrder() {
        BSToast<?> toast = new BSToast<>();
        toast.setToastHeader(new BSToastHeader<>().setText("Header text"));
        toast.setToastBody(new BSToastBody<>().setText("Body text"));
        String html = toast.toString(0);
        assertContains(html, "<div class=\"toast-header\">Header text</div>", "<div class=\"toast-body\">Body text</div>");
        assertTrue(html.indexOf("toast-header") < html.indexOf("toast-body"));
    }

    @Test
    void onlyBodyWhenNoHeaderSet() {
        BSToast<?> toast = new BSToast<>();
        toast.setToastBody(new BSToastBody<>().setText("Just body"));
        String html = toast.toString(0);
        assertContains(html, "toast-body");
        assertNotContains(html, "toast-header");
    }

    @Test
    void toastInfoSerialisesItsFields() {
        ToastInfo info = new ToastInfo().setHeader("H").setBody("B").setDelay(10).setClassname("c").setAutohide(false);
        assertEquals("H", info.getHeader());
        assertEquals("B", info.getBody());
        assertEquals(10, info.getDelay());
        assertEquals("c", info.getClassname());
        assertFalse(info.isAutohide());
    }

    @Test
    void initialiserTargetsTheFinalIdAndCarriesTheOptionsSetAfterConstruction() {
        BSToast<?> toast = new BSToast<>();
        toast.setID("my-toast");
        toast.getFeature().getOptions().setDelay(1234).setAutohide(false);
        com.jwebmp.core.Page<?> page = new com.jwebmp.core.Page<>();
        page.getBody().add(toast);
        page.toString(true);
        String script = page.renderJavascript().toString();
        assertTrue(script.contains("$(\"#my-toast\").toast("), script);
        assertTrue(script.contains("1234"), script);
        assertTrue(script.replace(" ", "").contains("\"autohide\":false"), script);
    }

}
