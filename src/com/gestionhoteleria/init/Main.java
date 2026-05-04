package com.gestionhoteleria.init;

import com.gestionhoteleria.mvc.controllers.*;
import com.formdev.flatlaf.intellijthemes.*;

public class Main {

    public static void main(String[] args) {
        FlatDarkPurpleIJTheme.setup();
        new ControllerHotel().init();
    }

}