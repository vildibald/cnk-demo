package eu.vildibald.cnkdemo

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Answers
import org.mockito.Mockito.`when`
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import java.util.Optional
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class CnkDemoApplicationMockedTests {

    private lateinit var carRepository: CarRepository

    @BeforeEach
    fun setup() {
        carRepository = mock(CarRepository::class.java)
    }

    @Test
    fun savesAndFindsCarById() {
        val generatedId = UUID.randomUUID()
        val toSave = Car(
            brand = "Skoda",
            model = "Octavia",
            owner = "Jozko",
        )
        val saved = toSave.copy(id = generatedId)

        `when`(carRepository.save(toSave)).thenReturn(saved)
        `when`(carRepository.findById(generatedId)).thenReturn(Optional.of(saved))

        val persisted = carRepository.save(toSave)
        val loaded = carRepository.findById(assertNotNull(persisted.id))

        assertEquals(true, loaded.isPresent)
        assertEquals("Skoda", loaded.get().brand)
        assertEquals("Octavia", loaded.get().model)
        assertEquals("Jozko", loaded.get().owner)

        verify(carRepository).save(toSave)
        verify(carRepository).findById(generatedId)
    }

    @Test
    fun returnsModelCounts() {
        val repositoryWithRealDefaultMethod = mock(CarRepository::class.java, Answers.CALLS_REAL_METHODS)
        `when`(repositoryWithRealDefaultMethod.modelCountsRows()).thenReturn(
            listOf(
                arrayOf("Octavia", 2L),
                arrayOf("A6", 1L),
            ),
        )

        val counts = repositoryWithRealDefaultMethod.modelCounts()

        assertEquals(2, counts["Octavia"])
        assertEquals(1, counts["A6"])
        assertEquals(2, counts.size)

        verify(repositoryWithRealDefaultMethod).modelCountsRows()
    }
}
