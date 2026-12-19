import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class bhn {
   private final bht a;
   private final ReentrantLock b = new ReentrantLock();
   private final List<Runnable> c = Lists.newArrayList();
   private final bhn.b d;
   private bfg e;
   private bhq f;
   private bhn.a g = bhn.a.a;
   private boolean h;

   public bhn(bht var1, bhn.b var2) {
      this.a = snowman;
      this.d = snowman;
   }

   public bhn.a a() {
      return this.g;
   }

   public bht b() {
      return this.a;
   }

   public bhq c() {
      return this.f;
   }

   public void a(bhq var1) {
      this.f = snowman;
   }

   public bfg d() {
      return this.e;
   }

   public void a(bfg var1) {
      this.e = snowman;
   }

   public void a(bhn.a var1) {
      this.b.lock();

      try {
         this.g = snowman;
      } finally {
         this.b.unlock();
      }
   }

   public void e() {
      this.b.lock();

      try {
         if (this.d == bhn.b.a && this.g != bhn.a.d) {
            this.a.a(true);
         }

         this.h = true;
         this.g = bhn.a.d;

         for (Runnable snowman : this.c) {
            snowman.run();
         }
      } finally {
         this.b.unlock();
      }
   }

   public void a(Runnable var1) {
      this.b.lock();

      try {
         this.c.add(snowman);
         if (this.h) {
            snowman.run();
         }
      } finally {
         this.b.unlock();
      }
   }

   public ReentrantLock f() {
      return this.b;
   }

   public bhn.b g() {
      return this.d;
   }

   public boolean h() {
      return this.h;
   }

   public static enum a {
      a,
      b,
      c,
      d;
   }

   public static enum b {
      a,
      b;
   }
}
