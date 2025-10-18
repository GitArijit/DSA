public class LamonadeSeller {
    public static boolean lemonadeChange(int bills[]) {
        int d5 = 0, d10 = 0, d20 = 0;   //d5 means $5, d10 is %10, d20 is $20

        for(int i=0; i<bills.length; i++) {  //each customer came and pay us the lemonade charge
            if(bills[i] == 5) {
                d5++;
            }
            else if(bills[i] == 10) {
                if(d5 == 0) {
                    return false;
                }
                d10++;
                d5--;    //if d5 has value more than 0
            }
            else {
                if(d5 > 0  &&  d10 > 0) {
                    d5--;
                    d10--;
                    d20++;
                }
                else if(d5 >= 3) {
                    d5 -= 3;
                    d20++;
                }
                else { //if we don't have any $5 or $10 note and the suppose the customer pays $20 note then return false
                    return false;
                }
            }
        }
        return true;   //if we didn't encountered any false
    }

    public static void main(String[] args) {
        int arr[] = {5, 5, 5, 5, 10, 20, 10};
        System.out.println(lemonadeChange(arr));
    }
}
