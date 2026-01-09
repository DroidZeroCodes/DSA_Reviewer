public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertHead(1);
        System.out.println(list.getValues());
        System.out.println(list.getHead().getValue());
        System.out.println(list.getTail().getValue());
        list.insertTail(2);
        System.out.println(list.getValues());
        System.out.println(list.getHead().getValue());
        System.out.println(list.getTail().getValue());
        list.insertHead(0);
        System.out.println(list.getValues());
        System.out.println(list.getHead().getValue());
        System.out.println(list.getTail().getValue());
        System.out.println(list.remove(1));
        System.out.println(list.getValues());
        System.out.println(list.getHead().getValue());
        System.out.println(list.getTail().getValue());
    }
}
