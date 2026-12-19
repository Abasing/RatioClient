import org.lwjgl.opengl.GL11;

public abstract class bly implements bmk {
   protected int a = -1;
   protected boolean b;
   protected boolean c;
   protected boolean d;
   protected boolean e;

   public void a(boolean var1, boolean var2) {
      this.b = snowman;
      this.c = snowman;
      int snowman = -1;
      int snowmanx = -1;
      short var6;
      if (snowman) {
         snowman = snowman ? 9987 : 9729;
         var6 = 9729;
      } else {
         snowman = snowman ? 9986 : 9728;
         var6 = 9728;
      }

      GL11.glTexParameteri(3553, 10241, snowman);
      GL11.glTexParameteri(3553, 10240, var6);
   }

   @Override
   public void b(boolean var1, boolean var2) {
      this.d = this.b;
      this.e = this.c;
      this.a(snowman, snowman);
   }

   @Override
   public void a() {
      this.a(this.d, this.e);
   }

   @Override
   public int b() {
      if (this.a == -1) {
         this.a = bml.a();
      }

      return this.a;
   }

   public void c() {
      if (this.a != -1) {
         bml.a(this.a);
         this.a = -1;
      }
   }
}
