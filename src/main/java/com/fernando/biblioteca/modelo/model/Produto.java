package com.fernando.biblioteca.modelo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Produto {

	@JsonProperty("title")
	private String titulo;
	
	@JsonProperty("asin")
	private String codigoAmazon;
	
	@JsonProperty("price")
	private Preco preco;

	Produto(){
		
	}
	
	/*@JsonProperty("estado")
	public boolean valorNull() {
		if(disponivel != null && "out_of_stock".equals(disponivel.getStatus())){
			emEstoque = false;
		}
		return emEstoque;
    }*/
	
	Produto(String titulo, String codigoAmazon, Preco preco){
		this.titulo = titulo;
		this.codigoAmazon = codigoAmazon;
		this.preco = preco;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getCodigoAmazon() {
		return codigoAmazon;
	}

	public void setCodigoAmazon(String codigoAmazon) {
		this.codigoAmazon = codigoAmazon;
	}

	public Preco getPreco() {
		return preco;
	}

	public void setPreco(Preco preco) {
		this.preco = preco;
	}
}
