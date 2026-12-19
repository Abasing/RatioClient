import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class bc extends i {
   @Override
   public String c() {
      return "scoreboard";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.scoreboard.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (!this.b(snowman, snowman)) {
         if (snowman.length < 1) {
            throw new cf("commands.scoreboard.usage");
         } else {
            if (snowman[0].equalsIgnoreCase("objectives")) {
               if (snowman.length == 1) {
                  throw new cf("commands.scoreboard.objectives.usage");
               }

               if (snowman[1].equalsIgnoreCase("list")) {
                  this.d(snowman);
               } else if (snowman[1].equalsIgnoreCase("add")) {
                  if (snowman.length < 4) {
                     throw new cf("commands.scoreboard.objectives.add.usage");
                  }

                  this.b(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("remove")) {
                  if (snowman.length != 3) {
                     throw new cf("commands.scoreboard.objectives.remove.usage");
                  }

                  this.h(snowman, snowman[2]);
               } else {
                  if (!snowman[1].equalsIgnoreCase("setdisplay")) {
                     throw new cf("commands.scoreboard.objectives.usage");
                  }

                  if (snowman.length != 3 && snowman.length != 4) {
                     throw new cf("commands.scoreboard.objectives.setdisplay.usage");
                  }

                  this.j(snowman, snowman, 2);
               }
            } else if (snowman[0].equalsIgnoreCase("players")) {
               if (snowman.length == 1) {
                  throw new cf("commands.scoreboard.players.usage");
               }

               if (snowman[1].equalsIgnoreCase("list")) {
                  if (snowman.length > 3) {
                     throw new cf("commands.scoreboard.players.list.usage");
                  }

                  this.k(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("add")) {
                  if (snowman.length < 5) {
                     throw new cf("commands.scoreboard.players.add.usage");
                  }

                  this.l(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("remove")) {
                  if (snowman.length < 5) {
                     throw new cf("commands.scoreboard.players.remove.usage");
                  }

                  this.l(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("set")) {
                  if (snowman.length < 5) {
                     throw new cf("commands.scoreboard.players.set.usage");
                  }

                  this.l(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("reset")) {
                  if (snowman.length != 3 && snowman.length != 4) {
                     throw new cf("commands.scoreboard.players.reset.usage");
                  }

                  this.m(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("enable")) {
                  if (snowman.length != 4) {
                     throw new cf("commands.scoreboard.players.enable.usage");
                  }

                  this.n(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("test")) {
                  if (snowman.length != 5 && snowman.length != 6) {
                     throw new cf("commands.scoreboard.players.test.usage");
                  }

                  this.o(snowman, snowman, 2);
               } else {
                  if (!snowman[1].equalsIgnoreCase("operation")) {
                     throw new cf("commands.scoreboard.players.usage");
                  }

                  if (snowman.length != 7) {
                     throw new cf("commands.scoreboard.players.operation.usage");
                  }

                  this.p(snowman, snowman, 2);
               }
            } else {
               if (!snowman[0].equalsIgnoreCase("teams")) {
                  throw new cf("commands.scoreboard.usage");
               }

               if (snowman.length == 1) {
                  throw new cf("commands.scoreboard.teams.usage");
               }

               if (snowman[1].equalsIgnoreCase("list")) {
                  if (snowman.length > 3) {
                     throw new cf("commands.scoreboard.teams.list.usage");
                  }

                  this.f(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("add")) {
                  if (snowman.length < 3) {
                     throw new cf("commands.scoreboard.teams.add.usage");
                  }

                  this.c(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("remove")) {
                  if (snowman.length != 3) {
                     throw new cf("commands.scoreboard.teams.remove.usage");
                  }

                  this.e(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("empty")) {
                  if (snowman.length != 3) {
                     throw new cf("commands.scoreboard.teams.empty.usage");
                  }

                  this.i(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("join")) {
                  if (snowman.length < 4 && (snowman.length != 3 || !(snowman instanceof wn))) {
                     throw new cf("commands.scoreboard.teams.join.usage");
                  }

                  this.g(snowman, snowman, 2);
               } else if (snowman[1].equalsIgnoreCase("leave")) {
                  if (snowman.length < 3 && !(snowman instanceof wn)) {
                     throw new cf("commands.scoreboard.teams.leave.usage");
                  }

                  this.h(snowman, snowman, 2);
               } else {
                  if (!snowman[1].equalsIgnoreCase("option")) {
                     throw new cf("commands.scoreboard.teams.usage");
                  }

                  if (snowman.length != 4 && snowman.length != 5) {
                     throw new cf("commands.scoreboard.teams.option.usage");
                  }

                  this.d(snowman, snowman, 2);
               }
            }
         }
      }
   }

   private boolean b(m var1, String[] var2) throws bz {
      int snowman = -1;

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         if (this.b(snowman, snowmanx) && "*".equals(snowman[snowmanx])) {
            if (snowman >= 0) {
               throw new bz("commands.scoreboard.noMultiWildcard");
            }

            snowman = snowmanx;
         }
      }

      if (snowman < 0) {
         return false;
      } else {
         List<String> snowmanxx = Lists.newArrayList(this.d().d());
         String snowmanxxx = snowman[snowman];
         List<String> snowmanxxxx = Lists.newArrayList();

         for (String snowmanxxxxx : snowmanxx) {
            snowman[snowman] = snowmanxxxxx;

            try {
               this.a(snowman, snowman);
               snowmanxxxx.add(snowmanxxxxx);
            } catch (bz var11) {
               fb snowmanxxxxxx = new fb(var11.getMessage(), var11.a());
               snowmanxxxxxx.b().a(a.m);
               snowman.a(snowmanxxxxxx);
            }
         }

         snowman[snowman] = snowmanxxx;
         snowman.a(n.a.c, snowmanxxxx.size());
         if (snowmanxxxx.size() == 0) {
            throw new cf("commands.scoreboard.allMatchesFailed");
         } else {
            return true;
         }
      }
   }

   protected auo d() {
      return MinecraftServer.N().a(0).Z();
   }

   protected auk a(String var1, boolean var2) throws bz {
      auo snowman = this.d();
      auk snowmanx = snowman.b(snowman);
      if (snowmanx == null) {
         throw new bz("commands.scoreboard.objectiveNotFound", snowman);
      } else if (snowman && snowmanx.c().b()) {
         throw new bz("commands.scoreboard.objectiveReadOnly", snowman);
      } else {
         return snowmanx;
      }
   }

   protected aul e(String var1) throws bz {
      auo snowman = this.d();
      aul snowmanx = snowman.d(snowman);
      if (snowmanx == null) {
         throw new bz("commands.scoreboard.teamNotFound", snowman);
      } else {
         return snowmanx;
      }
   }

   protected void b(m var1, String[] var2, int var3) throws bz {
      String snowman = snowman[snowman++];
      String snowmanx = snowman[snowman++];
      auo snowmanxx = this.d();
      auu snowmanxxx = auu.a.get(snowmanx);
      if (snowmanxxx == null) {
         throw new cf("commands.scoreboard.objectives.add.wrongType", snowmanx);
      } else if (snowmanxx.b(snowman) != null) {
         throw new bz("commands.scoreboard.objectives.add.alreadyExists", snowman);
      } else if (snowman.length() > 16) {
         throw new cc("commands.scoreboard.objectives.add.tooLong", snowman, 16);
      } else if (snowman.length() == 0) {
         throw new cf("commands.scoreboard.objectives.add.usage");
      } else {
         if (snowman.length > snowman) {
            String snowmanxxxx = a(snowman, snowman, snowman).c();
            if (snowmanxxxx.length() > 32) {
               throw new cc("commands.scoreboard.objectives.add.displayTooLong", snowmanxxxx, 32);
            }

            if (snowmanxxxx.length() > 0) {
               snowmanxx.a(snowman, snowmanxxx).a(snowmanxxxx);
            } else {
               snowmanxx.a(snowman, snowmanxxx);
            }
         } else {
            snowmanxx.a(snowman, snowmanxxx);
         }

         a(snowman, this, "commands.scoreboard.objectives.add.success", new Object[]{snowman});
      }
   }

   protected void c(m var1, String[] var2, int var3) throws bz {
      String snowman = snowman[snowman++];
      auo snowmanx = this.d();
      if (snowmanx.d(snowman) != null) {
         throw new bz("commands.scoreboard.teams.add.alreadyExists", snowman);
      } else if (snowman.length() > 16) {
         throw new cc("commands.scoreboard.teams.add.tooLong", snowman, 16);
      } else if (snowman.length() == 0) {
         throw new cf("commands.scoreboard.teams.add.usage");
      } else {
         if (snowman.length > snowman) {
            String snowmanxx = a(snowman, snowman, snowman).c();
            if (snowmanxx.length() > 32) {
               throw new cc("commands.scoreboard.teams.add.displayTooLong", snowmanxx, 32);
            }

            if (snowmanxx.length() > 0) {
               snowmanx.e(snowman).a(snowmanxx);
            } else {
               snowmanx.e(snowman);
            }
         } else {
            snowmanx.e(snowman);
         }

         a(snowman, this, "commands.scoreboard.teams.add.success", new Object[]{snowman});
      }
   }

   protected void d(m var1, String[] var2, int var3) throws bz {
      aul snowman = this.e(snowman[snowman++]);
      if (snowman != null) {
         String snowmanx = snowman[snowman++].toLowerCase();
         if (!snowmanx.equalsIgnoreCase("color")
            && !snowmanx.equalsIgnoreCase("friendlyfire")
            && !snowmanx.equalsIgnoreCase("seeFriendlyInvisibles")
            && !snowmanx.equalsIgnoreCase("nametagVisibility")
            && !snowmanx.equalsIgnoreCase("deathMessageVisibility")) {
            throw new cf("commands.scoreboard.teams.option.usage");
         } else if (snowman.length == 4) {
            if (snowmanx.equalsIgnoreCase("color")) {
               throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(a.a(true, false)));
            } else if (snowmanx.equalsIgnoreCase("friendlyfire") || snowmanx.equalsIgnoreCase("seeFriendlyInvisibles")) {
               throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(Arrays.asList("true", "false")));
            } else if (!snowmanx.equalsIgnoreCase("nametagVisibility") && !snowmanx.equalsIgnoreCase("deathMessageVisibility")) {
               throw new cf("commands.scoreboard.teams.option.usage");
            } else {
               throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(auq.a.a()));
            }
         } else {
            String snowmanxx = snowman[snowman];
            if (snowmanx.equalsIgnoreCase("color")) {
               a snowmanxxx = a.b(snowmanxx);
               if (snowmanxxx == null || snowmanxxx.c()) {
                  throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(a.a(true, false)));
               }

               snowman.a(snowmanxxx);
               snowman.b(snowmanxxx.toString());
               snowman.c(a.v.toString());
            } else if (snowmanx.equalsIgnoreCase("friendlyfire")) {
               if (!snowmanxx.equalsIgnoreCase("true") && !snowmanxx.equalsIgnoreCase("false")) {
                  throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(Arrays.asList("true", "false")));
               }

               snowman.a(snowmanxx.equalsIgnoreCase("true"));
            } else if (snowmanx.equalsIgnoreCase("seeFriendlyInvisibles")) {
               if (!snowmanxx.equalsIgnoreCase("true") && !snowmanxx.equalsIgnoreCase("false")) {
                  throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(Arrays.asList("true", "false")));
               }

               snowman.b(snowmanxx.equalsIgnoreCase("true"));
            } else if (snowmanx.equalsIgnoreCase("nametagVisibility")) {
               auq.a snowmanxxx = auq.a.a(snowmanxx);
               if (snowmanxxx == null) {
                  throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(auq.a.a()));
               }

               snowman.a(snowmanxxx);
            } else if (snowmanx.equalsIgnoreCase("deathMessageVisibility")) {
               auq.a snowmanxxx = auq.a.a(snowmanxx);
               if (snowmanxxx == null) {
                  throw new cf("commands.scoreboard.teams.option.noValue", snowmanx, a(auq.a.a()));
               }

               snowman.b(snowmanxxx);
            }

            a(snowman, this, "commands.scoreboard.teams.option.success", new Object[]{snowmanx, snowman.b(), snowmanxx});
         }
      }
   }

   protected void e(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      aul snowmanx = this.e(snowman[snowman]);
      if (snowmanx != null) {
         snowman.d(snowmanx);
         a(snowman, this, "commands.scoreboard.teams.remove.success", new Object[]{snowmanx.b()});
      }
   }

   protected void f(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      if (snowman.length > snowman) {
         aul snowmanx = this.e(snowman[snowman]);
         if (snowmanx == null) {
            return;
         }

         Collection<String> snowmanxx = snowmanx.d();
         snowman.a(n.a.e, snowmanxx.size());
         if (snowmanxx.size() <= 0) {
            throw new bz("commands.scoreboard.teams.list.player.empty", snowmanx.b());
         }

         fb snowmanxxx = new fb("commands.scoreboard.teams.list.player.count", snowmanxx.size(), snowmanx.b());
         snowmanxxx.b().a(a.c);
         snowman.a(snowmanxxx);
         snowman.a(new fa(a(snowmanxx.toArray())));
      } else {
         Collection<aul> snowmanxx = snowman.g();
         snowman.a(n.a.e, snowmanxx.size());
         if (snowmanxx.size() <= 0) {
            throw new bz("commands.scoreboard.teams.list.empty");
         }

         fb snowmanxxx = new fb("commands.scoreboard.teams.list.count", snowmanxx.size());
         snowmanxxx.b().a(a.c);
         snowman.a(snowmanxxx);

         for (aul snowmanxxxx : snowmanxx) {
            snowman.a(new fb("commands.scoreboard.teams.list.entry", snowmanxxxx.b(), snowmanxxxx.c(), snowmanxxxx.d().size()));
         }
      }
   }

   protected void g(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      String snowmanx = snowman[snowman++];
      Set<String> snowmanxx = Sets.newHashSet();
      Set<String> snowmanxxx = Sets.newHashSet();
      if (snowman instanceof wn && snowman == snowman.length) {
         String snowmanxxxx = b(snowman).e_();
         if (snowman.a(snowmanxxxx, snowmanx)) {
            snowmanxx.add(snowmanxxxx);
         } else {
            snowmanxxx.add(snowmanxxxx);
         }
      } else {
         while (snowman < snowman.length) {
            String snowmanxxxx = snowman[snowman++];
            if (snowmanxxxx.startsWith("@")) {
               for (pk snowmanxxxxx : c(snowman, snowmanxxxx)) {
                  String snowmanxxxxxx = e(snowman, snowmanxxxxx.aK().toString());
                  if (snowman.a(snowmanxxxxxx, snowmanx)) {
                     snowmanxx.add(snowmanxxxxxx);
                  } else {
                     snowmanxxx.add(snowmanxxxxxx);
                  }
               }
            } else {
               String snowmanxxxxxx = e(snowman, snowmanxxxx);
               if (snowman.a(snowmanxxxxxx, snowmanx)) {
                  snowmanxx.add(snowmanxxxxxx);
               } else {
                  snowmanxxx.add(snowmanxxxxxx);
               }
            }
         }
      }

      if (!snowmanxx.isEmpty()) {
         snowman.a(n.a.c, snowmanxx.size());
         a(snowman, this, "commands.scoreboard.teams.join.success", new Object[]{snowmanxx.size(), snowmanx, a(snowmanxx.toArray(new String[snowmanxx.size()]))});
      }

      if (!snowmanxxx.isEmpty()) {
         throw new bz("commands.scoreboard.teams.join.failure", snowmanxxx.size(), snowmanx, a(snowmanxxx.toArray(new String[snowmanxxx.size()])));
      }
   }

   protected void h(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      Set<String> snowmanx = Sets.newHashSet();
      Set<String> snowmanxx = Sets.newHashSet();
      if (snowman instanceof wn && snowman == snowman.length) {
         String snowmanxxx = b(snowman).e_();
         if (snowman.f(snowmanxxx)) {
            snowmanx.add(snowmanxxx);
         } else {
            snowmanxx.add(snowmanxxx);
         }
      } else {
         while (snowman < snowman.length) {
            String snowmanxxx = snowman[snowman++];
            if (snowmanxxx.startsWith("@")) {
               for (pk snowmanxxxx : c(snowman, snowmanxxx)) {
                  String snowmanxxxxx = e(snowman, snowmanxxxx.aK().toString());
                  if (snowman.f(snowmanxxxxx)) {
                     snowmanx.add(snowmanxxxxx);
                  } else {
                     snowmanxx.add(snowmanxxxxx);
                  }
               }
            } else {
               String snowmanxxxxx = e(snowman, snowmanxxx);
               if (snowman.f(snowmanxxxxx)) {
                  snowmanx.add(snowmanxxxxx);
               } else {
                  snowmanxx.add(snowmanxxxxx);
               }
            }
         }
      }

      if (!snowmanx.isEmpty()) {
         snowman.a(n.a.c, snowmanx.size());
         a(snowman, this, "commands.scoreboard.teams.leave.success", new Object[]{snowmanx.size(), a(snowmanx.toArray(new String[snowmanx.size()]))});
      }

      if (!snowmanxx.isEmpty()) {
         throw new bz("commands.scoreboard.teams.leave.failure", snowmanxx.size(), a(snowmanxx.toArray(new String[snowmanxx.size()])));
      }
   }

   protected void i(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      aul snowmanx = this.e(snowman[snowman]);
      if (snowmanx != null) {
         Collection<String> snowmanxx = Lists.newArrayList(snowmanx.d());
         snowman.a(n.a.c, snowmanxx.size());
         if (snowmanxx.isEmpty()) {
            throw new bz("commands.scoreboard.teams.empty.alreadyEmpty", snowmanx.b());
         } else {
            for (String snowmanxxx : snowmanxx) {
               snowman.a(snowmanxxx, snowmanx);
            }

            a(snowman, this, "commands.scoreboard.teams.empty.success", new Object[]{snowmanxx.size(), snowmanx.b()});
         }
      }
   }

   protected void h(m var1, String var2) throws bz {
      auo snowman = this.d();
      auk snowmanx = this.a(snowman, false);
      snowman.k(snowmanx);
      a(snowman, this, "commands.scoreboard.objectives.remove.success", new Object[]{snowman});
   }

   protected void d(m var1) throws bz {
      auo snowman = this.d();
      Collection<auk> snowmanx = snowman.c();
      if (snowmanx.size() <= 0) {
         throw new bz("commands.scoreboard.objectives.list.empty");
      } else {
         fb snowmanxx = new fb("commands.scoreboard.objectives.list.count", snowmanx.size());
         snowmanxx.b().a(a.c);
         snowman.a(snowmanxx);

         for (auk snowmanxxx : snowmanx) {
            snowman.a(new fb("commands.scoreboard.objectives.list.entry", snowmanxxx.b(), snowmanxxx.d(), snowmanxxx.c().a()));
         }
      }
   }

   protected void j(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      String snowmanx = snowman[snowman++];
      int snowmanxx = auo.i(snowmanx);
      auk snowmanxxx = null;
      if (snowman.length == 4) {
         snowmanxxx = this.a(snowman[snowman], false);
      }

      if (snowmanxx < 0) {
         throw new bz("commands.scoreboard.objectives.setdisplay.invalidSlot", snowmanx);
      } else {
         snowman.a(snowmanxx, snowmanxxx);
         if (snowmanxxx != null) {
            a(snowman, this, "commands.scoreboard.objectives.setdisplay.successSet", new Object[]{auo.b(snowmanxx), snowmanxxx.b()});
         } else {
            a(snowman, this, "commands.scoreboard.objectives.setdisplay.successCleared", new Object[]{auo.b(snowmanxx)});
         }
      }
   }

   protected void k(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      if (snowman.length > snowman) {
         String snowmanx = e(snowman, snowman[snowman]);
         Map<auk, aum> snowmanxx = snowman.c(snowmanx);
         snowman.a(n.a.e, snowmanxx.size());
         if (snowmanxx.size() <= 0) {
            throw new bz("commands.scoreboard.players.list.player.empty", snowmanx);
         }

         fb snowmanxxx = new fb("commands.scoreboard.players.list.player.count", snowmanxx.size(), snowmanx);
         snowmanxxx.b().a(a.c);
         snowman.a(snowmanxxx);

         for (aum snowmanxxxx : snowmanxx.values()) {
            snowman.a(new fb("commands.scoreboard.players.list.player.entry", snowmanxxxx.c(), snowmanxxxx.d().d(), snowmanxxxx.d().b()));
         }
      } else {
         Collection<String> snowmanx = snowman.d();
         snowman.a(n.a.e, snowmanx.size());
         if (snowmanx.size() <= 0) {
            throw new bz("commands.scoreboard.players.list.empty");
         }

         fb snowmanxx = new fb("commands.scoreboard.players.list.count", snowmanx.size());
         snowmanxx.b().a(a.c);
         snowman.a(snowmanxx);
         snowman.a(new fa(a(snowmanx.toArray())));
      }
   }

   protected void l(m var1, String[] var2, int var3) throws bz {
      String snowman = snowman[snowman - 1];
      int snowmanx = snowman;
      String snowmanxx = e(snowman, snowman[snowman++]);
      if (snowmanxx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", snowmanxx, 40);
      } else {
         auk snowmanxxx = this.a(snowman[snowman++], true);
         int snowmanxxxx = snowman.equalsIgnoreCase("set") ? a(snowman[snowman++]) : a(snowman[snowman++], 0);
         if (snowman.length > snowman) {
            pk snowmanxxxxx = b(snowman, snowman[snowmanx]);

            try {
               dn snowmanxxxxxx = ed.a(a(snowman, snowman));
               dn snowmanxxxxxxx = new dn();
               snowmanxxxxx.e(snowmanxxxxxxx);
               if (!dy.a(snowmanxxxxxx, snowmanxxxxxxx, true)) {
                  throw new bz("commands.scoreboard.players.set.tagMismatch", snowmanxx);
               }
            } catch (ec var12) {
               throw new bz("commands.scoreboard.players.set.tagError", var12.getMessage());
            }
         }

         auo snowmanxxxxx = this.d();
         aum snowmanxxxxxx = snowmanxxxxx.c(snowmanxx, snowmanxxx);
         if (snowman.equalsIgnoreCase("set")) {
            snowmanxxxxxx.c(snowmanxxxx);
         } else if (snowman.equalsIgnoreCase("add")) {
            snowmanxxxxxx.a(snowmanxxxx);
         } else {
            snowmanxxxxxx.b(snowmanxxxx);
         }

         a(snowman, this, "commands.scoreboard.players.set.success", new Object[]{snowmanxxx.b(), snowmanxx, snowmanxxxxxx.c()});
      }
   }

   protected void m(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      String snowmanx = e(snowman, snowman[snowman++]);
      if (snowman.length > snowman) {
         auk snowmanxx = this.a(snowman[snowman++], false);
         snowman.d(snowmanx, snowmanxx);
         a(snowman, this, "commands.scoreboard.players.resetscore.success", new Object[]{snowmanxx.b(), snowmanx});
      } else {
         snowman.d(snowmanx, null);
         a(snowman, this, "commands.scoreboard.players.reset.success", new Object[]{snowmanx});
      }
   }

   protected void n(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      String snowmanx = d(snowman, snowman[snowman++]);
      if (snowmanx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", snowmanx, 40);
      } else {
         auk snowmanxx = this.a(snowman[snowman], false);
         if (snowmanxx.c() != auu.c) {
            throw new bz("commands.scoreboard.players.enable.noTrigger", snowmanxx.b());
         } else {
            aum snowmanxxx = snowman.c(snowmanx, snowmanxx);
            snowmanxxx.a(false);
            a(snowman, this, "commands.scoreboard.players.enable.success", new Object[]{snowmanxx.b(), snowmanx});
         }
      }
   }

   protected void o(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      String snowmanx = e(snowman, snowman[snowman++]);
      if (snowmanx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", snowmanx, 40);
      } else {
         auk snowmanxx = this.a(snowman[snowman++], false);
         if (!snowman.b(snowmanx, snowmanxx)) {
            throw new bz("commands.scoreboard.players.test.notFound", snowmanxx.b(), snowmanx);
         } else {
            int snowmanxxx = snowman[snowman].equals("*") ? Integer.MIN_VALUE : a(snowman[snowman]);
            snowman++;
            int snowmanxxxx = snowman < snowman.length && !snowman[snowman].equals("*") ? a(snowman[snowman], snowmanxxx) : Integer.MAX_VALUE;
            aum snowmanxxxxx = snowman.c(snowmanx, snowmanxx);
            if (snowmanxxxxx.c() >= snowmanxxx && snowmanxxxxx.c() <= snowmanxxxx) {
               a(snowman, this, "commands.scoreboard.players.test.success", new Object[]{snowmanxxxxx.c(), snowmanxxx, snowmanxxxx});
            } else {
               throw new bz("commands.scoreboard.players.test.failed", snowmanxxxxx.c(), snowmanxxx, snowmanxxxx);
            }
         }
      }
   }

   protected void p(m var1, String[] var2, int var3) throws bz {
      auo snowman = this.d();
      String snowmanx = e(snowman, snowman[snowman++]);
      auk snowmanxx = this.a(snowman[snowman++], true);
      String snowmanxxx = snowman[snowman++];
      String snowmanxxxx = e(snowman, snowman[snowman++]);
      auk snowmanxxxxx = this.a(snowman[snowman], false);
      if (snowmanx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", snowmanx, 40);
      } else if (snowmanxxxx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", snowmanxxxx, 40);
      } else {
         aum snowmanxxxxxx = snowman.c(snowmanx, snowmanxx);
         if (!snowman.b(snowmanxxxx, snowmanxxxxx)) {
            throw new bz("commands.scoreboard.players.operation.notFound", snowmanxxxxx.b(), snowmanxxxx);
         } else {
            aum snowmanxxxxxxx = snowman.c(snowmanxxxx, snowmanxxxxx);
            if (snowmanxxx.equals("+=")) {
               snowmanxxxxxx.c(snowmanxxxxxx.c() + snowmanxxxxxxx.c());
            } else if (snowmanxxx.equals("-=")) {
               snowmanxxxxxx.c(snowmanxxxxxx.c() - snowmanxxxxxxx.c());
            } else if (snowmanxxx.equals("*=")) {
               snowmanxxxxxx.c(snowmanxxxxxx.c() * snowmanxxxxxxx.c());
            } else if (snowmanxxx.equals("/=")) {
               if (snowmanxxxxxxx.c() != 0) {
                  snowmanxxxxxx.c(snowmanxxxxxx.c() / snowmanxxxxxxx.c());
               }
            } else if (snowmanxxx.equals("%=")) {
               if (snowmanxxxxxxx.c() != 0) {
                  snowmanxxxxxx.c(snowmanxxxxxx.c() % snowmanxxxxxxx.c());
               }
            } else if (snowmanxxx.equals("=")) {
               snowmanxxxxxx.c(snowmanxxxxxxx.c());
            } else if (snowmanxxx.equals("<")) {
               snowmanxxxxxx.c(Math.min(snowmanxxxxxx.c(), snowmanxxxxxxx.c()));
            } else if (snowmanxxx.equals(">")) {
               snowmanxxxxxx.c(Math.max(snowmanxxxxxx.c(), snowmanxxxxxxx.c()));
            } else {
               if (!snowmanxxx.equals("><")) {
                  throw new bz("commands.scoreboard.players.operation.invalidOperation", snowmanxxx);
               }

               int snowmanxxxxxxxx = snowmanxxxxxx.c();
               snowmanxxxxxx.c(snowmanxxxxxxx.c());
               snowmanxxxxxxx.c(snowmanxxxxxxxx);
            }

            a(snowman, this, "commands.scoreboard.players.operation.success", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"objectives", "players", "teams"});
      } else {
         if (snowman[0].equalsIgnoreCase("objectives")) {
            if (snowman.length == 2) {
               return a(snowman, new String[]{"list", "add", "remove", "setdisplay"});
            }

            if (snowman[1].equalsIgnoreCase("add")) {
               if (snowman.length == 4) {
                  Set<String> snowman = auu.a.keySet();
                  return a(snowman, snowman);
               }
            } else if (snowman[1].equalsIgnoreCase("remove")) {
               if (snowman.length == 3) {
                  return a(snowman, this.a(false));
               }
            } else if (snowman[1].equalsIgnoreCase("setdisplay")) {
               if (snowman.length == 3) {
                  return a(snowman, auo.h());
               }

               if (snowman.length == 4) {
                  return a(snowman, this.a(false));
               }
            }
         } else if (snowman[0].equalsIgnoreCase("players")) {
            if (snowman.length == 2) {
               return a(snowman, new String[]{"set", "add", "remove", "reset", "list", "enable", "test", "operation"});
            }

            if (!snowman[1].equalsIgnoreCase("set") && !snowman[1].equalsIgnoreCase("add") && !snowman[1].equalsIgnoreCase("remove") && !snowman[1].equalsIgnoreCase("reset")) {
               if (snowman[1].equalsIgnoreCase("enable")) {
                  if (snowman.length == 3) {
                     return a(snowman, MinecraftServer.N().K());
                  }

                  if (snowman.length == 4) {
                     return a(snowman, this.e());
                  }
               } else if (!snowman[1].equalsIgnoreCase("list") && !snowman[1].equalsIgnoreCase("test")) {
                  if (snowman[1].equalsIgnoreCase("operation")) {
                     if (snowman.length == 3) {
                        return a(snowman, this.d().d());
                     }

                     if (snowman.length == 4) {
                        return a(snowman, this.a(true));
                     }

                     if (snowman.length == 5) {
                        return a(snowman, new String[]{"+=", "-=", "*=", "/=", "%=", "=", "<", ">", "><"});
                     }

                     if (snowman.length == 6) {
                        return a(snowman, MinecraftServer.N().K());
                     }

                     if (snowman.length == 7) {
                        return a(snowman, this.a(false));
                     }
                  }
               } else {
                  if (snowman.length == 3) {
                     return a(snowman, this.d().d());
                  }

                  if (snowman.length == 4 && snowman[1].equalsIgnoreCase("test")) {
                     return a(snowman, this.a(false));
                  }
               }
            } else {
               if (snowman.length == 3) {
                  return a(snowman, MinecraftServer.N().K());
               }

               if (snowman.length == 4) {
                  return a(snowman, this.a(true));
               }
            }
         } else if (snowman[0].equalsIgnoreCase("teams")) {
            if (snowman.length == 2) {
               return a(snowman, new String[]{"add", "remove", "join", "leave", "empty", "list", "option"});
            }

            if (snowman[1].equalsIgnoreCase("join")) {
               if (snowman.length == 3) {
                  return a(snowman, this.d().f());
               }

               if (snowman.length >= 4) {
                  return a(snowman, MinecraftServer.N().K());
               }
            } else {
               if (snowman[1].equalsIgnoreCase("leave")) {
                  return a(snowman, MinecraftServer.N().K());
               }

               if (!snowman[1].equalsIgnoreCase("empty") && !snowman[1].equalsIgnoreCase("list") && !snowman[1].equalsIgnoreCase("remove")) {
                  if (snowman[1].equalsIgnoreCase("option")) {
                     if (snowman.length == 3) {
                        return a(snowman, this.d().f());
                     }

                     if (snowman.length == 4) {
                        return a(snowman, new String[]{"color", "friendlyfire", "seeFriendlyInvisibles", "nametagVisibility", "deathMessageVisibility"});
                     }

                     if (snowman.length == 5) {
                        if (snowman[3].equalsIgnoreCase("color")) {
                           return a(snowman, a.a(true, false));
                        }

                        if (snowman[3].equalsIgnoreCase("nametagVisibility") || snowman[3].equalsIgnoreCase("deathMessageVisibility")) {
                           return a(snowman, auq.a.a());
                        }

                        if (snowman[3].equalsIgnoreCase("friendlyfire") || snowman[3].equalsIgnoreCase("seeFriendlyInvisibles")) {
                           return a(snowman, new String[]{"true", "false"});
                        }
                     }
                  }
               } else if (snowman.length == 3) {
                  return a(snowman, this.d().f());
               }
            }
         }

         return null;
      }
   }

   protected List<String> a(boolean var1) {
      Collection<auk> snowman = this.d().c();
      List<String> snowmanx = Lists.newArrayList();

      for (auk snowmanxx : snowman) {
         if (!snowman || !snowmanxx.c().b()) {
            snowmanx.add(snowmanxx.b());
         }
      }

      return snowmanx;
   }

   protected List<String> e() {
      Collection<auk> snowman = this.d().c();
      List<String> snowmanx = Lists.newArrayList();

      for (auk snowmanxx : snowman) {
         if (snowmanxx.c() == auu.c) {
            snowmanx.add(snowmanxx.b());
         }
      }

      return snowmanx;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      if (!snowman[0].equalsIgnoreCase("players")) {
         return snowman[0].equalsIgnoreCase("teams") ? snowman == 2 : false;
      } else {
         return snowman.length > 1 && snowman[1].equalsIgnoreCase("operation") ? snowman == 2 || snowman == 5 : snowman == 2;
      }
   }
}
