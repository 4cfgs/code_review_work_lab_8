public class Calculator {
    public int add(int a, int b){
        return a + b;
    }
    public int dif(int a, int b){
        return a - b;
    }
    public int div(int a, int b) {
        return a/b;
    }
    public int times(int a, int b){
        return a*b;
    }
    public int solver(){
        int y = div(dif(times(12,12), -6),add(25,25));
        return y;
    }
}
