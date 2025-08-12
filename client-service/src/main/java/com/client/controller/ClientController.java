package com.client.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.client.dto.ClientRequest;
import com.client.dto.ClientResponse;
import com.client.repository.ClientRepository;
import com.client.service.ClientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/client")
public class ClientController {
	
	private final  ClientService clientService;
	
	@Autowired
	public ClientController(ClientService clientService) {
		super();
		this.clientService = clientService;
	}

	@PostMapping("/")
	public ResponseEntity<ClientResponse> createClient(@Valid @RequestBody ClientRequest clientRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(clientService.createClient(clientRequest));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ClientResponse> getClientById(@PathVariable("id") int clientId){
		return ResponseEntity.status(HttpStatus.OK).body(clientService.getClientById(clientId));
	}
	
	@GetMapping("/paginated")
	public ResponseEntity<List<ClientResponse>> getAllClients(@RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size){
		return ResponseEntity.status(HttpStatus.OK).body(clientService.getAllClients(page,size));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteClientById(@PathVariable("id") int clientId){
		return ResponseEntity.status(HttpStatus.OK).body(clientService.deleteClientById(clientId));
	}
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello testing spring security";
	}

	
}
