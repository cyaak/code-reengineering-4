package id.ac.binus.solutions.satu;

public abstract class Lingkaran {
	private int jarijari;
	
	public int getJarijari() {
		return jarijari;
	}
	
	public void setJarijari(int jarijari) {
		this.jarijari = jarijari;
	}
	
	public abstract int kuadrat();
	
	public int hitungLuas() {
		return (22/7)*kuadrat();
	}
}
