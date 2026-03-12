import java.util.Stack;

/**
 * Billing system using Stack for undo/redo operations.
 */
public class BillingManager {
    private final Stack<BillingOperation> applied = new Stack<>();
    private final Stack<BillingOperation> undone = new Stack<>();
    private double balance = 0.0;

    public void apply(BillingOperation op) {
        applied.push(op);
        undone.clear();
        balance += op.getAmount();
        System.out.println("Applied: " + op + " | New balance: " + balance);
    }

    public void undo() {
        if (applied.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        BillingOperation op = applied.pop();
        undone.push(op);
        balance -= op.getAmount();
        System.out.println("Undid: " + op + " | New balance: " + balance);
    }

    public void redo() {
        if (undone.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        BillingOperation op = undone.pop();
        applied.push(op);
        balance += op.getAmount();
        System.out.println("Redid: " + op + " | New balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public void printHistory() {
        System.out.println("Billing history (applied):");
        if (applied.isEmpty()) {
            System.out.println("  (none)");
            return;
        }
        applied.forEach(o -> System.out.println("  - " + o));
    }
}
