//Roni Tiftikci roti5233

import java.util.ArrayList;
import java.util.Comparator;

public class DogCollection {
    private final ArrayList<Dog> dogsAsList = new ArrayList<>();
    private int index;

    public boolean addDog(Dog dogToAdd) {
        if (!containsDog(dogToAdd) && !containsDog(dogToAdd.getName())) {
            dogsAsList.add(dogToAdd);
            return true;
        }
        return false;
    }

    public boolean removeDog(String name) {
        if (containsDog(name)) {
            Dog dogToRemove = dogsAsList.get(index);
            if (dogToRemove.getOwner() == null) {
                dogsAsList.remove(index);
                return true;
            }
        }
        return false;
    }


    public boolean removeDog(Dog dogToRemove) {
        if (containsDog(dogToRemove) && dogToRemove.getOwner() == null) {
            dogsAsList.remove(dogToRemove);
            return true;
        }
        return false;
    }

    public boolean containsDog(String name) {
        for (Dog element : dogsAsList) {
            if (name.equals(element.getName())) {
                index = dogsAsList.indexOf(element);
                return true;
            }
        }
        return false;
    }

    public boolean containsDog(Dog dog) {
        if (dogsAsList.contains(dog)){
            return true;
        }
        return false;
    }
    public Dog getDog(String name) {
        if (containsDog(name)) {
            return dogsAsList.get(index);
        }
        return null;
    }

    public ArrayList<Dog> getDogs() {
        ArrayList<Dog> sortedDogs = new ArrayList<>(dogsAsList);
        DogSorter.sortDogs(Comparator.comparing(Dog::getName), sortedDogs);
        return sortedDogs;
    }

    public ArrayList<Dog> getDogsBasedOnTailLength(double tailLength) {
        ArrayList<Dog> dogsWithOkTailLength = new ArrayList<>();
        for (Dog element : dogsAsList) {
            if (element.getTailLength() >= tailLength) {
                dogsWithOkTailLength.add(element);
            }
        }
        DogSorter.sortDogs(Comparator
                .comparing(Dog::getTailLength)
                .thenComparing(Dog::getName), dogsWithOkTailLength);
        return dogsWithOkTailLength;
    }
}
