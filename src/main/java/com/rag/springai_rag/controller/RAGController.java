package com.rag.springai_rag.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/rag")
public class RAGController {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:promptTemplate.st")
    Resource promptTemplateResource;

    @Value("classpath:pdfPromptTemplate.st")
    Resource pdfPromptTemplateResource;

    public RAGController(ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }


    @GetMapping("/random-chat")
    public ResponseEntity<String> randomChat(@RequestParam("username") String username,
                                             @RequestParam("message") String message) {
        SearchRequest searchRequest =
                SearchRequest.builder().query(message).topK(3).similarityThreshold(0.5).build();
        List<Document> documentList = vectorStore.similaritySearch(searchRequest);
        String similarContext = documentList.stream().map(Document::getText)
                .collect(Collectors.joining(System.lineSeparator()));

        String answer = chatClient.prompt().system(promptSystemSpec ->
                promptSystemSpec.text(promptTemplateResource)
                        .param("documents", similarContext))
                .advisors(a -> a.param(CONVERSATION_ID, username))
                .user(message)
                .call().content();
        return ResponseEntity.ok(answer);

    }

    @GetMapping("/pdf-chat")
    public ResponseEntity<String> pdfChat(@RequestParam("username") String username,
                                          @RequestParam("message") String message) {
        SearchRequest searchRequest =
                SearchRequest.builder().query(message).topK(3).similarityThreshold(0.5).build();
        List<Document> documentList = vectorStore.similaritySearch(searchRequest);
        String similarContext = documentList.stream().map(Document::getText)
                .collect(Collectors.joining(System.lineSeparator()));

        String answer = chatClient.prompt().system(promptSystemSpec ->
                        promptSystemSpec.text(pdfPromptTemplateResource)
                                .param("documents", similarContext))
                .advisors(a -> a.param(CONVERSATION_ID, username))
                .user(message)
                .call().content();
        return ResponseEntity.ok(answer);
    }

    @GetMapping("/pdf-chat-new")
    public ResponseEntity<String> pdfChatNew(@RequestParam("username") String username,
                                          @RequestParam("message") String message) {
//        SearchRequest searchRequest =
//                SearchRequest.builder().query(message).topK(3).similarityThreshold(0.5).build();
//        List<Document> documentList = vectorStore.similaritySearch(searchRequest);
//        String similarContext = documentList.stream().map(Document::getText)
//                .collect(Collectors.joining(System.lineSeparator()));

        String answer = chatClient.prompt()
//                .system(promptSystemSpec ->
//                        promptSystemSpec.text(pdfPromptTemplateResource)
//                                .param("documents", similarContext))
                .advisors(a -> a.param(CONVERSATION_ID, username))
                .user(message)
                .call().content();
        return ResponseEntity.ok(answer);
    }
}


