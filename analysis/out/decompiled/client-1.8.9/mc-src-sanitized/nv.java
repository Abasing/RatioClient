public class nv {
   private float a;
   private float b;
   private float c;

   public float a(float var1, float var2) {
      this.a += snowman;
      snowman = (this.a - this.b) * snowman;
      this.c = this.c + (snowman - this.c) * 0.5F;
      if (snowman > 0.0F && snowman > this.c || snowman < 0.0F && snowman < this.c) {
         snowman = this.c;
      }

      this.b += snowman;
      return snowman;
   }

   public void a() {
      this.a = 0.0F;
      this.b = 0.0F;
      this.c = 0.0F;
   }
}
