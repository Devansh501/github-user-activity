import com.google.gson.Gson;
import com.google.gson.JsonArray;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Main{
    public static void main(String[] args){

        //Empty check
        if(args.length==0){
            System.out.println("Enter username as argument first!");
            return;
        }
        try {
            HttpResponse<String> res =caller(args[0]);
            if(res.statusCode() ==200){
                parser(res.body());
            } else if (res.statusCode() == 404) {
                System.out.println("Error: Github user " + args[0] + " not found.");
            } else{
                System.out.println("Error: Github API returned status: " + res.statusCode());
            }
        }
        catch (Exception e){
            System.out.println("Network Error: Unable to connect to Github.");
            return;
        }

    }

    public static String getRelativeTime(String rawDate){
        ZonedDateTime eventTime = ZonedDateTime.parse(rawDate);
        ZonedDateTime presentTime = ZonedDateTime.now(eventTime.getZone());
        long days = ChronoUnit.DAYS.between(eventTime,presentTime);
        long hours = ChronoUnit.HOURS.between(eventTime,presentTime);
        long minutes = ChronoUnit.MINUTES.between(eventTime,presentTime);

        if(days>0){
            return days + " days ago";
        }
        else if(hours>0){
            if(minutes%60 > 0){
                return hours + " hours and " + minutes + " minutes ago";
            }
            else{
                return hours + " hours ago";
            }
        } else if (minutes > 0) {
            return minutes + " minutes ago";
        } else{
            return "just now";
        }
    }

    //Parse and Print
    public static void parser(String data){
        Gson gson = new Gson();
        JsonArray events = gson.fromJson(data,JsonArray.class);
        for(int i=0;i< events.size();i++){
            var event = events.get(i).getAsJsonObject();
            String type = event.get("type").getAsString();
            String repo = event.get("repo").getAsJsonObject().get("name").getAsString();
            String createdtimeRaw = event.get("created_at").getAsString();
            String timeElapsed = getRelativeTime(createdtimeRaw);
            switch (type){
                case "PushEvent":
                    System.out.println("Pushed a commit to " + repo + "  " + timeElapsed);
                    break;
                case "IssuesEvent":
                    String action = event.get("payload").getAsJsonObject().get("action").getAsString().substring(0,1).toUpperCase() + event.get("payload").getAsJsonObject().get("action").getAsString().substring(1);
                    System.out.println(action + " an issue in " + repo + "  " + timeElapsed);
                    break;
                case "WatchEvent":
                    System.out.println("Starred " + repo + "  " + timeElapsed);
                    break;
                case "CreateEvent":
                    String refType = event.get("payload").getAsJsonObject().get("ref_type").getAsString();
                    System.out.println("Created a new " + refType + " in " + repo + "  " + timeElapsed);
                    break;
                case "IssueCommentEvent":
                    System.out.println("Commented on an issue in " + repo + "  " + timeElapsed);
                    break;
                case "MemberEvent":
                    System.out.println("Became a member of " + repo + "  " + timeElapsed);
                    break;
                case "PullRequestEvent":
                    String pullAction = event.get("payload").getAsJsonObject().get("action").getAsString().substring(0,1).toUpperCase() + event.get("payload").getAsJsonObject().get("action").getAsString().substring(1);
                    System.out.println(pullAction + " pull request in " + repo + "  " + timeElapsed);
                    break;
                default:
                    System.out.println(type + " in " + repo + "  " + timeElapsed);
            }
        }
    }

    //Api Calling Utility
    public static HttpResponse<String> caller(String user){
        try{
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest req = HttpRequest.newBuilder().
                    uri(URI.create("https://api.github.com/users/"+ user +"/events"))
                    .header("Accept","application/json")
                    .header("User-Agent","github-ref")
                    .GET()
                    .build();

            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            return res;
        }
        catch (Exception e){
            System.out.println("Caught: "+e);
            throw new RuntimeException(e);
        }
    }
}