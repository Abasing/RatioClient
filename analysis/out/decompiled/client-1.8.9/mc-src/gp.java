import java.io.IOException;
import java.util.List;

public class gp implements ff<fj> {
   private int[] a;
   private int[] b;
   private go.a[] c;
   private boolean d;

   public gp() {
   }

   public gp(List<amy> var1) {
      int ☃ = ☃.size();
      this.a = new int[☃];
      this.b = new int[☃];
      this.c = new go.a[☃];
      this.d = !☃.get(0).p().t.o();

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         amy ☃xx = ☃.get(☃x);
         go.a ☃xxx = go.a(☃xx, true, this.d, 65535);
         this.a[☃x] = ☃xx.a;
         this.b[☃x] = ☃xx.b;
         this.c[☃x] = ☃xxx;
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.d = ☃.readBoolean();
      int ☃ = ☃.e();
      this.a = new int[☃];
      this.b = new int[☃];
      this.c = new go.a[☃];

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.a[☃x] = ☃.readInt();
         this.b[☃x] = ☃.readInt();
         this.c[☃x] = new go.a();
         this.c[☃x].b = ☃.readShort() & '\uffff';
         this.c[☃x].a = new byte[go.a(Integer.bitCount(this.c[☃x].b), this.d, true)];
      }

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         ☃.readBytes(this.c[☃x].a);
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeBoolean(this.d);
      ☃.b(this.c.length);

      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         ☃.writeInt(this.a[☃]);
         ☃.writeInt(this.b[☃]);
         ☃.writeShort((short)(this.c[☃].b & 65535));
      }

      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         ☃.writeBytes(this.c[☃].a);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public int a(int var1) {
      return this.a[☃];
   }

   public int b(int var1) {
      return this.b[☃];
   }

   public int a() {
      return this.a.length;
   }

   public byte[] c(int var1) {
      return this.c[☃].a;
   }

   public int d(int var1) {
      return this.c[☃].b;
   }
}
