//Roni Tiftikci roti5233
import java.util.ArrayList;
import java.util.Arrays;

public class OwnerCollection {
    private Owner[] ownersAsArray = new Owner[0];
    private int index;

    public boolean addOwner(Owner ownerToAdd) {
        if (!containsOwner(ownerToAdd.getName())) {
            ownersAsArray = Arrays.copyOf(ownersAsArray, ownersAsArray.length + 1);
            ownersAsArray[ownersAsArray.length - 1] = ownerToAdd;
            return true;
        }
        return false;
    }

    private void changeArraySizeAndRemoveObject() {
        //Denna tar bort objektet på index, samt minskar storleken på Array:en
        Owner[] copyOfArray = new Owner[ownersAsArray.length - 1];
        for (int i = 0, j = 0; i < ownersAsArray.length; i++) {
            if (i != index) {
                copyOfArray[j++] = ownersAsArray[i];
            }
        }
        ownersAsArray = Arrays.copyOf(copyOfArray, copyOfArray.length);
    }

    public boolean removeOwner(String name) {
        if (containsOwner(name)) {
            Owner ownerToRemove = ownersAsArray[index];
            return removeOwner(ownerToRemove);
        }
        return false;
    }

    public boolean removeOwner(Owner owner) {
        if (containsOwner(owner) && owner.getDogs().isEmpty()) {
            changeArraySizeAndRemoveObject();
            return true;
        }
        return false;
    }

    public boolean containsOwner(String name) {
        for (int i = 0; i < ownersAsArray.length; i++) {
            if (ownersAsArray[i].getName().equals(name)) {
                index = i;
                return true;
            }
        }
        return false;
    }

    public boolean containsOwner(Owner owner) {
        for (int i = 0; i < ownersAsArray.length; i++) {
            if (ownersAsArray[i].equals(owner)) {
                index = i;
                return true;
            }
        }
        return false;
    }

    public Owner getOwner(String name) {
        if (containsOwner(name)) {
            return ownersAsArray[index];
        }
        return null;
    }

    public ArrayList<Owner> getOwners() {
        ArrayList<Owner> ownerArrayList = new ArrayList<>();
        for (Owner element : ownersAsArray) {
            ownerArrayList.add(element);
        }

        for (int i = 0; i < ownerArrayList.size() - 1; i++) {
            Owner currentMin = ownerArrayList.get(i);
            int currentMinIndex = i;
            for (int j = i; j < ownerArrayList.size(); j++) {
                int comparableOutput = currentMin.compareTo(ownerArrayList.get(j));
                if (comparableOutput > 0) {
                    currentMin = ownerArrayList.get(j);
                    currentMinIndex = j;
                }
            }

            if (currentMinIndex != i) {
                Owner placeHolder = ownerArrayList.get(i);
                ownerArrayList.set(i, ownerArrayList.get(currentMinIndex));
                ownerArrayList.set(currentMinIndex, placeHolder);
            }
        }

        return ownerArrayList;
    }
}
