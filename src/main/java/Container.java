/**
 * контейнер хранящий произвольное количество целых чисел
 */

public class Container {
    int[] array;
    int size;

    public Container(){
        this.array= new int[10];
        this.size=0;
    }

    /**
     * добавляет элемент в контейнер , если он заполнен то автоматически расширится
     * @param value - добавляемый элемент
     */
    public void add(int value){
        if(size == array.length){
            grow();
        }
        array[size++]= value;
    }

    /**
     * вохращает элемент по идексу
     * @param index - индекс элемента
     * @return - значение элемента
     * @throws IndexOutOfBoundsException - если индекс вне диапазона - ошибка
     */
    public int get(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Нет такого индекса!");
        }
        return array[index];
    }

    /**
     * Удаляет элемент по индексу
     * @param index - индекс эдемента
     * @throws IndexOutOfBoundsException - если индекс вне диапазона - ошибка
     */
    public void remove(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Нет такого индекса!");
        }
        for (int i=index;i<size-1;i++){
            array[i]=array[i+1];
        }
        size--;
    }
    private void grow(){
        int[] newArray= new int[array.length*2];
        for (int i=0;i<array.length-1;i++){
            newArray[i]=array[i];
        }
        array=newArray;
    }
    public int size() {
        return size;
    }

}
