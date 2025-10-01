fun main() {
    val repo = Repositorio()

    // AFP de ejemplo
    repo.afps.add(AFP("Habitat", 0.1))
    repo.afps.add(AFP("Cuprum", 0.12))
    repo.afps.add(AFP("Modelo", 0.08))

    // Empleados de prueba
    val e1 = Empleado("11.111.111-1", "Ana Torres", 1200000.0,
        Direccion("Los Olivos", 123, "Santiago"), repo.afps[0])
    val e2 = Empleado("22.222.222-2", "Pedro Díaz", 950000.0,
        Direccion("La Florida", 45, "Concepción"), repo.afps[1])
    val e3 = Empleado("33.333.333-3", "María López", 1500000.0,
        Direccion("San Martín", 77, "Valparaíso"), repo.afps[2])

    repo.agregarEmpleado(e1)
    repo.agregarEmpleado(e2)
    repo.agregarEmpleado(e3)

    var opcion: Int
    do {
        println("\n===== MENÚ PRINCIPAL =====")
        println("1. Listar empleados")
        println("2. Agregar empleado")
        println("3. Generar liquidación por RUT")
        println("4. Listar liquidaciones")
        println("5. Filtrar empleados por AFP")
        println("6. Eliminar empleado")
        println("7. Salir")
        print("Ingrese opción: ")

        opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                println("\n--- Empleados ---")
                repo.empleados.forEach { println(it) }
            }
            2 -> {
                println("Ingrese RUT:")
                val rut = readln()
                println("Ingrese nombre:")
                val nombre = readln()
                println("Ingrese sueldo bruto:")
                val sueldo = readln().toDouble()
                println("Ingrese calle:")
                val calle = readln()
                println("Ingrese número:")
                val numero = readln().toInt()
                println("Ingrese ciudad:")
                val ciudad = readln()
                println("Seleccione AFP:")
                repo.afps.forEachIndexed { i, afp -> println("${i+1}. ${afp.nombre}") }
                val idx = readln().toInt() - 1
                val empleado = Empleado(rut, nombre, sueldo, Direccion(calle, numero, ciudad), repo.afps[idx])
                repo.agregarEmpleado(empleado)
                println("Empleado agregado correctamente.")
            }
            3 -> {
                println("Ingrese RUT del empleado:")
                val rut = readln()
                val liq = repo.generarLiquidacion(rut)
                if (liq != null) println("Liquidación generada: $liq")
                else println("Empleado no encontrado.")
            }
            4 -> {
                println("\n--- Liquidaciones ---")
                repo.liquidaciones.forEach { println(it) }

                val totalDescuentos = repo.liquidaciones.sumOf { it.descuentoAFP + it.descuentoSalud + it.descuentoCesantia }
                println("TOTAL DESCUENTOS NÓMINA: $totalDescuentos")
            }
            5 -> {
                println("Seleccione AFP para filtrar:")
                repo.afps.forEachIndexed { i, afp -> println("${i+1}. ${afp.nombre}") }
                val idx = readln().toInt() - 1
                val seleccionada = repo.afps[idx]
                val filtrados = repo.empleados.filter { it.afp == seleccionada }
                    .sortedByDescending { emp ->
                        repo.liquidaciones.find { it.empleado == emp }?.sueldoLiquido ?: emp.sueldoBruto
                    }
                println("\nEmpleados en ${seleccionada.nombre}:")
                filtrados.forEach { println(it) }
            }
            6 -> {
                println("Ingrese RUT del empleado a eliminar:")
                val rut = readln()
                repo.eliminarEmpleado(rut)
                println("Empleado eliminado.")
            }
            7 -> println("Saliendo del sistema...")
            else -> println("Opción no válida.")
        }
    } while (opcion != 7)
}
