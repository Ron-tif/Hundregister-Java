//Roni Tiftikci roti5233

import java.util.ArrayList;
import java.util.Comparator;

public class DogSorter {

    private static int nextDog(Comparator<Dog> comparator, ArrayList<Dog> dogs, int startIndex) {
        Dog currentMin = dogs.get(startIndex);
        int currentMinIndex = startIndex;

        for (int j = startIndex; j < dogs.size(); j++) {
            int comparatorOutput = comparator.compare(currentMin, dogs.get(j));
            if (comparatorOutput > 0) {
                currentMin = dogs.get(j);
                currentMinIndex = j;
            }
        }

        return currentMinIndex;
    }

    private static void swapDogs(ArrayList<Dog> dogs, int firstDogIdx, int secondDogIdx) {
        if (firstDogIdx >= 0 && secondDogIdx >= 0 && firstDogIdx < dogs.size() && secondDogIdx < dogs.size()) {
            Dog placeHolder = dogs.get(firstDogIdx);
            dogs.set(firstDogIdx, dogs.get(secondDogIdx));
            dogs.set(secondDogIdx, placeHolder);
        }
    }

    public static int sortDogs(Comparator<Dog> comparator, ArrayList<Dog> dogs) {
        int numOfSwaps = 0;

        for (int i = 0; i < dogs.size() - 1; i++) {
            int nextIndex = nextDog(comparator, dogs, i);
            if (nextIndex != i) {
                swapDogs(dogs, i, nextIndex);
                numOfSwaps++;
            }
        }

        return numOfSwaps;
    }
}
