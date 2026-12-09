package com.jwebmp.plugins.bootstrap.select;

import com.jwebmp.core.base.interfaces.ICssClassName;

public enum BSSelectSizes implements ICssClassName {
    Small("form-select-sm"),
    Normal("form-select"),
    Large("form-select-lg");

    private String className;

    BSSelectSizes(String className) {
        this.className = className;
    }

    @Override
    public String toString() {
        return className;
    }
}
