package observer;

public abstract class Command<T> {
    
    private Condition<T> condition;
    private Operation<T> operation;
    
    public Condition getCondition() {
        return condition;
    }
    
    public Operation getOperation() {
        return operation;
    }
    
    public void setCondition(Condition<T> condition) {
        this.condition=condition;
    }
    
    public void setOperation(Operation<T> operation) {
        this.operation=operation;
    }
    
    public abstract void execute(T t);
    
}
