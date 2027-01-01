
import CodePile.Coda;
import java.util.Iterator;
import ListeConcatenate.Lista;

/**
 * Questa classe rappresenta l'implementazione di un albero generico (numero
 * massimo di nodi figli per nodo non conosciuto a priori e diverso per ogni
 * nodo).<br>
 * La realizzazione dei collegamenti tra i vari nodi è realizzata mediante
 * lista di adiacenza senza ordine. Pertanto, la posizione di un nodo figlio
 * all'interno della lista di adiacenza non porta con sé alcuna informazione
 * rilevante.
 * L'albero supporta le operazioni di ricerca, esportazione, inserimento
 * e rimozione sia in modalità DFS (in profondità), sia in modalità
 * BFS (in ampiezza).
 * L'albero è una struttura iterabile sia con modalità DFS, sia con modalità
 * BFS.
 *
 * @param <T> Il tipo di dato i cui valori saranno salvati nell'albero
 */
public class Albero<T> implements Iterable<T> {
    /*
    Rappresentazione del nodo dell'albero. Si tratta di una inner class
    privata che non può essere direttamente utilizzata dall'esterno al fine
    di evitare utilizzi manuali da parte dell'utente, così da preservare la
    struttura complessiva dell'albero stesso.
     */
    private class NodoAlbero {
        private T dato;  // Il dato è di tipo T, visibile dalla outer class
        private Lista<NodoAlbero> figli;  // La lista di adiacenza
        private NodoAlbero padre;  // Ogni nodo conosce il proprio padre.

        /*
        Costruttore del nodo: riceve il dato da salvare e il riferimento al padre
         */
        public NodoAlbero(T dato, NodoAlbero padre) {
            this.dato = dato;
            this.padre = padre;
            this.figli = new Lista<>();  // Lista vuota
        }

        /*
        Copy constructor: riceve anche una lista di adiacenza. La lista viene copiata
        e non solamente assegnata, rendendo la struttura completamente indipendente
         */
        public NodoAlbero(T dato, NodoAlbero padre, Lista<NodoAlbero> figli) {
            this(dato, padre);
            this.figli = new Lista<>(figli);
        }

        // Tre metodi getter per ottenere le informazioni
        public T getDato() { return this.dato; }
        public Lista<NodoAlbero> getFigli() { return this.figli; }
        public NodoAlbero getPadre() { return this.padre; }

        // Un metodo setter (con nome non standard) per modificare il padre
        public void modPadre(NodoAlbero n) { this.padre = n; }

        /*
        Il metodo aggiungiFiglio consente di aggiungere un nuovo nodo
        figlio del nodo corrente, mediante metodo add su Lista (in coda)
         */
        public void aggiungiFiglio(NodoAlbero n) {
            this.figli.add(n);
        }

        /*
        Il metodo estraiPrimoFiglio consente di ottenere il nodo in testa
        alla lista di adiacenza, operando contemporaneamente la rimozione
        dello stesso (estrazione). Restituisce null se il nodo this
        non ha figli
         */
        public NodoAlbero estraiPrimoFiglio() {
            if (this.getFigli().length() == 0) return null;

            NodoAlbero estratto = this.getFigli().get(0);
            this.rimuoviFiglio(0);
            return estratto;
        }

        /*
        Il metodo rimuoviFiglio rimuove il nodo in posizione p della lista
        di adiacenza. Il controllo dell'esistenza della posizione p è affidato
        al chiamante
         */
        public void rimuoviFiglio(int p) {
            this.getFigli().remove(p);
        }

        /*
        Overriding del motodo equals di Object. Due nodi sono considerati uguali
        se contengono dati di tipo T che vengono a loro volta confrontati con il
        metodo equals implementato sul tipo T. Se il tipo T non definisce
        correttamente la propria versione di equals, i risultati possono essere
        imprevedibili!
         */
        @SuppressWarnings({"unchecked",})
        @Override
        public boolean equals(Object obj) {
            if (obj == null || obj.getClass() != this.getClass()) return false;
            T dato = ((NodoAlbero)obj).getDato();
            if (dato == null) return false;  // Non dovrebbe mai succedere
            return this.getDato().equals(dato);
        }
    }

