package com.gestionhoteleria.init;

import com.formdev.flatlaf.*;
import com.gestionhoteleria.mvc.controllers.ControllerHotel;

public class Main {

	public static void main(String[] args) {
		FlatDarkLaf.setup();
		new ControllerHotel().init();
	}

}
