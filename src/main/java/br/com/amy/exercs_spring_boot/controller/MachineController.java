package br.com.amy.exercs_spring_boot.controller;

import br.com.amy.exercs_spring_boot.model.Machine;
import br.com.amy.exercs_spring_boot.model.resquest.PostMachineRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/machines")
public class MachineController {

    private final List<Machine> machines = new ArrayList<>();

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveMachine(@RequestBody PostMachineRequest request){

        var machine = new Machine(machines.size() + 1, request.getName(), request.getModel());
        machines.add(machine);
    }

    @GetMapping("/{id}")
    public Machine machine(@PathVariable long id) {
            return machines.stream()
                    .filter(m -> m.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Machine não encontrada"));
    }

    @GetMapping
    public Machine machineByParam(@RequestParam long id){
            return machines.stream()
                    .filter(m -> m.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Machine não encontrada"));
    }
}
