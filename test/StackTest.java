import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {
    @Test
    public void testPopOnEmptyStack(){
        Stack<String> stack=new Stack<String>(5);
        assertTrue(stack.pop()==null);
    }

    @Test
    public void testPushThenPop(){
        Stack<String> stack=new Stack<String>(5);
        stack.push("a");
        assertEquals("a",stack.pop());
        assertTrue(stack.pop()==null);
    }

    @Test
    public void testPopsInReverseOrder(){
        Stack<String> stack=new Stack<String>(5);
        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals("c",stack.pop());
        assertEquals("b",stack.pop());
        assertEquals("a",stack.pop());
        assertTrue(stack.pop()==null);
    }

    @Test
    public void testStackStillWorksAfterPoppingEmpty(){
        Stack<String> stack=new Stack<String>(5);
        assertTrue(stack.pop()==null);
        assertTrue(stack.pop()==null);
        stack.push("a");
        assertEquals("a",stack.pop());
    }

    @Test
    public void testFillToCapacityThenPopAll(){
        Stack<String> stack=new Stack<String>(3);
        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals("c",stack.pop());
        assertEquals("b",stack.pop());
        assertEquals("a",stack.pop());
        assertTrue(stack.pop()==null);
    }

    @Test
    public void testPushOnFullStackIsIgnored(){
        Stack<String> stack=new Stack<String>(2);
        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals("b",stack.pop());
        assertEquals("a",stack.pop());
        assertTrue(stack.pop()==null);
    }

    @Test
    public void testEmptyRemovesEverything(){
        Stack<String> stack=new Stack<String>(5);
        stack.push("a");
        stack.push("b");
        stack.empty();
        assertTrue(stack.pop()==null);
        stack.push("c");
        assertEquals("c",stack.pop());
    }

    @Test
    public void testEmptyOnEmptyStack(){
        Stack<String> stack=new Stack<String>(5);
        stack.empty();
        assertTrue(stack.pop()==null);
    }

    @Test
    public void testPeekDoesNotRemove(){
        Stack<String> stack=new Stack<String>(5);
        stack.push("a");
        stack.push("b");
        assertEquals("b",stack.peek());
        assertEquals("b",stack.peek());
        assertEquals("b",stack.pop());
        assertEquals("a",stack.pop());
    }

    @Test
    public void testPeekOnEmptyStackReturnsNull(){
        Stack<String> stack=new Stack<String>(5);
        assertTrue(stack.peek()==null);
        assertTrue(stack.pop()==null);
    }

}