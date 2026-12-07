package es.ua.dlsi.prog3.p6.algorithms;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import es.ua.dlsi.prog3.p6.graph.Edge;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

class DijkstraShortestPath<NodeLabelType, EdgeLabelType extends Comparable<EdgeLabelType>> {   // ← CAMBIO: antes "DijkstraShortestPath" → ahora "<NodeLabelType, EdgeLabelType extends Comparable<EdgeLabelType>>"
	class Cost implements Comparator<Cost> {
	    Node<NodeLabelType> node;   // ← CAMBIO: antes "Node node" → ahora "Node<NodeLabelType> node"

	    EdgeLabelType cost;   // ← CAMBIO: antes "int cost" → ahora "EdgeLabelType cost"

	    Cost() {
	    }

	    Cost(Node<NodeLabelType> node, EdgeLabelType cost)   // ← CAMBIO: antes "Cost(Node node, int cost)" → ahora con Node<NodeLabelType> y EdgeLabelType
	    {
	        this.node = node;
	        this.cost = cost;
	    }

	    @Override
	    public int compare(Cost node1, Cost node2)
	    {
	        return node1.cost.compareTo(node2.cost);   // ← CAMBIO: antes dos "if" con < y > → ahora una línea con compareTo (obligatorio, no se pueden usar < y > con genéricos)
	    }
	}

	private final Graph<NodeLabelType, EdgeLabelType> graph;   // ← CAMBIO: antes "Graph graph" → ahora "Graph<NodeLabelType, EdgeLabelType> graph"
	private ICostOperators<EdgeLabelType> costOperators;   // ← CAMBIO: LÍNEA NUEVA: atributo costOperators

	private Map<Node<NodeLabelType>, EdgeLabelType> dist;   // ← CAMBIO: antes "Map<Node, Integer>" → ahora "Map<Node<NodeLabelType>, EdgeLabelType>"

    private Set<Node<NodeLabelType>> settled;   // ← CAMBIO: antes "Set<Node>" → ahora "Set<Node<NodeLabelType>>"

	private PriorityQueue<Cost> priorityQueue;

	public DijkstraShortestPath(Graph<NodeLabelType, EdgeLabelType> graph, ICostOperators<EdgeLabelType> costOperators) {   // ← CAMBIO: antes "(Graph graph)" → ahora "(Graph<NodeLabelType, EdgeLabelType> graph, ICostOperators<EdgeLabelType> costOperators)"
		this.graph = graph;
		this.costOperators = costOperators;   // ← CAMBIO: LÍNEA NUEVA: guardar costOperators
	}

	public void compute(Node<NodeLabelType> fromNode) throws NodeNotFoundException {   // ← CAMBIO: antes "compute(Node fromNode)" → ahora "compute(Node<NodeLabelType> fromNode)"
		if (!graph.contains(fromNode)) {
			throw new NodeNotFoundException(fromNode);
		}
		this.dist = new HashMap<>();
		this.settled = new HashSet<>();
		this.priorityQueue = new PriorityQueue<Cost>(graph.getSize(), new Cost());
		for (Node<NodeLabelType> n: graph.getNodes()) {   // ← CAMBIO: antes "for (Node n: ...)" → ahora "Node<NodeLabelType>"
			dist.put(n, costOperators.maximumValue());   // ← CAMBIO: antes "Integer.MAX_VALUE" → ahora "costOperators.maximumValue()"
		}
        priorityQueue.add(new Cost(fromNode, costOperators.zero()));   // ← CAMBIO: antes "new Cost(fromNode, 0)" → ahora "costOperators.zero()"
        dist.put(fromNode, costOperators.zero());   // ← CAMBIO: antes "dist.put(fromNode, 0)" → ahora "costOperators.zero()"

        while (settled.size() != graph.getSize()) {
            if (priorityQueue.isEmpty()) {
                return;
            }
            Node<NodeLabelType> u = priorityQueue.remove().node;   // ← CAMBIO: antes "Node u" → ahora "Node<NodeLabelType> u"
            if (settled.contains(u)) {
                continue;
            }
            settled.add(u);

            processNeighbours(u);
        }
	}

    private void processNeighbours(Node<NodeLabelType> source) {   // ← CAMBIO: antes "processNeighbours(Node source)" → ahora "Node<NodeLabelType> source"
        try {
			for (Edge<NodeLabelType, EdgeLabelType> edge: graph.getOutEdges(source)) {   // ← CAMBIO: antes "for (Edge edge: ...)" → ahora con tipos
				Node<NodeLabelType> target = edge.getTarget();   // ← CAMBIO: antes "Node target" → ahora "Node<NodeLabelType> target"
			    if (!settled.contains(target)) {
			        EdgeLabelType edgeDistance = edge.getLabel();   // ← CAMBIO: antes "int edgeDistance = Integer.parseInt(edge.getLabel());" → ahora "EdgeLabelType edgeDistance = edge.getLabel();"
			        EdgeLabelType newDistance = costOperators.add(dist.get(source), edgeDistance);   // ← CAMBIO: antes "int newDistance = dist.get(source) + edgeDistance;" → ahora "EdgeLabelType newDistance = costOperators.add(dist.get(source), edgeDistance);"
			        if (newDistance.compareTo(dist.get(target)) < 0) {   // ← CAMBIO: antes "if (newDistance < dist.get(target))" → ahora "if (newDistance.compareTo(dist.get(target)) < 0)"
			            dist.put(target, newDistance);
			        }
			        priorityQueue.add(new Cost(target, dist.get(target)));
			    }
			}
		} catch (NumberFormatException | NodeNotFoundException e) {
			throw new RuntimeException(e);
		}
    }

	public Map<Node<NodeLabelType>, EdgeLabelType> getComputedDistances() throws GraphAlgorithmException {   // ← CAMBIO: antes "Map<Node, Integer> getComputedDistances()" → ahora "Map<Node<NodeLabelType>, EdgeLabelType>"
		if (dist == null) {
			throw new GraphAlgorithmException("Compute has not been invoked first");
		}
		Map<Node<NodeLabelType>, EdgeLabelType> result = new HashMap<>();   // ← CAMBIO: antes "Map<Node, Integer>" → ahora con tipos genéricos
		for (Map.Entry<Node<NodeLabelType>, EdgeLabelType> entry: dist.entrySet()) {   // ← CAMBIO: antes "Map.Entry<Node, Integer>" → ahora "Map.Entry<Node<NodeLabelType>, EdgeLabelType>"
			result.put(new Node<>(entry.getKey()), entry.getValue());   // ← CAMBIO: antes "new Node(...)" → ahora "new Node<>(...)"
		}
		return result;
	}

}
