package techm.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import techm.example.demo.EntityClass.Staff;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Integer> {
}
