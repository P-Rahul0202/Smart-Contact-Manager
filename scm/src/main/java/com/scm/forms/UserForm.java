package com.scm.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class UserForm {

    @NotBlank(message = "Username is required")
    @Size(min =3 ,message = "Min 3 Characters are required")
    private String name;
    @Email(message = "Invalid Email Address")
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Min 8 Characters are required")
    private String password;
    @Size(min = 10,max = 13,message = "Invalid Phone Number")
    private String phoneNumber;
    @NotBlank(message = "About is required")
    private String about;
}
