import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;

public class box implements boq {
   private final int a;
   private final List<box.b> b;
   private final boq c;

   public box(List<box.b> var1) {
      this.b = snowman;
      this.a = oa.a(snowman);
      this.c = snowman.get(0).b;
   }

   @Override
   public List<bgg> a(cq var1) {
      return this.c.a(snowman);
   }

   @Override
   public List<bgg> a() {
      return this.c.a();
   }

   @Override
   public boolean b() {
      return this.c.b();
   }

   @Override
   public boolean c() {
      return this.c.c();
   }

   @Override
   public boolean d() {
      return this.c.d();
   }

   @Override
   public bmi e() {
      return this.c.e();
   }

   @Override
   public bgr f() {
      return this.c.f();
   }

   public boq a(long var1) {
      return oa.a(this.b, Math.abs((int)snowman >> 16) % this.a).b;
   }

   public static class a {
      private List<box.b> a = Lists.newArrayList();

      public box.a a(boq var1, int var2) {
         this.a.add(new box.b(snowman, snowman));
         return this;
      }

      public box a() {
         Collections.sort(this.a);
         return new box(this.a);
      }

      public boq b() {
         return this.a.get(0).b;
      }
   }

   static class b extends oa.a implements Comparable<box.b> {
      protected final boq b;

      public b(boq var1, int var2) {
         super(snowman);
         this.b = snowman;
      }

      public int a(box.b var1) {
         return ComparisonChain.start().compare(snowman.a, this.a).compare(this.a(), snowman.a()).result();
      }

      protected int a() {
         int snowman = this.b.a().size();

         for (cq snowmanx : cq.values()) {
            snowman += this.b.a(snowmanx).size();
         }

         return snowman;
      }

      @Override
      public String toString() {
         return "MyWeighedRandomItem{weight=" + this.a + ", model=" + this.b + '}';
      }
   }
}
