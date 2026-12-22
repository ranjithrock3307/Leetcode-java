class Solution {
    public List<Integer> postorder(Node root) {
        ArrayList<Integer> list = new ArrayList<>();
        traverse(root,list);
        return list;
    }
    private void traverse(Node root, List<Integer> list)
    {
        if(root == null)
        return;
        for(Node child : root.children)
            traverse(child, list);
        list.add(root.val);
    }
}