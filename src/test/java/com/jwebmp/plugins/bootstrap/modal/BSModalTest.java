package com.jwebmp.plugins.bootstrap.modal;

import com.jwebmp.plugins.bootstrap.BSSizes;
import com.jwebmp.plugins.bootstrap.buttons.BSButton;
import com.jwebmp.plugins.bootstrap.modal.parts.BSModalBody;
import com.jwebmp.plugins.bootstrap.modal.parts.BSModalFooter;
import com.jwebmp.plugins.bootstrap.modal.parts.BSModalHeader;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSModalTest {

    @Test
    void emptyModalIsAnEmptyNgTemplate() {
        assertEquals("<ng-template #content let-modal></ng-template>", new BSModal<>().toString(0));
    }

    @Test
    void defaultModalRendersHeaderBodyFooter() {
        String html = new DefaultModalTest().toString(0);
        assertContains(
                html,
                "<ng-template #defaultModalTest let-modal>",
                "<div class=\"modal-header\">",
                "<h3>This is a default modal</h3>",
                "(click)=\"modal.dismiss('Cross Click')\"",
                "<div class=\"modal-body\">",
                "<p>Some content</p>",
                "<div class=\"modal-footer\">",
                "<p>and some footer</p>");
        assertTrue(html.indexOf("modal-header") < html.indexOf("modal-body"));
        assertTrue(html.indexOf("modal-body") < html.indexOf("modal-footer"));
    }

    @Test
    void settersAreFluentAndAppearInOutput() {
        BSModal<?> modal = new BSModal<>();
        BSModal<?> returned = modal.setModalHeader(new BSModalHeader<>())
                .setModalBody(new BSModalBody<>().add("Body text"))
                .setModalFooter(new BSModalFooter<>().add("Footer text"));
        assertSame(modal, returned);

        String html = modal.toString(0);
        assertContains(html, "class=\"modal-header\"", "<p>Body text</p>", "<p>Footer text</p>");
    }

    @Test
    void sectionsAreOnlyRenderedWhenSet() {
        BSModal<?> modal = new BSModal<>();
        modal.setModalBody(new BSModalBody<>().add("Only body"));
        String html = modal.toString(0);
        assertContains(html, "modal-body", "Only body");
        assertNotContains(html, "modal-header", "modal-footer");
    }

    @Test
    void gettersCreateSectionsLazilyAndReuseThem() {
        BSModal<?> modal = new BSModal<>();
        assertSame(modal.getModalBody(), modal.getModalBody());
        assertSame(modal.getModalHeader(), modal.getModalHeader());
        assertSame(modal.getModalFooter(), modal.getModalFooter());
    }

    @Test
    void defaultOptions() {
        assertEquals("{keyboard:true}", new BSModal<>().renderOptions());
    }

    @Test
    void optionsReflectConfiguration() {
        BSModal<?> modal = new BSModal<>();
        modal.setCentered(true).setBackdropStatic(true).setSize(BSSizes.Large).setKeyboard(false);
        String options = modal.renderOptions();
        assertContains(options, "backdrop:'static'", "centered:true", "keyboard:false", "size:'lg'");

        BSModal<?> noBackdrop = new BSModal<>();
        noBackdrop.setBackdrop(false);
        assertContains(noBackdrop.renderOptions(), "backdrop:false");
        assertNotContains(noBackdrop.renderOptions(), "centered", "size:");
    }

    @Test
    void openAndCloseButtonsAreWiredToTheModal() {
        BSModal<?> modal = new DefaultModalTest();
        BSButton<?> open = modal.setOpenButton(new BSButton<>());
        assertContains(open.toString(0), "(click)=\"this.modalService.open('defaultModalTest',{keyboard:true})\"");

        BSButton<?> close = modal.setCloseButton(new BSButton<>());
        assertContains(close.toString(0), "(click)=\"modal.close('Save click')\"");
    }

    @Test
    void templateNameDefaultsToContent() {
        assertEquals("content", new BSModal<>().getTemplateName());
        assertEquals("defaultModalTest", new DefaultModalTest().getTemplateName());
    }
}
