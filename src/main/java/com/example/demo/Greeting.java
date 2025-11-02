package com.example.demo;

class Greeting {

	String hello() {
		return "Hello";
	}

	String hello(String name) {
		return name == null ? hello() : name;
	}
}
