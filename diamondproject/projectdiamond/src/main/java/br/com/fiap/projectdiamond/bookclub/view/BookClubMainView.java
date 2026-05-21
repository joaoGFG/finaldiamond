package br.com.fiap.projectdiamond.bookclub.view;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import br.com.fiap.projectdiamond.bookclub.model.Book;
import br.com.fiap.projectdiamond.bookclub.model.ClubMeeting;
import br.com.fiap.projectdiamond.bookclub.model.RecommendationLog;
import br.com.fiap.projectdiamond.bookclub.service.BookService;
import br.com.fiap.projectdiamond.bookclub.service.ClubMeetingService;
import br.com.fiap.projectdiamond.bookclub.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Route("")
@RequiredArgsConstructor
public class BookClubMainView extends VerticalLayout {

    private final BookService bookService;
    private final ClubMeetingService clubMeetingService;
    private final RecommendationService recommendationService;

    private Grid<Book> bookGrid;
    private Grid<ClubMeeting> meetingGrid;
    private Grid<RecommendationLog> recommendationGrid;

    @Override
    protected void onAttach(com.vaadin.flow.component.AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        initializeLayout();
    }

    private void initializeLayout() {
        setSpacing(true);
        setPadding(true);
        setWidth("100%");

        // Header
        add(createHeader());

        // Tabs for different sections
        add(createTabsContainer());
    }

    private Component createHeader() {
        VerticalLayout header = new VerticalLayout();
        header.setSpacing(false);
        header.setPadding(false);

        H1 title = new H1("📚 Book Club Diamond");
        Paragraph subtitle = new Paragraph("Explore livros, reuniões e recomendações com IA");

        header.add(title, subtitle);
        return header;
    }

    private Component createTabsContainer() {
        Tab booksTab = new Tab("Livros");
        Tab meetingsTab = new Tab("Reuniões");
        Tab recommendationsTab = new Tab("Recomendações IA");

        VerticalLayout booksContent = createBooksSection();
        VerticalLayout meetingsContent = createMeetingsSection();
        VerticalLayout recommendationsContent = createRecommendationsSection();

        Div tabContentContainer = new Div(booksContent, meetingsContent, recommendationsContent);

        booksContent.setVisible(true);
        meetingsContent.setVisible(false);
        recommendationsContent.setVisible(false);

        Tabs tabs = new Tabs(booksTab, meetingsTab, recommendationsTab);

        tabs.addSelectedChangeListener(event -> {
            booksContent.setVisible(false);
            meetingsContent.setVisible(false);
            recommendationsContent.setVisible(false);

            if (event.getSelectedTab() == booksTab) {
                booksContent.setVisible(true);
                refreshBooksGrid();
            } else if (event.getSelectedTab() == meetingsTab) {
                meetingsContent.setVisible(true);
                refreshMeetingsGrid();
            } else if (event.getSelectedTab() == recommendationsTab) {
                recommendationsContent.setVisible(true);
                refreshRecommendationsGrid();
            }
        });

        VerticalLayout container = new VerticalLayout();
        container.setSpacing(true);
        container.add(tabs, tabContentContainer);
        return container;
    }

