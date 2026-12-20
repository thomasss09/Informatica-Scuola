public final class CopiaCampagna {
    private final int id;
    private final long budgetCentesimi;
    private final long visualizzazioni;
    private final long click;
    private final long conversioni;
    private final StatoCampagna stato;
    private final String nome;

    public CopiaCampagna(int id, String nome, long budgetCentesimi, long visualizzazioni, long click, long conversioni,
            StatoCampagna stato) {
        this.nome = nome;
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
    
    public long getBudgetCentesimi() {
        return budgetCentesimi;
    }

    
    public long getVisualizzazioni() {
        return visualizzazioni;
    }

    public long getClick() {
        return click;
    }

    public long getConversioni() {
        return conversioni;
    }

    public StatoCampagna getStato() {
        return stato;
    }

    public String getNome() {
        return nome;
    }

}