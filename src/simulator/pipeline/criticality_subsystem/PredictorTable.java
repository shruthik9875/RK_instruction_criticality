package pipeline.criticality_subsystem;

public class PredictorTable {

	CounterModel counterModel;
	int table[];
	int numEntries;
	int counterWidth;
	int maxCounterValue;
	
	public PredictorTable(CounterModel counterModel, int numEntries, int counterWidth)
	{
		this.counterModel = counterModel;
		this.numEntries = numEntries;
		this.counterWidth = counterWidth;
		this.maxCounterValue = (int)(Math.pow(2, counterWidth) - 1);
		table = new int[numEntries];
	}
	
	public void train(long PC, boolean increment)
	{
		switch(counterModel)
		{
		case Fields :
		{
			if(increment)
			{
				if(table[(int)PC%numEntries] < maxCounterValue-8)
					table[(int)PC%numEntries]+=8;
				else
					table[(int)PC%numEntries] = maxCounterValue;
			}
			else
			{
				if(table[(int)PC%numEntries] > 0)
					table[(int)PC%numEntries]--;
			}
			break;
		}
		
		case UpDown :
		{
			if(increment)
			{
				if(table[(int)PC%numEntries] < maxCounterValue)
					table[(int)PC%numEntries]++;
			}
			else
			{
				if(table[(int)PC%numEntries] > 0)
					table[(int)PC%numEntries]--;
			}
			break;
		}
		
		case Probabilistic:
		{
			
		}
		}
	}
	
	public int predict(long PC)
	{
		switch(counterModel)
		{
		case Fields:
		{
			if(table[(int)PC%numEntries] > 8)
				return 1;
			else
				return 0;
		}
		
		case UpDown:
		{
			if(table[(int)PC%numEntries] > maxCounterValue/4)
				return 1;
			else
				return 0;
		}
		
		case Probabilistic:
		{
			
		}
		}
		
		return 0;
	}
}
