package es.ua.dlsi.prog3.p6.graph;

public class Node<LabelType> extends GraphObject<LabelType> {   // ← CAMBIO: antes "Node extends GraphObject" → ahora "Node<LabelType> extends GraphObject<LabelType>"

	Node(int id, LabelType label) {   // ← CAMBIO: antes "String label" → ahora "LabelType label"
		super(id, label);
	}

	public Node(Node<LabelType> node) {   // ← CAMBIO: antes "Node node" → ahora "Node<LabelType> node"
		super(node);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Node<?> other = (Node<?>) obj;   // ← CAMBIO: antes "Node other = (Node) obj;" → ahora "Node<?> other = (Node<?>) obj;"
		if (label == null) {
			if (other.label != null)
				return false;
		} else if (!label.equals(other.label))
			return false;
		if (uniqueID != other.uniqueID)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "node " + (label != null ? label : "") + "), ID = " + this.uniqueID;
	}
}
