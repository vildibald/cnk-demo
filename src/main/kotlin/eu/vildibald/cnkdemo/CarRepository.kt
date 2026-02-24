package eu.vildibald.cnkdemo

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface CarRepository: JpaRepository<Car, UUID> {

    @Query("SELECT c.model, COUNT(c) FROM Car c GROUP BY c.model")
    fun modelCountsRows(): List<Array<Any>>

    fun modelCounts(): Map<String, Int> {
        return modelCountsRows().associate { row ->
            val model = row[0] as String
            val count = (row[1] as Number).toInt()
            model to count
        }
    }

}
