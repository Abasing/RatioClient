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
      if (☃.length < 2) {
         throw new cf("commands.achievement.usage");
      } else {
         final mw ☃ = na.a(☃[1]);
         if (☃ == null && !☃[1].equals("*")) {
            throw new bz("commands.achievement.unknownAchievement", ☃[1]);
         } else {
            final lf ☃x = ☃.length >= 3 ? a(☃, ☃[2]) : b(☃);
            boolean ☃xx = ☃[0].equalsIgnoreCase("give");
            boolean ☃xxx = ☃[0].equalsIgnoreCase("take");
            if (☃xx || ☃xxx) {
               if (☃ == null) {
                  if (☃xx) {
                     for (mq ☃xxxx : mr.e) {
                        ☃x.b(☃xxxx);
                     }

                     a(☃, this, "commands.achievement.give.success.all", new Object[]{☃x.e_()});
                  } else if (☃xxx) {
                     for (mq ☃xxxx : Lists.reverse(mr.e)) {
                        ☃x.a(☃xxxx);
                     }

                     a(☃, this, "commands.achievement.take.success.all", new Object[]{☃x.e_()});
                  }
               } else {
                  if (☃ instanceof mq) {
                     mq ☃xxxx = (mq)☃;
                     if (☃xx) {
                        if (☃x.A().a(☃xxxx)) {
                           throw new bz("commands.achievement.alreadyHave", ☃x.e_(), ☃.j());
                        }

                        List<mq> ☃xxxxx;
                        for (☃xxxxx = Lists.newArrayList(); ☃xxxx.c != null && !☃x.A().a(☃xxxx.c); ☃xxxx = ☃xxxx.c) {
                           ☃xxxxx.add(☃xxxx.c);
                        }

                        for (mq ☃xxxxxx : Lists.reverse(☃xxxxx)) {
                           ☃x.b(☃xxxxxx);
                        }
                     } else if (☃xxx) {
                        if (!☃x.A().a(☃xxxx)) {
                           throw new bz("commands.achievement.dontHave", ☃x.e_(), ☃.j());
                        }

                        List<mq> ☃xxxxx = Lists.newArrayList(Iterators.filter(mr.e.iterator(), new Predicate<mq>() {
                           public boolean a(mq var1) {
                              return ☃.A().a(☃) && ☃ != ☃;
                           }
                        }));
                        List<mq> ☃xxxxxx = Lists.newArrayList(☃xxxxx);

                        for (mq ☃xxxxxxx : ☃xxxxx) {
                           mq ☃xxxxxxxx = ☃xxxxxxx;

                           boolean ☃xxxxxxxxx;
                           for (☃xxxxxxxxx = false; ☃xxxxxxxx != null; ☃xxxxxxxx = ☃xxxxxxxx.c) {
                              if (☃xxxxxxxx == ☃) {
                                 ☃xxxxxxxxx = true;
                              }
                           }

                           if (!☃xxxxxxxxx) {
                              for (mq var23 = ☃xxxxxxx; var23 != null; var23 = var23.c) {
                                 ☃xxxxxx.remove(☃xxxxxxx);
                              }
                           }
                        }

                        for (mq ☃xxxxxxx : ☃xxxxxx) {
                           ☃x.a(☃xxxxxxx);
                        }
                     }
                  }

                  if (☃xx) {
                     ☃x.b(☃);
                     a(☃, this, "commands.achievement.give.success.one", new Object[]{☃x.e_(), ☃.j()});
                  } else if (☃xxx) {
                     ☃x.a(☃);
                     a(☃, this, "commands.achievement.take.success.one", new Object[]{☃.j(), ☃x.e_()});
                  }
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"give", "take"});
      } else if (☃.length != 2) {
         return ☃.length == 3 ? a(☃, MinecraftServer.N().K()) : null;
      } else {
         List<String> ☃ = Lists.newArrayList();

         for (mw ☃x : na.b) {
            ☃.add(☃x.e);
         }

         return a(☃, ☃);
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 2;
   }
}
