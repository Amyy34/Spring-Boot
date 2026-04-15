package br.com.amy.exercs_spring_boot.model.repository;

import br.com.amy.exercs_spring_boot.model.dbentity.Student;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface StudentRepository extends CrudRepository<Student, Integer> {

    @Override
    List<Student> findAll();

    List<Student> findByNameContainingIgnoreCase(String name);
}
