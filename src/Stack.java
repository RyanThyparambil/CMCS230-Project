public class Stack<T> {
    private int sp;
    private Object[] theStack=null;

    public Stack(int stackSize){
        theStack=new Object[stackSize];
        sp=0;
    }

    public void push(T obj){
        if(sp<theStack.length){
            theStack[sp]=obj;
            sp++;
        }
    }
    @SuppressWarnings("unchecked")
    public T pop(){
        T obj=null;
        if(sp>0){
            obj=(T)theStack[sp-1];
            theStack[sp-1]=null;
            sp--;
        }
        return obj;
    }
    public T peek(){
        T obj=pop();
        if(obj!=null){
            push(obj);
        }
        return obj;
    }
    public void empty(){
        while(pop()!=null);
    }
}
