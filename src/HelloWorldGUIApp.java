public class HelloWorldGUIApp {
	public static void main(String[] args) {
//		int num1 = 4;
//		int num2 = num1; // Kopie des Werts (4)
//		num2 = 7; // nur num2 ändert sich
//
//		System.out.println("num1 = " + num1); // 4
//		System.out.println("num2 = " + num2); // 7

		// --------- Objektreferenzen ---------
		MyClass obj1 = new MyClass(10);
		MyClass obj2 = obj1; // beide zeigen auf dasselbe Objekt
		obj2.value = 20; // Änderung wirkt auf beide!

		System.out.println("obj1.value = " + obj1.value); // 20
		System.out.println("obj2.value = " + obj2.value); // 20

//        // --------- Unterschiedliche Objekte ---------
//        MyClass obj3 = new MyClass(30);
//        MyClass obj4 = new MyClass(30); // zwei getrennte Objekte
//        obj4.value = 40;
//
//        System.out.println("obj3.value = " + obj3.value); // 30
//        System.out.println("obj4.value = " + obj4.value); // 40
	System.out.println("add method " + add(3, 5));

	}

    public static int add(int a, int b) {
    	int c = 45;
        return a + b + c;
    }
}

class MyClass {
	int value;
	MyClass(int value) {
		this.value = value;
	}
}