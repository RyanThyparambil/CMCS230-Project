import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class ContraindicationCheckerTest {
    private Date today=CSVReader.parseDate("2026-12-01");

    private ContraindicationChecker makeChecker(){
        HashTable table=new HashTable(1009);
        Contraindications a=new Contraindications("alphapone");
        a.add("alphastat");
        a.add("alphasome");
        Contraindications b=new Contraindications("betapone");
        b.add("alphasome");
        b.add("betastat");
        table.add(a);
        table.add(b);
        return new ContraindicationChecker(table);
    }

    private Patient makePatient(String medicine,String date){
        Patient pat=new Patient(new PatientIdentity(new StandardName("Pat","Test"),new Date(0)));
        pat.getPrescriptionList().add(new Prescription(medicine,CSVReader.parseDate(date),1,"Dr"));
        return pat;
    }

    private Prescription proposed(String medicine){
        return new Prescription(medicine,today,1,"Dr");
    }

    @Test
    public void testCurrentPrescriptionIsChecked(){
        ContraindicationChecker checker=makeChecker();
        Patient pat=makePatient("alphapone","2026-06-01");
        assertTrue(checker.isContraindicated(pat,proposed("alphastat"),today));
        assertTrue(checker.isContraindicated(pat,proposed("alphasome"),today));
        assertFalse(checker.isContraindicated(pat,proposed("betastat"),today));
    }

    @Test
    public void testPrescriptionOlderThanAYearIsIgnored(){
        ContraindicationChecker checker=makeChecker();
        Patient pat=makePatient("alphapone","2025-01-01");
        assertFalse(checker.isContraindicated(pat,proposed("alphastat"),today));
    }

    @Test
    public void testUnknownMedicineIsIgnored(){
        ContraindicationChecker checker=makeChecker();
        Patient pat=makePatient("unknownmed","2026-06-01");
        assertFalse(checker.isContraindicated(pat,proposed("alphastat"),today));
    }

    @Test
    public void testSharedContraindicationIsListedOnce(){
        ContraindicationChecker checker=makeChecker();
        Patient pat=makePatient("alphapone","2026-06-01");
        pat.getPrescriptionList().add(new Prescription("betapone",CSVReader.parseDate("2026-07-01"),1,"Dr"));
        PrescriptionList list=checker.getContraindicated(pat,today);
        list.init();
        int n=0;
        while(list.next()!=null){
            n++;
        }
        assertEquals(3,n);
    }
}