    private VerticalLayout createBooksSection() {
        VerticalLayout section = new VerticalLayout();
        section.setSpacing(true);
        section.setPadding(true);

        H2 title = new H2("Acervo de Livros");
        section.add(title);

        TextField searchField = new TextField();
        searchField.setPlaceholder("Buscar por título...");
        searchField.setWidth("300px");

        Button searchButton = new Button("Buscar", event -> {
            String query = searchField.getValue();
            if (!query.isEmpty()) {
                var books = bookService.searchByTitle(query);
                bookGrid.setItems(books);
            } else {
                refreshBooksGrid();
            }
        });

        Button addButton = new Button("➕ Adicionar Livro", event -> openAddBookDialog());
        addButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button refreshButton = new Button("🔄 Atualizar", event -> refreshBooksGrid());

        HorizontalLayout toolbar = new HorizontalLayout(searchField, searchButton, addButton, refreshButton);
        toolbar.setAlignItems(Alignment.CENTER);
        section.add(toolbar);

        // Books Grid
        bookGrid = new Grid<>(Book.class, false);
        bookGrid.addColumn(Book::getId).setHeader("ID").setWidth("80px");
        bookGrid.addColumn(Book::getTitle).setHeader("Título").setFlexGrow(1);
        bookGrid.addColumn(Book::getAuthor).setHeader("Autor").setWidth("150px");
        bookGrid.addColumn(Book::getGenre).setHeader("Gênero").setWidth("120px");
        bookGrid.setWidth("100%");
        bookGrid.setHeight("400px");

        refreshBooksGrid();
        section.add(bookGrid);

        return section;
    }

    private VerticalLayout createMeetingsSection() {
        VerticalLayout section = new VerticalLayout();
        section.setSpacing(true);
        section.setPadding(true);

        H2 title = new H2("Próximas Reuniões");
        section.add(title);

        Button addButton = new Button("➕ Agendar Reunião", event -> openAddMeetingDialog());
        addButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button refreshButton = new Button("🔄 Atualizar", event -> refreshMeetingsGrid());

        HorizontalLayout toolbar = new HorizontalLayout(addButton, refreshButton);
        toolbar.setAlignItems(Alignment.CENTER);
        section.add(toolbar);

        // Meetings Grid
        meetingGrid = new Grid<>(ClubMeeting.class, false);
        meetingGrid.addColumn(ClubMeeting::getId).setHeader("ID").setWidth("80px");
        meetingGrid.addColumn(ClubMeeting::getTopic).setHeader("Tópico").setFlexGrow(1);
        meetingGrid.addColumn(ClubMeeting::getLocation).setHeader("Local").setWidth("150px");
        meetingGrid.addColumn(ClubMeeting::getMeetingDate).setHeader("Data").setWidth("180px");
        meetingGrid.setWidth("100%");
        meetingGrid.setHeight("400px");

        refreshMeetingsGrid();
        section.add(meetingGrid);

        return section;
    }

    private VerticalLayout createRecommendationsSection() {
        VerticalLayout section = new VerticalLayout();
        section.setSpacing(true);
        section.setPadding(true);

        H2 title = new H2("Recomendações com IA");
        section.add(title);

        // AI Recommendation controls
        ComboBox<String> genreCombo = new ComboBox<>("Gênero");
        genreCombo.setItems("Ficção Científica", "Mistério", "Romance", "Fantasia", "Não-Ficção", "Poesia");
        genreCombo.setWidth("200px");

        ComboBox<String> moodCombo = new ComboBox<>("Clima/Intenção");
        moodCombo.setItems("Relaxante", "Estimulante", "Melancólico", "Aventureiro", "Contemplativo");
        moodCombo.setWidth("200px");

        Button generateButton = new Button("✨ Gerar Recomendação", event -> {
            if (genreCombo.getValue() != null && moodCombo.getValue() != null) {
                try {
                    recommendationService.generateAndSaveRecommendation(
                            genreCombo.getValue(),
                            moodCombo.getValue()
                    );
                    refreshRecommendationsGrid();
                    Notification.show("✓ Recomendação gerada com sucesso!");
                } catch (Exception e) {
                    Notification.show("✗ Erro ao gerar recomendação: " + e.getMessage());
                }
            } else {
                Notification.show("Selecione gênero e clima/intenção");
            }
        });
        generateButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button refreshButton = new Button("🔄 Atualizar", event -> refreshRecommendationsGrid());

        HorizontalLayout toolbar = new HorizontalLayout(genreCombo, moodCombo, generateButton, refreshButton);
        toolbar.setAlignItems(Alignment.END);
        section.add(toolbar);

        // Recommendations Grid
        recommendationGrid = new Grid<>(RecommendationLog.class, false);
        recommendationGrid.addColumn(RecommendationLog::getId).setHeader("ID").setWidth("80px");
        recommendationGrid.addColumn(RecommendationLog::getRequestedGenre).setHeader("Gênero").setWidth("130px");
        recommendationGrid.addColumn(RecommendationLog::getRecommendedBook).setHeader("Livro Recomendado").setFlexGrow(1);
        recommendationGrid.addColumn(RecommendationLog::getIntensity).setHeader("Intensidade").setWidth("110px");
        recommendationGrid.setWidth("100%");
        recommendationGrid.setHeight("400px");

        refreshRecommendationsGrid();
        section.add(recommendationGrid);

        return section;
    }

