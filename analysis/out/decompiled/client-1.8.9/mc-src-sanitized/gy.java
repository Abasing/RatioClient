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
      this.a = snowman;
      pr snowman = snowman.c();
      switch (snowman) {
         case b:
            this.d = snowman.f();
            this.c = snowman == null ? -1 : snowman.F();
            break;
         case c:
            this.b = snowman.h().F();
            this.c = snowman == null ? -1 : snowman.F();
            this.e = snowman.b().c();
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.a(gy.a.class);
      if (this.a == gy.a.b) {
         this.d = snowman.e();
         this.c = snowman.readInt();
      } else if (this.a == gy.a.c) {
         this.b = snowman.e();
         this.c = snowman.readInt();
         this.e = snowman.c(32767);
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      if (this.a == gy.a.b) {
         snowman.b(this.d);
         snowman.writeInt(this.c);
      } else if (this.a == gy.a.c) {
         snowman.b(this.b);
         snowman.writeInt(this.c);
         snowman.a(this.e);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public static enum a {
      a,
      b,
      c;
   }
}
