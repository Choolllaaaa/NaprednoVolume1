package Advertisements;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

class Ad implements Comparable<Ad>{

    String id;
    String category;
    double bidValue;
    double ctr;
    String content;

    public Ad(String id, String category, double bidValue, double ctr, String content){
        this.id = id;
        this.category = category;
        this.bidValue = bidValue;
        this.ctr = ctr;
        this.content = content;
    }

    @Override
    public String toString() {
        return String.format("%s %s (bid=%.2f, ctr=%.2f%%) %s\n", this.id, this.category, this.bidValue, this.ctr*100, this.content);
    }


    @Override
    public int compareTo(Ad that) {
        return Double.compare(that.bidValue, this.bidValue);

    }

    public String getCategory() {
        return this.category;
    }

    public String getContent() {
        return this.content;
    }
}

class AdRequest{

    String id;
    String category;
    double floorBid;
    String keywords;

    public AdRequest(String id, String category, double floorBid, String keywords){
        this.id = id;
        this.category = category;
        this.floorBid = floorBid;
        this.keywords = keywords;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (floor=%.2f): %s\n", this.id, this.category, this.floorBid, this.keywords);
    }

    public String getKeywords() {
        return this.keywords;
    }

    public String getCategory() {
        return this.category;
    }
}


class AdNetwork {

    ArrayList<Ad> ads;

    public AdNetwork(){
        ads = new ArrayList<>();
    }

    void readAds(BufferedReader reader) throws IOException {
        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.split("\\s+");
            String id = parts[0];
            String category = parts[1];
            double bid = Double.parseDouble(parts[2]);
            double ctr = Double.parseDouble(parts[3]);
            StringBuilder content = new StringBuilder("");
            for (int i = 4; i < parts.length; i++) {
                content.append(parts[i]).append(" ");
            }
            ads.add(new Ad(id, category, bid, ctr, content.toString()));
        }
    }


    private int relevanceScore(Ad ad, AdRequest req) {
        int score = 0;
        if (ad.getCategory().equalsIgnoreCase(req.getCategory())) score += 10;
        String[] adWords = ad.getContent().toLowerCase().split("\\s+");
        String[] keywords = req.getKeywords().toLowerCase().split("\\s+");
        for (String kw : keywords) {
            for (String aw : adWords) {
                if (kw.equals(aw)) score++;
            }
        }
        return score;
    }

    List placeAds(BufferedReader reader, int k, PrintWriter writer) {

        List<Ad> sortedAds = null;
        try {
            String[] line = reader.readLine().split("\\s+");

            String req_id = line[0];
            String req_category = line[1];
            double req_floor_bid_value = Double.parseDouble(line[2]);
            StringBuilder keyWords = new StringBuilder("");

            for (int i = 3; i < line.length; i++) {
                keyWords.append(line[i]).append(" ");
            }

            AdRequest request = new AdRequest(req_id, req_category, req_floor_bid_value, keyWords.toString());

            ArrayList<Ad> filtered_ads = new ArrayList<>();
            double x = 5.00;
            double y = 100.00;

            for (int i = 0; i < ads.size(); i++) {
                if (ads.get(i).bidValue >= req_floor_bid_value) {
                    filtered_ads.add(ads.get(i));
                }
            }

            double totalScore;
            Map<Ad, Double> scoreMap = new HashMap<>();

            for (Ad ad : filtered_ads) {
                totalScore = relevanceScore(ad, request) + x * ad.bidValue + y * ad.ctr;
                scoreMap.put(ad, totalScore);
            }

            writer.write("Top ads for request " + request.id + ":\n");

            sortedAds = scoreMap.entrySet()
                    .stream()
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .map(Map.Entry::getKey).limit(k)
                    .collect(Collectors.toList());

            Collections.sort(sortedAds);

            for (int i = 0; i < sortedAds.size(); i++) {
                writer.write(sortedAds.get(i).toString());
            }
            writer.flush();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return sortedAds;
    }
}

public class Advertisements {
    public static void main(String[] args) throws IOException {
        AdNetwork network = new AdNetwork();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));

        int k = Integer.parseInt(br.readLine().trim());

        if (k == 0) {
            network.readAds(br);
            network.placeAds(br, 1, pw);
        } else if (k == 1) {
            network.readAds(br);
            network.placeAds(br, 3, pw);
        } else {
            network.readAds(br);
            network.placeAds(br, 8, pw);
        }
        pw.flush();
    }
}
