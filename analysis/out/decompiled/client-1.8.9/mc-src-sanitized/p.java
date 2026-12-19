import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class p extends i {
   @Override
   public String c() {
      return "achievement";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.achievement.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 2) {
         throw new cf("commands.achievement.usage");
      } else {
         final mw snowman = na.a(snowman[1]);
         if (snowman == null && !snowman[1].equals("*")) {
            throw new bz("commands.achievement.unknownAchievement", snowman[1]);
         } else {
            final lf snowmanx = snowman.length >= 3 ? a(snowman, snowman[2]) : b(snowman);
            boolean snowmanxx = snowman[0].equalsIgnoreCase("give");
            boolean snowmanxxx = snowman[0].equalsIgnoreCase("take");
            if (snowmanxx || snowmanxxx) {
               if (snowman == null) {
                  if (snowmanxx) {
                     for (mq snowmanxxxx : mr.e) {
                        snowmanx.b(snowmanxxxx);
                     }

                     a(snowman, this, "commands.achievement.give.success.all", new Object[]{snowmanx.e_()});
                  } else if (snowmanxxx) {
                     for (mq snowmanxxxx : Lists.reverse(mr.e)) {
                        snowmanx.a(snowmanxxxx);
                     }

                     a(snowman, this, "commands.achievement.take.success.all", new Object[]{snowmanx.e_()});
                  }
               } else {
                  if (snowman instanceof mq) {
                     mq snowmanxxxx = (mq)snowman;
                     if (snowmanxx) {
                        if (snowmanx.A().a(snowmanxxxx)) {
                           throw new bz("commands.achievement.alreadyHave", snowmanx.e_(), snowman.j());
                        }

                        List<mq> snowmanxxxxx;
                        for (snowmanxxxxx = Lists.newArrayList(); snowmanxxxx.c != null && !snowmanx.A().a(snowmanxxxx.c); snowmanxxxx = snowmanxxxx.c) {
                           snowmanxxxxx.add(snowmanxxxx.c);
                        }

                        for (mq snowmanxxxxxx : Lists.reverse(snowmanxxxxx)) {
                           snowmanx.b(snowmanxxxxxx);
                        }
                     } else if (snowmanxxx) {
                        if (!snowmanx.A().a(snowmanxxxx)) {
                           throw new bz("commands.achievement.dontHave", snowmanx.e_(), snowman.j());
                        }

                        List<mq> snowmanxxxxx = Lists.newArrayList(Iterators.filter(mr.e.iterator(), new Predicate<mq>() {
                           public boolean a(mq var1) {
                              return snowman.A().a(snowman) && snowman != snowman;
                           }
                        }));
                        List<mq> snowmanxxxxxx = Lists.newArrayList(snowmanxxxxx);

                        for (mq snowmanxxxxxxx : snowmanxxxxx) {
                           mq snowmanxxxxxxxx = snowmanxxxxxxx;

                           boolean snowmanxxxxxxxxx;
                           for (snowmanxxxxxxxxx = false; snowmanxxxxxxxx != null; snowmanxxxxxxxx = snowmanxxxxxxxx.c) {
                              if (snowmanxxxxxxxx == snowman) {
                                 snowmanxxxxxxxxx = true;
                              }
                           }

                           if (!snowmanxxxxxxxxx) {
                              for (mq var23 = snowmanxxxxxxx; var23 != null; var23 = var23.c) {
                                 snowmanxxxxxx.remove(snowmanxxxxxxx);
                              }
                           }
                        }

                        for (mq snowmanxxxxxxx : snowmanxxxxxx) {
                           snowmanx.a(snowmanxxxxxxx);
                        }
                     }
                  }

                  if (snowmanxx) {
                     snowmanx.b(snowman);
                     a(snowman, this, "commands.achievement.give.success.one", new Object[]{snowmanx.e_(), snowman.j()});
                  } else if (snowmanxxx) {
                     snowmanx.a(snowman);
                     a(snowman, this, "commands.achievement.take.success.one", new Object[]{snowman.j(), snowmanx.e_()});
                  }
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"give", "take"});
      } else if (snowman.length != 2) {
         return snowman.length == 3 ? a(snowman, MinecraftServer.N().K()) : null;
      } else {
         List<String> snowman = Lists.newArrayList();

         for (mw snowmanx : na.b) {
            snowman.add(snowmanx.e);
         }

         return a(snowman, snowman);
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 2;
   }
}
