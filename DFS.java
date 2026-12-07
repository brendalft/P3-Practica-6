package es.ua.dlsi.prog3.p6.algorithms;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import es.ua.dlsi.prog3.p6.graph.Edge;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

class DFS<NodeLabelType, EdgeLabelType> {   // ← CAMBIO: antes "DFS" → ahora "DFS<NodeLabelType, EdgeLabelType>"
	private final Graph<NodeLabelType, EdgeLabelType> graph;   // ← CAMBIO: antes "Graph graph" → ahora "Graph<NodeLabelType, EdgeLabelType> graph"

	private Set<Node<NodeLabelType>> visited;   // ← CAMBIO: antes "Set<Node>" → ahora "Set<Node<NodeLabelType>>"

	private List<Node<NodeLabelType>> visitSequence;   // ← CAMBIO: antes "List<Node>" → ahora "List<Node<NodeLabelType>>"

	public DFS(Graph<NodeLabelType, EdgeLabelType> graph) {   // ← CAMBIO: antes "DFS(Graph graph)" → ahora "DFS(Graph<NodeLabelType, EdgeLabelType> graph)"
		this.graph = graph;
		visited = new HashSet<>();
		this.visitSequence = new LinkedList<>();
	}

	public void run(Node<NodeLabelType> node) {   // ← CAMBIO: antes "run(Node node)" → ahora "run(Node<NodeLabelType> node)"
		visited.add(node);
		visitSequence.add(node);
		try {
			Set<Edge<NodeLabelType, EdgeLabelType>> outEdges = graph.getEdgesConnectedTo(node);   // ← CAMBIO: antes "Set<Edge>" → ahora "Set<Edge<NodeLabelType, EdgeLabelType>>"
				for (Edge<NodeLabelType, EdgeLabelType> edge: outEdges) {   // ← CAMBIO: antes "for (Edge edge: ...)" → ahora con tipos
				if (!visited.contains(edge.getTarget())) {
					run(edge.getTarget());
				}
			}
		} catch (NodeNotFoundException e) {
			throw new RuntimeException(e);
		}
	}

	public List<Node<NodeLabelType>> getVisitSequence() {   // ← CAMBIO: antes "List<Node> getVisitSequence()" → ahora "List<Node<NodeLabelType>> getVisitSequence()"
		LinkedList<Node<NodeLabelType>> result = new LinkedList<>();   // ← CAMBIO: antes "LinkedList<Node>" → ahora con <NodeLabelType>
		for (Node<NodeLabelType> node: visitSequence) {   // ← CAMBIO: antes "for (Node node: ...)" → ahora con <NodeLabelType>
			result.add(new Node<>(node));   // ← CAMBIO: antes "new Node(node)" → ahora "new Node<>(node)"
		}
		return result;
	}

}
