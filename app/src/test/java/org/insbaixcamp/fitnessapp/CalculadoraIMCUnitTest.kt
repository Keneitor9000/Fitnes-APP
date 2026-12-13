package org.insbaixcamp.fitnessapp

import org.insbaixcamp.fitnessapp.utils.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {

    // --- Proves Originals (7 mètodes) ---
    @Test
    fun testCalcularIMC_ValorsStandard() {
        val resultat = CalculadoraIMC.calcularIMC(70.0, 175)
        assertEquals(22.86, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_AlçadaBaixa() {
        val resultat = CalculadoraIMC.calcularIMC(50.0, 150)
        assertEquals(22.22, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_AlçadaAlta() {
        val resultat = CalculadoraIMC.calcularIMC(90.0, 190)
        assertEquals(24.93, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_PesVariat() {
        val resultat = CalculadoraIMC.calcularIMC(55.0, 160)
        assertEquals(21.48, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_PesZero() {
        val resultat = CalculadoraIMC.calcularIMC(0.0, 170)
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida() {
        val resultat1 = CalculadoraIMC.calcularIMC(70.0, 0)
        val resultat2 = CalculadoraIMC.calcularIMC(70.0, -10)
        assertEquals(0.0, resultat1, 0.000001)
        assertEquals(0.0, resultat2, 0.000001)
    }

    @Test
    fun testCalcularIMC_PesNegatiu() {
        val resultat = CalculadoraIMC.calcularIMC(-5.0, 170)
        assertEquals(0.0, resultat, 0.000001)
    }

    // --- Exemple guiat (Activitat 2) ---
    @Test
    fun calcularIMC_pes80Alcada200_retorna20() {
        // Arrange
        val pes = 80.0
        val alcada = 200

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(20.0, resultat, 0.000001)
    }

    // --- Exercici autònom (Casos U01 a U05) ---
    @Test
    fun calcularIMC_U01_pesDecimal_retorna23_67() {
        // Arrange
        val pes = 72.5
        val alcada = 175

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(23.67, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U02_arrodoniment_retorna21_72() {
        // Arrange
        val pes = 65.0
        val alcada = 173

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(21.72, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U03_limitMatematic_retorna10000() {
        // Arrange
        val pes = 1.0
        val alcada = 1

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(10000.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U04_valorsNuls_retorna0() {
        // Arrange
        val pes = 0.0
        val alcada = 0

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U05_pesNegatiuApropDeZero_retorna0() {
        // Arrange
        val pes = -0.01
        val alcada = 180

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    // --- Activitat 4: Valors no finits (NaN i Infinity) ---
    @Test
    fun calcularIMC_pesNaN_retorna0() {
        // Arrange
        val pes = Double.NaN
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesInfinity_retorna0() {
        // Arrange
        val pes = Double.POSITIVE_INFINITY
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }
}
