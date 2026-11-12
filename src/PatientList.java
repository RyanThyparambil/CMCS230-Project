import java.io.*;

public class PatientList {
    private BinarySearchTree tree;
    private final int maxPatients=1000;
    private int count=0;

    public PatientList(){
        tree=new BinarySearchTree();
    }
    public boolean add(Patient pat){
        if(pat==null||count>=maxPatients){return false;}
        if(tree.find(pat)!=null){return false;}
        tree.add(pat);
        count++;
        return true;
    }

    public Patient find(PatientIdentity ID){
        Patient standIn=new Patient(ID);
        return (Patient)tree.find(standIn);
    }

    public class Iterator{
        private BinarySearchTree.Iterator treeIterator;
        public Iterator(){
            treeIterator=tree.new Iterator();
        }
        public Patient next(){
            return (Patient)treeIterator.next();
        }
        public Patient peek(){
            return (Patient)treeIterator.peek();
        }
    }

    public boolean saveToFile(String filename){
        boolean r=true;
        File file=new File(filename);
        FileWriter writer=null;
        try{
            writer=new FileWriter(file);
            Iterator iter =new Iterator();
            while ((iter.peek()!=null)){
                Patient pat=iter.next();
                writer.write(pat.toCSV()+"\n");
            }
            writer.close();
        }
        catch (IOException e){
            e.printStackTrace();
            r=false;
        }
        return r;

    }

    public boolean importFromFile(String filename){
        boolean r=true;
        BufferedReader reader=null;
        try {
            reader = new BufferedReader(new FileReader(new File(filename)));
            String line;
            while ((line = reader.readLine()) != null) {
                Patient pat = Patient.makePatient(line);
                if (pat != null) {
                    add(pat);
                }
            }
            reader.close();
        }catch (IOException e){
            e.printStackTrace();
            r=false;
        }
        return r;
    }

    public boolean importPrescriptionsFromFile(String filename){
        PrescriptionReader reader=new PrescriptionReader(this);
        return reader.read(filename);
    }

}