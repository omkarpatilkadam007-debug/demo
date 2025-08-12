package techm.example.demopostmapping.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Student_details")
public class Student{

    @Id
    Integer Sid;
    
    String Sname;
    String Sadd;

    
    public Student(Integer sid, String sname, String sadd) {
        Sid = sid;
        Sname = sname;
        Sadd = sadd;
    }


    public Student  () {
    }

    
    public void setSid(Integer sid) {
        Sid = sid;
    }
    public void setSname(String sname) {
        Sname = sname;
    }
    public void setSadd(String sadd) {
        Sadd = sadd;
    }
    public Integer getSid() {
        return Sid;
    }
    public String getSname() {
        return Sname;
    }
    public String getSadd() {
        return Sadd;
    }

    
    
}
