
package techm.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import techm.example.demo.EntityClass.Staff;
import techm.example.demo.Repository.StaffRepository;



@RestController
public class EmployeController {

    
    private StaffRepository staff;

    @GetMapping("/path/{id}/{name}/{add}")
    public String getData(@PathVariable String add,@PathVariable Integer id,@PathVariable String name) {
        System.out.println("Sid:-"+id);
        System.out.println("Sname:-"+name);
        System.out.println("Sadd:-"+add);

        Staff s1=new Staff(add,id,name);
        System.out.println("Data is loaded");
        System.out.println(s1);
        // staff.save(s1);
        System.out.println("Data is saved....");

        return "GetMapping Uri is hit...";
    }
    
    
}
