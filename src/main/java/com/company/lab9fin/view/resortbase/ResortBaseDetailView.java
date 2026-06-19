package com.company.lab9fin.view.resortbase;

import com.company.lab9fin.entity.ResortBase;
import com.company.lab9fin.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "resort-bases/:id", layout = MainView.class)
@ViewController(id = "ResortBase.detail")
@ViewDescriptor(path = "resort-base-detail-view.xml")
@EditedEntityContainer("resortBaseDc")
public class ResortBaseDetailView extends StandardDetailView<ResortBase> {
}