    /*
    La classe TreeIterator definisce un iteratore per l'iterazione dell'intero
    albero, sia in modalità DFS che in modalità BFS. Viene usato un campo della
    classe Albero (Albero.this.bfsExtract) per stabilire che modalità utilizzare.
    Si tenga presente che l'iteratore esporta l'albero in una lista e delega
    all'iteratore di quest'ultima la scansione di tutti i valori. La complessità
    pertanto diviene O(n) in qualunque caso.
     */
    private class TreeIterator implements Iterator<T> {
        // Per definire l'iteratore dell'Albero si sfrutta un altro iteratore
        private Iterator<T> internal;

        /*
        Costruttore dell'Iteratore. Genera una lista attraverso l'esportazione
        dell'albero e sfrutta l'iteratore della lista per la scansione.
         */
        public TreeIterator() {
            Lista<T> cursor = Albero.this.esportaAlbero(Alberoo.this.bfsExtract);
            this.internal = cursor.iterator();
        }

        /*
        L'albero ha ancora un elemento se la lista di esportazione ha ancora un
        elemento
         */
        @Override
        public boolean hasNext() {
            return this.internal.hasNext();
        }

        /*
        L'elemento successivo è estratto dalla lista di esportazione, mediante
        
        iteratore
         */
        @Override
        public T next() {
            return this.internal.next();
        }
    }

    private NodoAlbero radice;  // La radice dell'albero
    private boolean bfsExtract;  // Campo per la modalità di iterazione

    /**
     * Costruttore di default. Crea un albero vuoto in modalità di estrazione
     * di default DFS (in profondità).
     */
    public Albero() {
        this.radice = null;
        this.bfsExtract = false;
    }

    /**
     * Costruttore di copia. Prende un albero e ne genera uno identico
     * completamente indipendente. Il nuovo albero creato può essere modificato
     * senza comportare modifiche nell'albero originale.<br>
     * <b>ATTENZIONE</b>: I dati contenuti nel nuovo albero sono gli stessi
     * dell'albero originale. La modifica <i>della struttura</i> del nuovo
     * albero non comporta cambiamenti nell'albero originale, ma interventi
     * nei dati salvati sono visibili in entrambe le strutture.
     *
     * @param original L'albero originale da copiare
     */
    public Albero(Albero<T> original) {
        this();
        if (original == null) throw new IllegalArgumentException("Albero originale non esistente");
        this.bfsExtract = original.bfsExtract;
        this.radice = copiaSottoAlbero(original.radice, null);
    }

    /**
     * Configura la modalità di visita dell'albero in occasione dell'uso
     * dell'iteratore. Per impostazione predefinita la modalità è DFS.
     *
     * @param bfs Valore boolean per scegliere la modalità di visita. <br>
     *            <b>false</b> per DFS. <b>true</b> per BFS
     */
    public void setModalitaEstrazioneBFS(boolean bfs) {
        this.bfsExtract = bfs;
    }

    /**
     * Esporta l'albero this in una lista lineare. L'ordine dei dati
     * segue la modalità <b>DFS</b>.
     * @return una Lista di T con i dati dell'albero visitati in DFS
     */
    public Lista<T> esportaAlbero() {
        return this.esportaAlbero(false);
    }

    /**
     * Esporta l'albero this in una lista lineare. L'ordine dei dati
     * è selezionato dall'utente mediante il parametro <i>bfs</i>.
     * @param bfs Parametro boolean per la selezione della modalità
     *            di esportazione. <br><b>false</b> per DFS.
     *            <b>true</b> per BFS.
     * @return Una Lista di T con i dati dell'albero visitati secondo
     *         la modalità richiesta dall'utente.
     */
    public Lista<T> esportaAlbero(boolean bfs) {
        Lista<T> risultato = new Lista<>();
        if (!bfs) {
            esportazioneDFS(risultato, this.radice);
        } else {
            esportazioneBFS(risultato);
        }
        return risultato;
    }

    /**
     * Si ricerca il dato passato come parametro all'interno dell'albero.
     * <br>La modalità di ricerca è DFS.<br>
     * Per un corretto funzionamento del metodo è necessario che il tipo T
     * definisca in modo specifico come verificare l'uguaglianza.
     *
     * @param dato Il valore da cercare nella struttura
     * @return <b>true</b> se il dato è stato trovato, <b>false</b>
     *         altrimenti.
     */
    public boolean cerca(T dato) {
        return this.cerca(dato, false);
    }

