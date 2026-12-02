import java.util.Stack;

public class ImplQueueUsingStack {
     Stack<Integer> input;
     Stack<Integer> output;

    ImplQueueUsingStack() {
        input = new Stack<>();
        output = new Stack<>();
    }

    public void push(int x) {
        input.push(x);
    }

    public int pop() {
        if(output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        return output.pop();
    }

    public int peek() {
        if(output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        return output.peek();
    }

    public boolean empty() {
        return input.isEmpty() && output.isEmpty();
    }

    static void main(String[] args) {
        int[] arr = {10,20,30};
        ImplQueueUsingStack queue = new ImplQueueUsingStack();

        for(int num : arr) {
            queue.push(num);
        }

        System.out.println(queue.pop());
        System.out.println(queue.peek());
        System.out.println(queue.pop());

    }
}
