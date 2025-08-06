package com.example.demoSpringBoot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Hãy điền tên nhà")
    private String name;
    @NotBlank(message = "Hãy điền thành phố")
    private String city;
    @NotBlank (message = "Hãy điền Phường")
    private String district;
    @NotBlank(message = "Hãy điền tên đường")
    private String street;

}
