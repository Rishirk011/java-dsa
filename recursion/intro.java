
class main{
    public static void main(String[] args) {

        recursion r1 = new recursion();
        r1.backtrackingLinear(5);
        r1.display("rishi",4);
        r1.reverseLinear(3);
    }

}

class recursion{

    int i = 1;

    //prints name 5 times
    void display(String s, int n){
        if(i > n)
            return;
        System.out.println(s);
        i++;
        display(s,n);
    }

    //prints 1 to n
    void linear(int n){
        if(i > n)
            return;
        System.out.println(i++);
        linear(n);
    }

    //prints n to 1
    void reverseLinear(int n){
        i = n;
        if (i < 1)
            return;
        System.out.println(i--);
        reverseLinear(i);
    }

    // prints 1 to n (prints on the way back up)
    void backtrackingLinear(int n) {
        if (n < 1)
            return;
        backtrackingLinear(n - 1);
        System.out.println(n);
    }

    // prints n to 1 using backtracking
    void backtrackingReverse(int i, int n) {
        if (i > n)
            return;
        backtrackingReverse(i + 1, n);
        System.out.println(i);
    }
   
}
