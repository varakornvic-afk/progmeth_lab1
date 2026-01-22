package logic;

public class CardCounter {

	private UnitCard card;
	private int count;

	// ===== เพิ่ม Constructor =====
	public CardCounter(UnitCard card, int count) {
		this.card = card;
		setCount(count);
	}

	// ===== เพิ่ม setter =====
	public void setCount(int count) {
		if (count < 0) {
			this.count = 0;
		} else {
			this.count = count;
		}
	}

	// ===== เพิ่ม getter =====
	public UnitCard getCard() {
		return card;
	}

	public int getCount() {
		return count;
	}

	// ===== ของเดิม (ไม่แก้) =====
	public String toString() {
		return  this.getCard() + " x " + this.getCount();
	}
}
