
public class labpc {
	String languages;
	labpc(String lang){
		languages = lang;
		System.out.println( languages + " programing languages     ");
		
	}
	public static void main(String []args) {
		labpc obj1 = new labpc("c#");
		labpc obj2 = new labpc("c++");
		labpc obj3 = new labpc("c");
	}

}
