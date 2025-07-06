package com.example.summa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor 
@Data

@Entity
public class UserEntity {
	@Id
	int userId;
	String name;
	String dep;
	

}
