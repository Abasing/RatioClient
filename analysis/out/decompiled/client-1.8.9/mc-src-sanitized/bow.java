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
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
   }

   @Override
   public List<bgg> a(cq var1) {
      return this.b.get(snowman.ordinal());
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
         this(snowman.b(), snowman.c(), snowman.g());
      }

      public a(boq var1, bmi var2) {
         this(snowman.b(), snowman.c(), snowman.f());
         this.d = snowman.e();

         for (cq snowman : cq.values()) {
            this.a(snowman, snowman, snowman);
         }

         this.a(snowman, snowman);
      }

      private void a(boq var1, bmi var2, cq var3) {
         for (bgg snowman : snowman.a(snowman)) {
            this.a(snowman, new bgn(snowman, snowman));
         }
      }

      private void a(boq var1, bmi var2) {
         for (bgg snowman : snowman.a()) {
            this.a(new bgn(snowman, snowman));
         }
      }

      private a(boolean var1, boolean var2, bgr var3) {
         for (cq snowman : cq.values()) {
            this.b.add(Lists.newArrayList());
         }

         this.c = snowman;
         this.e = snowman;
         this.f = snowman;
      }

      public bow.a a(cq var1, bgg var2) {
         this.b.get(snowman.ordinal()).add(snowman);
         return this;
      }

      public bow.a a(bgg var1) {
         this.a.add(snowman);
         return this;
      }

      public bow.a a(bmi var1) {
         this.d = snowman;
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
