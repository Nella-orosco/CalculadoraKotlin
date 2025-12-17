/**
 * Calculadora modular hecha en Kotlin.
 *
 * Este programa es una calculadora por consola que muestra un menú
 * y permite hacer operaciones matemáticas básicas como sumar,
 * restar, multiplicar, etc.
 *
 * El código está dividido en funciones para que sea más fácil
 * de entender y de mantener.
 *
 * @author Anthonella Orosco
 * @since 2025-12-15
 */

import org.example.*
import kotlin.math.sqrt


/**
 * Función principal del programa.
 *
 * Desde aquí se inicia la ejecución de la aplicación.
 * Primero se muestra el menú y luego se gestiona la opción
 * que el usuario elija.
 */
fun main() {
    triaOpcioMenu()

}

/**
 * Muestra por pantalla el menú de la calculadora
 * con todas las opciones disponibles.
 */
fun mostrarMenu() {
    val menu: String = """
    ╔══════════════════════════════════╗
    ║        $BLACK_BOLD_BRIGHT MENÚ $RESET                    ║
    ╠══════════════════════════════════╣
    ║ 1.$PURPLE Sumar $RESET                        ║
    ║ 2.$RED Restar  $RESET                      ║
    ║ 3.$CYAN Multiplicar $RESET                  ║
    ║ 4.$YELLOW Dividir  $RESET                     ║
    ║ 5.$GREEN Quadrat   $RESET                    ║
    ║ 6.$BLUE Arrel quadrada    $RESET            ║
    ║ 7.$BLACK Factorial  $RESET                   ║
    ║ 0.$RED_BOLD_BRIGHT Sortir $RESET                       ║
    ╚══════════════════════════════════╝    
    """.trimIndent()

    println(menu)
}

/**
 * Pide al usuario una opción del menú y
 * llama a la función correspondiente según
 * la opción seleccionada.
 *
 * El menú se repite hasta que el usuario
 * elige la opción 0 (salir).
 */
fun triaOpcioMenu() {
    var opcion: Int = 0

    do {
        mostrarMenu()

        val usuario = readInt(
            "Selecciona una opción:",
            "Vamos, no es tan dificil introducir un número",
            "Muy cerca, es: entre el 0 y el 7",
            0,
            7
        )

        opcion = usuario

        when (opcion) {
            1 -> sumar()
            2 -> resta()
            3 -> multiplicar()
            4 -> dividir()
            5 -> quadrat()
            6 -> cuadrada()
            7 -> factorial()
            0 -> println(
                """
                $RED_BOLD_BRIGHT ✧·͙༓⋆  ━━━━━ ❖  HAZ SALIDO  ❖ ━━━━━  ⋆༓·͙✧
                
                ➤ ¡Hasta pronto! ✦👋✦ 
                $RESET
                """.trimIndent()
            )
        }

    } while (opcion != 0)
}

/**
 * Suma varios números enteros introducidos
 * por el usuario.
 *
 * @return el resultado de la suma
 */
fun sumar(){
    println(" ✧·͙༓⋆  ━━━━━ ❖  $PURPLE SUMA DE NÚMEROS $RESET ❖ ━━━━━  ⋆༓·͙✧")
    val total : Int = readInt("➤ Número de valores a sumar:", "¿En serio crees que se puede sumar eso?")
    var result : Int = 0
    for (i in 1 .. total){
        var num1 : Int = readInt("➤ Ingresa tu número:", "COMO VAMOS A SUMAR ESTO")
        result += num1
    }

    println("➤ El resultat és: ✦$result✦ ")
}

/**
 * Resta varios números enteros introducidos
 * por el usuario.
 *
 * @return el resultado de la resta
 */
