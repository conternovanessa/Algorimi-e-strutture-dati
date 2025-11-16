package graph;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Comparator;

import graph.Graph;
import graph.Edge;
import graph.AbstractEdge;

public class TestPrim {
    private Graph<String, Double> emptyGraph;
    private Graph<String, Double> singleNodeGraph;
    private Graph<String, Double> lineGraph;
    private Graph<String, Double> triangleGraph;
    private Graph<String, Double> disconnectedGraph;

    @Before
    public void setUp() {
        // Grafo vuoto
        emptyGraph = new Graph<>(false, true);

        // Grafo con un solo nodo
        singleNodeGraph = new Graph<>(false, true);
        singleNodeGraph.addNode("A");

        // Grafo a linea: A -- B -- C
        lineGraph = new Graph<>(false, true);
        lineGraph.addNode("A");
        lineGraph.addNode("B");
        lineGraph.addNode("C");
        lineGraph.addEdge("A", "B", 1.0);
        lineGraph.addEdge("B", "C", 2.0);

        // Grafo a triangolo: A -- B -- C -- A
        triangleGraph = new Graph<>(false, true);
        triangleGraph.addNode("A");
        triangleGraph.addNode("B");
        triangleGraph.addNode("C");
        triangleGraph.addEdge("A", "B", 1.0);
        triangleGraph.addEdge("B", "C", 2.0);
        triangleGraph.addEdge("C", "A", 3.0);

        // Grafo disconnesso: A -- B C -- D
        disconnectedGraph = new Graph<>(false, true);
        disconnectedGraph.addNode("A");
        disconnectedGraph.addNode("B");
        disconnectedGraph.addNode("C");
        disconnectedGraph.addNode("D");
        disconnectedGraph.addEdge("A", "B", 1.0);
        disconnectedGraph.addEdge("C", "D", 2.0);
    }

    @Test
    public void testEmptyGraph() {
        Collection<? extends AbstractEdge<String, Double>> mst = Prim.minimumSpanningForest(emptyGraph);
        assertTrue("MST di un grafo vuoto dovrebbe essere vuoto", mst.isEmpty());
    }

    @Test
    public void testSingleNodeGraph() {
        Collection<? extends AbstractEdge<String, Double>> mst = Prim.minimumSpanningForest(singleNodeGraph);
        assertTrue("MST di un grafo con un solo nodo dovrebbe essere vuoto", mst.isEmpty());
    }

    @Test
    public void testLineGraph() {
        Collection<? extends AbstractEdge<String, Double>> mst = Prim.minimumSpanningForest(lineGraph);

        // Verifica che il MST abbia 2 archi
        assertEquals("MST di un grafo a linea dovrebbe avere 2 archi", 2, mst.size());

        // Verifica il peso totale
        double totalWeight = 0.0;
        for (AbstractEdge<String, Double> edge : mst) {
            totalWeight += edge.getLabel();
        }
        assertEquals("Peso totale del MST dovrebbe essere 3.0", 3.0, totalWeight, 0.001);

        // Verifica che tutti i nodi siano nel MST
        Set<String> nodes = new HashSet<>();
        for (AbstractEdge<String, Double> edge : mst) {
            nodes.add(edge.getStart());
            nodes.add(edge.getEnd());
        }
        assertEquals("MST dovrebbe contenere tutti i 3 nodi", 3, nodes.size());
    }

    @Test
    public void testTriangleGraph() {
        Collection<? extends AbstractEdge<String, Double>> mst = Prim.minimumSpanningForest(triangleGraph);

        // Verifica che il MST abbia 2 archi
        assertEquals("MST di un grafo a triangolo dovrebbe avere 2 archi", 2, mst.size());

        // Verifica il peso totale
        double totalWeight = 0.0;
        for (AbstractEdge<String, Double> edge : mst) {
            totalWeight += edge.getLabel();
        }
        assertEquals("Peso totale del MST dovrebbe essere 3.0", 3.0, totalWeight, 0.001);

        // Verifica che l'arco più pesante non sia nel MST
        boolean containsHeaviestEdge = false;
        for (AbstractEdge<String, Double> edge : mst) {
            if ((edge.getStart().equals("C") && edge.getEnd().equals("A")) ||
                    (edge.getStart().equals("A") && edge.getEnd().equals("C"))) {
                containsHeaviestEdge = true;
                break;
            }
        }
        assertFalse("MST non dovrebbe contenere l'arco più pesante", containsHeaviestEdge);
    }

