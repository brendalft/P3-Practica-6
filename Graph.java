package es.ua.dlsi.prog3.p6.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph<NodeLabelType, EdgeLabelType> {   // ← CAMBIO: antes "Graph" → ahora "Graph<NodeLabelType, EdgeLabelType>"
	private Set<Node<NodeLabelType>> nodes;   // ← CAMBIO: antes "Set<Node>" → ahora "Set<Node<NodeLabelType>>"

	private Map<Node<NodeLabelType>, Set<Edge<NodeLabelType, EdgeLabelType>>> edges;   // ← CAMBIO: antes "Map<Node, Set<Edge>>" → ahora "Map<Node<NodeLabelType>, Set<Edge<NodeLabelType, EdgeLabelType>>>"

	public Graph() {
		this.nodes = new HashSet<>();
		this.edges = new HashMap<>();
	}

	public Node<NodeLabelType> addNode(NodeLabelType nodeLabel) {   // ← CAMBIO: antes "Node addNode(String nodeLabel)" → ahora "Node<NodeLabelType> addNode(NodeLabelType nodeLabel)"
		Node<NodeLabelType> node = new Node<>(IDGenerator.getInstance().getNextID(), nodeLabel);   // ← CAMBIO: antes "Node node = new Node(...)" → ahora "Node<NodeLabelType> node = new Node<>(...)"
		nodes.add(node);
		edges.put(node, new HashSet<>());
		return node;
	}

	public Edge<NodeLabelType, EdgeLabelType> addEdge(Node<NodeLabelType> source, EdgeLabelType edgeLabel, Node<NodeLabelType> target) throws NodeNotFoundException {   // ← CAMBIO: antes "Edge addEdge(Node source, String edgeLabel, Node target)" → ahora con <NodeLabelType> y EdgeLabelType
		if (!this.edges.containsKey(source)) {
			throw new NodeNotFoundException(source);
		}

		if (!this.nodes.contains(target)) {
			throw new NodeNotFoundException(target);
		}

		Edge<NodeLabelType, EdgeLabelType> edge = new Edge<>(IDGenerator.getInstance().getNextID(), source, edgeLabel, target);   // ← CAMBIO: antes "Edge edge = new Edge(...)" → ahora "Edge<NodeLabelType, EdgeLabelType> edge = new Edge<>(...)"
		Set<Edge<NodeLabelType, EdgeLabelType>> nodeOutEdges = this.edges.get(source);   // ← CAMBIO: antes "Set<Edge>" → ahora "Set<Edge<NodeLabelType, EdgeLabelType>>"
		nodeOutEdges.add(edge);
		return edge;
	}

	public Edge<NodeLabelType, EdgeLabelType> addEdge(Node<NodeLabelType> source, Node<NodeLabelType> target) throws NodeNotFoundException{   // ← CAMBIO: antes "Edge addEdge(Node source, Node target)" → ahora con tipos genéricos
		return addEdge(source, null, target);
	}

	public Set<Node<NodeLabelType>> getNodes() {   // ← CAMBIO: antes "Set<Node> getNodes()" → ahora "Set<Node<NodeLabelType>> getNodes()"
		HashSet<Node<NodeLabelType>> result = new HashSet<>();   // ← CAMBIO: antes "HashSet<Node>" → ahora "HashSet<Node<NodeLabelType>>"
		for (Node<NodeLabelType> node: nodes) {   // ← CAMBIO: antes "for (Node node: nodes)" → ahora "for (Node<NodeLabelType> node: nodes)"
			result.add(new Node<>(node));   // ← CAMBIO: antes "new Node(node)" → ahora "new Node<>(node)"
		}
		return result;
	}

	public Set<Edge<NodeLabelType, EdgeLabelType>> getEdges() {   // ← CAMBIO: antes "Set<Edge> getEdges()" → ahora "Set<Edge<NodeLabelType, EdgeLabelType>> getEdges()"
		HashSet<Edge<NodeLabelType, EdgeLabelType>> result = new HashSet<>();   // ← CAMBIO: antes "HashSet<Edge>" → ahora "HashSet<Edge<NodeLabelType, EdgeLabelType>>"
		for (Set<Edge<NodeLabelType, EdgeLabelType>> nodeEdges: edges.values()) {
			result.addAll(deepCopy(nodeEdges));
		}
		return result;
	}

	private Set<Edge<NodeLabelType, EdgeLabelType>> deepCopy(Set<Edge<NodeLabelType, EdgeLabelType>> set) {   // ← CAMBIO: antes "Set<Edge> deepCopy(Set<Edge> set)" → ahora con <NodeLabelType, EdgeLabelType>
		HashSet<Edge<NodeLabelType, EdgeLabelType>> result = new HashSet<>();
		for (Edge<NodeLabelType, EdgeLabelType> edge: set) {   // ← CAMBIO: antes "for (Edge edge: set)" → ahora con tipos
			result.add(new Edge<>(edge));   // ← CAMBIO: antes "new Edge(edge)" → ahora "new Edge<>(edge)"
		}
		return result;
	}

	public Set<Edge<NodeLabelType, EdgeLabelType>> getEdgesConnectedTo(Node<NodeLabelType> node) throws NodeNotFoundException {   // ← CAMBIO: antes "Set<Edge> getEdgesConnectedTo(Node node)" → ahora con tipos genéricos
		if (!nodes.contains(node)) {
			throw new NodeNotFoundException(node);
		}
		HashSet<Edge<NodeLabelType, EdgeLabelType>> result = new HashSet<>();
		Set<Edge<NodeLabelType, EdgeLabelType>> allEdges = this.getEdges();   // ← CAMBIO: antes "Set<Edge> allEdges" → ahora con tipos
		for (Edge<NodeLabelType, EdgeLabelType> edge: allEdges) {   // ← CAMBIO: antes "for (Edge edge: allEdges)" → ahora con tipos
			if (edge.getSource().getUniqueID() == node.getUniqueID()
					|| edge.getTarget().getUniqueID() == node.getUniqueID()) {
				result.add(new Edge<>(edge));
			}
		}
		return result;
	}

	public Set<Edge<NodeLabelType, EdgeLabelType>> getOutEdges(Node<NodeLabelType> node) throws NodeNotFoundException {   // ← CAMBIO: antes "Set<Edge> getOutEdges(Node node)" → ahora con tipos genéricos
		if (!edges.containsKey(node)) {
			throw new NodeNotFoundException(node);
		}

		return deepCopy(edges.get(node));
	}

	public int getSize() {
		return nodes.size();
	}

	public boolean contains(Node<NodeLabelType> fromNode) {   // ← CAMBIO: antes "contains(Node fromNode)" → ahora "contains(Node<NodeLabelType> fromNode)"
		return nodes.contains(fromNode);
	}

	public boolean hasEdges() {
		return !edges.isEmpty();
	}

}
