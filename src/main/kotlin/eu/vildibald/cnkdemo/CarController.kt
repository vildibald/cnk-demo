package eu.vildibald.cnkdemo

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class CarController(
    private val carRepository: CarRepository,
) {
    @GetMapping("/cars")
    fun listCars(): List<Car> {
            return carRepository.findAll()
    }

    @GetMapping("/cars/id/{id}")
    fun getCarById(@PathVariable id: String): ResponseEntity<Car> {
        return try{
            carRepository.findById(UUID.fromString(id))
                .map { ResponseEntity.ok(it) }
                .orElse(ResponseEntity.notFound().build())
        } catch (ex: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        } catch (ex: Exception) {
            ResponseEntity.internalServerError().build()
        }
    }

    @GetMapping("/cars/counts")
    fun listBrands(): Map<String, Int> {
        return carRepository.modelCounts()
    }

    @GetMapping("/demo/load")
    fun loadDemoData(): String {
        carRepository.saveAll(
            listOf(
                Car(brand = "Skoda", model = "Octavia", owner = "Jozko"),
                Car(brand = "Audi", model = "A6", owner = "Feri"),
                Car(brand = "Skoda", model = "Octavia", owner = "Duri"),
            )
        )
        return "Demo-data-loaded"
    }

}