import java.util.Date;
import java.util.concurrent.TimeUnit;

public class ContraindicationChecker {
    private HashTable table;

    public ContraindicationChecker(HashTable table){
        this.table=table;
    }

    private static int differenceInDays(Date date1,Date date2){
        return (int)(TimeUnit.DAYS.convert(Math.abs(date2.getTime()-date1.getTime()),TimeUnit.MILLISECONDS));
    }

    public PrescriptionList getContraindicated(Patient patient,Date today){
        Contraindications result=new Contraindications("contraindicated");
        if(patient==null||today==null){
            return result.getList();
        }
        PrescriptionList prescriptions=patient.getPrescriptionList();
        prescriptions.init();
        Prescription rx=prescriptions.next();
        while(rx!=null&&differenceInDays(today,rx.getDateOfIssue())<=365){
            Contraindications c=table.find(rx.getName());
            if(c!=null){
                PrescriptionList bad=c.getList();
                bad.init();
                Prescription b=bad.next();
                while(b!=null){
                    result.add(b.getName());
                    b=bad.next();
                }
            }
            rx=prescriptions.next();
        }
        return result.getList();
    }

    public boolean isContraindicated(Patient patient,Prescription proposed,Date today){
        if(proposed==null){
            return false;
        }
        PrescriptionList list=getContraindicated(patient,today);
        list.init();
        Prescription p=list.next();
        while(p!=null){
            if(p.getName().equals(proposed.getName())){
                return true;
            }
            p=list.next();
        }
        return false;
    }
}