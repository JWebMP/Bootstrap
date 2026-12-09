package com.jwebmp.plugins.bootstrap.fileupload;

import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSFileUploadTest {

    private static BSFileUpload<?> newUpload() {
        BSFileUpload<?> upload = new BSFileUpload<>();
        upload.getInput().setID("fUploadInput");
        upload.setID("fUpload");
        upload.getLabel().setID("fUploadLabel");
        return upload;
    }

    @Test
    void showNew() {
        String html = newUpload().toString(0);
        assertRootHasClass(html, "custom-file");
        assertRootLacksClass(html, "form-group");
        assertContains(
                html,
                "<div class=\"custom-file\" id=\"fUpload\">",
                "<input class=\"custom-file-input\" id=\"fUploadInput\" name=\"fUploadInput\" type=\"file\"/>",
                "<label class=\"custom-file-label\" for=\"fUploadInput\" id=\"fUploadLabel\"></label>");
        assertTrue(html.indexOf("<input") < html.indexOf("<label"), "input precedes label");
    }

    @Test
    void isShowFilename() {
        BSFileUpload<?> upload = newUpload();
        upload.setShowFilename(true);
        assertTrue(upload.isShowFilename());

        String js = upload.renderJavascriptAll().toString();
        assertContains(js, "$(\"#fUploadInput\").on('change',function(){", ".siblings('.custom-file-label').addClass('selected').html(fileName);");
    }

    @Test
    void filenameScriptIsAbsentByDefault() {
        BSFileUpload<?> upload = newUpload();
        assertFalse(upload.isShowFilename());
        assertNotContains(upload.renderJavascriptAll().toString(), "custom-file-label", "on('change'");
    }
}
