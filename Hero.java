public class Hero {
	private String name;
	private int power;
	private int Hp;
	private int herocount;
	
	public Hero(String name, int maxHp, int power) {
		Hp = maxHp;
		herocount++;
		this.name = name;
		this.power = power;
	}
	
	public String getName() {
		return name;
	}
	
	public int getPower() {
		return power;
	}
	
	public int getHp() {
		return Hp;
	}
	
	public static int getHeroCount() {
		return herocount;
	}
	
	public boolean isDefeated() {
		if (maxHp == 0) {
			return true;
		}
		return false;
	}
	
	public void takeDamage(int amount) {
		if (Hp - amount >= 0) {
			Hp = Hp - amount;
		} else {
			Hp = 0;
		} 
	}
	
	public void heal(int amount) {
		if (Hp == 0) {
			Hp = 0;
		}
		if (Hp + amount <= maxHp) {
			Hp += amount;
		} else if (Hp + amount > maxHp) {
			Hp = maxHp;
		}
	}
	
	public boolean attack(Hero target) {
		if (this.getName().equals(target.getName())) {
			return false;
		} else if (this.getHp == 0) {
			return false;
		}
		target.getHp -= power;
		return true;
	}
	
}
