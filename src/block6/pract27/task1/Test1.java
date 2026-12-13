package block6.pract27.task1;

public class Test1 {
    public static void main(String[] args) {
        hashtab<String, Integer> dictionary=new hashtab<>();
        for (int i=1; i<=10; i++) {
            dictionary.hashtabAdd("ключ"+i, i);
        }
        System.out.println("до удаления "+dictionary.hashtabLookup("ключ5"));
        dictionary.hashtabDelete("ключ5");
        System.out.println("после удаления "+dictionary.hashtabLookup("ключ5"));
    }
}
