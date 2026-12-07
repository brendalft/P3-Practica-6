package es.ua.dlsi.prog3.p6.algorithms;

public interface ICostOperators<T> {   // ← CAMBIO: ARCHIVO NUEVO: lo creas entero
	T add(T a, T b);
	T zero();
	T maximumValue();
}
