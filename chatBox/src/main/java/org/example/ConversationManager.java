package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import javax.swing.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;


public class ConversationManager {
    private static ConversationManager instance;
    private final Map<String, List<Message>> conversations;
    private final String dataDir;
    private final ScheduledExecutorService scheduler;
    private Gson gson;

    private ConversationManager(){
        this.conversations = new ConcurrentHashMap<>();
        this.dataDir = "D:/gongcheng/chatBox/src/main/resources/local-chat";
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .create();
        this.scheduler = Executors.newScheduledThreadPool(1);

        //创建数据目录
        new File(dataDir).mkdirs();

        //定期保存
        scheduler.scheduleAtFixedRate(this::autoSaveAll, 5, 5, TimeUnit.MINUTES);

        loadHistory();
    }

    public static synchronized ConversationManager getInstance(){
        if (instance == null){
            instance = new ConversationManager();
        }
        return instance;
    }

    public void addMessage(String windowId, Message message){
        conversations.computeIfAbsent(windowId, k -> new ArrayList<>()).add(message);
    }

    public List<Message> getConversation(String windowId){
        return conversations.getOrDefault(windowId, new ArrayList<>());
    }

    private void autoSaveAll(){
        SwingUtilities.invokeLater(() -> {
            saveAllConversations();
            System.out.println("自动保存完成" + LocalDate.now());
        });
    }

    public void saveConversation(String windowId){
        List<Message> messages = conversations.get(windowId);
        if (messages != null && !messages.isEmpty()){
            LocalDate today = LocalDate.now();
            String dateStr = today.format(DateTimeFormatter.ISO_DATE);
            String finename = dataDir + "/conversation_" + dateStr + ".json";

            Map<String, List<Message>> dateConversations = loadDateFile(finename);
            dateConversations.put(windowId, messages);

            try (Writer writer = new FileWriter(finename)){
                gson.toJson(dateConversations, writer);
            } catch (IOException e){
                e.printStackTrace();
            }
        }
    }

    public void saveAllConversations(){
        LocalDate today = LocalDate.now();
        String dateStr = today.format(DateTimeFormatter.ISO_DATE);
        String finename = dataDir + "/conversation_" + dateStr + ".json";

        Map<String, List<Message>> dateConversations = loadDateFile(finename);
        dateConversations.putAll(conversations);

        try (Writer writer = new FileWriter(finename)){
            gson.toJson(dateConversations, writer);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    private Map<String, List<Message>> loadDateFile(String filename){
        File file = new File(filename);
        if (file.exists()){
            try (Reader reader = new FileReader(file)){
                return gson.fromJson(reader,
                        new TypeToken<Map<String, List<Message>>>(){}.getType());
            } catch (IOException e){
                e.printStackTrace();
            }
        }
        return new HashMap<>();
    }

    private void loadHistory(){
        for (int i = 0; i < 7; i++){
            LocalDate date = LocalDate.now().minusDays(i);
            String dateStr = date.format(DateTimeFormatter.ISO_DATE);
            String finename = dataDir + "/conversation_" + dateStr + ".json";

            Map<String, List<Message>> dateConvers = loadDateFile(finename);
            conversations.putAll(conversations);
        }
    }

    public void shutdown(){
        saveAllConversations();
        scheduler.shutdown();
    }

}
