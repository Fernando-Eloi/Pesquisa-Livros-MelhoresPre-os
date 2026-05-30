package com.fernando.biblioteca.modelo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Preco {
	
	@JsonProperty("value")
    private Double valor;

	/*@JsonProperty("raw")
	private String raw;

	public String getRaw() {return raw;}

	public void setRaw(String raw) {this.raw = raw;}*/

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}	
}
