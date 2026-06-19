package com.company.lab9fin.view.tourist;

import com.company.lab9fin.app.Methods;
import com.company.lab9fin.entity.Tourist;
import com.company.lab9fin.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@Route(value = "tourists", layout = MainView.class)
@ViewController("Tourist.list")
@ViewDescriptor("tourist-list-view.xml")
@LookupComponent("touristsDataGrid")
public class TouristListView extends StandardListView<Tourist> {

    @Autowired
    private Methods methods;

    @Autowired
    private Notifications notifications;

    @ViewComponent
    private JmixButton countButton;

    @ViewComponent
    private JmixButton avgButton;

    @ViewComponent
    private JmixButton maxButton;

    @ViewComponent
    private JmixButton sumButton;

    @ViewComponent
    private JmixButton showSelectedButton;

    @ViewComponent
    private DataGrid<Tourist> touristsDataGrid;

    @Subscribe
    public void onInit(final InitEvent event) {
        countButton.addClickListener(e -> showCount());
        avgButton.addClickListener(e -> showAvg());
        maxButton.addClickListener(e -> showMax());
        sumButton.addClickListener(e -> showSum());
        showSelectedButton.addClickListener(e -> showSelectedTourist());
    }

    private void showCount() {
        long count = methods.getTouristsCount();
        notifications.create("Всего туристов: " + count)
                .show();
    }

    private void showAvg() {
        Double avg = methods.getAverageVisitedCountJpql();
        notifications.create("Среднее количество маршрутов: " + (avg != null ? avg : 0))
                .show();
    }

    private void showMax() {
        Integer max = methods.getMaxVisitedCountJava();
        notifications.create("Максимум маршрутов: " + max)
                .show();
    }

    private void showSum() {
        Long sum = methods.getSumVisitedCountJpql();
        notifications.create("Сумма маршрутов: " + (sum != null ? sum : 0))
                .show();
    }

    private void showSelectedTourist() {
        Tourist selected = touristsDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.create("Сначала выберите туриста в таблице")
                    .withType(Notifications.Type.WARNING)
                    .show();
            return;
        }
        Tourist tourist = methods.getTouristById(selected.getId());
        if (tourist != null) {
            String msg = "ФИО: " + tourist.getFullName() +
                    "\nБаза: " + (tourist.getResortBase() != null ? tourist.getResortBase().getName() : "нет");
            notifications.create(msg).show();
        }
    }
}