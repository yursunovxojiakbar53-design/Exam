import java.util.*;
import java.util.concurrent.*;

public class Nazariy {
    static void main(String[] args) {

    //===========Task5 ===========
    /*
    Farlari
    Futureda malumotni get metodi orqali olinadi kutib olinadi
    CompletableFutureda kutilmaydi

    Futureda collable yoq ish tugagach avtomatik davom etmaydi
    Bir necha ishni boglash qiyn

    CompletableFuture esa-->
       CompletableFuture.supplyAsync(() ->  "Yursunov Hojiakbar").
       thenApply(u -> u+ "Hojiakbar").thenAccept(System.out::println);};

       CompletableFutureni koplab metodlari bor


       Nma uchun qoshilgani-->
       Future sodda edi
       async ishlashga yetarli emasdi
       Cheklangan
       Bir necha taskni birlashtirsh qiyin edi
    */




    // ========== Task 6 ==========
   /* Thread pool  bu oldindan yaratilgan threadlar to'plami
   yangi threadlar ochmassdan mavjudlaridan foydalandi
   oddiy holatda har bir task uchun yangi thread ochiladi sekin va hotira kop yeydi bunda
   Thread poolda esa oldindan boladi

   Turlari
   SingleThreadExecutor Bitta thread ishlatiladi.
   FixedThreadPool Oldindan belgilab qoyiladi nechtasi ishlashi kerakligi.
   CachedThreadPool Malum miqdorda yaratiladi eski ishlame turgan threadlar ochiriladi
    */



    // ========= Task7 ==========
    /*
  ConcurrentHashMap<Integer,String> concurrentHashMap=new ConcurrentHashMap<>();
  ArrayList<String> arrayList= Collections.synchronizedList(new ArrayList<String>());
  LinkedBlockingDeque<String> linkedBlockingDeque=new LinkedBlockingDeque<>();
  ArrayBlockingQueue<Integer> arrayBlockingQueue=new ArrayBlockingQueue<>(10);
  Map<Integer,String> map=Collections.synchronizedMap(new HashMap<Integer,String>());
  CopyOnWriteArrayList copyOnWriteArrayList=new CopyOnWriteArrayList();
  CopyOnWriteArraySet copyOnWriteArraySet=new CopyOnWriteArraySet<>();

         List<Object> arrayList= Collections.synchronizedList(new ArrayList<>());
        Thread thread=new Thread(() -> {
            for(int i=0;i<100000;i++) {
                arrayList.add(i);
            }
        });
        Thread thread2= new Thread(() -> {
            for(int i=0;i<100000;i++) {
                arrayList.add(i);
            }
        });
        thread.start();
        thread2.start();


        Shu kabi ishlash mumkun qolganlarida ham
*/

}}
