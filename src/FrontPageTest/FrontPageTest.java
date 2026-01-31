package FrontPageTest;

import java.time.Duration;
import java.time.Instant;
import java.util.*;


class Category implements Comparable<Category>{
    private String category_name;
    public Category(String category_name){
        this.category_name = category_name;
    }

    public String getCategory_name() {
        return category_name;
    }

    @Override
    public int compareTo(Category category) {
        return this.category_name.compareToIgnoreCase(category.getCategory_name());
    }
}

class NewsItem{
    String naslov;
    Date datum_objavuvanje;
    Category category;

    public NewsItem(String naslov, Date datum_objavuvanje, Category category) {
        this.naslov = naslov;
        this.datum_objavuvanje = datum_objavuvanje;
        this.category = category;
    }

    public String getNaslov() {return naslov;}

    public Date getDatum_objavuvanje() {return datum_objavuvanje;}

    public Category getCategory() {return category;}

    public String getTeaser() {
        return null;
    }
}

class TextNewsItem extends NewsItem{
    String text;

    public TextNewsItem(String naslov, Date datum_objavuvanje,Category category, String text) {
        super(naslov, datum_objavuvanje, category);
        this.text = text;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.naslov + "\n");
        sb.append(this.minutesSincePublication() + "\n");
        if (this.text.length() >= 80){
            sb.append(this.text, 0, 80);
            sb.append("\n");
        }
        else{
            sb.append(this.text + "\n");
        }
        return sb.toString();
    }

    public long minutesSincePublication() {
        return Duration.between(
                getDatum_objavuvanje().toInstant(),
                Instant.now()
        ).toMinutes();
    }

}

class MediaNewsItem extends NewsItem{
    String url;
    int views;


    public MediaNewsItem(String naslov, Date datum_objavuvanje, Category category, String url, int views) {
        super(naslov, datum_objavuvanje, category);
        this.url = url;
        this.views = views;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.naslov + "\n");
        sb.append(this.minutesSincePublication() + "\n");
        sb.append(this.url + "\n");
        sb.append(this.views + "\n");
        return sb.toString();
    }

    public long minutesSincePublication() {
        return Duration.between(
                getDatum_objavuvanje().toInstant(),
                Instant.now()
        ).toMinutes();
    }
}

class FrontPage{
    Category[] categories;
    List<NewsItem> news;
    FrontPage(Category[] categories){
        this.categories = categories;
        news = new ArrayList<>();
    }

    void addNewsItem(NewsItem newsItem){
        news.add(newsItem);
    }

    List<NewsItem> listByCategory(Category category){
        List<NewsItem> news_tmp = new ArrayList<>();
        for (int i = 0; i < news.size(); i++) {
            if (Objects.equals(news.get(i).category.getCategory_name(), category.getCategory_name())){
                news_tmp.add(news.get(i));
            }
        }
        return news_tmp;
    }

    List<NewsItem> listByCategoryName(String category) throws CategoryNotFoundException {
        int flag = 0;
        for (int i = 0; i < categories.length; i++) {
            if (Objects.equals(categories[i].getCategory_name(), category)){
                flag = 1;
                break;
            }
        }
        if (flag==0){
            throw new CategoryNotFoundException(category);
        }
        else{
            Category category1 = new Category(category);
            return listByCategory(category1);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (NewsItem n : news){
            sb.append(n.toString());
        }
        return sb.toString();
    }
}

class CategoryNotFoundException extends Throwable {
    public CategoryNotFoundException(String category){
        super("Category " + category + " was not found");
    }
}

public class FrontPageTest {
    public static void main(String[] args) {
        // Reading
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        String[] parts = line.split(" ");
        Category[] categories = new Category[parts.length];
        for (int i = 0; i < categories.length; ++i) {
            categories[i] = new Category(parts[i]);
        }
        int n = scanner.nextInt();
        scanner.nextLine();
        FrontPage frontPage = new FrontPage(categories);
        Calendar cal = Calendar.getInstance();
        for (int i = 0; i < n; ++i) {
            String title = scanner.nextLine();
            cal = Calendar.getInstance();
            int min = scanner.nextInt();
            cal.add(Calendar.MINUTE, -min);
            Date date = cal.getTime();
            scanner.nextLine();
            String text = scanner.nextLine();
            int categoryIndex = scanner.nextInt();
            scanner.nextLine();
            TextNewsItem tni = new TextNewsItem(title, date, categories[categoryIndex], text);
            frontPage.addNewsItem(tni);
        }

        n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; ++i) {
            String title = scanner.nextLine();
            int min = scanner.nextInt();
            cal = Calendar.getInstance();
            cal.add(Calendar.MINUTE, -min);
            scanner.nextLine();
            Date date = cal.getTime();
            String url = scanner.nextLine();
            int views = scanner.nextInt();
            scanner.nextLine();
            int categoryIndex = scanner.nextInt();
            scanner.nextLine();
            MediaNewsItem mni = new MediaNewsItem(title, date, categories[categoryIndex], url, views);
            frontPage.addNewsItem(mni);
        }
        // Execution
        String category = scanner.nextLine();
        System.out.println(frontPage);
        for(Category c : categories) {
            System.out.println(frontPage.listByCategory(c).size());
        }
        try {
            System.out.println(frontPage.listByCategoryName(category).size());
        } catch(CategoryNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}


// Vasiot kod ovde