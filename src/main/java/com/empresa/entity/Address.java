package com.empresa.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Address {

	private String street;
	private String suite;
	private String city;
	private String zipCode;
	private Geo geo;
}
