package com.company.lab9fin.view.routes;

import com.company.lab9fin.entity.Routes;
import com.company.lab9fin.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "routeses", layout = MainView.class)
@ViewController(id = "Routes.list")
@ViewDescriptor(path = "routes-list-view.xml")
@LookupComponent("routesesDataGrid")
@DialogMode(width = "64em")
public class RoutesListView extends StandardListView<Routes> {
}