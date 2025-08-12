package texhm.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeController {

    @GetMapping("/data/{id}/{name}")
    public String getData(@PathVariable int id,@PathVariable String name){

        System.out.println("id:-"+id);
        System.out.println("name:-"+name);

        return "Data saved Succesfullt";
    }
    
}
