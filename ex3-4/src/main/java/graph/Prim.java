package graph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Comparator;

public class Prim {
  public static <V, L extends Number> Collection<? extends AbstractEdge<V, L>> minimumSpanningForest(
      Graph<V, L> graph) {
    // Collezione per memorizzare gli archi della foresta
    List<AbstractEdge<V, L>> mstEdges = new ArrayList<>();

    // Set per tenere traccia dei nodi già visitati
    Set<V> visited = new HashSet<>();

    // Per ogni nodo nel grafo
    for (V node : graph.getNodes()) {
      if (!visited.contains(node)) {
        // Inizia un nuovo albero dalla componente connessa
        primMST(graph, node, visited, mstEdges);
      }
    }

    return mstEdges;
  }

  private static <V, L extends Number> void primMST(Graph<V, L> graph, V start, Set<V> visited,
      List<AbstractEdge<V, L>> mstEdges) {
    // Usa la tua implementazione di PriorityQueue invece di quella standard di Java
    Comparator<AbstractEdge<V, L>> comparator = (e1, e2) -> Double.compare(e1.getLabel().doubleValue(),
        e2.getLabel().doubleValue());

    // Usa il nome completo della classe
    priorityqueue.PriorityQueue<AbstractEdge<V, L>> pq = new priorityqueue.PriorityQueue<>(comparator);

    // Aggiungi il nodo di partenza ai visitati
    visited.add(start);

    // Aggiungi tutti gli archi dal nodo di partenza alla coda di priorità
    addEdgesToQueue(graph, start, visited, pq);

    // Finché ci sono archi da considerare
    while (!pq.empty()) {
      // Prendi l'arco con peso minimo
      AbstractEdge<V, L> edge = pq.top();
      pq.pop();
      V destination = edge.getEnd();

      // Se il nodo destinazione è già stato visitato, salta
      if (visited.contains(destination)) {
        continue;
      }

      // Aggiungi l'arco alla foresta e il nodo ai visitati
      mstEdges.add(edge);
      visited.add(destination);

      // Aggiungi tutti gli archi dal nuovo nodo alla coda di priorità
      addEdgesToQueue(graph, destination, visited, pq);
    }
  }

  private static <V, L extends Number> void addEdgesToQueue(
      Graph<V, L> graph,
      V node,
      Set<V> visited,
      priorityqueue.PriorityQueue<AbstractEdge<V, L>> pq) {

    // Ottieni tutti i vicini del nodo
    Collection<V> neighbors = graph.getNeighbours(node);

    // Per ogni vicino
    for (V neighbor : neighbors) {
      // Se il vicino non è stato visitato
      if (!visited.contains(neighbor)) {
        // Crea un arco e aggiungilo alla coda
        L weight = graph.getLabel(node, neighbor);
        Edge<V, L> edge = new Edge<>(node, neighbor, weight);
        pq.push(edge);
      }
    }
  }

  private static Graph<String, Double> readGraphFromCSV(String filePath) throws IOException {
    // Crea un grafo non diretto ed etichettato
    Graph<String, Double> graph = new Graph<>(false, true);

    List<String> lines = Files.readAllLines(Paths.get(filePath));
    for (String line : lines) {
      String[] parts = line.split(",");
      if (parts.length >= 3) {
        String source = parts[0];
        String destination = parts[1];
        Double weight = Double.parseDouble(parts[2]);

        graph.addNode(source);
        graph.addNode(destination);
        graph.addEdge(source, destination, weight);
      }
    }

    return graph;
  }

  public static void main(String[] args) {
    String filePath = args.length > 0 ? args[0] : "italian_dist_graph.csv";

    try {
      // Leggi il grafo dal file CSV
      Graph<String, Double> graph = readGraphFromCSV(filePath);

      // Calcola la minima foresta ricoprente
      Collection<? extends AbstractEdge<String, Double>> mst = minimumSpanningForest(graph);

      // Converti la collezione in una lista per poterla ordinare
      List<AbstractEdge<String, Double>> sortedMst = new ArrayList<>();

      // Normalizza gli archi (il nodo con nome lessicograficamente minore è sempre lo
      // "start")
      for (AbstractEdge<String, Double> edge : mst) {
        String start = edge.getStart();
        String end = edge.getEnd();
        Double weight = edge.getLabel();

        // Se start è lessicograficamente maggiore di end, scambia start e end
        if (start.compareTo(end) > 0) {
          sortedMst.add(new Edge<>(end, start, weight));
        } else {
          sortedMst.add(edge);
        }
      }

      // Ordina gli archi per costo crescente e poi per start e end in ordine
      // lessicografico
      sortedMst.sort((e1, e2) -> {
        int cmp = Double.compare(e1.getLabel(), e2.getLabel());
        if (cmp != 0)
          return cmp;

        cmp = e1.getStart().compareTo(e2.getStart());
        if (cmp != 0)
          return cmp;

        return e1.getEnd().compareTo(e2.getEnd());
      });

      // Scrivi la foresta come CSV su standard output con 6 cifre decimali
      for (AbstractEdge<String, Double> edge : sortedMst) {
        System.out.println(edge.getStart() + "," + edge.getEnd() + "," + String.format("%.6f", edge.getLabel()));
      }

      // Calcola e stampa statistiche su stderr
      double totalWeight = sortedMst.stream()
          .mapToDouble(e -> e.getLabel())
          .sum();

      System.err.println("Nodi: " + graph.numNodes());
      System.err.println("Archi nella foresta: " + sortedMst.size());
      System.err.println("Peso totale: " + String.format("%.6f", totalWeight / 1000) + " km");

    } catch (IOException e) {
      System.err.println("Errore nella lettura del file: " + e.getMessage());
    }
  }
}
