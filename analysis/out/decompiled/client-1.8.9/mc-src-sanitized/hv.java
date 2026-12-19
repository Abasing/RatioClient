import java.io.IOException;

public class hv implements ff<fj> {
   private hv.a a;
   private eu b;
   private int c;
   private int d;
   private int e;

   public hv() {
   }

   public hv(hv.a var1, eu var2) {
      this(snowman, snowman, -1, -1, -1);
   }

   public hv(int var1, int var2, int var3) {
      this(hv.a.c, null, snowman, snowman, snowman);
   }

   public hv(hv.a var1, eu var2, int var3, int var4, int var5) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.a(hv.a.class);
      if (this.a == hv.a.a || this.a == hv.a.b) {
         this.b = snowman.d();
      }

      if (this.a == hv.a.c) {
         this.c = snowman.readInt();
         this.d = snowman.readInt();
         this.e = snowman.readInt();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      if (this.a == hv.a.a || this.a == hv.a.b) {
         snowman.a(this.b);
      }

      if (this.a == hv.a.c) {
         snowman.writeInt(this.c);
         snowman.writeInt(this.d);
         snowman.writeInt(this.e);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public hv.a a() {
      return this.a;
   }

   public eu b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public int e() {
      return this.e;
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;

      public static hv.a a(String var0) {
         for (hv.a snowman : values()) {
            if (snowman.name().equalsIgnoreCase(snowman)) {
               return snowman;
            }
         }

         return a;
      }

      public static String[] a() {
         String[] snowman = new String[values().length];
         int snowmanx = 0;

         for (hv.a snowmanxx : values()) {
            snowman[snowmanx++] = snowmanxx.name().toLowerCase();
         }

         return snowman;
      }
   }
}
