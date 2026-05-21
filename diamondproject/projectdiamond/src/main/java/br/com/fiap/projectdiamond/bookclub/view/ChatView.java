package br.com.fiap.projectdiamond.bookclub.view;

import br.com.fiap.projectdiamond.bookclub.service.ChatService;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageInputI18n;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Route("")
@PageTitle("Clube do Livro IA")
public class ChatView extends VerticalLayout {

    private final ChatService chatService;
    private final MessageList messageList = new MessageList();
    private final List<MessageListItem> messages = new ArrayList<>();

    public ChatView(ChatService chatService) {
        this.chatService = chatService;

        setSizeFull();
        messageList.setSizeFull();

        MessageInput messageInput = new MessageInput();
        messageInput.setWidthFull();
        messageInput.setI18n(new MessageInputI18n().setMessage("Pergunte algo ao assistente...").setSend("Enviar"));
        
        messageInput.addSubmitListener(this::sendMessage);

        add(messageList, messageInput);
    }

    private void sendMessage(MessageInput.SubmitEvent event) {
        String text = event.getValue();

        MessageListItem userMessage = new MessageListItem(text, Instant.now(), "Você");
        userMessage.setUserColorIndex(1); 
        messages.add(userMessage);
        messageList.setItems(messages);

        try {
            String aiResponse = chatService.sendMessage(text);

            MessageListItem aiMessage = new MessageListItem(aiResponse, Instant.now(), "Assistente Literário");
            aiMessage.setUserColorIndex(2); // Cor diferente para a IA
            messages.add(aiMessage);
            messageList.setItems(messages);
            
        } catch (Exception e) {
            MessageListItem errorMessage = new MessageListItem("Desculpe, ocorreu um erro ao contatar a IA: " + e.getMessage(), Instant.now(), "Sistema");
            errorMessage.setUserColorIndex(3);
            messages.add(errorMessage);
            messageList.setItems(messages);
        }
    }
}