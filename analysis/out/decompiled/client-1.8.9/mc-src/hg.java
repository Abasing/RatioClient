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
      this.a = ☃;
      this.c = ☃.f();
      this.d = ☃.g();
      this.f = ☃.h();
      this.e = ☃.j();
      this.g = ☃.i();
      this.b = ☃.l();
      this.i = ☃.q();
      this.h = ☃.p();
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.a(hg.a.class);
      switch (this.a) {
         case a:
            this.e = ☃.readDouble();
            break;
         case b:
            this.f = ☃.readDouble();
            this.e = ☃.readDouble();
            this.g = ☃.f();
            break;
         case c:
            this.c = ☃.readDouble();
            this.d = ☃.readDouble();
            break;
         case f:
            this.i = ☃.e();
            break;
         case e:
            this.h = ☃.e();
            break;
         case d:
            this.c = ☃.readDouble();
            this.d = ☃.readDouble();
            this.f = ☃.readDouble();
            this.e = ☃.readDouble();
            this.g = ☃.f();
            this.b = ☃.e();
            this.i = ☃.e();
            this.h = ☃.e();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      switch (this.a) {
         case a:
            ☃.writeDouble(this.e);
            break;
         case b:
            ☃.writeDouble(this.f);
            ☃.writeDouble(this.e);
            ☃.b(this.g);
            break;
         case c:
            ☃.writeDouble(this.c);
            ☃.writeDouble(this.d);
            break;
         case f:
            ☃.b(this.i);
            break;
         case e:
            ☃.b(this.h);
            break;
         case d:
            ☃.writeDouble(this.c);
            ☃.writeDouble(this.d);
            ☃.writeDouble(this.f);
            ☃.writeDouble(this.e);
            ☃.b(this.g);
            ☃.b(this.b);
            ☃.b(this.i);
            ☃.b(this.h);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public void a(ams var1) {
      switch (this.a) {
         case a:
            ☃.a(this.e);
            break;
         case b:
            ☃.a(this.f, this.e, this.g);
            break;
         case c:
            ☃.c(this.c, this.d);
            break;
         case f:
            ☃.c(this.i);
            break;
         case e:
            ☃.b(this.h);
            break;
         case d:
            ☃.c(this.c, this.d);
            if (this.g > 0L) {
               ☃.a(this.f, this.e, this.g);
            } else {
               ☃.a(this.e);
            }

            ☃.a(this.b);
            ☃.c(this.i);
            ☃.b(this.h);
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
