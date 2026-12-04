import java.util.Stack;

class Solution {
    public int largestRectangleArea(int[] heights) {

        Stack<Integer> stack = new Stack<>();
        int maxarea = 0;

        for(int i = 0; i <= heights.length; i++) {

            int currentHeight;

            if(i == heights.length) {
                currentHeight = 0;
            } else {
                currentHeight = heights[i];
            }

            while(!stack.isEmpty() &&
                  heights[stack.peek()] > currentHeight) {

                int index = stack.pop();

                int height = heights[index];

                int width;

                if(stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }

                int area = height * width;

                if(area > maxarea) {
                    maxarea = area;
                }
            }

            if(i < heights.length) {
                stack.push(i);
            }
        }

        return maxarea;
    }
}