import java.util.*;
public class EightQueensState {
	
private int boardSize;
private int board[][];
private int heuristic;

public EightQueensState() {
	
	this.boardSize=8;
	board = new int[boardSize][boardSize];
	
	populateRandomBoard();
	
	this.heuristic = checkHeuristic();
}

public int[][] getBoard(){
	return board;
}

public int getHeuristic() {
	return heuristic;
}

private void populateRandomBoard() {
	
	for (int i=0; i<boardSize;i++) {
		for(int j=0; j<boardSize;j++) {
			board[i][j]=0;
		}
	}
	
	for (int i=0;i<boardSize;i++) {
		int randomRow = (int)(Math.random()*boardSize);
		board[randomRow][i]=1;
	}
}

public void changeQueenPosition(int beginRow, int beginColumn, int endRow, int endColumn) {
	
	if (board[beginRow][beginColumn]==1) {
		
		board[beginRow][beginColumn]=0;
		board[endRow][endColumn]=1;
		
	}
	heuristic = checkHeuristic();
}

private int checkHeuristic() {
	
	int queenConflicts = 0;
	
	for (int i=0;i<boardSize;i++) {
		for (int j=0;j<boardSize;j++) {
			if(board[i][j]==1) {
				
			queenConflicts += horizontalConflicts(i,j);
			queenConflicts += verticalConflicts(i,j);
			queenConflicts += diagonalConflicts(i,j);
			}
		}
	}
	return queenConflicts/2;
}

private int horizontalConflicts(int r, int c) {
	
	int queenConflicts =0;
	
	for (int i=0;i<boardSize;i++) {
		if(i==c)
			continue;
		if(board[r][i]==1)
			queenConflicts++;
	}
	return queenConflicts;
}

private int verticalConflicts(int r, int c) {
	
	int queenConflicts=0;
	
	for (int i=0;i<boardSize;i++) {
		if(i==r)
			continue;
		if(board[i][c]==1)
			queenConflicts++;
	}
	return queenConflicts;
}

private int diagonalConflicts(int r, int c) {
	
	int queenConflicts=0;
	
	for (int i =r+1, j=c+1;i<boardSize && j<boardSize;i++,j++) {
		if(board[i][j]==1)
			queenConflicts++;
	}
	for (int i =r-1, j=c-1;i>=0 && j>=0;i--,j--) {
		if(board[i][j]==1)
			queenConflicts++;
	}
	for (int i =r-1, j=c+1;i>=0 && j<boardSize;i--,j++) {
		if(board[i][j]==1)
			queenConflicts++;
	}
	for (int i =r+1, j=c-1;i<boardSize && j>=0;i++,j--) {
		if(board[i][j]==1)
			queenConflicts++;
	}
	
	return queenConflicts;
}

public boolean isGoal() {
	if (heuristic==0)
		return true;
	else
		return false;
}

public String toString() {
	
	String strBoard="";
	
	for (int i=0;i<boardSize;i++) {
		for(int j=0;j<boardSize;j++) {
			strBoard += board[i][j]+" ";
		}
		strBoard +="\n";
	}
	return strBoard.substring(0, strBoard.length()-2);
}

public HashMap neighboringQueens() {
	
	HashMap queenNeighbors=new HashMap();
	
	for (int i=0;i<boardSize;i++) {
		for (int j=0;j<boardSize;j++) {
			
			if(board[i][j]==1) {
				
				for (int k=0; k<boardSize;k++) {
					if(k==i)
						continue;
					
					EightQueensState queen=new EightQueensState();
				
					queen.changeQueenPosition(i, j, k, j);
					queenNeighbors.put(queen, queen.getHeuristic());
				}
			}
		}
	}
	return queenNeighbors;
}

}
