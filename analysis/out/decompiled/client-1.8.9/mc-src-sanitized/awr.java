import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.realms.RealmsButton;
import net.minecraft.realms.RealmsScreen;

public class awr extends axu {
   private RealmsScreen a;

   public awr(RealmsScreen var1) {
      this.a = snowman;
      super.n = Collections.synchronizedList(Lists.newArrayList());
   }

   public RealmsScreen a() {
      return this.a;
   }

   @Override
   public void b() {
      this.a.init();
      super.b();
   }

   public void a(String var1, int var2, int var3, int var4) {
      super.a(this.q, snowman, snowman, snowman, snowman);
   }

   public void a(String var1, int var2, int var3, int var4, boolean var5) {
      if (snowman) {
         super.c(this.q, snowman, snowman, snowman, snowman);
      } else {
         this.q.a(snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.a.blit(snowman, snowman, snowman, snowman, snowman, snowman);
      super.b(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void c() {
      super.c();
   }

   @Override
   public boolean d() {
      return super.d();
   }

   @Override
   public void b_(int var1) {
      super.b_(snowman);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.a.render(snowman, snowman, snowman);
   }

   @Override
   public void a(zx var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(String var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(List<String> var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void e() {
      this.a.tick();
      super.e();
   }

   public int h() {
      return this.q.a;
   }

   public int c(String var1) {
      return this.q.a(snowman);
   }

   public void b(String var1, int var2, int var3, int var4) {
      this.q.a(snowman, (float)snowman, (float)snowman, snowman);
   }

   public List<String> a(String var1, int var2) {
      return this.q.c(snowman, snowman);
   }

   @Override
   public final void a(avs var1) {
      this.a.buttonClicked(((awp)snowman).f());
   }

   public void i() {
      super.n.clear();
   }

   public void a(RealmsButton var1) {
      super.n.add(snowman.getProxy());
   }

   public List<RealmsButton> j() {
      List<RealmsButton> snowman = Lists.newArrayListWithExpectedSize(super.n.size());

      for (avs snowmanx : super.n) {
         snowman.add(((awp)snowmanx).f());
      }

      return snowman;
   }

   public void b(RealmsButton var1) {
      super.n.remove(snowman.getProxy());
   }

   @Override
   public void a(int var1, int var2, int var3) {
      this.a.mouseClicked(snowman, snowman, snowman);
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void k() {
      this.a.mouseEvent();
      super.k();
   }

   @Override
   public void l() {
      this.a.keyboardEvent();
      super.l();
   }

   @Override
   public void b(int var1, int var2, int var3) {
      this.a.mouseReleased(snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, int var3, long var4) {
      this.a.mouseDragged(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(char var1, int var2) {
      this.a.keyPressed(snowman, snowman);
   }

   @Override
   public void a(boolean var1, int var2) {
      this.a.confirmResult(snowman, snowman);
   }

   @Override
   public void m() {
      this.a.removed();
      super.m();
   }
}
