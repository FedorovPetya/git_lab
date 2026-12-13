//Заявка на расход
record ExpenseRequest(String description, int amount) {
}

//Chain of Responsibility - согласование расходов.
public abstract class Approver {
    private final String title;
    private Approver next;

    Approver(String title) {
        this.title = title;
    }

    //Назначает следующего
    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }


    abstract boolean canApprove(ExpenseRequest request);

    public String handle(ExpenseRequest request) {
        if (canApprove(request)) {
            return title + " одобрил: " + request.description() + " (" + request.amount() + " руб.)";
        }
        if (next != null) {
            return next.handle(request);        //передаём дальше
        }
        return "Отклонено: " + request.description() + " (" + request.amount()
                + " руб.), никто в цепочке не может одобрить";
    }
}

class TeamLead extends Approver {
    TeamLead() {
        super("Тимлид");
    }

    @Override
    protected boolean canApprove(ExpenseRequest request) {
        return request.amount() <= 10_000;
    }
}

class Manager extends Approver {
    Manager() {
        super("Руководитель ");
    }

    @Override
    protected boolean canApprove(ExpenseRequest request) {
        return request.amount() <= 100_000;
    }
}

class Director extends Approver {
    Director() {
        super("Директор");
    }

    @Override
    protected boolean canApprove(ExpenseRequest request) {
        return request.amount() <= 1_000_000;
    }
}