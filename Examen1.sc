//Primer ejercicio:
def myMethod(datos: List[Double]): Double = {

  val promedio = datos.sum / datos.size
  val sumaCuadrados =
    datos.map(x => x - promedio).map(d => d * d).sum
  math.sqrt(sumaCuadrados / datos.size)
}
myMethod(List(2,4,6,8))
//Segundo ejercicio:
def transformarCalificaciones(calificaciones: List[Double], politica: Double => Double): List[Double] =
  val sumarMedioPunto: Double => Double = nota => {
    val bonificacion = 1.0
    val notaBonus = nota + bonificacion
    val notaFinal =
      if (notaConBonus > 10.0) 10.0 else notaBounus
    notaFinal
  }

  calificaciones.map(politica)
  transformarCalificaciones(List(7.0, 8.5, 9.8, 6.0), n => n + 1.0)

//tercer ejercicio
def generadorSaludoAnonimo(fraseBase: String): String => String =
                          (nombre: String) => s"$fraseBase, $nombre!"


generadorSaludo("Buenos días")("Julian")




