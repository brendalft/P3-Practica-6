package es.ua.dlsi.prog3.p6.reflection.impl;

import es.ua.dlsi.prog3.p6.reflection.IClassAnalyzer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class ClassAnalyzer implements IClassAnalyzer {
    @Override
    public Class<?> findParentClass(Class<?> c) {   // ← CAMBIO: MÉTODO NUEVO (3 líneas con el return)
        return c.getSuperclass();
    }

    @Override
    public boolean haveSamePackage(Class<?> c1, Class<?> c2) {   // ← CAMBIO: MÉTODO NUEVO
        return c1.getPackage().equals(c2.getPackage());
    }

    @Override
    public Set<Class<?>> findAssociatedClasses(Class<?> c) {   // ← CAMBIO: MÉTODO NUEVO (6 líneas)
        HashSet<Class<?>> result = new HashSet<>();
        for (Field field: c.getDeclaredFields()) {
            result.add(field.getType());
        }
        return result;
    }

    @Override
    public Set<Class<?>> findDependantClasses(Class<?> c) {
        HashSet<Class<?>> result = new HashSet<>();
        for (Method method: c.getDeclaredMethods()) {
            Class<?> returnType = method.getReturnType();
            result.add(returnType);
            for (Class<?> paramType: method.getParameterTypes()) {
                    result.add(paramType);
            }
        }

        for (Constructor<?> method: c.getConstructors()) {
            for (Class<?> paramType : method.getParameterTypes()) {
                result.add(paramType);
            }
        }
        return result;
    }
}
