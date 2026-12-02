package org.nouscolls.service;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class I18nManager {
    private static Locale currentLocale = Locale.ENGLISH;
    private static ResourceBundle bundle = ResourceBundle.getBundle("i18n.messages", currentLocale);

    public static void setLanguage(String langCode) {
        currentLocale = switch (langCode.toUpperCase()) {
            case "CA" -> Locale.forLanguageTag("ca");
            case "ES" -> Locale.forLanguageTag("es");
            default -> Locale.ENGLISH;
        };
        bundle = ResourceBundle.getBundle("i18n.messages", currentLocale);
    }

    public static String getCurrentLanguageCode() {
        return currentLocale.getLanguage().toUpperCase();
    }

    public static String get(String key) {
        return bundle.getString(key);
    }

    public static String format(String key, Object... args) {
        return MessageFormat.format(bundle.getString(key), args);
    }

    public static String getCategoryName(String categoryCode) {
        if (categoryCode == null || categoryCode.isBlank()) {
            return "-";
        }
        String key = "cat." + categoryCode.toLowerCase();
        return bundle.containsKey(key) ? bundle.getString(key) : categoryCode;
    }
}