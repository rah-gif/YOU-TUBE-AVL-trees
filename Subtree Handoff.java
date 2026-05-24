private Node rightRotate(Node y) {
    Node x = y.left;
    Node T2 = x.right; // The "Spider Leg"

    // 1. Pull x up, push y down
    x.right = y;

    // 2. The Subtree Handoff
    y.left = T2; 

    // (Note: In a full implementation, you would update the Node heights here!)
    
    return x; // Return the new root
}