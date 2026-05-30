package com.fernando.biblioteca.modelo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fernando.biblioteca.modelo.Client.RainForestClient;
import com.fernando.biblioteca.modelo.model.Produto;

@RestController
@RequestMapping("api/produto")
public class ProdutoControllerr {

	@Value("${rainforest.api.key}")
	String apiKey;
	
	@Autowired
	private RainForestClient client;
	
	@GetMapping({"livros/{titulo}/{precomax}", "/livros/{titulo}"})
	public ResponseEntity<List<Produto>> buscarPeloNomelivros(@PathVariable String titulo, @PathVariable(required = false) Double precomax) {
		AmazonResponse response = client.buscarProduto(apiKey, "search", "amazon.com.br", titulo, "6740748011", precomax);

			List<Produto> listaFiltrada = response.getProdutosLista().stream()
					.filter(p -> p.getPreco() != null && p.getPreco().getValor() != null)
					.toList();

			if(precomax != null){
				listaFiltrada = listaFiltrada.stream()
						.filter(p -> p.getPreco().getValor() <= precomax)
						.toList();
			}

			return ResponseEntity.ok(listaFiltrada);
	}
	
	@GetMapping({"eletronicos/{nome}/{precomax}", "/eletronicos/{nome}"})
	public ResponseEntity<List<Produto>> buscarPeloNomeEletro(@PathVariable String nome, @PathVariable(required = false) Double precomax) {
		AmazonResponse response = client.buscarProduto(apiKey, "search", "amazon.com.br", nome, "16209062011", precomax);
		if(precomax != null) {
			List<Produto> listaFiltrada = response.getProdutosLista().stream()
					.filter(p -> p.getPreco() != null && p.getPreco().getValor() != null)
					.filter(p -> p.getPreco().getValor() <= precomax)
					.toList();
			return ResponseEntity.ok(listaFiltrada);
		}else {
			List<Produto> listaNormal = response.getProdutosLista();
			return ResponseEntity.ok(listaNormal);
		}
	}
	
	@GetMapping({"informatica/{nome}/{precomax}", "/informatica/{nome}"})
	public ResponseEntity<List<Produto>> buscarPeloNomeInfor(@PathVariable String nome, @PathVariable(required = false) Double precomax) {
		AmazonResponse response = client.buscarProduto(apiKey, "search", "amazon.com.br", nome, "16339926011", precomax);
		if(precomax != null) {
			List<Produto> listaFiltrada = response.getProdutosLista().stream()
					.filter(p -> p.getPreco() != null && p.getPreco().getValor() != null)
					.filter(p -> p.getPreco().getValor() <= precomax)
					.toList();
			return ResponseEntity.ok(listaFiltrada);
		}else {
			List<Produto> listaNormal = response.getProdutosLista();
			return ResponseEntity.ok(listaNormal);
		}
	}
}
