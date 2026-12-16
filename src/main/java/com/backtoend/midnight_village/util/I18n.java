package com.backtoend.midnight_village.util;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.Locale;
import java.util.ResourceBundle;

public class I18n {
    private static final String LOCATION = "com.backtoend.midnight_village.locales";
    private static final I18n INSTANCE = new I18n();
    private final ObjectProperty<ResourceBundle> bundle = new SimpleObjectProperty<>(
            ResourceBundle.getBundle(LOCATION, Locale.ENGLISH)
    );

    private I18n() { }

    public static I18n getInstance() {
        return INSTANCE;
    }

    public String get(String key) { return bundle.get().getString(key); }

    public StringBinding bind(String key) { return Bindings.createStringBinding(() -> get(key), bundle); }

    public void changeLocale(Locale locale) { bundle.set(ResourceBundle.getBundle(LOCATION, locale)); }

    public ResourceBundle getBundle() { return bundle.get(); }
}
