package com.jwebmp.plugins.bootstrap;

import com.guicedee.client.IGuiceContext;
import com.jwebmp.core.base.angular.client.services.interfaces.INgApp;
import com.jwebmp.core.base.angular.services.compiler.TypeScriptCompiler;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import static com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils.getTsFilename;
import static com.jwebmp.core.base.angular.client.services.interfaces.IComponent.getClassDirectory;

public class BootstrapTestGen {

    @Test
    public void testAppSearch() {
        IGuiceContext.instance().inject();
        var apps = TypeScriptCompiler.getAllApps();

        assertFalse(apps.isEmpty(), "the Bootstrap test application must be discovered as an @NgApp");
        assertTrue(apps.stream().anyMatch(app -> app instanceof BootstrapApp), "BootstrapApp not discovered: " + apps);
        for (INgApp<?> app : apps) {
            String filename = getTsFilename(app.getClass());
            assertNotNull(filename);
            assertFalse(filename.isBlank(), "empty ts filename for " + app.getClass());
            assertNotNull(getClassDirectory(app.getClass()));
        }
    }
}
