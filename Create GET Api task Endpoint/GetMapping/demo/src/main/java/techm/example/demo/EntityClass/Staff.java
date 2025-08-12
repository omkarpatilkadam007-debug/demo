package techm.example.demo.EntityClass;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// import org.springframework.boot.autoconfigure.domain.Entity;

@Entity
@Table(name="staff_details")
public class Staff {

    @Id
    Integer Sid;

    String Sname;
    String Sadd;
    

    public Staff() {
    }
    

    public Staff(String Sadd, Integer Sid, String Sname) {
        this.Sadd = Sadd;
        this.Sid = Sid;
        this.Sname = Sname;
    }


    public Integer getSid() {
        return Sid;
    }


    public void setSid(Integer sid) {
        Sid = sid;
    }


    public String getSname() {
        return Sname;
    }


    public void setSname(String sname) {
        Sname = sname;
    }


    public String getSadd() {
        return Sadd;
    }


    public void setSadd(String sadd) {
        Sadd = sadd;
    }


    @Override
    public String toString() {
        return "Staff [Sid=" + Sid + ", Sname=" + Sname + ", Sadd=" + Sadd + "]";
    }

    






    
    
}
