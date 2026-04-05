// no argument consrector
public class labmain {
private String name ;
//private main()
labmain(){
	System.out.println("Constrecter call");
	name = "java";
	
}
public static void main(String[]args) {
	labmain obj = new labmain();
	System.out.println("The name is " + obj.name);
	
}
}
