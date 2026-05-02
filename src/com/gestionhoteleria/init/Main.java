package com.gestionhoteleria.init;

import com.formdev.flatlaf.*;
import com.formdev.flatlaf.intellijthemes.*;
import com.gestionhoteleria.mvc.controllers.ControllerHotel;

public class Main {

	public static void main(String[] args) {
		FlatDarkPurpleIJTheme.setup();
		new ControllerHotel().init();
	}

}
