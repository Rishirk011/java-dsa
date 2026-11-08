//parameterized and functional recursion

class main{
    public static void main(String[] args) {
        recursion r1 = new recursion();
        r1.parametrizedRecursion(4,0);
        System.out.println(r1.functionalRecursion(3));
        System.out.println(r1.factorialRecursion(4));
    }
}

class recursion{

    int sum = 0;

    //parameterised recursion
    void parametrizedRecursion(int i, int sum){

        if(i < 1){
            System.out.println(sum);
            return;
        }
        parametrizedRecursion(i - 1,sum + i);

    }

    int functionalRecursion(int i){

        if(i == 0) {
            return 0;
        }
        //3+f(3-1)=> 2+ f(2-1)=> 1+f(1-1) => 0;
        //6 <= 3+3 <= 2+1 <= 1+0 <=  0;
        //3+3 2+1, 1+0 => 3+3 = 6, 2+1 = 3 1+0 = 1
        return i + functionalRecursion(i - 1);

    }

    //task functional recursion
    int factorialRecursion(int i){

        if(i <= 1)
            return 1;
        
        //4*f(4-1) 3*f(3-1)=> 2* f(2-1)=> 1
        //24 <= 4*6 <= 3*2 <= 2*1 <= 1;
        
        return i * factorialRecursion(i - 1);

    }

}


