package com.example;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("themeBean")
@SessionScoped
public class ThemeBean implements Serializable {
    private String theme = "saga"; // default theme

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }
}
