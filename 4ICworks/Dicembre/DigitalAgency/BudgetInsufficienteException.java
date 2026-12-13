public class BudgetInsufficienteException extends Exception {

    public BudgetInsufficienteException() {
    }

    public BudgetInsufficienteException(String message) {
        super(message);
    }

    public BudgetInsufficienteException(Throwable cause) {
        super(cause);
    }

    public BudgetInsufficienteException(String message, Throwable cause) {
        super(message, cause);
    }

    public BudgetInsufficienteException(String message, Throwable cause, boolean enableSuppression,
            boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
 
    
}
