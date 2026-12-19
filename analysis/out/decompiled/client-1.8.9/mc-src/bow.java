import com.google.common.collect.Lists;
import java.util.List;

public class bow implements boq {
   protected final List<bgg> a;
   protected final List<List<bgg>> b;
   protected final boolean c;
   protected final boolean d;
   protected final bmi e;
   protected final bgr f;

   public bow(List<bgg> var1, List<List<bgg>> var2, boolean var3, boolean var4, bmi var5, bgr var6) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.f = ☃;
   }

   @Override
   public List<bgg> a(cq var1) {
      return this.b.get(☃.ordinal());
   }

   @Override
   public List<bgg> a() {
      return this.a;
   }

   @Override
   public boolean b() {
      return this.c;
   }

   @Override
   public boolean c() {
      return this.d;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public bmi e() {
      return this.e;
   }

   @Override
   public bgr f() {
      return this.f;
   }

   public static class a {
      private final List<bgg> a = Lists.newArrayList();
      private final List<List<bgg>> b = Lists.newArrayListWithCapacity(6);
      private final boolean c;
      private bmi d;
      private boolean e;
      private bgr f;

      public a(bgl var1) {
         this(☃.b(), ☃.c(), ☃.g());
      }

      public a(boq var1, bmi var2) {
         this(☃.b(), ☃.c(), ☃.f());
         this.d = ☃.e();

         for (cq ☃ : cq.values()) {
            this.a(☃, ☃, ☃);
         }

         this.a(☃, ☃);
      }

      private void a(boq var1, bmi var2, cq var3) {
         for (bgg ☃ : ☃.a(☃)) {
            this.a(☃, new bgn(☃, ☃));
         }
      }

      private void a(boq var1, bmi var2) {
         for (bgg ☃ : ☃.a()) {
            this.a(new bgn(☃, ☃));
         }
      }

      private a(boolean var1, boolean var2, bgr var3) {
         for (cq ☃ : cq.values()) {
            this.b.add(Lists.newArrayList());
         }

         this.c = ☃;
         this.e = ☃;
         this.f = ☃;
      }

      public bow.a a(cq var1, bgg var2) {
         this.b.get(☃.ordinal()).add(☃);
         return this;
      }

      public bow.a a(bgg var1) {
         this.a.add(☃);
         return this;
      }

      public bow.a a(bmi var1) {
         this.d = ☃;
         return this;
      }

      public boq b() {
         if (this.d == null) {
            throw new RuntimeException("Missing particle!");
         } else {
            return new bow(this.a, this.b, this.c, this.e, this.d, this.f);
         }
      }
   }
}
