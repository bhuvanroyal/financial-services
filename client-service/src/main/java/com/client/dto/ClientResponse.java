package com.client.dto;

import com.client.enums.ClientType;
import com.client.enums.KYCStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientResponse {

	private Integer id;
	private String name;
    private ClientType type; 
    private String tax;
    private String email;
    private String address;
    private KYCStatus kycStatus;
}
