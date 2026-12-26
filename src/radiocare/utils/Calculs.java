package radiocare.utils;

public class Calculs {
	public static double arrondir(double montant) {
		return Math.round(montant * 1000) / 1000.0;
	}

}
