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
package com.jwebmp.plugins.bootstrap.forms;

import com.jwebmp.angular.forms.enumerations.InputErrorValidations;
import com.jwebmp.core.base.html.inputs.InputEmailType;
import com.jwebmp.core.base.html.inputs.InputSelectType;
import com.jwebmp.plugins.bootstrap.buttons.BSButton;
import com.jwebmp.plugins.bootstrap.forms.groups.BSFormGroup;
import com.jwebmp.plugins.bootstrap.forms.groups.enumerations.BSFormGroupSizes;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static com.jwebmp.plugins.bootstrap.options.BSColumnOptions.Col_Sm_10;
import static com.jwebmp.plugins.bootstrap.options.BSColumnOptions.Col_Sm_2;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author GedMarc
 */
public class BSFormTest {

    public BSFormTest() {}

    private static BSForm<?> newForm() {
        return new BSForm<>("testForm", new FormDataServiceProvider());
    }

    @Test
    void addSubmitButton() {
        BSButton<?> submit = newForm().createSubmitButton();
        String html = submit.toString(0);
        assertRootHasClass(html, "btn");
        assertContains(html, "type=\"submit\"");

        assertContains(newForm().createCancelButton().toString(0), "type=\"cancel\"");
        assertContains(newForm().createResetButton().toString(0), "type=\"reset\"");
    }

    @Test
    public void testFormShell() {
        String html = newForm().toString(0);
        assertTrue(html.startsWith("<form"), html);
        assertContains(html, "id=\"testForm\"", "name=\"testForm\"", "#testForm=\"ngForm\"", "no-validation");
    }

    @Test
    public void testBasic() {
        BSForm<?> form = newForm();
        BSFormGroup<?, InputEmailType<?>> input = form.createEmailInput("binded", "This is the label");
        input.getInput().setPlaceholder("Input Placeholder");
        input.getInput().setRequired();

        String html = input.toString(0);
        assertRootHasClass(html, "form-group");
        assertContains(
                html,
                "This is the label</label>",
                "[(ngModel)]=\"binded\"",
                "placeholder=\"Input Placeholder\"",
                " required ",
                "type=\"email\"");
        assertHasClass(html, "form-control");
    }

    @Test
    public void testLabelOptionalAndPlaceholderAbsentWhenNotSet() {
        BSFormGroup<?, ?> noLabel = newForm().createTextInput("tb", (String) null);
        String html = noLabel.toString(0);
        assertNotContains(html, "<label", "placeholder", " required ");
        assertContains(html, "[(ngModel)]=\"tb\"", "type=\"text\"");
    }

    @Test
    public void testCheckboxInput() {
        String html = newForm().createCheckboxInput("checkBound", "Checkbox Label").toString(0);
        assertRootHasClass(html, "form-check");
        assertContains(html, "[(ngModel)]=\"checkBound\"", "type=\"checkbox\"", "Checkbox Label</label>");
        assertHasClass(html, "form-check-input", "form-check-label");
    }

    @Test
    public void testCheckboxCustomControlToggle() {
        String plain = newForm().createCheckboxInput("c", "custom checkbox").setCustomControl(false).toString(0);
        assertRootHasClass(plain, "custom-control", "custom-checkbox");
        assertRootLacksClass(plain, "custom-control-inline");

        String inline = newForm().createCheckboxInput("c", "custom checkbox inline").setCustomControl(true).toString(0);
        assertRootHasClass(inline, "custom-control", "custom-checkbox", "custom-control-inline");
    }

    @Test
    public void testSelectDropdownOptions() {
        BSFormGroup<?, InputSelectType<?>> selectGroup = newForm().createSelectDropdown("selectBound", "Select");
        selectGroup.getInput().addOption("Option 1", "Value 1");
        selectGroup.getInput().addOption("Option 2", "Value 2");
        selectGroup.getInput().addOption("Option 3", "Value 3");

        String html = selectGroup.toString(0);
        assertContains(html, "<select", "[(ngModel)]=\"selectBound\"", "Select</label>");
        assertEquals(3, count(html, "<option"), html);
        assertContains(html, "value=\"Value 1\"", "value=\"Value 2\"", "value=\"Value 3\"");
    }

    @Test
    public void testSelectWithoutOptionsHasNoOptionElements() {
        String html = newForm().createSelectDropdown("emptySelect", "Empty").toString(0);
        assertContains(html, "<select");
        assertNotContains(html, "<option");
    }

