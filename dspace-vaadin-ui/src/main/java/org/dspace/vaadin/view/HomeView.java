package org.dspace.vaadin.view;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "", layout = MainLayout.class)
@PageTitle("DSpace Vaadin - Home")
public class HomeView extends VerticalLayout {

    public HomeView() {
        setSpacing(false);
        
        add(new H2("Welcome to DSpace Vaadin"));
        add(new Paragraph("A modern Vaadin-based interface for DSpace digital repository."));
        
        setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setDefaultHorizontalComponentAlignment(Alignment.CENTER);
        getStyle().set("text-align", "center");
    }
}
