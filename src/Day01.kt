fun main() {

    fun List<String>.parseInput(): Map<Int, Int> {
        return map { it.toInt() }.groupingBy { it }.eachCount()
    }

    fun part1(input: Map<Int, Int>): Int {
        return input.entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key }
            .product()
    }

    fun part2(input: Map<Int, Int>): Int {
        return input.entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key }
            .product()
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test").parseInput()
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01").parseInput()
    part1(input).println()
    part2(input).println()
}
