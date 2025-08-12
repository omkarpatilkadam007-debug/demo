package techm.example.getmappingexample.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import techm.example.getmappingexample.Entity.EntityClass;


@RestController
public class TechmController {

/*

    //Simple Example of Getmapping

    @GetMapping("/welcome")
    public String getMethodName() {
        return "ok.....";
    }
    
*/


    @PostMapping(
        value="/welcome",
        consumes={"application/xml","application/json"}
        )
    public EntityClass postData(@RequestBody EntityClass ec) {

        System.out.println("id:-"+ec.getId());
        System.out.println("name:-"+ec.getName());
        System.out.println("Address:-"+ec.getAdd());
        
        return ec;
    }

    


}