fun resta(){
    println(" ✧·͙༓⋆  ━━━━━ ❖ $RED RESTA DE NÚMEROS $RESET  ❖ ━━━━━  ⋆༓·͙✧")
    val total : Int = readInt("➤ Número de valores a restar:", "¿En serio crees que se puede restar eso?")
    var result : Int = 0
    for (i in 1 .. total){
        var num1 : Int = readInt("➤ Ingresa tu número:", "COMO VAMOS A RESTAR ESTO")
        result -= num1
    }

    println("➤ El resultat és: ✦$result✦ ")
}

/**
 * Multiplica varios números enteros introducidos
 * por el usuario.
 *
 * @return el resultado de la multiplicación
 */
fun multiplicar(){
    println(" ✧·͙༓⋆  ━━━━━ ❖ $CYAN  MULTIPLICIÓ DE NÚMEROS  $RESET ❖ ━━━━━  ⋆༓·͙✧")
    val total : Int = readInt("➤ Número de valores a multiplicar:", "¿En serio crees que se puede multiplicar eso?")
    var result : Int = 1
    for (i in 1 .. total){
        var num1 : Int = readInt("➤ Ingresa tu número:", "COMO VAMOS A MULTIPLICAR ESTO")
        result *= num1
    }

    println("➤ El resultat és: ✦$result✦ ")
}

/**
 * Divide varios números enteros.
 *
 * Se controla que el divisor no sea cero
 * para evitar errores.
 *
 * @return el resultado de la división
 */
fun dividir(){
    println("✧·͙༓⋆  ━━━━━ ❖ $YELLOW  DIVISION DE NÚMEROS $RESET  ❖ ━━━━━  ⋆༓·͙✧")
    val total : Int = readInt("➤ Número de valores a dividir:", "¿En serio crees que se puede dividir eso?")

    if(total <= 0){
        println("➤ No hay números para dividir")
        return
    }

    var result : Double = readInt("➤ Ingresa tu número:", "COMO VAMOS A DIVIDIR ESTO").toDouble()

    for (i in 2 .. total){
        val num : Double = readInt("➤ Ingresa tu número:", "COMO VAMOS A DIVIDIR ESTO").toDouble()
        if(num == 0.0){
            println("➤ Error: No se puede dividir entre 0")
            return
        }
        result /= num
    }

    // Para mostrar como decimal en caso lo sea.
    if(result % 1.0 == 0.0){
        println("➤ El resultat és: ✦${result.toInt()}✦ ")
    } else {
        println("➤ El resultat és: ✦$result✦ ")
    }
}


/**
 * Calcula el cuadrado de un número entero.
 *
 * @return el cuadrado del número
 */
fun quadrat(){
    println("✧·͙༓⋆  ━━━━━ ❖ $GREEN QUADRAT DE NÚMEROS  $RESET ❖ ━━━━━  ⋆༓·͙✧")
    println("➤ Número:")
    val num1: Int = readInt("➤ Ingresa el número:", "¿En serio?")

    val result : Int = num1 * num1
    println("➤ El resultat és: ✦$result✦")
}

/**
 * Calcula la raíz cuadrada de un número.
 *
 * @return la raíz cuadrada del número introducido
 */
fun cuadrada() {
    println("✧·͙༓⋆  ━━━━━ ❖ $BLUE ARREL QUADRADA DE NÚMEROS $RESET ❖ ━━━━━  ⋆༓·͙✧")
    print("➤ Número: ")

    val num1 = readFloat("➤ Ingresa el número:", "¿En serio?")

    val result = sqrt(num1)

    println("➤ El resultat és: ✦ $result ✦")
}

/**
 * Calcula el factorial de un número entero positivo.
 *
 * @return el factorial del número
 */
fun factorial(){
    println("✧·͙༓⋆  ━━━━━ ❖ $BLACK FACTORIAL DE NÚMEROS $RESET ❖ ━━━━━  ⋆༓·͙✧")
    print("➤ Número: ")

    val n = readInt("➤ Ingresa el número:", "¿En serio?")
    var resultado = 1L

    for (i in 1..n) {
        resultado *= i
    }

    println("➤ El resultat és: ✦ $resultado ✦")
}
