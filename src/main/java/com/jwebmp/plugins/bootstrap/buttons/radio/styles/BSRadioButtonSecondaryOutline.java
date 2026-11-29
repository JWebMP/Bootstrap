package com.jwebmp.plugins.bootstrap.buttons.radio.styles;

import com.jwebmp.plugins.bootstrap.buttons.BSButtonOptions;
import com.jwebmp.plugins.bootstrap.buttons.radio.BSRadioButton;

public class BSRadioButtonSecondaryOutline<J extends BSRadioButtonSecondaryOutline<J>> extends BSRadioButton<J> {
    /**
     * Checkbox and radio buttons
     * Bootstrap’s .button styles can be applied to other elements, such as &lt;labelgt;s, to provide checkbox or radio style button
     * toggling.
     * Add data-toggle="buttons" to a .btn-group containing those modified buttons to enable their toggling behavior via JavaScript and add
     * .btn-group-toggle to style the &lt;inputgt;s within your buttons. Note that you can create single input-powered buttons or groups of
     * them.
     * &lt;pgt;
     * The checked state for these buttons is only updated via click event on the button. If you use another method to update the
     * input—e.g., with &lt;input type="reset"gt; or by manually applying the input’s checked property—you’ll need to toggle .active on the
     * &lt;labelgt; manually.
     * &lt;pgt;
     * Note that pre-checked buttons require you to manually add the .active class to the input’s &lt;labelgt;.
     *
     * @param groupName
     */
    public BSRadioButtonSecondaryOutline(String groupName) {
        super(groupName);
        addClass(BSButtonOptions.Btn_Outline_Secondary);
    }
}