    private void openAddBookDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Adicionar Novo Livro");

        TextField titleField = new TextField("Título");
        titleField.setRequired(true);
        TextField authorField = new TextField("Autor");
        authorField.setRequired(true);
        TextField genreField = new TextField("Gênero");
        genreField.setRequired(true);
        TextField summaryField = new TextField("Resumo");
        summaryField.setHeight("100px");

        VerticalLayout content = new VerticalLayout(titleField, authorField, genreField, summaryField);
        content.setSpacing(true);

        Button saveButton = new Button("Salvar", event -> {
            try {
                if (titleField.isEmpty() || authorField.isEmpty() || genreField.isEmpty()) {
                    Notification.show("Preencha todos os campos obrigatórios");
                    return;
                }
                bookService.create(
                        titleField.getValue(),
                        authorField.getValue(),
                        genreField.getValue(),
                        summaryField.getValue()
                );
                dialog.close();
                refreshBooksGrid();
                Notification.show("✓ Livro adicionado com sucesso!");
            } catch (Exception e) {
                Notification.show("✗ Erro ao adicionar livro: " + e.getMessage());
            }
        });

        Button cancelButton = new Button("Cancelar", event -> dialog.close());

        dialog.add(content);
        dialog.getFooter().add(cancelButton, saveButton);
        dialog.open();
    }

    private void openAddMeetingDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Agendar Nova Reunião");

        TextField topicField = new TextField("Tópico");
        topicField.setRequired(true);
        TextField locationField = new TextField("Local");
        locationField.setRequired(true);

        VerticalLayout content = new VerticalLayout(topicField, locationField);
        content.setSpacing(true);

        Button saveButton = new Button("Agendar", event -> {
            try {
                if (topicField.isEmpty() || locationField.isEmpty()) {
                    Notification.show("Preencha todos os campos obrigatórios");
                    return;
                }
                clubMeetingService.create(
                        topicField.getValue(),
                        locationField.getValue(),
                        java.time.LocalDateTime.now().plusDays(7)
                );
                dialog.close();
                refreshMeetingsGrid();
                Notification.show("✓ Reunião agendada com sucesso!");
            } catch (Exception e) {
                Notification.show("✗ Erro ao agendar reunião: " + e.getMessage());
            }
        });

        Button cancelButton = new Button("Cancelar", event -> dialog.close());

        dialog.add(content);
        dialog.getFooter().add(cancelButton, saveButton);
        dialog.open();
    }

    private void refreshBooksGrid() {
        Pageable pageable = PageRequest.of(0, 50);
        var books = bookService.findAll(pageable).getContent();
        bookGrid.setItems(books);
    }

    private void refreshMeetingsGrid() {
        try {
            var meetings = clubMeetingService.findUpcoming();
            meetingGrid.setItems(meetings);
        } catch (Exception e) {
            meetingGrid.setItems();
        }
    }

    private void refreshRecommendationsGrid() {
        try {
            var recommendations = recommendationService.getAllRecommendationLogs();
            recommendationGrid.setItems(recommendations);
        } catch (Exception e) {
            recommendationGrid.setItems();
        }
    }
}
