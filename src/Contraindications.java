import java.util.Date;

public class Contraindications {
    private String name;
    private PrescriptionList list;
    public Contraindications(String name){
        this.name=name;
        list=new PrescriptionList();

    }
    public String getName(){
        return name;
    }

    public PrescriptionList getList(){
        return list;
    }
    public void add(String med){
        if(med==null||med.length()==0){
            return;
        }
        list.init();
        Prescription p=list.next();
        while(p!=null){
            if(p.getName().equals(med)){
                return;
            }
            p=list.next();
        }
        list.add(new Prescription(med,new Date(0),0,""));
    }
}
