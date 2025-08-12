package techm.example.demopostmapping.Controller;

import org.springframework.web.bind.annotation.RestController;
import techm.example.demopostmapping.Entity.Student;
import techm.example.demopostmapping.Repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class StudentController {

    @Autowired
    private StudentRepository stdrepo;

    @PostMapping("/path")
    public String postMethodName(@RequestBody Student std) {
        System.out.println("id:-"+std.getSid());
        System.out.println("name:-"+std.getSname());
        System.out.println("Address:-"+std.getSadd());

        stdrepo.save(std);
        
        return "Done...............";
    }
    
    
}
