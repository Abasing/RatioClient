import java.util.List;

public class axh extends axu {
   private String a;
   private eu f;
   private List<String> g;
   private final axu h;
   private int i;

   public axh(axu var1, String var2, eu var3) {
      this.h = ☃;
      this.a = bnq.a(☃);
      this.f = ☃;
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   public void b() {
      this.n.clear();
      this.g = this.q.c(this.f.d(), this.l - 50);
      this.i = this.g.size() * this.q.a;
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 2 + this.i / 2 + this.q.a, bnq.a("gui.toMenu")));
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 0) {
         this.j.a(this.h);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.a, this.l / 2, this.m / 2 - this.i / 2 - this.q.a * 2, 11184810);
      int ☃ = this.m / 2 - this.i / 2;
      if (this.g != null) {
         for (String ☃x : this.g) {
            this.a(this.q, ☃x, this.l / 2, ☃, 16777215);
            ☃ += this.q.a;
         }
      }

      super.a(☃, ☃, ☃);
   }
}
