package logic;

public class UnitCard {

	private String name;
	private int bloodCost;
	private int power;
	private int health;
	private String flavorText;

	// Constructor
	public UnitCard(String name, int bloodCost, int power, int health, String flavorText) {
		setName(name);
		setBloodCost(bloodCost);
		setPower(power);
		setHealth(health);
		this.flavorText = flavorText;
	}

	// Setter methods
	public void setName(String name) {
		if (name == null || name.isBlank()) {
			this.name = "Creature";
		} else {
			this.name = name;
		}
	}

	public void setBloodCost(int bloodCost) {
		if (bloodCost < 0) {
			this.bloodCost = 0;
		} else {
			this.bloodCost = bloodCost;
		}
	}

	public void setPower(int power) {
		if (power < 0) {
			this.power = 0;
		} else {
			this.power = power;
		}
	}

	public void setHealth(int health) {
		if (health < 1) {
			this.health = 1;
		} else {
			this.health = health;
		}
	}

	public void setFlavorText(String flavorText) {
		this.flavorText = flavorText;
	}

	// Getter methods
	public String getName() {
		return name;
	}

	public int getBloodCost() {
		return bloodCost;
	}

	public int getPower() {
		return power;
	}

	public int getHealth() {
		return health;
	}

	public String getFlavorText() {
		return flavorText;
	}

	// equals for UnitCard
	public boolean equals(UnitCard other) {
		if (other == null) return false;
		return this.name.equals(other.name);
	}

	// toString
	@Override
	public String toString() {
		return this.getName() + " (POW: " + this.getPower() + ", HP: " + this.getHealth() + ")";
	}
}


