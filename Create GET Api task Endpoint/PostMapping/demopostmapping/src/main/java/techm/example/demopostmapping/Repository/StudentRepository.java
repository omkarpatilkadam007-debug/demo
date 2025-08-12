package techm.example.demopostmapping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import techm.example.demopostmapping.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{
    
}
