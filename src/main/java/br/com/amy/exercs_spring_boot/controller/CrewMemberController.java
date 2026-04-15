package br.com.amy.exercs_spring_boot.controller;

import br.com.amy.exercs_spring_boot.model.CrewMember;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/crew-members")
public class CrewMemberController {

    @GetMapping
    public CrewMember create() {
        return new CrewMember("Amy", 20);
    }
}
