public class HashTable {
    private Contraindications[] table;
    private int count;
    private int collisions;




    public HashTable(int size){
        if(size<1){
            size=1;
        }
        table=new Contraindications[size];
        count=0;
        collisions=0;
    }
    public static long hashKey(String name){
        long hash=0;
        int length = name.length();
        if (length == 0) {
            return 0;
        }
        int[] indexes={0,1,length/3,length/2,length/2+1,2*length/3,length-2,length-1};
        for(int i=0;i<8;i++){
            int k=indexes[i];
            if(k<0){
                k=0;
            }
            if(k>=length){
                k=length-1;
            }
            byte by=(byte)name.charAt(k);
            hash|=((long)by)<<(8*i);
        }
        return hash;
        }
        public int indexFor(String name){
        return Math.abs((int)(hashKey(name)%table.length));
        }
    public boolean add(Contraindications c){
        if(c==null||c.getName()==null){return false;}
        int index=indexFor(c.getName());
        int steps=0;
        while(table[index]!=null&&steps<table.length){
            if(table[index].getName().equals(c.getName())){
                return false;
            }
            index=(index+1)%table.length;
            steps++;
            collisions++;
        }
        if(steps>=table.length){return false;}
        table[index]=c;
        count++;
        return true;
    }

    public Contraindications find(String name){
        if(name==null){return null;}
        int index=indexFor(name);
        int steps=0;
        while(table[index]!=null&&steps<table.length){
            if(table[index].getName().equals(name)){
                return table[index];
            }
            index=(index+1)%table.length;
            steps++;
        }
        return null;
    }

    public int getSize(){
        return table.length;
    }

    public int getCount(){
        return count;
    }

    public int getCollisions(){
        return collisions;
    }
}
