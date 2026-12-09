package com.jwebmp.plugins.bootstrap.forms.groups.sets;

import com.jwebmp.plugins.bootstrap.buttons.checkbox.BSCheckBoxGroup;
import com.jwebmp.plugins.bootstrap.buttons.switches.BSCustomSwitchGroup;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.bootstrap.Html.*;
import static com.jwebmp.plugins.bootstrap.options.BSColumnOptions.*;
import static com.jwebmp.plugins.bootstrap.options.BSSpacingOptions.*;
import static org.junit.jupiter.api.Assertions.*;

class BSCheckBoxGroupTest {

    @Test
    void setCustomControl() {
        BSCheckBoxGroup<?> themeSelection = new BSCheckBoxGroup<>().addClass(Col_Md_12);
        themeSelection.setCustomControl(false);
        themeSelection.getLabel().setText("Test Custom Checkbox");
        String html = themeSelection.toString(0);

        assertRootHasClass(html, "col-md-12", "custom-control", "custom-checkbox");
        assertRootLacksClass(html, "custom-control-inline");
        assertContains(html, "type=\"checkbox\"", "Test Custom Checkbox</label>");
        assertHasClass(html, "custom-control-input", "custom-control-label");
    }

    @Test
    void setCustomControlTrueMakesItInline() {
        BSCheckBoxGroup<?> group = new BSCheckBoxGroup<>();
        group.setCustomControl(true);
        group.getLabel().setText("Inline");
        assertRootHasClass(group.toString(0), "custom-control", "custom-checkbox", "custom-control-inline");
    }

    @Test
    void setSwitch() {
        BSCustomSwitchGroup<?> themeSelection =
                new BSCustomSwitchGroup<>().addClass(Col_Md_12).addClass(Margin_Left_1);
        themeSelection.getLabel().setText("Test Custom Switch");
        String html = themeSelection.toString(0);

        assertRootHasClass(html, "custom-control", "custom-switch", "col-md-12", "ms-1");
        assertContains(html, "type=\"checkbox\"", "Test Custom Switch</label>");
        assertRootLacksClass(html, "custom-checkbox");
    }
}
