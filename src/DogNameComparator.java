//Roni Tiftikci roti5233

import java.util.Comparator;

public class DogNameComparator implements Comparator<Dog> {
    public int compare(Dog firstDog, Dog secondDog) {
        if (firstDog.getName().compareTo(secondDog.getName()) == 0) {
            return 0;
        } else {
            return firstDog.getName().compareTo(secondDog.getName());
        }
    }
}