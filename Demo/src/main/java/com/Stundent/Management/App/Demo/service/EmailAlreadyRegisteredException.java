package com.Stundent.Management.App.Demo.service;

public class EmailAlreadyRegisteredException extends RuntimeException {

	public EmailAlreadyRegisteredException(String email) {
		super("An account with email " + email + " is already registered.");
	}
}
