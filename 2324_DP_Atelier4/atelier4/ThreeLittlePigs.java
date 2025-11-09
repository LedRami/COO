package atelier4;
/*
 * Inspiration ?
 */

public class ThreeLittlePigs {
	public static void main(String[] args) {		
		House house1 = new WoodenHouse();
		House house2 = new WoodenHouse();
		System.out.println("\nConstruction 1�re maison");
		house1.buildHouse();
		System.out.println("\nConstruction 2�me maison");
		house2.buildHouse();
	}
}
interface House{
	public void buildHouse();
}
 abstract class PigHouse implements House{
	public final void buildHouse(){
		buildRoof();
		buildWalls();
		buildWindows();
		System.out.println("la maison est construite");
	}
	private void buildWindows() {
		System.out.println("Les fen�tres sont en verre");
	}
	protected abstract void buildWalls();
	protected abstract void buildRoof();
}
 class StrawHouse extends PigHouse {
	 protected void buildWalls() {
		System.out.println("les murs sont en paille");
	}
	 protected void buildRoof() {
		System.out.println("le toit est en paille");
	}
}
 class WoodenHouse extends PigHouse {
	 protected void buildWalls() {
		System.out.println("les murs sont en bois");
	}
	protected void buildRoof() {
		System.out.println("le toit est en bois");
	}
}
