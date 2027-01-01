//inusata
public class Persona {
    private int id;
    private String nome;
    private String cognome;
    private String dataDiNascita;
    private String dataDiMorte;
    private String luogoDiNascita;
    private String genitore;

    public Persona(int id, String nome, String cognome, String dataDiNascita, String dataDiMorte, String luogoDiNascita,
            String genitore) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.dataDiMorte = dataDiMorte;
        this.luogoDiNascita = luogoDiNascita;
        this.genitore = genitore;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getDataDiNascita() {
        return dataDiNascita;
    }

    public String getDataDiMorte() {
        return dataDiMorte;
    }

    public String getLuogoDiNascita() {
        return luogoDiNascita;
    }

    public String getGenitore() {
        return genitore;
    }
    
    public String getNomeECognome(){
        return this.nome+" "+ this.cognome;
    }

    public boolean isCapostipite(){
        return this.genitore == -1;
    }


    @Override
    public String toString() {
        return  this.getNomeCompleto() + ", data di nascita: " + this.dataDiNascita + ". Di " + this.luogoDiNascita + ". " + ((dataDiMorte.equals("")) ? "Vivente." : ("Data di morte: " + this.dataDiMorte + ".  "));
    }

}