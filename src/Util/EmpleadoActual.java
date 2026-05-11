package Util;

import Bl.Empleado;

public class EmpleadoActual {
    private static Empleado empleadoActual;

    private EmpleadoActual() {}

    public static Empleado getEmpleado() {
        return empleadoActual;
    }

    public static void setEmpleado(Empleado empleado) {
        empleadoActual = empleado;
    }
}
