package com.college;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class App {

    // TELEGRAM CREDENTIALS HERE
    private static final String BOT_TOKEN = "YOUR_BOT_TOKEN_HERE";
    private static final String CHAT_ID = "YOUR_CHAT_ID_HERE";
    
    // This file will only store one line: the URL of the last notice sent
    private static final String FILE_NAME = "last_notice.txt";

    public static void main(String[] args) {
        String url = "https://iiitranchi.ac.in/notice.aspx";

        try {
            System.out.println("Checking for the latest notice...");
            Document doc = Jsoup.connect(url).get();
            
            // Target only the very first row that contains a '.gridtag' class
            Element latestRow = doc.selectFirst("#ctl00_MainContent_GridView1 tr:has(.gridtag)");

            if (latestRow != null) {
                Element titleElement = latestRow.selectFirst(".gridtag");
                Element dateElement = latestRow.selectFirst(".noticeDate");
                Element linkElement = latestRow.selectFirst("a");

                if (titleElement != null && linkElement != null) {
                    String title = titleElement.text().replace("\"", "");
                    String date = (dateElement != null) ? dateElement.text() : "No Date";
                    String href = linkElement.attr("abs:href");

                    // Read the last notified link from our text file
                    String lastSavedLink = loadLastLink();

                    // Compare. If the website link doesn't match the saved link, it's a NEW notice.
                    if (!href.equals(lastSavedLink)) {
                        System.out.println("New notice detected: " + title);
                        
                        String message = "🔔 *New Notice Alert!* \n\n" +
                                         "📝 *Title:* " + title + "\n" +
                                         "📅 *Date:* " + date + "\n" +
                                         "🔗 *Link:* " + href;

                        // Notify the group and overwrite the file with the new link
                        sendTelegramNotification(message);
                        saveLinkToFile(href);
                    } else {
                        System.out.println("No new notices. The group is already up to date.");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error connecting to the website: " + e.getMessage());
        }
    }

    // Reads the single saved link from the file
    private static String loadLastLink() {
        try {
            File file = new File(FILE_NAME);
            if (file.exists()) {
                return new String(Files.readAllBytes(Paths.get(FILE_NAME))).trim();
            }
        } catch (IOException e) {
            System.out.println("Could not read history file.");
        }
        return "";
    }

    // Overwrites the file with the newest link
    private static void saveLinkToFile(String link) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            writer.write(link);
        } catch (IOException e) {
            System.out.println("Could not save history file.");
        }
    }

    // Dispatches the message to Telegram
    public static void sendTelegramNotification(String message) {
        String telegramUrl = "https://api.telegram.org/bot" + BOT_TOKEN + "/sendMessage";
        try {
            Jsoup.connect(telegramUrl)
                    .data("chat_id", CHAT_ID)
                    .data("text", message)
                    .data("parse_mode", "Markdown")
                    .ignoreContentType(true)
                    .post();
            System.out.println("Telegram group notified successfully!");
        } catch (IOException e) {
            System.out.println("Telegram transmission failed: " + e.getMessage());
        }
    }
}