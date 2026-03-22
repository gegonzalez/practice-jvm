fun main(args: Array<String>) {
    val n = readLine()?.toInt()!!

    var list: SinglyLinkedListNode? = null
    repeat (n) {
        val data = readLine()?.toInt()!!
        list = if (list == null) {
            SinglyLinkedListNode(data)
        } else {
            insertNodeAtHead(list, data)
        }
    }

    var currentNode = list
    while(currentNode != null) {
        println(currentNode.data)
        currentNode = currentNode.nextNode
    }
}

fun insertNodeAtHead(list: SinglyLinkedListNode, data: Int): SinglyLinkedListNode {
    val newList = SinglyLinkedListNode(data)
    newList.nextNode = list
    return newList
}

class SinglyLinkedListNode(nodeData: Int) {
    val data: Int = nodeData
    var nextNode: SinglyLinkedListNode? = null
}
