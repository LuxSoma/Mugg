
 class Program{
    public static void main(String[] args){
        int number = 1;
        int LIMIT= 15;
        int tenTimes=0;
        int hundredTimes=0;

        while (number <= LIMIT) {
            number = detailLoop(number, tenTimes,hundredTimes);
        }
        finishUp();
    }
    public static int detailLoop(int number, int tenTimes, int hundredTimes){
        System.out.println(number);
        tenTimes=number*10;
        hundredTimes= number*100;
        System.out.println(tenTimes);
        System.out.println(hundredTimes);
        return number + 1;
    }
    public static void finishUp(){
        System.out.println("End of program");
    }
}
