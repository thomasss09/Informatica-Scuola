public final class CopiaCampagna {
    private int id;
    private long budgetCentesimi;
    private long visualizzazioni;
    private long click;
    private long conversioni;
    private StatoCampagna stato;

    public CopiaCampagna(int id, long budgetCentesimi, long visualizzazioni, long click, long conversioni,
            StatoCampagna stato) {
        this.id = id;
        this.budgetCentesimi = budgetCentesimi;
        this.visualizzazioni = visualizzazioni;
        this.click = click;
        this.conversioni = conversioni;
        this.stato = stato;
    }

}