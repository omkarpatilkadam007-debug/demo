package techm.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class EmployeController {

    @GetMapping("/show")
    public String getData(@RequestParam int id,@RequestParam String name ) {

        System.out.println("id:-"+id);
        System.out.println("name:-"+name);

        return "Data saved successfully.....";
    }
    
    
}
