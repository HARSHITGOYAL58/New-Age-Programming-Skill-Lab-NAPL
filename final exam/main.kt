
data class Student(val name: String, val percentage: Double)

fun main() {

    val students = listOf(
        Student("Asha", 82.5),
        Student("Ravi", 35.0),
        Student("Meena", 67.0),
        Student("John", 48.5)
    )

    val passed = students
        .filter { it.percentage >= 40 }
        .map { it.name }

    println("Passed Students: $passed")

  
    val sorted = students.sortedByDescending { it.percentage }

    println("\nStudents in Descending Order:")
    sorted.forEach {
        println("${it.name} - ${it.percentage}%")
    }

    val average = students.map { it.percentage }.average()

    println("\nAverage Percentage: $average")

   
    val groups = students.groupBy {
        if (it.percentage >= 40) "Pass" else "Fail"
    }

    println("\nNumber of Students in Each Group:")
    groups.forEach { (status, list) ->
        println("$status: ${list.size}")
    }
}