    @Test
    public void testFileInputDefaultAndStyled() {
        String plain = newForm().createFileInput("filebinding", "File Input Default", false).toString(0);
        assertContains(plain, "type=\"file\"", "form-control-file");
        assertNotContains(plain, "custom-file-input");

        String styled = newForm().createFileInput("filebinding2", "File Input Styled", true).toString(0);
        assertContains(styled, "type=\"file\"", "custom-file-input", "custom-file-label");
        assertNotContains(styled, "form-control-file");
    }

    @Test
    public void testTextInputReadOnlySizeAndPlainText() {
        String readOnly = newForm()
                .createTextInput("textBinding", "Texzt Input")
                .setReadOnly(true)
                .setSize(BSFormGroupSizes.Form_Control_Lg)
                .toString(0);
        assertRootHasClass(readOnly, "form-group", "form-control-lg");
        assertContains(readOnly, " readonly ");

        String plainText = newForm().createTextInput("textBinding", "Texzt Input").setPlainText(true).toString(0);
        assertHasClass(plainText, "form-control-plaintext");
        assertLacksClass(plainText, "form-control");
        assertNotContains(plainText, " readonly ");
    }

    @Test
    public void testRadioInputIsAddedToFormAndSharesGroupName() {
        BSForm<?> form = newForm();
        form.createRadioInput("radioBound1", "Radio Button Label", "Radio Group");
        form.createRadioInput("radioBound2", "Radio Button Label2", "Radio Group");
        form.createRadioInput("radioBound3", "Radio Button Label3", "Radio Group").setInline(true);

        String html = form.toString(0);
        assertEquals(3, count(html, "type=\"radio\""), html);
        assertEquals(3, count(html, "name=\"Radio Group\""), html);
        assertEquals(1, count(html, "form-check-inline"), "only the inline radio is inline: " + html);
        assertContains(html, "Radio Button Label</label>", "Radio Button Label2</label>", "Radio Button Label3</label>");
    }

    @Test
    public void testHorizontalLayoutAndHelpText() {
        String horizontal = newForm()
                .createTextInput("textInput", "Text Input for horizontal")
                .asHorizontalLayout(Col_Sm_2, Col_Sm_10)
                .toString(0);
        assertRootHasClass(horizontal, "form-group", "row");
        assertHasClass(horizontal, "col-sm-2", "col-form-label", "col-sm-10");

        String help = newForm().createTextInput("helptext", "help text").addHelpText("Help Text Example").toString(0);
        assertContains(help, "<small class=\"form-text text-muted\">Help Text Example</small>");

        assertNotContains(newForm().createTextInput("nohelp", "no help").toString(0), "form-text");
    }

    @Test
    public void testSuccessFeedback() {
        String html = newForm().createTextInput("tv", "sv").addSuccessFeedback("This is the feedback", true).toString(0);
        assertContains(html, "valid-feedback", "This is the feedback");
        assertNotContains(newForm().createTextInput("tv", "sv").toString(0), "valid-feedback");
    }

    @Test
    public void testFormRowIsNotAForm() {
        String html = newForm().createFormRow().toString(0);
        assertTrue(html.startsWith("<div"), html);
        assertRootHasClass(html, "form-row");
    }

    @Test
    public void testGroupsAddedToFormRenderInsideIt() {
        BSForm<?> form = newForm();
        form.add(form.createTextInput("first", "First"));
        form.add(form.createTextInput("second", "Second"));
        String html = form.toString(0);
        assertEquals(2, count(html, "class=\"form-group\""), html);
        assertTrue(html.indexOf("First</label>") < html.indexOf("Second</label>"));
        assertTrue(html.endsWith("</form>"), html);
    }

    @Test
    public void testUnattachedGroupsDoNotLeakIntoForm() {
        BSForm<?> form = newForm();
        form.createTextInput("neverAdded", "Never Added");
        assertNotContains(form.toString(0), "neverAdded", "Never Added");
    }

    @Test
    public void testInputGroupOptions() {
        BSForm<?> form = newForm();
        var group = form.createTextInput("Binding", "Label", true).append("Appending").prepend("Prepending");
        String html = group.toString(0);
        assertContains(html, "<div class=\"input-group\">", "Label</label>");
        assertTrue(html.indexOf("Prepending") < html.indexOf("<input"), "prepend precedes input");
        assertTrue(html.indexOf("<input") < html.indexOf("Appending"), "append follows input");
        assertEquals(2, count(html, "input-group-text"), html);
    }

    @Test
    public void testMessagesSetupDoesNotBreakRendering() {
        var group = newForm()
                .createTextInput("textWithmessages", "textwithmessage")
                .addMessage(InputErrorValidations.maxLength, "You have reached the maximum length for input", false);
        assertNotNull(group);
        assertContains(group.toString(0), "textwithmessage</label>", "[(ngModel)]=\"textWithmessages\"");
    }
}
