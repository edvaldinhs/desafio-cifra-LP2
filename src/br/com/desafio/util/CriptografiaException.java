package br.com.desafio.util;

public class CriptografiaException extends Exception {

	public CriptografiaException(String msg) {
		super(msg);
	}

	public CriptografiaException(String msg, Throwable causa) {
		super(msg, causa);
	}
}