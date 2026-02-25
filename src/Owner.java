//Roni Tiftikci roti5233

import java.util.ArrayList;
import java.util.Collections;

public class Owner implements Comparable<Owner> {
    private final String name;
    private final ArrayList<Dog> ownedDogs = new ArrayList<>();

    public Owner(String name) {
        this.name = name;
    }

    public String getName() {
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }

    public ArrayList<Dog> getDogs() {
        ArrayList<Dog> copyOfList = new ArrayList<>(ownedDogs);
        Collections.sort(copyOfList, new DogNameComparator());
        return copyOfList;
    }

    public boolean addDog(Dog dogToAdd) {
        if (dogToAdd == null)
            return false;
        if (dogToAdd.getOwner() == null) {
            if (!ownedDogs.contains(dogToAdd)) {
                ownedDogs.add(dogToAdd);
                dogToAdd.setOwner(this);
                return true;
            }
        }
        return false;
    }

    public boolean removeDog(Dog dogToRemove) {
        if (ownedDogs.remove(dogToRemove)) {
            dogToRemove.setOwner(null);
            return true;
        }
        return false;
    }

    public int compareTo(Owner other) {
        int firstLetterComparison = Character.compare(this.getName().charAt(0), other.getName().charAt(0));
        if (firstLetterComparison != 0) {
            return firstLetterComparison;
        } else {
            return Integer.compare(this.getName().length(), other.getName().length());
        }
    }

    public String toString() {
        if (!ownedDogs.isEmpty()) {
            String dogsOfOwner = this.getName();
            for (Dog element : ownedDogs) {
                dogsOfOwner += ", " + element.getName();
            }
            return dogsOfOwner;
        }
        return this.getName();
    }
}
