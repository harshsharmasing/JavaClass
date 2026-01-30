package ValidWords;

public class ValidWordsArray {
    String words[]={"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z","A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
    void removeInvalidWordsAndMorethan4chars(String arr[]) {
        for(int i=0;i<arr.length;i++) {
            boolean isValid=true;
            String word=arr[i];
            if(word.length()>4) {
                isValid=false;
            } else {
                for(int j=0;j<word.length();j++) {
                    char ch=word.charAt(j);
                    boolean charFound=false;
                    for(int k=0;k<words.length;k++) {
                        if(ch==words[k].charAt(0)) {
                            charFound=true;
                            break;
                        }
                    }
                    if(!charFound) {
                        isValid=false;
                        break;
                    }
                }
            }
            if(isValid) {
                System.out.println(word);
            }
        }
    }
}

    