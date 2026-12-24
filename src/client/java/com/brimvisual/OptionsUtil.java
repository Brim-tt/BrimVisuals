package com.brimvisual;

import net.minecraft.client.option.SimpleOption;

import java.lang.reflect.Field;

public class OptionsUtil {
    public static <T> void setUnchecked(SimpleOption<T> option, T value) {
        try {
            Field field = SimpleOption.class.getDeclaredField("value");
            field.setAccessible(true);
            field.set(option, value);
        } catch (Throwable e) {
            option.setValue(value);
        }
    }
}
