package com.client.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.client.dto.ClientRequest;
import com.client.dto.ClientResponse;
import com.client.entity.Client;
import com.client.repository.ClientRepository;


@Service
public class ClientService {
	
	private final ClientRepository clientRepository;
	
	private final ModelMapper modelMapper;

	@Autowired
	public ClientService(ClientRepository clientRepository, ModelMapper modelMapper) {
		super();
		this.clientRepository = clientRepository;
		this.modelMapper = modelMapper;
	}


	public ClientResponse createClient(ClientRequest clientRequest) {
		Client client=modelMapper.map(clientRequest, Client.class);
		
		return modelMapper.map(clientRepository.save(client), ClientResponse.class);
	}


	public ClientResponse getClientById(int clientId) {
		Optional<Client> response=clientRepository.findById(clientId);
		if(response.isPresent()) {
			return modelMapper.map(response.get(), ClientResponse.class);
		}
		return null;
	}


	public List<ClientResponse> getAllClients(int page, int size) {
		Pageable pageable=PageRequest.of(page, size);
		return clientRepository.findAll(pageable).stream().map(c->modelMapper.map(c, ClientResponse.class)).toList();
	}


	public String deleteClientById(int clientId) {
		if(clientRepository.findById(clientId).isPresent()) {
			clientRepository.deleteById(clientId);
			return "Successfully Deleted";
		}
		return "not found, or not able to delete";
	}
	
	

}
