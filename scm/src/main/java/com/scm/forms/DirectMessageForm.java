package com.scm.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DirectMessageForm {

    @Email
    private String toEmail;

    @NotBlank
    private String subject;

    @NotBlank
    private String message;
}