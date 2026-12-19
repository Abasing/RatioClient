import net.minecraft.server.MinecraftServer;

public class bd extends j implements h {
   public bd() {
      this.a(new br());
      this.a(new ah());
      this.a(new ag());
      this.a(new y());
      this.a(new am());
      this.a(new bt());
      this.a(new bv());
      this.a(new ae());
      this.a(new bn());
      this.a(new aj());
      this.a(new ax());
      this.a(new bk());
      this.a(new z());
      this.a(new ab());
      this.a(new au());
      this.a(new aa());
      this.a(new bi());
      this.a(new ak());
      this.a(new x());
      this.a(new ap());
      this.a(new bb());
      this.a(new bh());
      this.a(new bf());
      this.a(new ai());
      this.a(new t());
      this.a(new bq());
      this.a(new bj());
      this.a(new av());
      this.a(new bc());
      this.a(new ad());
      this.a(new bu());
      this.a(new p());
      this.a(new bm());
      this.a(new be());
      this.a(new af());
      this.a(new u());
      this.a(new v());
      this.a(new s());
      this.a(new bp());
      this.a(new aq());
      this.a(new bx());
      this.a(new bs());
      this.a(new ac());
      if (MinecraftServer.N().ae()) {
         this.a(new ar());
         this.a(new w());
         this.a(new bl());
         this.a(new ay());
         this.a(new az());
         this.a(new ba());
         this.a(new q());
         this.a(new as());
         this.a(new r());
         this.a(new an());
         this.a(new at());
         this.a(new al());
         this.a(new ao());
         this.a(new bw());
         this.a(new bg());
      } else {
         this.a(new aw());
      }

      i.a(this);
   }

   @Override
   public void a(m var1, k var2, int var3, String var4, Object... var5) {
      boolean snowman = true;
      MinecraftServer snowmanx = MinecraftServer.N();
      if (!snowman.u_()) {
         snowman = false;
      }

      eu snowmanxx = new fb("chat.type.admin", snowman.e_(), new fb(snowman, snowman));
      snowmanxx.b().a(a.h);
      snowmanxx.b().b(true);
      if (snowman) {
         for (wn snowmanxxx : snowmanx.ap().v()) {
            if (snowmanxxx != snowman && snowmanx.ap().h(snowmanxxx.cd()) && snowman.a(snowman)) {
               boolean snowmanxxxx = snowman instanceof MinecraftServer && MinecraftServer.N().r();
               boolean snowmanxxxxx = snowman instanceof mj && MinecraftServer.N().q();
               if (snowmanxxxx || snowmanxxxxx || !(snowman instanceof mj) && !(snowman instanceof MinecraftServer)) {
                  snowmanxxx.a(snowmanxx);
               }
            }
         }
      }

      if (snowman != snowmanx && snowmanx.d[0].Q().b("logAdminCommands")) {
         snowmanx.a(snowmanxx);
      }

      boolean snowmanxxxx = snowmanx.d[0].Q().b("sendCommandFeedback");
      if (snowman instanceof adc) {
         snowmanxxxx = ((adc)snowman).m();
      }

      if ((snowman & 1) != 1 && snowmanxxxx || snowman instanceof MinecraftServer) {
         snowman.a(new fb(snowman, snowman));
      }
   }
}
