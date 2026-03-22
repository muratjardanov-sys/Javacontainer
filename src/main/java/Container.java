public class Container {
    int[] array;
    int size;

    public Container(){
        this.array= new int[10];
        this.size=0;
    }

    public void add(int value){
        if(size == array.length){
            grow();
        }
        array[size++]= value;
    }

    public int get(int index){
        return array[index];
    }

    public void remove(int index){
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


}
