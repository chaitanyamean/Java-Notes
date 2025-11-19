import LinkedList.SinglyLinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        SinglyLinkedList LL = new SinglyLinkedList(1);
        LL.append(2);
        LL.append(3);
        LL.append(4);
//        LL.prepend(67);
//        LL.prepend(456);
//        LL.get(3);
//        System.out.println(LL.get(3).getValue() + "\n");

//        LL.set(3, 88);
//        LL.insert(1, 3);

//        LL.removeLast();
//        LL.remove(3);


        LL.printList();
        LL.reverse();
        LL.printList();

    }
}