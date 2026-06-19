package com.company.lab9fin.view.routes;

import com.company.lab9fin.entity.Routes;
import com.company.lab9fin.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "routeses/:id", layout = MainView.class)
@ViewController(id = "Routes.detail")
@ViewDescriptor(path = "routes-detail-view.xml")
@EditedEntityContainer("routesDc")
public class RoutesDetailView extends StandardDetailView<Routes> {
}