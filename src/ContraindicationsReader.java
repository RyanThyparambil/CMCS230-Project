public class ContraindicationsReader extends CSVReader {
    private HashTable table;

    public ContraindicationsReader(HashTable table){
        this.table=table;
    }

    @Override
    protected boolean processLine(String line){
        String[] parts=line.split(",",-1);
        if(parts.length!=2){
            return false;
        }
        String first=parts[0].trim();
        String second=parts[1].trim();
        if(first.length()==0||second.length()==0){
            return false;
        }
        if(!link(first,second)){
            return false;
        }
        return link(second,first);
    }

    private boolean link(String medicine,String contraindicated){
        Contraindications c=table.find(medicine);
        if(c==null){
            c=new Contraindications(medicine);
            if(!table.add(c)){
                return false;
            }
        }
        c.add(contraindicated);
        return true;
    }
}