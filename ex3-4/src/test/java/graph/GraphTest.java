package graph;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.*;

public class GraphTest {
    private Graph<String, Integer> graph;

    @Before
    public void setUp() {
        graph = new Graph<>(false, true);
    }

    /**
     * Verifica che un grafo appena creato sia vuoto.
     * Se passa, conferma che l'inizializzazione è corretta con 0 nodi e 0 archi
     */
    @Test
    public void testEmptyGraph() {
        assertEquals(0, graph.numNodes());
        assertEquals(0, graph.numEdges());
    }

    /**
     * Verifica il comportamento di un grafo diretto.
     * Se passa, conferma che gli archi sono unidirezionali
     */
    @Test
    public void testDirectedGraph() {
        Graph<String, Integer> directedGraph = new Graph<>(true, true);
        directedGraph.addEdge("A", "B", 1);
        assertTrue(directedGraph.containsEdge("A", "B"));
        assertFalse(directedGraph.containsEdge("B", "A"));
    }

    /**
     * Verifica l'aggiunta di archi multipli.
     * Se passa, conferma che il grafo gestisce correttamente più archi e nodi
     */
    @Test
    public void testMultipleEdges() {
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "A", 3);

        assertEquals(3, graph.numEdges());
        assertEquals(3, graph.numNodes());
    }

    /**
     * Verifica la gestione delle etichette degli archi.
     * Se passa, conferma che le etichette vengono assegnate e recuperate
     * correttamente
     */
    @Test
    public void testEdgeLabels() {
        graph.addEdge("X", "Y", 42);
        assertEquals(Integer.valueOf(42), graph.getLabel("X", "Y"));
        assertEquals(Integer.valueOf(42), graph.getLabel("Y", "X"));
    }

    /**
     * Verifica la rimozione degli archi.
     * Se passa, conferma che gli archi vengono rimossi correttamente in entrambe le
     * direzioni
     */
    @Test
    public void testRemoveEdge() {
        graph.addEdge("A", "B", 1);
        assertTrue(graph.removeEdge("A", "B"));
        assertFalse(graph.containsEdge("A", "B"));
        assertFalse(graph.containsEdge("B", "A"));
    }

    /**
     * Verifica il recupero di tutti gli archi.
     * Se passa, conferma che la collezione di archi è gestita correttamente
     */
    @Test
    public void testGetEdges() {
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);

        Collection<? extends AbstractEdge<String, Integer>> edges = graph.getEdges();
        assertEquals(2, edges.size());
    }

    /**
     * Verifica la gestione di nodi isolati.
     * Se passa, conferma che un nodo può esistere senza connessioni
     */
    @Test
    public void testIsolatedNode() {
        graph.addNode("X");
        assertTrue(graph.containsNode("X"));
        assertTrue(graph.getNeighbours("X").isEmpty());
    }

    /**
     * Verifica un grafo completo con tutti i nodi connessi.
     * Se passa, conferma che il grafo gestisce correttamente una struttura completa
     */
    @Test
    public void testCompleteGraph() {
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "A", 3);

        Collection<String> nodes = graph.getNodes();
        assertEquals(3, nodes.size());
        assertTrue(nodes.containsAll(Arrays.asList("A", "B", "C")));
    }
}
