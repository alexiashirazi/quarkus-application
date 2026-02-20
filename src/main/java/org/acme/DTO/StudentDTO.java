package org.acme.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class StudentDTO {

    private Long id;

    @NotBlank(message = "name is requires")
    private String name;

    @NotBlank(message = "email is required")
    @Email (message = "invalid email format")
    private String email;

    @NotNull(message = "age is required")
    @Min(value = 18, message = "student must be at least 18")
    private Integer age;


}
