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
			CurrentFloor = floor;
			Floorstravelled += Math.abs(CurrentFloor - floor);
			return true;
		} else {
			return false;
		}
	}
	
	public String toString() {
		return "Floor " + CurrentFloor + " of " + TopFloor;
	}
}
