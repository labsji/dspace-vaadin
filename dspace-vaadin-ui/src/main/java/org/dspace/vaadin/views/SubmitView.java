package org.dspace.vaadin.views;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Submit view for DSpace Vaadin UI.
 * Provides item submission functionality.
 */
@PageTitle("Submit Item")
@Route(value = "submit", layout = MainLayout.class)
public class SubmitView extends VerticalLayout {

    public SubmitView() {
        H2 header = new H2("Submit New Item");
        add(header);

        Paragraph info = new Paragraph(
            "Item submission functionality will be implemented in future iterations. " +
            "This view demonstrates the navigation structure and routing capabilities."
        );
        add(info);

        setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setDefaultHorizontalComponentAlignment(Alignment.CENTER);
        getStyle().set("text-align", "center");
    }
}
