package sprint;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;


@SuppressWarnings("rawtypes")
public class CustomIterator implements Iterator {
    private List<Integer>numbers;
    private int currentIndex;

    public CustomIterator(List<Integer> numbers){
        this.numbers = numbers;
        this.currentIndex = 0;
    }

    @Override
    public boolean hasNext(){
        return currentIndex < numbers.size();
    }

    @Override
    public Integer next(){
        if(!hasNext()){
            throw new NoSuchElementException("NoSuchElementException");
        }
        return numbers.get(currentIndex++);
    }

  
 
}
