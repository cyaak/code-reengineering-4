package id.ac.binus.problems.satu;

/* Smell code: Duplicate Abstraction
 * Reason: Persegi dan Lingkaran memiliki code yang hampir sama dan Persegi bingung mengambil turunan dari Lingkaran atau HitungLuas
 * Solution: Persegi mewarisi dari HitungLuas aja, delete "extends Lingkaran"
 */

public class Persegi extends Lingkaran implements HitungLuas {

	@Override
	public int kuadrat() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int hitungLuas() {
		// TODO Auto-generated method stub
		return super.hitungLuas();
	}

}
