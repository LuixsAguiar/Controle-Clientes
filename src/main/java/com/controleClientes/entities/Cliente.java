package com.controleClientes.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cliente")
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String nome;
	
	@NotNull
	@NotBlank(message = "Campo obrigatório")
	@Email(message = "Informe um email válido")
	private String email;
	
	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String telefone;
	
	@NotNull
	@NotBlank(message = "Campo obrigatório")
	private String cidade;
}
