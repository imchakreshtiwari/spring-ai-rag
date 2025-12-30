package com.rag.springai_rag.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/rag")
public class WebSearchRAGController {

    private final ChatClient webSearchchatClient;

    private final VectorStore vectorStore;

    @Value("classpath:promptTemplate.st")
    Resource promptTemplateResource;

    @Value("classpath:pdfPromptTemplate.st")
    Resource pdfPromptTemplateResource;

    public WebSearchRAGController(
            @Qualifier("webSearchRAGChatClient") ChatClient webSearchchatClient,
                                  VectorStore vectorStore) {
        this.webSearchchatClient = webSearchchatClient;
        this.vectorStore = vectorStore;
    }

    @GetMapping("/web-search/chat")
    public ResponseEntity<String> webSearchChat(@RequestParam("username")
                                                String username, @RequestParam("message") String message) {
        String answer = webSearchchatClient.prompt()
                .advisors(a -> a.param(CONVERSATION_ID, username))
                .user(message)
                .call().content();
        return ResponseEntity.ok(answer);
    }

}
