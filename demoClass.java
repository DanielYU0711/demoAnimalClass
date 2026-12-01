public class demoClass{
    public static void main(String[] args){
        Animal daniel = new Animal("orange", "tiger",4,"roar",true);
        Animal simon = new Animal("green","snake",0,"hisssss",true);

        daniel.print();
        System.out.println();
        simon.print();

        Animal anna = new Animal();
        anna.print();

        System.out.println();
        System.out.println(daniel);

    }//main
}//class