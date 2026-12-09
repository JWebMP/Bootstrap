package com.jwebmp.plugins.bootstrap.navbar;

import com.jwebmp.core.base.angular.implementations.*;
import org.junit.jupiter.api.*;

public class NavBarNavsComponent extends BSNavBarNavs<NavBarNavsComponent> {
    @Override
    protected void init() {
        addNav(new BSNavBarItem<>(new BSNavBarLink<>(".").setText("Features"), "isMenuCollapsed"), true);
        addNav(new BSNavBarItem<>(new BSNavBarLink<>(".").setText("Examples"), "isMenuCollapsed"));
        addNav(new BSNavBarItem<>(new BSNavBarLink<>(".").setText("About"), "isMenuCollapsed"));
        super.init();
    }

    @Test
    public void testOutput() {

        String html = new NavBarNavsComponent().toString(0);
        com.jwebmp.plugins.bootstrap.Html.assertRootHasClass(html, "navbar-nav");
        Assertions.assertEquals(3, com.jwebmp.plugins.bootstrap.Html.count(html, "<li class=\"nav-item"), html);
        com.jwebmp.plugins.bootstrap.Html.assertContains(html, "routerLink=\".\"", "(click)=\"isMenuCollapsed = true\"");
        Assertions.assertTrue(html.indexOf("Features") < html.indexOf("Examples") && html.indexOf("Examples") < html.indexOf("About"));
    }
}
