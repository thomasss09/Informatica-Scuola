public final class CopiaCampagna extends Campagna  {
    private int id;
    private long budgetCentesimi;
    private long visualizzazioni;
    private long click;
    private long conversioni;
    private StatoCampagna stato;
 
    public CopiaCampagna(int id, long budgetCentesimi, long visualizzazioni, long click, long conversioni,
            StatoCampagna stato) {
        super(id, "", budgetCentesimi, visualizzazioni, click, conversioni, stato);
        this.id = id;
        this.budgetCentesimi = budgetCentesimi;
        this.visualizzazioni = visualizzazioni;
        this.click = click;
        this.conversioni = conversioni;
        this.stato = stato;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getBudgetCentesimi() {
        return budgetCentesimi;
    }

    public void setBudgetCentesimi(long budgetCentesimi) {
        this.budgetCentesimi = budgetCentesimi;
    }

    public long getVisualizzazioni() {
        return visualizzazioni;
    }

    public void setVisualizzazioni(long visualizzazioni) {
        this.visualizzazioni = visualizzazioni;
    }

    public long getClick() {
        return click;
    }

    public void setClick(long click) {
        this.click = click;
    }

    public long getConversioni() {
        return conversioni;
    }

    public void setConversioni(long conversioni) {
        this.conversioni = conversioni;
    }

    public StatoCampagna getStato() {
        return stato;
    }

    public void setStato(StatoCampagna stato) {
        this.stato = stato;
    }

    

}