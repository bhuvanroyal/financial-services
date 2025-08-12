package com.client.entity;

import com.client.enums.ClientType;
import com.client.enums.KYCStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Client {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
    private String name;
    private ClientType type; 
    private String tax;
    private String email;
    private String address;
    private KYCStatus kycStatus;

}
