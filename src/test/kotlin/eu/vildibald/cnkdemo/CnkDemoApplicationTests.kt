package eu.vildibald.cnkdemo

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@Import(TestcontainersConfiguration::class)
@SpringBootTest
class CnkDemoApplicationTests {

    @Autowired
    private lateinit var carRepository: CarRepository

    @BeforeEach
    fun cleanDatabase() {
        carRepository.deleteAll()
    }

    @Test
    fun contextLoads() {
    }

    @Test
    fun savesAndFindsCarById() {
        val saved = carRepository.save(
            Car(
                brand = "Skoda",
                model = "Octavia",
                owner = "Jozko",
            ),
        )

        val generatedId = assertNotNull(saved.id)

        val loaded = carRepository.findById(generatedId)
        assertEquals(true, loaded.isPresent)
        assertEquals("Skoda", loaded.get().brand)
        assertEquals("Octavia", loaded.get().model)
        assertEquals("Jozko", loaded.get().owner)
    }

    @Test
    fun returnsModelCounts() {
        carRepository.saveAll(
            listOf(
                Car(brand = "Skoda", model = "Octavia", owner = "Jozko"),
                Car(brand = "Skoda", model = "Octavia", owner = "Duri"),
                Car(brand = "Audi", model = "A6", owner = "Feri"),
            ),
        )

        val counts = carRepository.modelCounts()
        assertEquals(2, counts["Octavia"])
        assertEquals(1, counts["A6"])
        assertEquals(2, counts.size)
    }

}
