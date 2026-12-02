package banking.analysis;

import banking.behavioural.TransactionState;

public class StateAnalysis {

    public static void main(String[] args) {

        int total = (int) Math.pow(2, 5);

        int valid = 6;

        int invalid = total - valid;

        System.out.println("Total combinations: " + total);
        System.out.println("Valid states: " + valid);
        System.out.println("Invalid states: " + invalid);

        TransactionState state = TransactionState.PENDING;

        System.out.println("Current State: " + state);

        state = TransactionState.VALIDATED;
        System.out.println("Current State: " + state);

        state = TransactionState.PROCESSING;
        System.out.println("Current State: " + state);

        state = TransactionState.COMPLETED;
        System.out.println("Current State: " + state);
    }
}