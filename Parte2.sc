// Como resuelves esto con prigramacion funcional-------------------------------------------------------

def myMethod(datos: List[Double]): Double = {
  val promedio = datos.sum / datos.size
  val sumaCuadrados = datos.map(x => math.pow(x - promedio, 2)).sum
  math.sqrt(sumaCuadrados / datos.size)
}



// ---------------------------------------------------------
// Pregunta 2
// Transformación de calificaciones con función de orden superior
// ---------------------------------------------------------

def transformarNotas(
                      notas: List[Double],
                      politica: Double => Double
                    ): List[Double] = {
  notas.map(politica)
}

// Ejemplos de políticas (opcionales)
val redondear: Double => Double = n => Math.round(n).toDouble
val bonificar: Double => Double = n => n + 0.5
val penalizarAltas: Double => Double = n => if (n > 9) n - 0.3 else n



// ---------------------------------------------------------
// Pregunta 3
// Conversión de función anónima a función con nombre
// ---------------------------------------------------------

def generadorSaludo(fraseBase: String): String => String = {
  nombre => s"$fraseBase, $nombre!"
}

// Versión currificada (equivalente, opcional)
def generadorSaludo2(fraseBase: String)(nombre: String): String =
  s"$fraseBase, $nombre!"
