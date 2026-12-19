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
      int snowman = snowman.size();
      this.a = new int[snowman];
      this.b = new int[snowman];
      this.c = new go.a[snowman];
      this.d = !snowman.get(0).p().t.o();

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         amy snowmanxx = snowman.get(snowmanx);
         go.a snowmanxxx = go.a(snowmanxx, true, this.d, 65535);
         this.a[snowmanx] = snowmanxx.a;
         this.b[snowmanx] = snowmanxx.b;
         this.c[snowmanx] = snowmanxxx;
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.d = snowman.readBoolean();
      int snowman = snowman.e();
      this.a = new int[snowman];
      this.b = new int[snowman];
      this.c = new go.a[snowman];

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a[snowmanx] = snowman.readInt();
         this.b[snowmanx] = snowman.readInt();
         this.c[snowmanx] = new go.a();
         this.c[snowmanx].b = snowman.readShort() & '\uffff';
         this.c[snowmanx].a = new byte[go.a(Integer.bitCount(this.c[snowmanx].b), this.d, true)];
      }

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         snowman.readBytes(this.c[snowmanx].a);
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeBoolean(this.d);
      snowman.b(this.c.length);

      for (int snowman = 0; snowman < this.a.length; snowman++) {
         snowman.writeInt(this.a[snowman]);
         snowman.writeInt(this.b[snowman]);
         snowman.writeShort((short)(this.c[snowman].b & 65535));
      }

      for (int snowman = 0; snowman < this.a.length; snowman++) {
         snowman.writeBytes(this.c[snowman].a);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a(int var1) {
      return this.a[snowman];
   }

   public int b(int var1) {
      return this.b[snowman];
   }

   public int a() {
      return this.a.length;
   }

   public byte[] c(int var1) {
      return this.c[snowman].a;
   }

   public int d(int var1) {
      return this.c[snowman].b;
   }
}
