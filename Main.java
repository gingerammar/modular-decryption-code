import java.util.Scanner;
public class Main {
    //break the exp into all its bits with an array
    public static int[] convertToBinary(int exp) {
         //this array will be in reverse order of binary to make it easy to look thru
         //32 bc we dont know how big the number is lets assume we can only store 32 bits
        int[] backwardBinary= new int [32];
        int ptr=0;
        while (exp!=0){
            if(exp%2 ==1 ){
                backwardBinary[ptr]=1;
            }
            else{
                backwardBinary[ptr]=0;
            }
            exp=exp/2;
            ptr++;
        } 
        ptr--;
        int [] flipped =new int [ptr+1];
        for (int i=ptr;i>=0; i--){
            flipped[ptr-i] = backwardBinary[i];
        }
        return backwardBinary;
    }

    //we know that a ∗ b ≡ (a mod n) ∗ (b mod n) (mod n).
    //let's split our exponent into different powers that add up to it using binary representation
    //at every 1 in the representation we should find the modulus of our base to that power
    //then we can keep track of the total by multiplying the modulus at that point 
    public static int splitUpMods(int exp, int base, int n) {
        int[] binary = convertToBinary(exp);
        int baseToExp= base;
        int finalAnswer=1;
        for (int i =0; i < binary.length; i++) {
            if(binary[i]==1){
                finalAnswer = (finalAnswer*baseToExp)%n;
            }
            baseToExp = baseToExp* baseToExp % n;
        }
        return finalAnswer;
    }

    public static String convertNumToLetters(String fullBlock){
        String message ="";
        for(int i=0; i<fullBlock.length()-1; i=i+2){
            //get a substring 
            String thisNumber= fullBlock.substring(i,i+2);
            //turn it into an int
            int num= Integer.parseInt(thisNumber)+64;
            //add some numebr to get to the correct ascii value
            // convert ascii to int 
            message+=(char)num;
        }
        return message;
    }

    public static void main(String[] args) {
        // take user input instead of hardcoding args
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter exponent: ");
        String expInput = sc.nextLine();

        System.out.print("Enter n: ");
        String nInput = sc.nextLine();

        System.out.print("Enter encrypted blocks separated by spaces: ");
        String blocksLine = sc.nextLine();

        // build args array the same way as before
        String[] inputParts = blocksLine.trim().split("\\s+");
        args = new String[inputParts.length + 2];
        args[0] = expInput;
        args[1] = nInput;
        System.arraycopy(inputParts, 0, args, 2, inputParts.length);

        if (args.length<3){
            System.out.println("error");
            return;
        }
        else{
            String fullBlock= "";
            int exp= Integer.parseInt(args[0]);
            int n= Integer.parseInt(args[1]);
            for (int i=2; i<args.length; i++){
                //converts C to M
                int thisBlock=splitUpMods(exp ,Integer.parseInt(args[i]), n);
                int digits= (Integer.toString(thisBlock)).length();
                //pads the blocks that are odd 
                if (digits%2 == 1){
                    fullBlock= fullBlock + "0" + thisBlock;
                }
                else{
                    fullBlock+=thisBlock;
                }
            }
            //convert al the blocks together
            System.out.println(convertNumToLetters(fullBlock));
        }
        sc.close();
     }
}