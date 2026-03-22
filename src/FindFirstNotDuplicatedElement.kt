fun main() {
    val elements = arrayOf(1, 2, 3, 4, 5, 2, 1)

    val firstNotDuplicatedElement = findFirstNotDuplicatedElementWithSet(elements)
    if (firstNotDuplicatedElement != null && firstNotDuplicatedElement == 3) {
        println("PASSED! Element: $firstNotDuplicatedElement")
    } else {
        println("FAILED! Element: $firstNotDuplicatedElement")
    }
}

fun findFirstNotDuplicatedElement(list: Array<Int>): Int? {
    // LinkedHashMap preserves insertion order, so later we can return the first element
    // whose frequency is exactly 1.
    val elementCounters: LinkedHashMap<Int, Int> = linkedMapOf()

    for (element in list) {
        elementCounters[element] = (elementCounters[element] ?: 0) + 1
    }

    return elementCounters.entries.firstOrNull { it.value == 1 }?.key
}

fun findFirstNotDuplicatedElementWithSet(list: Array<Int>): Int? {
    val setElements = mutableSetOf<Int>()

    for (element in list) {
        if (setElements.add(element))
            return element
    }

    return null
}