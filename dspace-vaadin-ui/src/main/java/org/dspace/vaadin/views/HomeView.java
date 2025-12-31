package org.dspace.vaadin.views;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Home view for DSpace Vaadin UI.
 * Provides welcome page and quick access to main functions.
 */
@PageTitle("Home")
@Route(value = "", layout = MainLayout.class)
public class HomeView extends VerticalLayout {

    public HomeView() {
        setSpacing(false);

        H2 header = new H2("Welcome to DSpace");
        add(header);

        Paragraph description = new Paragraph(
            "DSpace is a digital repository platform for academic and research institutions. " +
            "Use the navigation menu to browse communities, search content, or submit new items."
        );
        add(description);

        setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setDefaultHorizontalComponentAlignment(Alignment.CENTER);
        getStyle().set("text-align", "center");
    }
}
