package es.ua.dlsi.prog3.p6.algorithms;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

public class Algorithms {
	public static <NodeLabelType, EdgeLabelType> List<Node<NodeLabelType>> dfs(Graph<NodeLabelType, EdgeLabelType> graph, Node<NodeLabelType> fromNode) {   // ← CAMBIO: antes "List<Node> dfs(Graph graph, Node fromNode)" → ahora método genérico <NodeLabelType, EdgeLabelType> (la clase NO se parametriza)
		DFS<NodeLabelType, EdgeLabelType> dfs = new DFS<>(graph);   // ← CAMBIO: antes "DFS dfs = new DFS(graph)" → ahora "DFS<NodeLabelType, EdgeLabelType> dfs = new DFS<>(graph)"
		dfs.run(fromNode);
		return dfs.getVisitSequence();
	}

	public static <NodeLabelType, EdgeLabelType extends Comparable<EdgeLabelType>> EdgeLabelType shortestPathCost(Graph<NodeLabelType, EdgeLabelType> graph, Node<NodeLabelType> fromNode, Node<NodeLabelType> toNode, ICostOperators<EdgeLabelType> costOperators) throws NodeNotFoundException, GraphAlgorithmException {   // ← CAMBIO: antes "int shortestPathCost(Graph, Node, Node)" → ahora devuelve EdgeLabelType, EdgeLabelType extends Comparable<EdgeLabelType> y un 4º argumento ICostOperators<EdgeLabelType>
		DijkstraShortestPath<NodeLabelType, EdgeLabelType> dijkstraShortestPath = new DijkstraShortestPath<>(graph, costOperators);   // ← CAMBIO: antes "new DijkstraShortestPath(graph)" → ahora "new DijkstraShortestPath<>(graph, costOperators)"
		dijkstraShortestPath.compute(fromNode);
		if (!graph.contains(toNode)) {
			throw new NodeNotFoundException(toNode);
		}

		EdgeLabelType distance = dijkstraShortestPath.getComputedDistances().get(toNode);   // ← CAMBIO: antes "Integer distance" → ahora "EdgeLabelType distance"
		if (distance == null) {
			throw new GraphAlgorithmException("Cannot find a distance to the target node " + toNode);
		}

		return distance;
	}

	public static <NodeLabelType, EdgeLabelType> void exportDot(File file, Graph<NodeLabelType, EdgeLabelType> graph) throws FileNotFoundException {   // ← CAMBIO: antes "exportDot(File file, Graph graph)" → ahora método genérico <NodeLabelType, EdgeLabelType>
		DotExporter<NodeLabelType, EdgeLabelType> dotExporter = new DotExporter<>();   // ← CAMBIO: antes "DotExporter dotExporter = new DotExporter()" → ahora con <...> y "new DotExporter<>()"
		dotExporter.export(file, graph);
	}
}
