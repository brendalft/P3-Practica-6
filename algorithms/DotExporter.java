package es.ua.dlsi.prog3.p6.algorithms;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

import es.ua.dlsi.prog3.p6.graph.Edge;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.IIdentifiable;
import es.ua.dlsi.prog3.p6.graph.Node;

class DotExporter<NodeLabelType, EdgeLabelType> {   // ← CAMBIO: antes "DotExporter" → ahora "DotExporter<NodeLabelType, EdgeLabelType>"
	private static final String EMPTY_STRING = "";

	private String generateDotID(IIdentifiable uniqueID) {
		return "s" + uniqueID.getUniqueID();
	}

	private String escapeLabel(String label) {
		if (label == null) {
			return EMPTY_STRING;
		} else {
			return label.replaceAll("\"","\\\"");
		}
	}

    private void printNodes(PrintStream os, Graph<NodeLabelType, EdgeLabelType> graph) {   // ← CAMBIO: antes "Graph graph" → ahora "Graph<NodeLabelType, EdgeLabelType> graph"
    	for (Node<NodeLabelType> node: graph.getNodes()) {   // ← CAMBIO: antes "for (Node node: ...)" → ahora "Node<NodeLabelType>"
    		if (node.getLabel() == null) {
    			os.println(generateDotID(node) + "[shape=circle];");
    		} else {
    			String escapedLabel = escapeLabel(node.getLabel().toString());
    			os.println(generateDotID(node) + "[label=\"" +escapedLabel + "\", shape=circle];");
    		}
    	}
    }

    private void printEdges(PrintStream os, Graph<NodeLabelType, EdgeLabelType> graph) {   // ← CAMBIO: antes "Graph graph" → ahora "Graph<NodeLabelType, EdgeLabelType> graph"
    	for (Edge<NodeLabelType, EdgeLabelType> edge: graph.getEdges()) {   // ← CAMBIO: antes "for (Edge edge: ...)" → ahora con tipos
    		String label = EMPTY_STRING;
    		if (edge.getLabel() != null) {
    			String escapedEdgeLabel = escapeLabel(edge.getLabel().toString());
    			label = "[label=\"" + escapedEdgeLabel + "\"]";
    		}
    		os.println(generateDotID(edge.getSource())
    				+ "->"
    				+ generateDotID(edge.getTarget())
    				+ label);
    	}
    }

    public void export(File file, Graph<NodeLabelType, EdgeLabelType> graph) throws FileNotFoundException {   // ← CAMBIO: antes "Graph graph" → ahora "Graph<NodeLabelType, EdgeLabelType> graph"
        PrintStream os = new PrintStream(new FileOutputStream(file));
        os.println("digraph prog3 {");

        printNodes(os, graph);
        printEdges(os, graph);
        os.println("}");

        if (os != null) {
            os.close();
        }
    }
}
