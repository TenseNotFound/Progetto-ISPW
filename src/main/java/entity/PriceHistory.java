package entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PriceHistory {
    private final Map<String, List<PriceChange>> changes = new HashMap<>();
    //List<PriceChange>: una lista di modifiche. Tra < > c'e il tipo di cosa che contiene.
    //Map<String, ...>: la rubrica. La chiave e un String, cioe il codice del prodotto.
    //new HashMap<>(): crea la rubrica, all'inizio vuota.

    public void recordChange(Product product, PriceChange change){
        Objects.requireNonNull(product, "Product must be not null!");
        Objects.requireNonNull(change, "Cannot record a null change!");
        this.changes.computeIfAbsent(product.getCode(), code -> new ArrayList<>()).add(change);
        //computeIfAbsent(codice, code -> new ArrayList<>()) vuol dire "dammi la lista di questo codice; se non c'e ancora, creane una vuota". Serve la prima volta che un prodotto cambia prezzo.
    }

    public List<PriceChange> changesOf(Product product){
        Objects.requireNonNull(product, "Product must be not null!");
        return List.copyOf(this.changes.getOrDefault(product.getCode(), List.of()));
    }
    //List<PriceChange> prima del nome: il metodo restituisce una lista di modifiche.
    //getOrDefault(codice, List.of()): "dammi la pagina di questo codice; se non c'e, dammi una lista vuota". E il caso del prodotto che non ha mai cambiato prezzo.
    //List.copyOf(...): restituisce una copia che non si può modificare. Così chi legge lo storico non può cancellare o cambiare righe.
}
