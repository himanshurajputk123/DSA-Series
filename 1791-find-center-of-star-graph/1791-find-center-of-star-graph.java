class Solution {
    public int findCenter(int[][] edges) {
        int rows = edges.length;
        // we can identify the center by just first two edges
        int firstNode = edges[0][0];
        int secondNode = edges[0][1];
        int thirdNode = edges[1][0];
        int fourthNode = edges[1][1];

        if(firstNode == thirdNode) return firstNode;
        else if(firstNode == fourthNode) return firstNode;
        else if(secondNode == thirdNode) return secondNode;
        else if(secondNode == fourthNode) return secondNode;
        return -1;
    }
}