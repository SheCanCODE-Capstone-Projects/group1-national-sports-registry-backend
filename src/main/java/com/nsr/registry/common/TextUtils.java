package com.nsr.registry.common;

public final class TextUtils {

    private TextUtils() {
    }

    public static String clean(String text) {
        return text == null || text.isBlank() ? null : text.strip();
    }
}