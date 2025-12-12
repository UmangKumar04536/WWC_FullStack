import java.util.*;

class student {
    private String id,name;
    private int marks;
    
    public student (String id, String name , int marks){
        this.id = id ; this.name = name;this.marks=marks;
    }

    public String getId(){return id;}
    public int getMarks(){return marks;}

    public String getRole(){return "Undergrad";}

    public String toString(){
        return id+" - " + name + " (" + marks + ") "+getRole();
    }

}

class GraduateStudent extends student{
    private String area;

    public GraduateStudent (String id , String name , int marks ,String area){
        super(id,name,marks);
        this.area =area;
    }

    public String getRole(){
        return "Grad (" + area + ") ";
    }
}

class HonorStudent extends GraduateStudent{
    private int BonusMarks;

    public int getBonusMarks() { return BonusMarks; }

    public HonorStudent(String id, String name , int marks , String area, int BonusMarks){
        super(id,name,marks,area);
        this.BonusMarks= BonusMarks;
    }

    public String Bonus(){
        return "Bonus ("+ BonusMarks + ") ";
    }

    public String toString() {
        return super.toString() + " " + Bonus();
    }
}

class Repository <T> { // creating custom generics - used for code reusability and to store multiple types of objects
    private  Map<String , T> data = new HashMap<>();

    public void save(String id, T obj){data.put(id,obj);}
    public T find (String id ){return data.get(id);}
    public void delete (String id){data.remove(id);}
}

public class ClassManagement{
    public static void main (String [] args){
        List <student> list = new ArrayList<>();
        list.add(new student("S1", "Harsh",96));
        list.add(new student("S2", "Himanshi", 95));
        list.add(new student("S3","Mandeep", 94));
        list.add(new student("S4","Raju", 78));

        list.add(new GraduateStudent("G1", "Umang", 93,"Medical"));
        list.add(new HonorStudent("H1", "Abir", 89, "Non - medical", 6));

        Repository <student> repo = new Repository<>();
        for (student s : list) repo.save(s.getId(),s);

        System.out.println("All: ");
        list.forEach (System.out:: println);

        System.out.println("\nLOOKUP S2: ");
        student s = repo.find("S2");
        System.out.println(s != null ? s:"Not Found");

        Iterator<student> it = list.iterator();

        while (it.hasNext()){
            student st = it.next();

            if(st.getMarks()<80){
                it.remove();
                repo.delete(st.getId());
            }
        }

        System.out.println("\n AFTER REMOVAL:");
        list.forEach(System.out:: println);


        if (!list.isEmpty()) {
            student topper = Collections.max(list, Comparator.comparingInt(student::getMarks));
            System.out.println("\nTopper:");
            System.out.println(topper);

            if (topper instanceof HonorStudent) {
                HonorStudent hs = (HonorStudent) topper;
                System.out.println("Topper's bonus marks: " + hs.getBonusMarks());
            }
        } else {
            System.out.println("\nNo students remain to find a topper.");
        }





    }
}









