package com.company.lab9fin.view.resortbase;

import com.company.lab9fin.entity.ResortBase;
import com.company.lab9fin.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "resort-bases", layout = MainView.class)
@ViewController(id = "ResortBase.list")
@ViewDescriptor(path = "resort-base-list-view.xml")
@LookupComponent("resortBasesDataGrid")
@DialogMode(width = "64em")
public class ResortBaseListView extends StandardListView<ResortBase> {
}