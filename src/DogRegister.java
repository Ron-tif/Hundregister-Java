//  Roni Tiftikci roti5233

import java.util.ArrayList;

public class DogRegister {

    private final InputReader reader = new InputReader();
    private final OwnerCollection ownerCollection = new OwnerCollection();
    private final DogCollection dogCollection = new DogCollection();

    private void registerNewOwner(){
        String name;
        name = reader.readString("Enter owner name");
        while (name.trim().isEmpty()){
            System.out.println("Error: A blank string is not allowed, try again");
            name = reader.readString("Enter owner name");
        }
        name = normalizeName(name);
        if (!ownerCollection.containsOwner(name)) {
            ownerCollection.addOwner(new Owner(name));
            System.out.println("The owner "+name+" has been added to the register");
        } else {
            System.out.println("Error: The owner "+name+" already exists");
        }
    }
    private void removeOwner(){
        if (ownerCollection.getOwners().isEmpty()){
            System.out.println("Error: No owners in register");
            return;
        }
        String name;
        name = reader.readString("Enter owner name");
        name = normalizeName(name);
        if (!ownerCollection.containsOwner(name)){
            System.out.println("Error: The owner " + name + " doesn't exist");
            return;
        }
        if (!ownerCollection.getOwner(name).getDogs().isEmpty()) {
            for (Dog element : ownerCollection.getOwner(name).getDogs()) {
                element.setOwner(null);
                dogCollection.removeDog(element);
            }
        }
        ownerCollection.removeOwner(name);
        System.out.println("The owner "+name+" has been removed from the register");
    }
    private void listOwners() {
        if (ownerCollection.getOwners().isEmpty()) {
            System.out.println("Error: No owners in register");
            return;
        }
        String nameAndDogs;
        for (Owner element : ownerCollection.getOwners()) {
            nameAndDogs = "namn=" + element.getName();
            if (!element.getDogs().isEmpty()) {
                nameAndDogs += " dogs=";
                for (Dog dogElement : element.getDogs()) {
                    nameAndDogs += dogElement.getName()+", ";
                }
            }
            System.out.println(nameAndDogs);
        }

    }

    private void registerNewDog(){
        String name;
        name = reader.readString("Enter dog name");

        if (dogCollection.containsDog(name)){
            System.out.println("Error: The dog "+ name +" already exists");
            return;
        }
        while (name.trim().isEmpty() || name.isEmpty()){
            System.out.println("Error: A blank string is not allowed, try again");
            name = reader.readString("Enter dog name");
        }
        name = normalizeName(name);
        String breed = reader.readString("Enter dog breed");
        while (breed.trim().isEmpty()){
            System.out.println("Error: A blank string is not allowed, try again");
            breed = reader.readString("Enter dog breed");
        }
        int age = reader.readInt("Enter dog age");
        int weight = reader.readInt("Enter dog weight");
        dogCollection.addDog(new Dog(name, breed, age, weight));
        System.out.println(dogCollection.getDog(name));
        System.out.println("The dog " + name + " has been added to the register");
    }
    private void removeDog(){
        if (dogCollection.getDogs().isEmpty()){
            System.out.println("Error: No dogs in register");
            return;
        }
        String name;
        name = reader.readString("Enter dog name");
        name = normalizeName(name);
        if (!dogCollection.containsDog(name)){
            System.out.println("Error: The dog " + name + " doesn't exist");
            return;
        }
        dogCollection.getDog(name).setOwner(null);
        dogCollection.removeDog(name);
        System.out.println("The dog " +name+ " has been removed from the register");
    }
    private void listDogs(){
        if (dogCollection.getDogs().isEmpty()){
            System.out.println("Error: No dogs in register");
            return;
        }
        double tailLength;
        DogTailComparator tailComparator = new DogTailComparator();
        tailLength = reader.readDouble("Enter minimum tail length");
        ArrayList<Dog> dogArrayList = dogCollection.getDogsBasedOnTailLength(tailLength);
        DogSorter.sortDogs(tailComparator, dogArrayList);
        for (Dog element : dogArrayList){
            System.out.println(element.toString());
        }
    }

