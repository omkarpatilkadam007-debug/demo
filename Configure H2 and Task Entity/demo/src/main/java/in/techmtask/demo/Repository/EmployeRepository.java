package in.techmtask.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.techmtask.demo.Entity.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer>{
    
}
