package com.brimvisual;

import net.minecraft.client.option.SimpleOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class OptionsUtil {
    public static final Logger LOGGER = LoggerFactory.getLogger("brimvisual");

    public static <T> boolean setUnchecked(SimpleOption<T> option, T value) {
        try {
            Field field = SimpleOption.class.getDeclaredField("value");
            field.setAccessible(true);
            field.set(option, value);
            return true;
        } catch (Throwable direct) {
            try {
                for (Field field : SimpleOption.class.getDeclaredFields()) {
                    int mods = field.getModifiers();
                    if (Modifier.isStatic(mods) || Modifier.isFinal(mods)) {
                        continue;
                    }
                    if (field.getType() == Object.class || field.getType().isInstance(value)) {
                        field.setAccessible(true);
                        field.set(option, value);
                        return true;
                    }
                }
            } catch (Throwable ignored) {
            }
            try {
                option.setValue(value);
            } catch (Throwable ignored) {
            }
            return false;
        }
    }
}
