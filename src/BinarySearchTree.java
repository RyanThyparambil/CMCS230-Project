public class BinarySearchTree {
    private TreeNode root;
    public BinarySearchTree(){
        root=null;
    }
    public void add(IdentifiedObject obj){
        if(obj==null){return;}
        root=addNode(root, new TreeNode(obj));
    }
    public IdentifiedObject find(IdentifiedObject obj){
        if(obj==null){return null;}
        TreeNode node=findNode(root,obj);
        if(node!=null){
            return node.data;
        }
        return null;
    }
    private TreeNode addNode(TreeNode r, TreeNode n){
        if(r==null){
            return n;
        }
        if(n.data.isLessThan(r.data)){
            r.left=addNode(r.left,n);
        }
        else if(r.data.isLessThan(n.data)){
            r.right=addNode(r.right,n);
        }
        return r;
    }

    private TreeNode findNode(TreeNode root, IdentifiedObject ID){
        if(root==null){
            return null;
        }
        if(ID.match(root.data)){
            return root;
        }
        if(ID.isLessThan(root.data)){
            return findNode(root.left,ID);
        }
        return findNode(root.right,ID);
    }

    private void findLeftmost(TreeNode startingNode, Stack<TreeNode> stack){
        TreeNode node=startingNode;
        while(node!=null){
            stack.push(node);
            node=node.left;
        }
    }

    public class Iterator{
        private Stack<TreeNode> iterationStack;
        public Iterator(){
            iterationStack=new Stack<TreeNode>(1024);
            findLeftmost(root,iterationStack);
        }
        public IdentifiedObject next(){
            TreeNode returnNode=iterationStack.pop();
            if(returnNode==null){
                return null;
            }
            findLeftmost(returnNode.right,iterationStack);
            return returnNode.data;
        }
        public IdentifiedObject peek(){
            TreeNode node=iterationStack.peek();
            if(node==null){
                return null;
            }
            return node.data;
        }
    }

    private class TreeNode{
        public IdentifiedObject data;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(IdentifiedObject obj){
            data=obj;
            left=null;
            right=null;
        }
    }

}