    /**
     * Si ricerca il dato passato come parametro all'interno dell'albero.
     * <br>La modalità di ricerca è selezionata dall'utente mediante
     * il parametro bfs.<br>
     * Per un corretto funzionamento del metodo è necessario che il tipo T
     * definisca in modo specifico come verificare l'uguaglianza.
     *
     * @param dato Il valore da cercare nella struttura
     * @param bfs Valore boolean per stabilire la modalità di ricerca.<br>
     *            <b>false</b> per DFS. <b>true</b> per BFS.
     * @return <b>true</b> se il dato è stato trovato, <b>false</b>
     *         altrimenti.
     */
    public boolean cerca(T dato, boolean bfs) {
        return (bfs) ? this.cercaBFS(dato) : this.cercaDFS(dato);
    }

    /**
     * Inserisce un nuovo dato nell'albero come figlio del nodo che contiene
     * il valore passato in datoPadre. Se il datoPadre non viene trovato,
     * il nuovoDato non viene inserito. La ricerca del nodoPadre avviene
     * con modalità DFS, quindi il nuovoDato è inserito nella prima istanza
     * trovata del datoPadre in profondità. <br>
     * Se l'albero è vuoto, il dato viene inserito come radice senza riguardo
     * al valore passato come padre. In questo caso <b>datoPadre viene
     * completamente ignorato</b>.<br>
     * Se datoPadre è <i>null</i> il nuovo dato è inserito come radice
     * dell'albero e la precedente radice viene inserita come unico figlio
     * del nuovo nodo.
     *
     * @param nuovoDato Il nuovo dato da inserire
     * @param datoPadre Il dato che dovrà essere il padre del nuovo dato
     * @throws IllegalArgumentException Se il dato da inserire è null
     * @return <b>true</b> se l'inserimento ha successo, <b>false</b>
     *         altrimenti.
     */
    public boolean inserisci(T nuovoDato, T datoPadre) {
        return this.inserisci(nuovoDato, datoPadre, false);
    }

    /**
     * Inserisce un nuovo dato nell'albero come figlio del nodo che contiene
     * il valore passato in datoPadre. Se il datoPadre non viene trovato,
     * il nuovoDato non viene inserito. La ricerca del nodoPadre avviene
     * con modalità scelta dall'utente; pertanto, il nuovoDato viene inserito
     * come figlio della prima istanza trovata in profondità o in ampiezza
     * a seconda del parametro bfs. <br>
     * Se l'albero è vuoto, il dato viene inserito come radice senza riguardo
     * al valore passato come padre. In questo caso <b>nodoPadre viene
     * completamente ignorato</b>.<br>
     * Se datoPadre è <i>null</i> il nuovo dato è inserito come radice
     * dell'albero e la precedente radice viene inserita come unico figlio
     * del nuovo nodo.
     *
     * @param nuovoDato Il nuovo dato da inserire
     * @param datoPadre Il dato che dovrà essere il padre del nuovo dato
     * @param bfs Valore boolean per stabilire la modalità di ricerca.<br>
     *            <b>false</b> per DFS. <b>true</b> per BFS.
     * @throws IllegalArgumentException Se il dato da inserire è null
     * @return <b>true</b> se l'inserimento ha successo, <b>false</b>
     *         altrimenti.
     */
    public boolean inserisci(T nuovoDato, T datoPadre, boolean bfs) {
        if (nuovoDato == null)
            throw new IllegalArgumentException("Il nuovo dato non può essere null");

        if (this.radice == null) {  // Se l'albero è vuoto si crea la radice
            radice = new NodoAlbero(nuovoDato, null);
            return true;  // Dato inserito
        }
        if (datoPadre == null) {  // Se il padre è null, si crea una nuova radice
            NodoAlbero salvaRadice = this.radice;
            this.radice = new NodoAlbero(nuovoDato, null);  // Radice sostituita
            salvaRadice.modPadre(this.radice);  // Padre della vecchia radice aggiornato
            // La vecchia radice è messa come figlia del nuovo nodo
            this.radice.aggiungiFiglio(salvaRadice);  // Vecchia radice aggiunta
            return true;  // Dato inserito
        }
        NodoAlbero trovaDato;
        if (!bfs) {  // Cerca il nodo padre con modalità DFS
            trovaDato = this.cercaNodoDFS(datoPadre);
        } else {  // Cerca il nodo padre con modalità BFS
            trovaDato = this.cercaNodoBFS(datoPadre);
        }
        if (trovaDato != null) {  // Se il dato è stato trovato, il nuovo dato viene inserito
            trovaDato.aggiungiFiglio(new NodoAlbero(nuovoDato, trovaDato));
            return true;  // Dato inserito
        }
        return false;  // Se il dato non è trovato, si ritorna false
    }