    @Test
    public void testDisconnectedGraph() {
        Collection<? extends AbstractEdge<String, Double>> mst = Prim.minimumSpanningForest(disconnectedGraph);

        // Verifica che il MSF abbia 2 archi
        assertEquals("MSF di un grafo disconnesso dovrebbe avere 2 archi", 2, mst.size());

        // Verifica il peso totale
        double totalWeight = 0.0;
        for (AbstractEdge<String, Double> edge : mst) {
            totalWeight += edge.getLabel();
        }
        assertEquals("Peso totale del MSF dovrebbe essere 3.0", 3.0, totalWeight, 0.001);

        // Verifica che tutti i nodi siano nel MSF
        Set<String> nodes = new HashSet<>();
        for (AbstractEdge<String, Double> edge : mst) {
            nodes.add(edge.getStart());
            nodes.add(edge.getEnd());
        }
        assertEquals("MSF dovrebbe contenere tutti i 4 nodi", 4, nodes.size());
    }

    @Test
    public void testNormalizeEdges() {
        List<AbstractEdge<String, Double>> edges = new ArrayList<>();
        edges.add(new Edge<>("B", "A", 1.0));
        edges.add(new Edge<>("C", "B", 2.0));

        // Normalizza gli archi
        List<AbstractEdge<String, Double>> normalizedEdges = new ArrayList<>();
        for (AbstractEdge<String, Double> edge : edges) {
            String start = edge.getStart();
            String end = edge.getEnd();
            Double weight = edge.getLabel();

            if (start.compareTo(end) > 0) {
                normalizedEdges.add(new Edge<>(end, start, weight));
            } else {
                normalizedEdges.add(edge);
            }
        }

        // Verifica che gli archi siano stati normalizzati correttamente
        assertEquals("Il primo arco dovrebbe avere A come start", "A", normalizedEdges.get(0).getStart());
        assertEquals("Il primo arco dovrebbe avere B come end", "B", normalizedEdges.get(0).getEnd());
        assertEquals("Il secondo arco dovrebbe avere B come start", "B", normalizedEdges.get(1).getStart());
        assertEquals("Il secondo arco dovrebbe avere C come end", "C", normalizedEdges.get(1).getEnd());
    }

    @Test
    public void testSortEdges() {
        List<AbstractEdge<String, Double>> edges = new ArrayList<>();
        edges.add(new Edge<>("A", "C", 3.0));
        edges.add(new Edge<>("A", "B", 2.0));
        edges.add(new Edge<>("B", "C", 1.0));

        // Ordina gli archi per peso e poi lessicograficamente
        edges.sort((e1, e2) -> {
            int cmp = Double.compare(e1.getLabel(), e2.getLabel());
            if (cmp != 0)
                return cmp;

            cmp = e1.getStart().compareTo(e2.getStart());
            if (cmp != 0)
                return cmp;

            return e1.getEnd().compareTo(e2.getEnd());
        });

        // Verifica che gli archi siano stati ordinati correttamente
        assertEquals("Il primo arco dovrebbe avere peso 1.0", 1.0, edges.get(0).getLabel(), 0.001);
        assertEquals("Il secondo arco dovrebbe avere peso 2.0", 2.0, edges.get(1).getLabel(), 0.001);
        assertEquals("Il terzo arco dovrebbe avere peso 3.0", 3.0, edges.get(2).getLabel(), 0.001);
    }
}
