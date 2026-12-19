import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;

public class auc implements Runnable {
   private static final auc a = new auc();
   private List<aud> b = Collections.synchronizedList(Lists.newArrayList());
   private volatile long c;
   private volatile long d;
   private volatile boolean e;

   private auc() {
      Thread snowman = new Thread(this, "File IO Thread");
      snowman.setPriority(1);
      snowman.start();
   }

   public static auc a() {
      return a;
   }

   @Override
   public void run() {
      while (true) {
         this.c();
      }
   }

   private void c() {
      for (int snowman = 0; snowman < this.b.size(); snowman++) {
         aud snowmanx = this.b.get(snowman);
         boolean snowmanxx = snowmanx.c();
         if (!snowmanxx) {
            this.b.remove(snowman--);
            this.d++;
         }

         try {
            Thread.sleep(this.e ? 0L : 10L);
         } catch (InterruptedException var6) {
            var6.printStackTrace();
         }
      }

      if (this.b.isEmpty()) {
         try {
            Thread.sleep(25L);
         } catch (InterruptedException var5) {
            var5.printStackTrace();
         }
      }
   }

   public void a(aud var1) {
      if (!this.b.contains(snowman)) {
         this.c++;
         this.b.add(snowman);
      }
   }

   public void b() throws InterruptedException {
      this.e = true;

      while (this.c != this.d) {
         Thread.sleep(10L);
      }

      this.e = false;
   }
}
