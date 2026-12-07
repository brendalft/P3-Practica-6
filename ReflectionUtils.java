package es.ua.dlsi.prog3.p6.reflection.impl;

import es.ua.dlsi.prog3.p6.reflection.IReflectionUtils;

public class ReflectionUtils implements IReflectionUtils {
	@Override
	public <T> T instantiate(Class<?> classToBeInstantiated) throws InstantiationException, IllegalAccessException {   // ← CAMBIO: MÉTODO NUEVO
		return (T) classToBeInstantiated.newInstance();
	}

	@Override
	public Class<?> findClassInPackage(String packageName, String name) throws ClassNotFoundException {   // ← CAMBIO: MÉTODO NUEVO
		return Class.forName(packageName + "." + name);
	}

	@Override
	public boolean isImplementingInterface(Class<?> clazz, Class<?> interfaceClass) {   // ← CAMBIO: MÉTODO NUEVO
		return interfaceClass.isAssignableFrom(clazz);
	}
}
