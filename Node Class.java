class Node {
    int key, height;
    Node left, right;

    Node(int d) {
        key = d;
        height = 1; // New nodes are initially added at leaf level
    }
}