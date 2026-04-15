package br.com.amy.exercs_spring_boot.controller;

import br.com.amy.exercs_spring_boot.model.dbentity.Student;
import br.com.amy.exercs_spring_boot.model.repository.StudentRepository;
import br.com.amy.exercs_spring_boot.model.repository.StudentRepositoryV2;
import br.com.amy.exercs_spring_boot.model.resquest.PostStudentRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;
    private final StudentRepositoryV2 repositoryV2;

    public StudentController(@Autowired StudentRepository repository, StudentRepositoryV2 repositoryV2) {
        this.repository = repository;
        this.repositoryV2 = repositoryV2;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody @Valid PostStudentRequest request) {
        var student = new Student(request.getName());
        repository.save(student);
        return student;
    }

    @GetMapping
    public List<Student> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Student> getById(@PathVariable int id) {
        return repository.findById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void updateById(@RequestBody @Valid PostStudentRequest request, @PathVariable int id) {
        var student = repository.findById(id);
        if (student.isPresent()) {
            student.get().setName(request.getName());
            repository.save(student.get());
        }
    }

    @PutMapping("/v2/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void updateById2(@RequestBody @Valid PostStudentRequest request, @PathVariable int id) {
        repository.findById(id).ifPresent(student -> {
            student.setName(request.getName());
            repository.save(student);
        });
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void deleteById(@PathVariable int id) {
        repository.deleteById(id);
    }

    @GetMapping("/page/{number}")
    public Page<Student> getAllPaginated(@PathVariable int number) {
        var page = PageRequest.of(number, 2);
        return repositoryV2.findAll(page);
    }

    @GetMapping("/search")
    public List<Student> findByName(@RequestParam("name") String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}
