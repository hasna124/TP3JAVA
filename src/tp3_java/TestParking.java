package tp3_java;

public class TestParking {

	public static void main(String[] arg) {
		Vehicule[]v= new Vehicule[4];
		v[0]=new Voiture("50","Bmwi3",5);
		v[1]=new Voiture("50","Tesla",4);
		v[2]=new Moto("12987","Kawasaki",true);
		v[3]=new Camion("D1098","Scania",18.0);
		for (int i = 0; i < v.length; i++) {
			v[i].stationner();
			v[i].afficher();
		}
		System.out.println("Les Vehicule de type voiture est:");
		for (int i = 0; i < v.length; i++) {
			 if (v[i] instanceof Voiture ) {
				v[i].afficher();
			}
			
		}
		Vehicule x=new Moto("11C22","Yamaha",true);
		Moto v1 =(Moto)x;
		System.out.println("Downcasting réussi");
	}
}
