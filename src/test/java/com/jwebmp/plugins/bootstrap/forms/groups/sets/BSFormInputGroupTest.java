package com.jwebmp.plugins.bootstrap.forms.groups.sets;

import com.jwebmp.core.base.html.inputs.InputCheckBoxType;
import com.jwebmp.plugins.bootstrap.buttons.checkbox.BSCheckBox;
import com.jwebmp.plugins.bootstrap.dropdown.BSDropDown;
import com.jwebmp.plugins.bootstrap.forms.*;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static org.junit.jupiter.api.Assertions.*;

class BSFormInputGroupTest {

    @Test
    void getInputGroupAddons() {
        BSForm<?> form = new BSForm<>("test", new FormDataServiceProvider());
        BSFormInputGroup<?, ?> group = form.createTextInput("Binding", "Label", true).append("Appending").prepend("Prepending");
        form.add(group);
        String html = form.toString(0);

        assertContains(html, "<div class=\"input-group\">", "<span class=\"input-group-text\">Prepending</span>", "<span class=\"input-group-text\">Appending</span>");
        assertTrue(html.indexOf("Prepending") < html.indexOf("<input"), html);
        assertTrue(html.indexOf("<input") < html.indexOf("Appending"), html);
    }

    @Test
    void componentAddonsAreRendered() {
        BSForm<?> form = new BSForm<>("test", new FormDataServiceProvider());
        BSFormInputGroup<?, ?> withCheckbox = form.createTextInput("checkbox", "label", true)
                .append(new BSCheckBox<>().setInput(new InputCheckBoxType<>()));
        String html = withCheckbox.toString(0);
        assertContains(html, "type=\"checkbox\"");
        assertTrue(html.indexOf("type=\"text\"") < html.indexOf("type=\"checkbox\""), "checkbox is appended after the text input");

        BSDropDown<?> dropDown = new BSDropDown<>();
        dropDown.getDropDownMenu().addItem("Test Item");
        BSFormInputGroup<?, ?> withDropDown = form.createTextInput("dropdowns?", "dropdowns", true).prepend(dropDown);
        String ddHtml = withDropDown.toString(0);
        assertContains(ddHtml, "ngbDropdown", "Test Item");
        assertTrue(ddHtml.indexOf("ngbDropdown") < ddHtml.indexOf("type=\"text\""), "dropdown is prepended before the text input");
        assertFalse(rootClassesOfDropdown(ddHtml).contains("input-group-text"), "dropdowns are not wrapped as text addons");
    }

    @Test
    void inputGroupWithoutAddonsHasNoAddonText() {
        BSForm<?> form = new BSForm<>("test", new FormDataServiceProvider());
        String html = form.createTextInput("Binding", "Label", true).toString(0);
        assertNotContains(html, "input-group-text");
        assertContains(html, "<div class=\"input-group\">");
    }

    @Test
    void sizeModifiers() {
        BSFormInputGroup<?, ?> large = new BSFormInputGroup<>(true);
        assertRootHasClass(large.toString(0), "input-group", "input-group-lg");
        BSFormInputGroup<?, ?> small = new BSFormInputGroup<>(false);
        assertRootHasClass(small.toString(0), "input-group", "input-group-sm");
        assertRootLacksClass(small.toString(0), "input-group-lg");
    }

    private static java.util.Set<String> rootClassesOfDropdown(String html) {
        int idx = html.indexOf("ngbDropdown");
        int start = html.lastIndexOf('<', idx);
        int end = html.indexOf('>', idx);
        return rootClasses(html.substring(start, end + 1));
    }
}
