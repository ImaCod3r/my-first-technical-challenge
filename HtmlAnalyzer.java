import java.io.*;
import java.net.*;
import java.util.*;

public class HtmlAnalyzer {
    public static void main(String[] args) {
        if(args.length != 1) {
            return;
        }

        String urlString = args[0];

        try {
            analyze(urlString);
        } catch( Exception e) {
            System.out.println("URL connection error");
        }
    }

    public static void analyze(String urlString) throws Exception {
        URL url = new URL(urlString);;
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);

        BufferedReader reader = new BufferedReader(
            new InputStreamReader(conn.getInputStream())
        );

        Deque<String> stack = new ArrayDeque<>();
        String deepestText = null;
        int maxDepth = -1;

        String line;

        while((line = reader.readLine()) != null) {
            line = line.trim();

            if(line.isEmpty()) {
                continue;
            }

            if(line.startsWith("</")) {
                if(stack.isEmpty()) {
                    System.out.println("malformed HTML");
                    return;
                }
                stack.pop();
            } else if(line.startsWith("<")) {
                stack.push(line);
            } else{
                int depth = stack.size();
                if (depth > maxDepth) {
                    maxDepth = depth;
                    deepestText = line;
                }
            }
        }

        if(!stack.isEmpty()) {
            System.out.println("malformed HTML");
            return;
        }

        if(deepestText != null) {
            System.out.println(deepestText);
        } 
    }
}