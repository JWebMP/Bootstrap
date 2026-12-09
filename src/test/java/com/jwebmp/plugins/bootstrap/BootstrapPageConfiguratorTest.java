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
package com.jwebmp.plugins.bootstrap;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgPolyfill;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class BootstrapPageConfiguratorTest {

    public BootstrapPageConfiguratorTest() {}

    private static Map<String, String> npmDependencies() {
        return Arrays.stream(BootstrapPageConfigurator.class.getAnnotationsByType(TsDependency.class))
                .collect(Collectors.toMap(TsDependency::value, TsDependency::version));
    }

    @Test
    public void testPageConfigurationBS4() {
        Page<?> p = new Page<>();

        BootstrapPageConfigurator bpc = new BootstrapPageConfigurator();
        assertSame(p, bpc.configure(p), "the configurator hands back the page it was given");

        String html = p.toString(true);
        assertTrue(html.contains("<html") || html.contains("<body"), html);
        assertFalse(html.contains("bootstrap.min.css"), "assets are contributed through Angular annotations, not inline links");
    }

    @Test
    public void testConfiguratorIsEnabled() {
        assertTrue(new BootstrapPageConfigurator().enabled());
    }

    @Test
    public void testNpmDependencies() {
        Map<String, String> deps = npmDependencies();
        assertEquals("^5.3.9", deps.get("bootstrap"));
        assertEquals("^21.0.0", deps.get("@ng-bootstrap/ng-bootstrap"));
        assertEquals("^2.11.8", deps.get("@popperjs/core"));
        assertEquals("^22.0.0", deps.get("@angular/localize"));
        assertEquals(4, deps.size(), "no unexpected npm dependency is contributed: " + deps);
    }

    @Test
    public void testNoDependencyOnLegacyBootstrapVersions() {
        Map<String, String> deps = npmDependencies();
        assertFalse(deps.containsKey("jquery"));
        assertFalse(deps.containsKey("tether"));
        assertFalse(deps.get("bootstrap").startsWith("^4"), "bootstrap 5 is required");
    }

    @Test
    public void testPolyfills() {
        NgPolyfill[] polyfills = BootstrapPageConfigurator.class.getAnnotationsByType(NgPolyfill.class);
        assertEquals(1, polyfills.length);
        assertEquals("@angular/localize/init", polyfills[0].value());
    }

    @Test
    public void testStyleSheets() {
        NgStyleSheet[] sheets = BootstrapPageConfigurator.class.getAnnotationsByType(NgStyleSheet.class);
        assertEquals(1, sheets.length);
        assertEquals("node_modules/bootstrap/scss/bootstrap.scss", sheets[0].value());
        assertEquals("bootstrap", sheets[0].name());
    }

    @Test
    public void testScriptsAreOrderedPopperBeforeBootstrap() {
        NgScript[] scripts = BootstrapPageConfigurator.class.getAnnotationsByType(NgScript.class);
        assertEquals(2, scripts.length);
        Map<String, Integer> order =
                Arrays.stream(scripts).collect(Collectors.toMap(NgScript::value, NgScript::sortOrder));
        assertEquals(4, order.get("@popperjs/core/dist/umd/popper.js"));
        assertEquals(5, order.get("bootstrap/dist/js/bootstrap.js"));
        assertTrue(order.get("@popperjs/core/dist/umd/popper.js") < order.get("bootstrap/dist/js/bootstrap.js"));
    }

    @Test
    public void testPluginInformation() {
        PluginInformation info = BootstrapPageConfigurator.class.getAnnotation(PluginInformation.class);
        assertNotNull(info);
        assertEquals("bootstrap", info.pluginUniqueName());
        assertEquals("5.3.9", info.pluginVersion());
        assertEquals("com.jwebmp.plugins", info.pluginGroupId());
        assertEquals("bootstrap", info.pluginArtifactId());
        assertEquals("com.jwebmp.plugins.bootstrap", info.pluginModuleName());
        assertEquals(PluginStatus.Released, info.pluginStatus());
    }
}
