package pipeline.criticality_subsystem;

import generic.Core;

public class CriticalitySubsystem {
	
	Core containingCore;
	public Graph graph;
	public PredictorTable predictorTable;
	
	public CriticalitySubsystem(Core containingCore)
	{
		this.containingCore = containingCore;
		this.graph = new Graph(containingCore.getCoreConfig().graphModel,
				containingCore.getCoreConfig().windowSize,
				containingCore);
		this.predictorTable = new PredictorTable(containingCore.getCoreConfig().counterModel,
				containingCore.getCoreConfig().numEntriesPredictorTable,
				containingCore.getCoreConfig().counterWidth);
	}

}
