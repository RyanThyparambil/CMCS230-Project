import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class ContraindicationsReaderTest {

    private void writeFile(String filename,String text) throws IOException{
        FileWriter writer=new FileWriter(new File(filename));
        writer.write(text);
        writer.close();
    }

    private int count(Contraindications c){
        PrescriptionList list=c.getList();
        list.init();
        int n=0;
        while(list.next()!=null){
            n++;
        }
        return n;
    }

    @Test
    public void testPairIsStoredBothWaysWithoutDuplicates() throws IOException{
        String filename="testInteractions.csv";
        writeFile(filename,"alphapone,alphastat\nalphastat,alphapone\nalphapone,alphastat\nalphapone,alphasome\n");
        HashTable table=new HashTable(1009);
        ContraindicationsReader reader=new ContraindicationsReader(table);
        assertTrue(reader.read(filename));
        assertEquals(4,reader.getLinesAccepted());
        assertEquals(3,table.getCount());
        assertEquals(2,count(table.find("alphapone")));
        assertEquals(1,count(table.find("alphastat")));
        assertEquals(1,count(table.find("alphasome")));
        new File(filename).delete();
    }

    @Test
    public void testBadLinesAreSkipped() throws IOException{
        String filename="testInteractionsBad.csv";
        writeFile(filename,"alphapone,alphastat\n\nonlyone\na,b,c\n,alphasome\nbetasome,betastat\n");
        HashTable table=new HashTable(1009);
        ContraindicationsReader reader=new ContraindicationsReader(table);
        assertTrue(reader.read(filename));
        assertEquals(2,reader.getLinesAccepted());
        assertEquals(4,reader.getLinesSkipped());
        assertEquals(4,table.getCount());
        new File(filename).delete();
    }

    @Test
    public void testMissingFileReturnsFalse(){
        ContraindicationsReader reader=new ContraindicationsReader(new HashTable(1009));
        assertFalse(reader.read("fileThatDoesNotExist.csv"));
    }

    @Test
    public void testRealInteractionsFile(){
        HashTable table=new HashTable(1009);
        ContraindicationsReader reader=new ContraindicationsReader(table);
        assertTrue(reader.read("interactions.csv"));
        assertEquals(0,reader.getLinesSkipped());
        assertEquals(196,table.getCount());
    }
}