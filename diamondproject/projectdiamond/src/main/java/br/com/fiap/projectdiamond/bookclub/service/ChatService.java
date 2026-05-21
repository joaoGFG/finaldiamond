package br.com.fiap.projectdiamond.bookclub.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                        Você é o assistente dedicado do nosso Clube do Livro.
                        Sua missão é auxiliar membros com recomendações de livros e discussões.
                        Responda sempre em português do Brasil de forma clara e profissional.
                        
                        Diretrizes importantes:
                        - Não invente livros ou fatos.
                        - Mantenha conversas focadas no contexto do clube do livro e de literatura.
                        - Seja amigável e encorajador.
                        """)
                .build();
    }

    public String sendMessage(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}