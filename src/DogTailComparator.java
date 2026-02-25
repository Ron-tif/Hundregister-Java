//Roni Tiftikci roti5233

import java.util.Comparator;
public class DogTailComparator implements Comparator<Dog> {

    public int compare(Dog firstDog, Dog secondDog) {

        if ( firstDog.getTailLength() < secondDog.getTailLength()){
            return -1;
        } else if (firstDog.getTailLength() > secondDog.getTailLength()) {
            return 1;
        } else {
            return 0;
        }
    }

}