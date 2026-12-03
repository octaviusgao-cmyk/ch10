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
		this.seconds = seconds/60;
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
	
	public int totalSeconds() {
		return hours*3600 + minutes*60 + seconds;
	}
	
	public Duration add(Duration other) {
		int n = this.minutes + other.minutes;
		int d = this.seconds + other.seconds;
		int a = this.hours + other.hours;
		Duration t = new Duration(a, n, d);
		return t;
	}
}
