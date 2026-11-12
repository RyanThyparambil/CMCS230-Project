import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTreeTest {
    private int[] order={10,7,15,3,18,9,12,6,20,1};
    private int[] sorted={1,3,6,7,9,10,12,15,18,20};

    private Patient patientFor(int n){
        String last="L"+(n<10?"00":(n<100?"0":""))+n;
        return new Patient(new PatientIdentity(new StandardName("Pat",last),new Date(0)));
    }

    @Test
    public void testFindOnEmptyTreeReturnsNull(){
        BinarySearchTree tree=new BinarySearchTree();
        assertTrue(tree.find(patientFor(10))==null);
    }

    @Test
    public void testAddAndFind(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient p=patientFor(10);
        tree.add(p);
        assertTrue(tree.find(patientFor(10))==p);
        assertTrue(tree.find(patientFor(11))==null);
    }

    @Test
    public void testFindsEveryPatientInNotesOrder(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient[] added=new Patient[order.length];
        for(int i=0;i<order.length;i++){
            added[i]=patientFor(order[i]);
            tree.add(added[i]);
        }
        for(int i=0;i<order.length;i++){
            assertTrue(tree.find(patientFor(order[i]))==added[i]);
        }
        assertTrue(tree.find(patientFor(8))==null);
    }

    @Test
    public void testFindsEveryPatientInReverseOrder(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient[] added=new Patient[order.length];
        for(int i=order.length-1;i>=0;i--){
            added[i]=patientFor(order[i]);
            tree.add(added[i]);
        }
        for(int i=0;i<order.length;i++){
            assertTrue(tree.find(patientFor(order[i]))==added[i]);
        }
        assertTrue(tree.find(patientFor(8))==null);
    }

    @Test
    public void testDuplicateIsNotAddedTwice(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient first=patientFor(10);
        tree.add(first);
        tree.add(patientFor(10));
        assertTrue(tree.find(patientFor(10))==first);
        BinarySearchTree.Iterator iter=tree.new Iterator();
        assertTrue(iter.next()==first);
        assertTrue(iter.next()==null);
    }

    @Test
    public void testIteratorOnEmptyTreeReturnsNull(){
        BinarySearchTree tree=new BinarySearchTree();
        BinarySearchTree.Iterator iter=tree.new Iterator();
        assertTrue(iter.peek()==null);
        assertTrue(iter.next()==null);
    }

    @Test
    public void testIteratorOnSingleNode(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient p=patientFor(5);
        tree.add(p);
        BinarySearchTree.Iterator iter=tree.new Iterator();
        assertTrue(iter.next()==p);
        assertTrue(iter.next()==null);
    }

    @Test
    public void testIteratorReturnsSortedOrder(){
        BinarySearchTree tree=new BinarySearchTree();
        for(int i=0;i<order.length;i++){
            tree.add(patientFor(order[i]));
        }
        BinarySearchTree.Iterator iter=tree.new Iterator();
        for(int i=0;i<sorted.length;i++){
            assertTrue(iter.next().match(patientFor(sorted[i])));
        }
        assertTrue(iter.next()==null);
    }

    @Test
    public void testIteratorReturnsSortedOrderForReverseInsertion(){
        BinarySearchTree tree=new BinarySearchTree();
        for(int i=order.length-1;i>=0;i--){
            tree.add(patientFor(order[i]));
        }
        BinarySearchTree.Iterator iter=tree.new Iterator();
        for(int i=0;i<sorted.length;i++){
            assertTrue(iter.next().match(patientFor(sorted[i])));
        }
        assertTrue(iter.next()==null);
    }

    @Test
    public void testPeekDoesNotAdvance(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient a=patientFor(1);
        Patient b=patientFor(2);
        tree.add(b);
        tree.add(a);
        BinarySearchTree.Iterator iter=tree.new Iterator();
        assertTrue(iter.peek()==a);
        assertTrue(iter.peek()==a);
        assertTrue(iter.next()==a);
        assertTrue(iter.peek()==b);
        assertTrue(iter.next()==b);
        assertTrue(iter.peek()==null);
    }

    @Test
    public void testTwoIndependentIterators(){
        BinarySearchTree tree=new BinarySearchTree();
        Patient a=patientFor(1);
        Patient b=patientFor(2);
        tree.add(a);
        tree.add(b);
        BinarySearchTree.Iterator iter1=tree.new Iterator();
        BinarySearchTree.Iterator iter2=tree.new Iterator();
        assertTrue(iter1.next()==a);
        assertTrue(iter2.next()==a);
        assertTrue(iter1.next()==b);
        assertTrue(iter2.next()==b);
    }

    @Test
    public void testIteratorOnDeepTreeFromSortedInsertion(){
        BinarySearchTree tree=new BinarySearchTree();
        for(int i=0;i<500;i++){
            tree.add(patientFor(i));
        }
        BinarySearchTree.Iterator iter=tree.new Iterator();
        for(int i=0;i<500;i++){
            assertTrue(iter.next().match(patientFor(i)));
        }
        assertTrue(iter.next()==null);
    }
}