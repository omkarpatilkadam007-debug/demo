package techm.example.getmappingexample.Entity;

public class EntityClass{

    Integer id;
    String name;
    String add;

    

     public EntityClass() {
    }
    
   
    public EntityClass(Integer id, String name, String add) {
        this.id = id;
        this.name = name;
        this.add = add;
    }
    
   
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAdd() {
        return add;
    }
    public void setAdd(String add) {
        this.add = add;
    }


     @Override
    public String toString() {
        return "EntityClass [id=" + id + ", name=" + name + ", add=" + add + "]";
    }
    

}