import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContraindictionsTest {
    private int count(Contraindications c){
        PrescriptionList list=c.getList();
        list.init();
        int n=0;
        while(list.next()!=null){
            n++;
        }
        return n;
    }

    private boolean has(Contraindications c,String medicine){
        PrescriptionList list=c.getList();

        list.init();
        Prescription p=list.next();
        while(p!=null){
            if(p.getName().equals(medicine)){
                return true;
            }
            p=list.next();
        }
        return false;
    }

    @Test
    public void testGetName(){
        Contraindications c= new Contraindications("carbamazepine");
        assertEquals("carbamazepine",c.getName());
    }



    @Test
    public void testNewObjectHasEmptyList(){
        Contraindications c =new Contraindications("carbamazepine");
        assertEquals(0,count(c));
        assertTrue(c.getList().next()==null);
    }

    @Test
    public void testAddOne(){
        Contraindications c=new Contraindications("alphapone");
        c.add("alphastat");
        assertEquals(1,count(c));
        assertTrue(has(c,"alphastat"));
    }

    @Test
    public void testAddSeveral(){
        Contraindications c=new Contraindications("alphapone");
        c.add("alphastat");
        c.add("alphachlor");
        c.add("alphasome");
        assertEquals(3,count(c));
        assertTrue(has(c,"alphastat"));
        assertTrue(has(c,"alphachlor"));
        assertTrue(has(c,"alphasome"));
        assertFalse(has(c,"alphatine"));
    }

    @Test
    public void testDuplicateIsNotAddedTwice(){
        Contraindications c=new Contraindications("alphapone");
        c.add("alphastat");
        c.add("alphachlor");

        c.add("alphastat");
        assertEquals(2,count(c));
    }

    @Test
    public void testAddNullOrEmptyIsIgnored(){
        Contraindications c= new Contraindications("alphapone");
        c.add(null);
        c.add("");
        assertEquals(0,count(c));
    }
}