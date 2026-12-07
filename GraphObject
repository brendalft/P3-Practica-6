package es.ua.dlsi.prog3.p6.graph;

public abstract class GraphObject<LabelType> implements IIdentifiable {   // ← CAMBIO: antes "GraphObject" → ahora "GraphObject<LabelType>"

	protected final int uniqueID;

	protected LabelType label;   // ← CAMBIO: antes "String label" → ahora "LabelType label"

	protected GraphObject(int uniqueID, LabelType label) {   // ← CAMBIO: antes "String label" → ahora "LabelType label"
		super();
		this.uniqueID = uniqueID;
		this.label = label;
	}

	protected GraphObject(GraphObject<LabelType> other) {   // ← CAMBIO: antes "GraphObject other" → ahora "GraphObject<LabelType> other"
		this.uniqueID = other.uniqueID;
		this.label = other.label;
	}

	protected GraphObject(int uniqueID) {
		this(uniqueID, null);
	}

	@Override
	public int getUniqueID() {
		return uniqueID;
	}

	public LabelType getLabel() {   // ← CAMBIO: antes "String getLabel()" → ahora "LabelType getLabel()"
		return label;
	}

	public void setLabel(LabelType label) {   // ← CAMBIO: antes "setLabel(String label)" → ahora "setLabel(LabelType label)"
		this.label = label;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + uniqueID;
		return result;
	}
}
