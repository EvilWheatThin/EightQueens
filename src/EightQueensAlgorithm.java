import java.util.*;
public class EightQueensAlgorithm {

	public static void main(String[] args) {
		
		int restartCounter=0;
		int stateCounter=0;
		EightQueensState currentState=new EightQueensState();
		
		while(!currentState.isGoal()) {
			int heuristic = currentState.getHeuristic();
			
			System.out.println("Current heuristic: "+ heuristic +"\n"
					+"Current State\n"
					+currentState.toString());
			
			HashMap neighborQueens = currentState.neighboringQueens();
			Set queenSet = neighborQueens.entrySet();
			Iterator i = queenSet.iterator();
			
			int lowerQueenNeighbors=0;
			EightQueensState lowestQueenNeighbors = currentState;
			
			while (i.hasNext()) {
				Map.Entry q = (Map.Entry)i.next();
				if((int)(q.getValue()) < heuristic)
					lowerQueenNeighbors++;
				if(((EightQueensState) q.getKey()).getHeuristic()<lowestQueenNeighbors.getHeuristic())
					lowestQueenNeighbors = (EightQueensState)q.getKey();
			}
			
			System.out.println("Neighbors with lower heuristic: "+ lowerQueenNeighbors);
			
			if (lowerQueenNeighbors == 0) {
				System.out.println("RESTART!");
				currentState = new EightQueensState();
				restartCounter++;
				
			}
			else {
				System.out.println("Generating new current state\n");
				currentState=lowestQueenNeighbors;
				stateCounter++;
			}
		}
	
		
		System.out.println(currentState.toString()+"\n"
				+"Found a Solution\n"
				+"Number of State Changes: "+ stateCounter+"\n"
				+"Restarts: "+ restartCounter);
	}
}
