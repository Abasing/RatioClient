import java.io.IOException;

public class gy implements ff<fj> {
   public gy.a a;
   public int b;
   public int c;
   public int d;
   public String e;

   public gy() {
   }

   public gy(ov var1, gy.a var2) {
      this.a = ☃;
      pr ☃ = ☃.c();
      switch (☃) {
         case b:
            this.d = ☃.f();
            this.c = ☃ == null ? -1 : ☃.F();
            break;
         case c:
            this.b = ☃.h().F();
            this.c = ☃ == null ? -1 : ☃.F();
            this.e = ☃.b().c();
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.a(gy.a.class);
      if (this.a == gy.a.b) {
         this.d = ☃.e();
         this.c = ☃.readInt();
      } else if (this.a == gy.a.c) {
         this.b = ☃.e();
         this.c = ☃.readInt();
         this.e = ☃.c(32767);
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      if (this.a == gy.a.b) {
         ☃.b(this.d);
         ☃.writeInt(this.c);
      } else if (this.a == gy.a.c) {
         ☃.b(this.b);
         ☃.writeInt(this.c);
         ☃.a(this.e);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public static enum a {
      a,
      b,
      c;
   }
}
