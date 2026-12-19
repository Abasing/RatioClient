import com.google.common.collect.Lists;
import java.util.List;

public class awy extends axu {
   protected awx a;
   protected String f;
   private String r;
   private final List<String> s = Lists.newArrayList();
   protected String g;
   protected String h;
   protected int i;
   private int t;

   public awy(awx var1, String var2, String var3, int var4) {
      this.a = snowman;
      this.f = snowman;
      this.r = snowman;
      this.i = snowman;
      this.g = bnq.a("gui.yes");
      this.h = bnq.a("gui.no");
   }

   public awy(awx var1, String var2, String var3, String var4, String var5, int var6) {
      this.a = snowman;
      this.f = snowman;
      this.r = snowman;
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
   }

   @Override
   public void b() {
      this.n.add(new awe(0, this.l / 2 - 155, this.m / 6 + 96, this.g));
      this.n.add(new awe(1, this.l / 2 - 155 + 160, this.m / 6 + 96, this.h));
      this.s.clear();
      this.s.addAll(this.q.c(this.r, this.l - 50));
   }

   @Override
   protected void a(avs var1) {
      this.a.a(snowman.k == 0, this.i);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.f, this.l / 2, 70, 16777215);
      int snowman = 90;

      for (String snowmanx : this.s) {
         this.a(this.q, snowmanx, this.l / 2, snowman, 16777215);
         snowman += this.q.a;
      }

      super.a(snowman, snowman, snowman);
   }

   public void b(int var1) {
      this.t = snowman;

      for (avs snowman : this.n) {
         snowman.l = false;
      }
   }

   @Override
   public void e() {
      super.e();
      if (--this.t == 0) {
         for (avs snowman : this.n) {
            snowman.l = true;
         }
      }
   }
}
