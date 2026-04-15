package br.com.amy.exercs_spring_boot.model.repository;

import br.com.amy.exercs_spring_boot.model.dbentity.Student;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface StudentRepositoryV2 extends PagingAndSortingRepository<Student, Integer> {

}