    /**
     * Rimuove un dato ricercato con modalità DFS.<br>
     * Il primo figlio del nodo eliminato viene alzato di livello e posto come
     * figlio del nonno. Gli altri nodi originariamente fratelli del primo
     * figlio diventano suoi figli.<br>
     * Qualora il nodo da eliminare sia la radice, il primo figlio diventa
     * la nuova radice.<br>
     * Quando si eliminano le foglie (quindi non sono presenti figli) non
     * ci sono spostamenti di nodi con innalzamento di livello.
     *
     * @param dato Il dato da cercare ed eliminare
     * @throws IllegalArgumentException Se il dato da eliminare è null
     * @return <b>true</b> se il dato è stato cancellato, <b>false</b>
     *         altrimenti
     */
    public boolean rimuovi(T dato) {
        return this.rimuovi(dato, false);
    }

    /**
     * Rimuove un dato ricercato con modalità a scelta tra DFS e BFS.<br>
     * Il primo figlio del nodo eliminato viene alzato di livello e posto come
     * figlio del nonno. Gli altri nodi originariamente fratelli del primo
     * figlio diventano suoi figli.<br>
     * Qualora il nodo da eliminare sia la radice, il primo figlio diventa
     * la nuova radice.<br>
     * Quando si eliminano le foglie (quindi non sono presenti figli) non
     * ci sono spostamenti di nodi con innalzamento di livello.
     *
     * @param dato Il dato da cercare ed eliminare
     * @param bfs <b>false</b> se la ricerca è DFS, <b>true</b> altrimenti
     * @throws IllegalArgumentException Se il dato da eliminare è null
     * @return <b>true</b> se il dato è stato cancellato, <b>false</b>
     *         altrimenti
     */
    public boolean rimuovi(T dato, boolean bfs) {
        if (dato == null)
            throw new IllegalArgumentException("Il dato da eliminare non può essere null");

        if (this.radice == null)  // Se l'albero non esiste abbiamo terminato con false
            return false;

        NodoAlbero trovaDato;
        if (!bfs) {  // Trova il dato con DFS
            trovaDato = this.cercaNodoDFS(dato);
        } else {  // Trova il dato con BFS
            trovaDato = this.cercaNodoBFS(dato);
        }
        if (trovaDato == null) {  // Se il dato non c'è si restituisce false
            return false;
        }
        NodoAlbero padre = trovaDato.getPadre();  // Si prende il padre del nodo da eliminare
        NodoAlbero primoFiglio = trovaDato.estraiPrimoFiglio();  // Si prende il primo figlio
        if (padre == null) {  // Se il padre è null, si sta eliminando la radice
            this.radice = primoFiglio;  // Si sostituisce la radice
            if (this.radice != null)  // Se la radice non era una foglia (albero ora vuoto)
                this.radice.modPadre(null);  // Si modifica il padre della nuova radice
        } else {  // Se non siamo sulla radice
            if (primoFiglio != null) {  // Se non siamo su una foglia
                padre.aggiungiFiglio(primoFiglio);  // Si promuove il primo figlio
                primoFiglio.modPadre(padre);  // Si aggiorna il riferimento
            }
            /* In ogni caso si individua il nodo da eliminare dalla lista di adiacenza del padre */
            int pos = padre.getFigli().find(trovaDato);
            if (pos != -1)  // Solo se esiste (controllo ridondante, per sicurezza)
                padre.rimuoviFiglio(pos);
        }
        /* Se il nodo eliminato non era una foglia si devono aggiornare i riferimenti di figli e padre */
        if (trovaDato.getFigli().length() != 0) {
            trovaDato.getFigli().forEach(n -> {  // Per ognuno dei figli
                primoFiglio.aggiungiFiglio(n);  // Si spostano i figli
                n.modPadre(primoFiglio);  // Si aggiorna il padre
            });
        }

        return true;  // Eliminato!
    }

    /*
    Metodo necessario per il copy-constructor.
     */
    private NodoAlbero copiaSottoAlbero(NodoAlbero corrente, NodoAlbero nuovoPadre) {
        if (corrente == null) return null;

        // Si copia ricorsivamente i figli usando Lista.map()
        Lista<NodoAlbero> figliCopiati = corrente.getFigli().map(
                figlio -> copiaSottoAlbero(figlio, null)
        );

        /*
        Usa il costruttore di NodoAlbero che accetta la lista dei figli
        (e al suo interno chiama new Lista<>(figli))
         */
        NodoAlbero copia = new NodoAlbero(corrente.getDato(), nuovoPadre, figliCopiati);

        // Si riallinea il riferimento padre di ciascun figlio copiato verso copia
        copia.getFigli().forEach(figlioCopiato -> figlioCopiato.modPadre(copia));

        return copia;
    }

