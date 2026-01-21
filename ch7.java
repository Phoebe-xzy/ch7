import java.util.Arrays;
public class ch7{
    public static void main(String[] args){
        System.out.print(Arrays.toString(sieve(20)));
        
        
        
    }
    

    public static int indexOfMax(int[] a){
        int max = Integer.MIN_VALUE;
        int index = 0;
        for (int i = 0; i < a.length;i++){
            if (a[i] > max) {
                max = a[i];
                index = i;
            }   
        }
        return index;  
    }
    
    public static boolean[] sieve(int n){
        boolean[] arr = new boolean[n];
        for (int i = 0; i<arr.length;i++){
            arr[i] = true; 
            if (i == 0 || i == 1) arr[i] = false;
            
        }
        
        for (int i = 2; i<arr.length;i++){
            if (arr[i] == true) {
                for(int k = i*2; k<n-1;k+=i){
                    if (k%i == 0) arr[k] = false;    
                }
                
            }
            
        }
        
        return arr;
    }
    
    public static boolean areFactors(int n, int [] arr ){
        for (int k:arr){
            if (n%k != 0) return false;
            
        }
        return true; 
        
    }
    
    public static boolean arePrimeFactors(int n, int [] arr){
        for (int k: arr){
            for(int i = 0;i<k-1 ;i++){
                if(k%i == 0) return false;
            }
            if (n%k != 0) return false;      
        }
        return true;
        
    }
    
    public static int[] letterHist(String s){
        int[] letters = new int[26];
        String lower = s.toLowerCase();
        
        for (int i = 0; i< lower.length();i++){
            char letter = lower.charAt(i);
            int index = letter - 'a';
            letters[index]++;       
        }
        
        return letters;  
        
    }
    
    public static boolean anagram(String A, String B){
       String a = A.toLowerCase();  
       String b = B.toLowerCase();
       String str1 ="";
       String str2 = "";
       for (int i = 0; i<a.length();i++){
           if (a.substring(i,i+1).equals(" ")) continue;
           else str1 += a.substring(i,i+1);    
       }
       for (int k = 0; k<b.length();k++){
           if (a.substring(k,k+1).equals(" ")) continue;
           else str2 += b.substring(k,k+1);    
       }
       
       int[] arr1 = letterHist(str1);
       int[] arr2 = letterHist(str2);
       
       for (int n = 0; n<arr1.length;n++){
           if (arr1[n] != arr2[n]) return false;
        }
        
        return true;
       
        
        
        
    }
    
}