    private boolean ownersOrDogsUnavailable() {
        if (ownerCollection.getOwners().isEmpty()) {
            System.out.println("Error: No owners in register");
            return true;
        } else if (dogCollection.getDogs().isEmpty()) {
            System.out.println("Error: No dogs in register");
            return true;
        }
        return false;
    }

    private void giveDogToOwner(){
        if (ownersOrDogsUnavailable()){
            return;
        }
        String dogName;
        String ownerName;
        dogName = reader.readString("Enter dog name");
        dogName = normalizeName(dogName);
        if (!dogCollection.containsDog(dogName)){
            System.out.println("Error: The dog "+ dogName +" doesn't exist");
            return;
        } else if (dogCollection.getDog(dogName).getOwner() != null){
            System.out.println("Error: The dog "+ dogName +" already has an owner");
            return;
        }
        ownerName = reader.readString("Enter owner name");
        ownerName = normalizeName(ownerName);
        if (!ownerCollection.containsOwner(ownerName)){
            System.out.println("Error: The owner "+ ownerName +" doesn't exist");
            return;
        }
        dogCollection.getDog(dogName).setOwner(ownerCollection.getOwner(ownerName));
        System.out.println("The dog "+ dogName +" is now owned by "+ ownerName);
    }
    private void removeDogFromOwner(){
        if (ownersOrDogsUnavailable()){
            return;
        }
        String name;
        name = reader.readString("Enter dog name");
        name = normalizeName(name);
        if (!dogCollection.containsDog(name)){
            System.out.println("Error: The dog "+ name +" doesn't exist");
            return;
        }
        dogCollection.getDog(name).setOwner(null);
        System.out.println("The dog "+ name +" now has no owner");

    }
    private void increaseAge(){
        if (dogCollection.getDogs().isEmpty()){
            System.out.println("Error: No dogs in register");
            return;
        }
        String name;
        name = reader.readString("Enter dog name");
        if (!dogCollection.containsDog(name)){
            System.out.println("Error: The dog "+ name +" doesn't exist");
            return;
        }
        int increaseAgeBy = 1;
        dogCollection.getDog(name).increaseAge(increaseAgeBy);
        System.out.println("The dog "+name+" is now one year older");
    }
    private String normalizeName(String name){
        name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        return name;
    }

    private void runCommandLoop(){

        String command;
        System.out.println("Welcome to the dog register!");
        System.out.println("The following commands are available:");
        System.out.println("* Register new owner\n* Register new dog\n* Remove owner\n* Remove dog\n* List owner\n* List dogs\n* Give dog to owner\n* Remove dog from owner\n* Increase age");
        System.out.println();
        do {
            command = reader.readString("Enter command");
            switch (command.toUpperCase().trim()){
                case "REGISTER NEW OWNER":
                    registerNewOwner();
                    break;
                case "REGISTER NEW DOG":
                    registerNewDog();
                    break;
                case "REMOVE OWNER":
                    removeOwner();
                    break;
                case "REMOVE DOG":
                    removeDog();
                    break;
                case "LIST OWNERS":
                    listOwners();
                    break;
                case "LIST DOGS":
                    listDogs();
                    break;
                case "GIVE DOG TO OWNER":
                    giveDogToOwner();
                    break;
                case "REMOVE DOG FROM OWNER":
                    removeDogFromOwner();
                    break;
                case "INCREASE AGE":
                    increaseAge();
                    break;
                case "EXIT":
                    break;
                default:
                    System.out.println("Error: Felaktigt kommando");
            }
        } while (!command.equalsIgnoreCase("exit"));
        System.out.println("Avslutar");

    }
    private void start(){
        runCommandLoop();
    }


    public static void main(String[] args) {
        new DogRegister().start();


    }
}
