package br.com.amy.exercs_spring_boot.model.resquest;

import jakarta.validation.constraints.NotBlank;

public class PostStudentRequest {
    @NotBlank(message = "Nome obrigatório!")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
