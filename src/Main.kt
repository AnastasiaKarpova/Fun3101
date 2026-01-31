
fun main() {
    val numbers = listOf(1,2,3,2,4,3)
    val res = processNum(numbers)
    println(res)
}
fun processNum(numbers: List<Int>):List<Int>{
    val mutableList = numbers.toMutableList()
    val uniqueElements = mutableList.toSet()
    mutableList.clear()
    mutableList.addAll(uniqueElements)
    mutableList.add(10)
    return mutableList.toList()
}