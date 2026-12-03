import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HashTableTest {

    @Test
    public void testHashKeyMatchesNotesExample(){
        assertEquals(0x656E657A61616163L,HashTable.hashKey("carbamazepine"));
    }

    @Test
    public void testHashKeyIsRepeatableAndDiffersForDifferentNames(){
        assertEquals(HashTable.hashKey("alphapone"),HashTable.hashKey("alphapone"));
        assertTrue(HashTable.hashKey("alphapone")!=HashTable.hashKey("alphastat"));
    }

    @Test
    public void testHashKeyHandlesShortNames(){
        assertEquals(0,HashTable.hashKey(""));
        assertTrue(HashTable.hashKey("a")>0);
        assertTrue(HashTable.hashKey("ab")>0);
        assertTrue(HashTable.hashKey("alpha")>0);
    }

    @Test
    public void testIndexIsInsideTable(){
        HashTable table=new HashTable(1009);
        String[] names={"alphapone","carbamazepine","a","zzzzzzzzzzz","betasome"};
        for(int i=0;i<names.length;i++){
            int index=table.indexFor(names[i]);
            assertTrue(index>=0&&index<1009);
        }
    }

    @Test
    public void testFindOnEmptyTableReturnsNull(){
        HashTable table=new HashTable(1009);
        assertTrue(table.find("alphapone")==null);
    }

    @Test
    public void testAddAndFind(){
        HashTable table=new HashTable(1009);
        Contraindications c=new Contraindications("alphapone");
        assertTrue(table.add(c));
        assertTrue(table.find("alphapone")==c);
        assertTrue(table.find("alphastat")==null);
        assertEquals(1,table.getCount());
    }

    @Test
    public void testAddSameNameTwiceIsRejected(){
        HashTable table=new HashTable(1009);
        Contraindications first=new Contraindications("alphapone");
        assertTrue(table.add(first));
        assertFalse(table.add(new Contraindications("alphapone")));
        assertTrue(table.find("alphapone")==first);
        assertEquals(1,table.getCount());
    }

    @Test
    public void testCollisionStoresInNextSlotAndBothAreFound(){
        HashTable table=new HashTable(7);
        String first=null;
        String second=null;
        for(int i=0;i<200&&second==null;i++){
            String name="med"+i;
            if(first==null){
                first=name;
            }
            else if(table.indexFor(name)==table.indexFor(first)){
                second=name;
            }
        }
        assertTrue(second!=null);
        Contraindications a=new Contraindications(first);
        Contraindications b=new Contraindications(second);
        assertTrue(table.add(a));
        assertEquals(0,table.getCollisions());
        assertTrue(table.add(b));
        assertEquals(1,table.getCollisions());
        assertTrue(table.find(first)==a);
        assertTrue(table.find(second)==b);
    }

    @Test
    public void testProbingWrapsAroundTheEndOfTheArray(){
        HashTable table=new HashTable(7);
        String first=null;
        String second=null;
        for(int i=0;i<2000&&second==null;i++){
            String name="med"+i;
            if(table.indexFor(name)==6){
                if(first==null){
                    first=name;
                }
                else{
                    second=name;
                }
            }
        }
        assertTrue(second!=null);
        Contraindications a=new Contraindications(first);
        Contraindications b=new Contraindications(second);
        assertTrue(table.add(a));
        assertTrue(table.add(b));
        assertTrue(table.find(first)==a);
        assertTrue(table.find(second)==b);
    }

    @Test
    public void testFullTableRejectsAddAndFindStillEnds(){
        HashTable table=new HashTable(3);
        assertTrue(table.add(new Contraindications("alphapone")));
        assertTrue(table.add(new Contraindications("alphastat")));
        assertTrue(table.add(new Contraindications("alphasome")));
        assertFalse(table.add(new Contraindications("alphatine")));
        assertTrue(table.find("alphatine")==null);
        assertTrue(table.find("alphasome")!=null);
        assertEquals(3,table.getCount());
    }

    @Test
    public void testManyNamesAllFound(){
        HashTable table=new HashTable(1009);
        for(int i=0;i<300;i++){
            assertTrue(table.add(new Contraindications("medicine"+i)));
        }
        for(int i=0;i<300;i++){
            assertTrue(table.find("medicine"+i).getName().equals("medicine"+i));
        }
        assertTrue(table.find("medicine300")==null);
    }
}