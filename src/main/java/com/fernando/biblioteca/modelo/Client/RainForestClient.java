package com.fernando.biblioteca.modelo.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fernando.biblioteca.modelo.controller.AmazonResponse;

//import com.fernando.biblioteca.modelo.entidade.Produto;

@FeignClient(name = "rainforest", url = "https://api.rainforestapi.com")
public interface RainForestClient {

	@GetMapping("/request")
	AmazonResponse buscarProduto(@RequestParam("api_key") String api_key,
			@RequestParam("type") String type,
			@RequestParam("amazon_domain") String domain,
			@RequestParam("search_term") String titulo,
			@RequestParam("category_id") String id_categoria,
			@RequestParam("price_max") Double preco_maximo
	);
}
