class Repositorio {
    val afps = mutableListOf<AFP>()
    val empleados = mutableListOf<Empleado>()
    val liquidaciones = mutableListOf<LiquidacionSueldo>()

    fun agregarEmpleado(empleado: Empleado) {
        empleados.add(empleado)
    }

    fun eliminarEmpleado(rut: String) {
        empleados.removeIf { it.rut == rut }
    }

    fun generarLiquidacion(rut: String): LiquidacionSueldo? {
        val empleado = empleados.find { it.rut == rut }
        return if (empleado != null) {
            val liquidacion = LiquidacionSueldo.generar(empleado)
            liquidaciones.add(liquidacion)
            liquidacion
        } else null
    }
}
