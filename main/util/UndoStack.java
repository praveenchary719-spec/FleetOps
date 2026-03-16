package main.util;

import java.util.Stack;

public class UndoStack {

    private Stack<String> stack;

    public UndoStack() {
        stack = new Stack<>();
    }

    public void pushAction(String action) {
        stack.push(action);
    }

    public void undo() {

        if(stack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        String action = stack.pop();
        System.out.println("Undo: " + action);
    }


}