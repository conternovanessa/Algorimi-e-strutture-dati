package graph;

import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Graph<V, L> implements AbstractGraph<V, L> {
    private final boolean directed;
    private final boolean labelled;
    private final Map<V, List<Edge<V, L>>> adjacencyList;
    private int numEdges;

    public Graph(boolean directed, boolean labelled) {
        this.directed = directed;
        this.labelled = labelled;
        this.adjacencyList = new HashMap<>();
        this.numEdges = 0;
    }

    @Override
    public boolean isDirected() {
        return directed;
    }

    @Override
    public boolean isLabelled() {
        return labelled;
    }

    @Override
    public boolean addNode(V a) {
        if (containsNode(a))
            return false;
        adjacencyList.put(a, new ArrayList<>()); // metodo put di Hashmap per aggiungere nuovo nodo e lista vuota
        return true;
    }

    @Override
    public boolean addEdge(V a, V b, L l) {
        if (!containsNode(a))
            addNode(a);
        if (!containsNode(b))
            addNode(b);
        if (containsEdge(a, b))
            return false;

        adjacencyList.get(a).add(new Edge<>(a, b, l)); // get hashmap e add di ArrayList
        numEdges++;

        if (!directed && !a.equals(b)) { // equals per il confronto tra nodi per il caso del cappio
            adjacencyList.get(b).add(new Edge<>(b, a, l));
        }
        return true;
    }

    @Override
    public boolean containsNode(V a) {
        return adjacencyList.containsKey(a);
    }

    @Override
    public boolean containsEdge(V a, V b) {
        if (!containsNode(a) || !containsNode(b))
            return false;
        return adjacencyList.get(a)
                .stream()
                .anyMatch(edge -> edge.getEnd().equals(b));
        /**
         * get = HashMap
         * stream = stream della lista
         * anyMatch = da Stream verifica se esiste almeno un elemento che soddisfa il
         * predicato
         * getEnd = da Edge per ottenere il nodo destinazione
         */
    }

    @Override
    public boolean removeNode(V a) {
        if (!containsNode(a))
            return false;

        for (List<Edge<V, L>> edges : adjacencyList.values()) { // for each per l'arco da eliminare se togliamo il nodo
            edges.removeIf(edge -> edge.getEnd().equals(a));
        }

        numEdges -= adjacencyList.get(a).size();
        adjacencyList.remove(a);
        return true;
    }

    @Override
    public boolean removeEdge(V a, V b) {
        if (!containsEdge(a, b))
            return false;

        adjacencyList.get(a).removeIf(edge -> edge.getEnd().equals(b));
        numEdges--;

        if (!directed) {
            adjacencyList.get(b).removeIf(edge -> edge.getEnd().equals(a));
        }
        return true;
    }

    @Override
    public int numNodes() {
        return adjacencyList.size();
    }

    @Override
    public int numEdges() {
        return numEdges;
    }

    @Override
    public Collection<V> getNodes() {
        return new ArrayList<>(adjacencyList.keySet()); // keySet ottiene l'insieme delle chiavi
    }

    @Override
    public Collection<? extends AbstractEdge<V, L>> getEdges() {
        /**
         * Per grafi non diretti:
         * Raccogliamo solo gli archi in una direzione per evitare duplicati
         * usando equals() per confrontare i nodi
         */
        List<AbstractEdge<V, L>> edges = new ArrayList<>();
        for (V node : adjacencyList.keySet()) {
            for (Edge<V, L> edge : adjacencyList.get(node)) {
                if (directed || node.hashCode() <= edge.getEnd().hashCode()) {
                    edges.add(edge);
                }
            }
        }
        return edges;
    }

    @Override
    public Collection<V> getNeighbours(V a) {
        if (!containsNode(a))
            return new ArrayList<>();
        return adjacencyList.get(a)
                .stream()
                .map(Edge::getEnd)
                .collect(Collectors.toList());
        /**
         * get : Hash Map
         * stream(): crea uno stream dalla lista
         * collect(Collectors.toList()): converte lo stream in list
         * map trasforma ogni Edge nel suo nodo destinazione
         * Edge::getEnd permette di ottenere nodo destinazione
         */
    }

    @Override
    public L getLabel(V a, V b) {
        if (!containsEdge(a, b))
            return null;
        return adjacencyList.get(a).stream()
                .filter(edge -> edge.getEnd().equals(b)) // filtra gli archi che hanno b come destinazione
                .findFirst() // ottiene il primo elemento dello stream
                .map(Edge::getLabel) // trasforma l'Edge nella sua etichetta
                .orElse(null); // fornisce valore di default (null) se non trova nulla
    }
}
