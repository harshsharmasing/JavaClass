import java.util.HashMap;
public class Main {
    public static void main(String[] args) {
         String logs[][] = {
                {"mohit","Java","Enrolled"},
                {"Rahul","React","Watching"},
                {"mohit","Java","Completed"},
                {"Ankit","Java","Enrolled"},
                {"Ankit","Java","Watching"},
                {"Rahul","React","Completed"},
                {"mohit","Python","Enrolled"},
                {"mohit","Python","Watching"},
                {"mohit","Python","Completed"},
                {"Ankit","Python","Enrolled"},
                {"Ankit","Python","Watching"},
                {"Ankit","Python","Completed"},
                {"Rahul","Java","Enrolled"},
                {"Rahul","Java","Watching"},
                {"Rahul","Java","Completed"}
        };   
        HashMap<String, Integer> map = new HashMap<>();

        for(String[] log : logs){
            String user = log[0];
            map.put(user, map.getOrDefault(user, 0) + 1);
        }
        
        String activeUser = "";
        int max = 0;

        for(String user : map.keySet()){
            if(map.get(user) > max){
                max = map.get(user);
                activeUser = user;
            }
        }

        System.out.println("Most Active User: " + activeUser);
        System.out.println("Activity Count: " + max);
    }
}

