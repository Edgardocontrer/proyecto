data class LiquidacionSueldo(
    val empleado: Empleado,
    val descuentoAFP: Double,
    val descuentoSalud: Double,
    val descuentoCesantia: Double,
    val sueldoLiquido: Double
) {
    companion object {
        fun generar(empleado: Empleado): LiquidacionSueldo {
            val afp = empleado.sueldoBruto * empleado.afp.tasa
            val salud = empleado.sueldoBruto * 0.07
            val cesantia = empleado.sueldoBruto * 0.006
            val liquido = empleado.sueldoBruto - (afp + salud + cesantia)

            return LiquidacionSueldo(
                empleado,
                afp,
                salud,
                cesantia,
                liquido
            )
        }
    }
}
