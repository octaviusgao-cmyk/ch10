public class Duration {
	private int hours;
	private int seconds;
	private int minutes;
	private int minutesremaining;
	private int hoursremaining;
	
	public Duration (int totalSeconds) {
		minutes = totalSeconds/60;
		minutesremaining = totalSeconds % 60;
		hours = minutesremaining/60;
		hoursremaining = minutesremaining%60;
		seconds = hoursremaining%60;
		
	}
	
	public Duration(int hours, int minutes, int seconds) {
		this.seconds = seconds%60;
		this.minutes = minutes%60 + seconds/60;
		this.hours = hours + minutes/60; 
	}
	
	public int getHours() {
		return hours;
	}
	
	public int getMinutes() {
		return minutes;
	}
	
	public int getSeconds() {
		return seconds;
	}
	
	public int getTotalSeconds() {
		return hours*3600 + minutes*60 + seconds;
	}
	
	public Duration add(Duration other) {
		int n = this.minutes + other.minutes;
		int d = this.seconds + other.seconds;
		int a = this.hours + other.hours;
		Duration t = new Duration(a, n, d);
		return t;
	}
	
	private void normalize() {
		this.seconds = seconds/60;
		this.minutes = minutes%60 + seconds/60;
		this.hours = hours + minutes/60; 
		}
	
	public void increment(int secs){
		this.seconds += secs;
		this.hours = hours + minutes/60;
		this.minutes = minutes%60 + seconds/60;
		this.seconds = seconds%60;
		
}
	
	public boolean equals(Duration other) {
		if (this.getTotalSeconds() == other.getTotalSeconds()) {
			return true;
		}
		return false;
	}
	
	public String toString() {
		return String.format("%02d:%02d:%02d", hours, minutes, seconds); 
	}
}
