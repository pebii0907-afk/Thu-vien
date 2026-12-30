package com.thuvien.controller;

import com.thuvien.view.MainView;

/**
 * MainController - Điều phối chung cho MainView.
 */
public class MainController {

    private final MainView mainView;

    public MainController(MainView mainView) {
        this.mainView = mainView;
    }

    public MainView getMainView() {
        return mainView;
    }
}
