fun main(){
    val words = listOf("apple","banana", "apple", "orange", "banana", "apple")
    val countMap = analyzeWords(words)
    val repeatedSet = findRepeatedWords(words)
    println(countMap)
}
fun analyzeWords(words: List<String>): Map<String, Int>{
    val wordCount = words.groupBy{it}
        .mapValues { it.value.size }
    return wordCount
}
fun findRepeatedWords(words: List<String>):Set<String>{
    return words.groupBy { it }
        .filter{it.value.size > 1}
        .keys
}