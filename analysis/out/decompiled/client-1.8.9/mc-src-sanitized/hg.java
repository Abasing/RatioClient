import java.io.IOException;

public class hg implements ff<fj> {
   private hg.a a;
   private int b;
   private double c;
   private double d;
   private double e;
   private double f;
   private long g;
   private int h;
   private int i;

   public hg() {
   }

   public hg(ams var1, hg.a var2) {
      this.a = snowman;
      this.c = snowman.f();
      this.d = snowman.g();
      this.f = snowman.h();
      this.e = snowman.j();
      this.g = snowman.i();
      this.b = snowman.l();
      this.i = snowman.q();
      this.h = snowman.p();
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.a(hg.a.class);
      switch (this.a) {
         case a:
            this.e = snowman.readDouble();
            break;
         case b:
            this.f = snowman.readDouble();
            this.e = snowman.readDouble();
            this.g = snowman.f();
            break;
         case c:
            this.c = snowman.readDouble();
            this.d = snowman.readDouble();
            break;
         case f:
            this.i = snowman.e();
            break;
         case e:
            this.h = snowman.e();
            break;
         case d:
            this.c = snowman.readDouble();
            this.d = snowman.readDouble();
            this.f = snowman.readDouble();
            this.e = snowman.readDouble();
            this.g = snowman.f();
            this.b = snowman.e();
            this.i = snowman.e();
            this.h = snowman.e();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      switch (this.a) {
         case a:
            snowman.writeDouble(this.e);
            break;
         case b:
            snowman.writeDouble(this.f);
            snowman.writeDouble(this.e);
            snowman.b(this.g);
            break;
         case c:
            snowman.writeDouble(this.c);
            snowman.writeDouble(this.d);
            break;
         case f:
            snowman.b(this.i);
            break;
         case e:
            snowman.b(this.h);
            break;
         case d:
            snowman.writeDouble(this.c);
            snowman.writeDouble(this.d);
            snowman.writeDouble(this.f);
            snowman.writeDouble(this.e);
            snowman.b(this.g);
            snowman.b(this.b);
            snowman.b(this.i);
            snowman.b(this.h);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public void a(ams var1) {
      switch (this.a) {
         case a:
            snowman.a(this.e);
            break;
         case b:
            snowman.a(this.f, this.e, this.g);
            break;
         case c:
            snowman.c(this.c, this.d);
            break;
         case f:
            snowman.c(this.i);
            break;
         case e:
            snowman.b(this.h);
            break;
         case d:
            snowman.c(this.c, this.d);
            if (this.g > 0L) {
               snowman.a(this.f, this.e, this.g);
            } else {
               snowman.a(this.e);
            }

            snowman.a(this.b);
            snowman.c(this.i);
            snowman.b(this.h);
      }
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f;
   }
}
