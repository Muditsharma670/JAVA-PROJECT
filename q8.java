class q8 {
    String language;

    
    q8() {
        this.language = "No Language Selected";
        System.out.println("The language is " + language);
    }

   
    q8(String l) {
        this.language = l;
        System.out.println("The language is " + language);
    }

    public static void main(String[] args) {
        System.out.println("ER BY mudit sharma  24EARCS096");

      
        q8 obj1 = new q8("Java");

       
        q8 obj2 = new q8();
    }
}