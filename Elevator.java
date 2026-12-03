public class Elevator {
	private int Floorstravelled;
	private int CurrentFloor;
	private int TopFloor;
	
	public Elevator(int topFloor) {
		TopFloor = topFloor;
		CurrentFloor = 1;
		Floorstravelled = 0;
	}
	
	public int getCurrentFloor() {
		return CurrentFloor;
	}
	
	public int getFloorsTravelled() {
		return Floorstravelled;
	}
	
	public boolean goTo(int floor) {
		if (floor >= 1 && floor <= TopFloor && floor != CurrentFloor) {
			
			Floorstravelled += Math.abs(CurrentFloor - floor);
			CurrentFloor = floor;
			return true;
		} else {
			return false;
		}
	}
	
	public String toString() {
		return "Floor " + CurrentFloor + " of " + TopFloor;
	}
}
