package in.techmtask.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.techmtask.demo.Entity.Employe;
import in.techmtask.demo.Repository.EmployeRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=	SpringApplication.run(DemoApplication.class, args);
		EmployeRepository emprepo=context.getBean(EmployeRepository.class);

		System.out.println("Data is processed...");

		// Employe emp=new Employe();
		// emp.setEid(1001);
		// emp.setEname("omii");
		// emp.setEsalary(32000.12);
		// emp.setEmob("9529606201");

		// emprepo.save(emp);

		// Employe emp1=new Employe(1002,"Anil",32001.21,"8010381411");
		// Employe emp2=new Employe(1003,"Vyanku",27001.21,"9812444121");
		// Employe emp3=new Employe(1004,"Anna",42001.21,"8899292910");
		// Employe emp4=new Employe(1005,"shivam",20001.21,"9012563423");

		// List<Employe> l1= Arrays.asList(emp1,emp2,emp3,emp4);

		// emprepo.saveAll(l1);

// -------------------------------------------------------------------------------------------------------------//

				//By Using findById():-

		// System.out.println("Enter a Employe id:-");
		// Scanner sc=new Scanner(System.in);
		// int id=sc.nextInt();

		// Optional<Employe> opt=emprepo.findById(id);
		// if(opt.isPresent()){
			
		// 	System.out.println("Data :"+opt.get());
		// }
		// else{
		// 	System.out.println("Record is not found.. of id:-"+id);
		// }


					//OR....................:----

		// System.out.println(emprepo.findById(1003));   //fincById() Methods

		
// ------------------------------------------------------------------------------------------------------------------//

			//By Usin findAllById():-
	
		List<Integer> li=Arrays.asList(1002,1004);

		System.out.println(emprepo.findAllById(li));
					


		System.out.println("Data is saved successfully");


	}

}
