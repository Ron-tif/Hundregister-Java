//Roni Tiftikci roti5233

public class Dog {
    private static final double DACHSHUND_TAIL_LENGTH = 3.7;
    private static final int TAIL_LENGTH_DENOMINATOR = 10;
    private final String name;
    private final String breed;
    private final int weight;
    private int age;
    private Owner owner;

    public Dog(String name, String breed, int age, int weight){
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.weight = weight;

    }

    public String getName(){
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
    public String getBreed(){
        return breed.substring(0, 1).toUpperCase() + breed.substring(1).toLowerCase();
    }
    public int getAge(){
        return age;
    }

    public int getWeight(){
        return weight;
    }
    public double getTailLength(){
        if (getBreed().equals("Tax") || getBreed().equals("Dachshund")){
            return DACHSHUND_TAIL_LENGTH;
        }
        return (double)age * ((double) weight / (double) TAIL_LENGTH_DENOMINATOR);

    }
    public boolean setOwner(Owner newOwner){
        //Ifall man vill lägga till en ägare
        if (newOwner != null && owner == null){
            newOwner.addDog(Dog.this);
            owner = newOwner;
            return true;
        } else if (newOwner == null && owner != null) {
            //Ifall man vill ta bort ägare
            for (Dog element : owner.getDogs()) {
                if (element.equals(Dog.this))
                    owner.removeDog(element);
            }
            owner = null;
            return true;
        }
        return false;
    }
    public void increaseAge(int newAge) {
        if (newAge > 0){
            if (age + newAge > 0)
                age += newAge;
        }
    }
    public Owner getOwner(){
        return owner;
    }
    public String toString(){
        if (owner != null)
            return "namn="+this.getName()+"  "+"ras="+ breed +"  "+"ålder="+age+"  "+"vikt="+ weight +"  "+"svans="+String.format("%.2f", getTailLength())+"  "+"ägare="+owner.toString();
        return "name="+this.getName()+"  "+"ras="+ breed +"  "+"ålder="+age+"  "+"vikt="+ weight +"  "+"svans="+String.format("%.2f", getTailLength());
    }

}
