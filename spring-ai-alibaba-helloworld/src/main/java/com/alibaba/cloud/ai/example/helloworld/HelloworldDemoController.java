package com.alibaba.cloud.ai.example.helloworld;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/helloworlddemo")
public class HelloworldDemoController {

    ChatClient chatClient;
    public HelloworldDemoController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("你是一个生活应答小助手，懂得所有生活常识")
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(MessageWindowChatMemory.builder().build()).build())
                .defaultOptions(ChatOptions.builder().topP(0.7).build())
                .build();
    }

    @GetMapping("/simple/chat")
    public String simpleChat(@RequestParam(defaultValue = "你好，请简单介绍一下自己") String query) {
        return this.chatClient.prompt(query).call().content();
    }

    @GetMapping("/stream/chat")
    public Flux<String> streamChat(HttpServletResponse httpServletResponse, @RequestParam(defaultValue = "你好，请简单介绍一下自己") String query) {
        httpServletResponse.setCharacterEncoding("UTF-8");
        return this.chatClient.prompt(query).stream().content();
    }

    @GetMapping("/stream/chat/{conversationId}")
    public Flux<String> streamConversationId(HttpServletResponse response, @PathVariable String conversationId,
                                           @RequestParam(defaultValue = "你好，请简单介绍一下自己") String query) {
        response.setCharacterEncoding("UTF-8");
        return this.chatClient.prompt(query).advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId)).stream().content();
    }

    @GetMapping("/string/options/chat")
    public String stringWithOptions(HttpServletResponse response,
                                    @RequestParam(defaultValue = "你好，请简单介绍一下自己") String query,
                                    @RequestParam(defaultValue = "0.7") double topP,
                                     @RequestParam(defaultValue = "0.9") double temperature,
                                     @RequestParam(defaultValue = "50") int maxTokens) {
        response.setCharacterEncoding("UTF-8");
        return this.chatClient.prompt(query).options(ChatOptions.builder()
                        .topP(topP)
                        .temperature(temperature)
                        .maxTokens(maxTokens)
                        .build()).call().content();
    }
}
