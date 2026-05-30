package com.fernando.biblioteca.modelo.controller;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fernando.biblioteca.modelo.model.Produto;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AmazonResponse {

	@JsonProperty("search_results")
	private List<Produto> produtosLista;

	public List<Produto> getProdutosLista() {
		return produtosLista;
	}

	public void setProdutosLista(List<Produto> produtosLista) {
		this.produtosLista = produtosLista;
	}
}
