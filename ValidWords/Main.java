package ValidWords;

public class Main {
    public static void main(String[] args) {
        ValidWordsArray vwa=new ValidWordsArray();
        String arr[]={"Hello","World!","Java123","ValidWord","Test@Case","Good"};
        vwa.removeInvalidWordsAndMorethan4chars(arr);
    }
}
