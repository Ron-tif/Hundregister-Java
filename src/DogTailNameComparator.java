//Roni Tiftikci roti5233
import java.util.Comparator;

public class DogTailNameComparator implements Comparator<Dog> {
    public int compare(Dog firstDog, Dog secondDog){
        //Sparar ner namnet
        String firstDogName = firstDog.getName();
        String secondDogName = secondDog.getName();
        //Returvärden från compareTo
        int firstComparatorOutput = firstDogName.compareTo(secondDogName);
        int secondComparatorOutput = secondDogName.compareTo(firstDogName);

        if ( firstDog.getTailLength() > secondDog.getTailLength()){
            return 1;
        } else if (firstDog.getTailLength() < secondDog.getTailLength()) {
            return -1;
        } else if (firstDog.getTailLength() == secondDog.getTailLength()){
            if (firstComparatorOutput < secondComparatorOutput){
                return -1;
            } else if (firstComparatorOutput > secondComparatorOutput) {
                return 1;
            }
        }
        return 0;

    }
}