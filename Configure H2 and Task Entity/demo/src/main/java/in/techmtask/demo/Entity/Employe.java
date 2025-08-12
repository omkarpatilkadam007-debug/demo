package in.techmtask.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Employe_details")
public class Employe {

    @Id
    Integer Eid;

    String Ename;
    Double Esalary;
    String Emob;

    
    
    public Employe() {
    }

    public Employe(Integer eid, String ename, Double esalary, String emob) {
        this. Eid = eid;
        this.Ename = ename;
        this.Esalary = esalary;
        this.Emob = emob;
    }

    public Integer getEid() {
        return Eid;
    }
    public void setEid(Integer eid) {
        Eid = eid;
    }
    public String getEname() {
        return Ename;
    }
    public void setEname(String ename) {
        Ename = ename;
    }
    public Double getEsalary() {
        return Esalary;
    }
    public void setEsalary(Double esalary) {
        Esalary = esalary;
    }
    public String getEmob() {
        return Emob;
    }
    public void setEmob(String emob) {
        Emob = emob;
    }


    @Override
    public String toString() {
        return "Employe [Eid=" + Eid + ", Ename=" + Ename + ", Esalary=" + Esalary + ", Emob=" + Emob + "]";
    }


    
    

    
}
