package com.jwebmp.plugins.bootstrap.navbar;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.plugins.bootstrap.BSSizes;
import com.jwebmp.plugins.bootstrap.navbar.enumerations.BSNavBarColourSchemes;
import com.jwebmp.plugins.bootstrap.Html;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@NgComponent("navbar-widget")
public class NavBarComponent extends BSNavBar<NavBarComponent> {
    private NavBarNavsComponent navsComponent;

    public NavBarComponent() {
        navsComponent = new NavBarNavsComponent();
        setColourTheme(BSNavBarColourSchemes.Navbar_Light);
        setCollapseWhen(BSSizes.Large);
    }

    @Override
    protected void init() {
        addBrand("Responsive Navbar");
        addToggle().setText("&#9776;").setCollapseFieldName("isMenuCollapsed");
        addNavs(navsComponent);
        super.init();
    }

    @Test
    public void testOutput() {

        String html = new NavBarComponent().toString(0);
        Html.assertRootHasClass(html, "navbar", "navbar-light", "navbar-expand-lg");
        Html.assertContains(
                html,
                "<a class=\"navbar-brand\" href=\"#\">Responsive Navbar</a>",
                "(click)=\"isMenuCollapsed = !isMenuCollapsed\"",
                "class=\"navbar-toggler\"",
                "<ul class=\"navbar-nav\">",
                "Features",
                "Examples",
                "About");
        Assertions.assertEquals(3, Html.count(html, "class=\"nav-link\""), html);
        Assertions.assertEquals(1, Html.count(html, "nav-item active"), "only the first nav is active");
    }

    public NavBarNavsComponent getNavsComponent() {
        return navsComponent;
    }
}
