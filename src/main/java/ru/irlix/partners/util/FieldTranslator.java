package ru.irlix.partners.util;

import java.lang.reflect.Field;
import java.util.HashMap;

public class FieldTranslator {
    public static HashMap<String, String> translateFields(Class<?> obj) {
        HashMap<String, String> translations = new HashMap<>();
        Field[] fields = obj.getDeclaredFields();
        for (Field field : fields) {
            if (field.isAnnotationPresent(FieldTranslation.class)) {
                FieldTranslation annotation = field.getAnnotation(FieldTranslation.class);
                translations.put(field.getName(), annotation.value());
            }
        }
        return translations;
    }

    public static String translateField(Class<?> obj, String fieldName) {
        Field[] fields = obj.getDeclaredFields();
        for (Field field : fields) {
            if (field.getName().equals(fieldName) && field.isAnnotationPresent(FieldTranslation.class)) {
                FieldTranslation annotation = field.getAnnotation(FieldTranslation.class);
                return annotation.value();
            }
        }
        return null;
    }
}