    /*
    Si cerca in DFS, poi richiamato nel metodo cerca
     */
    private boolean cercaDFS(T dato) {
        return this.cercaNodoDFS(dato) != null;
    }

    /*
    Si cerca in BFS, poi richiamato nel metodo cerca
    */
    private boolean cercaBFS(T dato) {
        return this.cercaNodoBFS(dato) != null;
    }

    /*
    Si esporta in DFS, poi richiamato nel metodo esportaAlbero
     */
    private void esportazioneDFS(Lista<T> export, NodoAlbero r) {
        if (r == null) return;
        export.add(r.getDato());
        r.getFigli().forEach(nodo -> this.esportazioneDFS(export, nodo));
    }

    /*
    Si esporta in BFS, poi richiamato nel metodo esportaAlbero
     */
    private void esportazioneBFS(Lista<T> heap) {
        if (this.radice == null) {
            return;
        }

        Coda<NodoAlbero> filaNodi = new Coda<>();

        filaNodi.enqueue(this.radice);
        while (!filaNodi.isEmpty()) {
            NodoAlbero corrente = filaNodi.dequeue();
            heap.add(corrente.getDato());
            corrente.getFigli().forEach(n -> filaNodi.enqueue(n));
        }
    }

    /*
    Si cerca un nodo in DFS, utile per ricerca e inserimento
     */
    private NodoAlbero cercaNodoDFS(T dato) {
        if (dato == null) throw new IllegalArgumentException("Non si può ricercare un dato null");

        if (this.radice == null) {
            return null;
        }

        return cercaNodoDFSAux(dato, this.radice);
    }

    /*
    Metodo di appoggio ricorsivo per la ricerca del nodo in DFS
     */
    private NodoAlbero cercaNodoDFSAux(T dato, NodoAlbero r) {
        if (r == null) return null;
        if (r.getDato().equals(dato)) {
            return r;
        }

        NodoAlbero risultato = null;
        for (NodoAlbero n : r.getFigli()) {
            risultato = this.cercaNodoDFSAux(dato, n);
            if (risultato != null) break;
        }
        return risultato;
    }

    /*
    Si cerca un nodo in BFS, utile per ricerca e inserimento
     */
    private NodoAlbero cercaNodoBFS(T dato) {
        if (dato == null) throw new IllegalArgumentException("Non si può ricercare un dato null");

        if (this.radice == null) {
            return null;
        }

        Coda<NodoAlbero> filaNodi = new Coda<>();
        filaNodi.enqueue(this.radice);
        while (!filaNodi.isEmpty()) {
            NodoAlbero corrente = filaNodi.dequeue();
            if (corrente.getDato().equals(dato)) {
                return corrente;
            }
            corrente.getFigli().forEach(n -> filaNodi.enqueue(n));
        }
        return null;
    }

    /**
     * Il metodo iterator, presente grazie all'implementazione dell'interfaccia Iterable
     * consente di restituire l'iteratore associato all'albero. La modalità di estrazione
     * e creazione dell'iteratore è, di default, in DFS. Con il metodo <i>
     *     setModalitaEstrazioneBFS
     * </i>
     * è possibile scegliere di usare la modalità BFS passando al citato metodo il valore
     * booleano <b>true</b>. Per tornare a DFS è necessario chiamare nuovamente il metodo
     * passando <b>false</b>. Gli iteratori già generati non vengono influenzati. <b>Si presti
     * attenzione a questo dettaglio in caso di modifica della modalità con estrazioni
     * consecutive dell'iteratore.</b><br>
     * <b>ATTENZIONE</b>: Si sconsiglia l'uso diretto dell'iteratore, utilizzare
     * preferibilmente il costrutto for-each oppure il metodo .forEach() che usa implicitamente
     * questo iteratore senza doverlo gestire manualmente.<br>
     * <b>NOTA IMPORTANTE:</b>L'iteratore non è thread-safe.
     *
     * @return Un TreeIterator (implements Iterator) per la scansione dell'albero
     */
    @Override
    public Iterator<T> iterator() {
        return new TreeIterator();
    }
}

