package com.jwebmp.plugins.bootstrap.buttons.toolbars;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.attributes.GlobalAttributes;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.plugins.ComponentInformation;

/**
 * Button toolbar
 * <p>
 * Combine sets of button groups into button toolbars for more complex components.
 * <p>
 *
 * @author GedMarc
 * @version 1.0
 * @since 29 Aug 2015
 */
@ComponentInformation(
        name = "Bootstrap Toolbar",
        description =
                "Combine sets of button groups into button toolbars for more complex components. Use utility classes as needed to "
                        + "space out groups, buttons, and more.",
        url = "https://v4-alpha.getbootstrap.com/components/button-group/",
        wikiUrl = "https://github.com/GedMarc/JWebMP-BootstrapPlugin/wiki")
public class BSButtonToolbar<J extends BSButtonToolbar<J>>
        extends Div<BSButtonToolbarChildren, BSButtonToolbarAttributes, GlobalFeatures, BSButtonToolbarEvents, J>
        implements IBSButtonToolbar {

    /**
     * Button toolbar
     * <p>
     * Combine sets of button groups into button toolbar for more complex components.
     */
    public BSButtonToolbar() {
        addAttribute(BSButtonToolbarAttributes.Role, "toolbar");
        addClass(BSButtonToolbarAttributes.Btn_Toolbar.toString());
    }

    /**
     * Sets the screen reader label for this group
     *
     * @param label the accessible label announced by screen readers
     *
     * @return this toolbar for fluent chaining
     */
    @Override
    @SuppressWarnings("unchecked")
    public final J setAriaLabel(String label) {
        addAttribute(GlobalAttributes.Aria_Label, label);
        return (J) this;
    }

    /**
     * Neater representation
     *
     * @return
     */
    public IBSButtonToolbar asMe() {
        return this;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }
}
