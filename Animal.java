public class Animal {

    private String color;
    private String name;
    private int numOfLegs;
    private String sound;
    private boolean landAnimal;
           
    public Animal(){
        color = "brown";
        name = "cat";
        numOfLegs = 4;
        sound = "Mewo";
        landAnimal = true;
    }

        public Animal(String c,  String n, int l, String s, boolean land){
            color = c;
            name = n;
            numOfLegs = l;
            sound = s;
            landAnimal = land;

        }
    
    //getters
    /*getColor returns the color of the Animal 
    postcondition: returns name(string) */

        public String getColor(){
            return color;
        }
     /*getLegs returns the legs of the Animal 
    postcondition: returns numOfLegs(int) */

        public int getLegs(){
            return numOfLegs;
        }
     /*getSound returns the sound of the Animal 
    postcondition: returns sound(string) */

        public String getSound(){
            return sound;
        }
    /*getLandAnimal returns the landAnimal of the Animal 
    postcondition: returns landAnimal(boolean) */
        public boolean landAnimal(){
            return landAnimal;
        }
    
    //setters
    /*
    setColor changes the color of the instance to newColor(String)
    Precondition: newColor(String) 
    */
        public void setColor(String newColor){
            color = newColor;
        }
    /*
    setLegs changes the leg of the instance to newLegs(String)
    Precondition: newLegs(String) 
    */
        public void setLegs(String newLegs){
            le = newLegs;
        }
    /*
    setSound changes the color of the instance to newSound(String)
    Precondition: newSound(String) 
    */
        public void setSound(String newSound){
            sound = newSound;
        } 
    /*
    setLandAnimal changes the color of the instance to newLandAnimal(boolean)
    Precondition: newLandAnimal(bollean) 
    */
        public void setLandAnimal(boolean newLandAnimal){
            landAnimal = newLandAnimal;
        }  
    public void print(){
        System.out.println("The Animal we are searching is" + name);
        System.out.println("The Animal has " + numOfLegs + "legs and is colored " + color);
        System.out.println("Beware of its loud" + sound);
    }
    
}