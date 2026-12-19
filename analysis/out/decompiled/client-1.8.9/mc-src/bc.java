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
      if (!this.b(☃, ☃)) {
         if (☃.length < 1) {
            throw new cf("commands.scoreboard.usage");
         } else {
            if (☃[0].equalsIgnoreCase("objectives")) {
               if (☃.length == 1) {
                  throw new cf("commands.scoreboard.objectives.usage");
               }

               if (☃[1].equalsIgnoreCase("list")) {
                  this.d(☃);
               } else if (☃[1].equalsIgnoreCase("add")) {
                  if (☃.length < 4) {
                     throw new cf("commands.scoreboard.objectives.add.usage");
                  }

                  this.b(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("remove")) {
                  if (☃.length != 3) {
                     throw new cf("commands.scoreboard.objectives.remove.usage");
                  }

                  this.h(☃, ☃[2]);
               } else {
                  if (!☃[1].equalsIgnoreCase("setdisplay")) {
                     throw new cf("commands.scoreboard.objectives.usage");
                  }

                  if (☃.length != 3 && ☃.length != 4) {
                     throw new cf("commands.scoreboard.objectives.setdisplay.usage");
                  }

                  this.j(☃, ☃, 2);
               }
            } else if (☃[0].equalsIgnoreCase("players")) {
               if (☃.length == 1) {
                  throw new cf("commands.scoreboard.players.usage");
               }

               if (☃[1].equalsIgnoreCase("list")) {
                  if (☃.length > 3) {
                     throw new cf("commands.scoreboard.players.list.usage");
                  }

                  this.k(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("add")) {
                  if (☃.length < 5) {
                     throw new cf("commands.scoreboard.players.add.usage");
                  }

                  this.l(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("remove")) {
                  if (☃.length < 5) {
                     throw new cf("commands.scoreboard.players.remove.usage");
                  }

                  this.l(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("set")) {
                  if (☃.length < 5) {
                     throw new cf("commands.scoreboard.players.set.usage");
                  }

                  this.l(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("reset")) {
                  if (☃.length != 3 && ☃.length != 4) {
                     throw new cf("commands.scoreboard.players.reset.usage");
                  }

                  this.m(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("enable")) {
                  if (☃.length != 4) {
                     throw new cf("commands.scoreboard.players.enable.usage");
                  }

                  this.n(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("test")) {
                  if (☃.length != 5 && ☃.length != 6) {
                     throw new cf("commands.scoreboard.players.test.usage");
                  }

                  this.o(☃, ☃, 2);
               } else {
                  if (!☃[1].equalsIgnoreCase("operation")) {
                     throw new cf("commands.scoreboard.players.usage");
                  }

                  if (☃.length != 7) {
                     throw new cf("commands.scoreboard.players.operation.usage");
                  }

                  this.p(☃, ☃, 2);
               }
            } else {
               if (!☃[0].equalsIgnoreCase("teams")) {
                  throw new cf("commands.scoreboard.usage");
               }

               if (☃.length == 1) {
                  throw new cf("commands.scoreboard.teams.usage");
               }

               if (☃[1].equalsIgnoreCase("list")) {
                  if (☃.length > 3) {
                     throw new cf("commands.scoreboard.teams.list.usage");
                  }

                  this.f(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("add")) {
                  if (☃.length < 3) {
                     throw new cf("commands.scoreboard.teams.add.usage");
                  }

                  this.c(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("remove")) {
                  if (☃.length != 3) {
                     throw new cf("commands.scoreboard.teams.remove.usage");
                  }

                  this.e(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("empty")) {
                  if (☃.length != 3) {
                     throw new cf("commands.scoreboard.teams.empty.usage");
                  }

                  this.i(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("join")) {
                  if (☃.length < 4 && (☃.length != 3 || !(☃ instanceof wn))) {
                     throw new cf("commands.scoreboard.teams.join.usage");
                  }

                  this.g(☃, ☃, 2);
               } else if (☃[1].equalsIgnoreCase("leave")) {
                  if (☃.length < 3 && !(☃ instanceof wn)) {
                     throw new cf("commands.scoreboard.teams.leave.usage");
                  }

                  this.h(☃, ☃, 2);
               } else {
                  if (!☃[1].equalsIgnoreCase("option")) {
                     throw new cf("commands.scoreboard.teams.usage");
                  }

                  if (☃.length != 4 && ☃.length != 5) {
                     throw new cf("commands.scoreboard.teams.option.usage");
                  }

                  this.d(☃, ☃, 2);
               }
            }
         }
      }
   }

   private boolean b(m var1, String[] var2) throws bz {
      int ☃ = -1;

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         if (this.b(☃, ☃x) && "*".equals(☃[☃x])) {
            if (☃ >= 0) {
               throw new bz("commands.scoreboard.noMultiWildcard");
            }

            ☃ = ☃x;
         }
      }

      if (☃ < 0) {
         return false;
      } else {
         List<String> ☃xx = Lists.newArrayList(this.d().d());
         String ☃xxx = ☃[☃];
         List<String> ☃xxxx = Lists.newArrayList();

         for (String ☃xxxxx : ☃xx) {
            ☃[☃] = ☃xxxxx;

            try {
               this.a(☃, ☃);
               ☃xxxx.add(☃xxxxx);
            } catch (bz var11) {
               fb ☃xxxxxx = new fb(var11.getMessage(), var11.a());
               ☃xxxxxx.b().a(a.m);
               ☃.a(☃xxxxxx);
            }
         }

         ☃[☃] = ☃xxx;
         ☃.a(n.a.c, ☃xxxx.size());
         if (☃xxxx.size() == 0) {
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
      auo ☃ = this.d();
      auk ☃x = ☃.b(☃);
      if (☃x == null) {
         throw new bz("commands.scoreboard.objectiveNotFound", ☃);
      } else if (☃ && ☃x.c().b()) {
         throw new bz("commands.scoreboard.objectiveReadOnly", ☃);
      } else {
         return ☃x;
      }
   }

   protected aul e(String var1) throws bz {
      auo ☃ = this.d();
      aul ☃x = ☃.d(☃);
      if (☃x == null) {
         throw new bz("commands.scoreboard.teamNotFound", ☃);
      } else {
         return ☃x;
      }
   }

   protected void b(m var1, String[] var2, int var3) throws bz {
      String ☃ = ☃[☃++];
      String ☃x = ☃[☃++];
      auo ☃xx = this.d();
      auu ☃xxx = auu.a.get(☃x);
      if (☃xxx == null) {
         throw new cf("commands.scoreboard.objectives.add.wrongType", ☃x);
      } else if (☃xx.b(☃) != null) {
         throw new bz("commands.scoreboard.objectives.add.alreadyExists", ☃);
      } else if (☃.length() > 16) {
         throw new cc("commands.scoreboard.objectives.add.tooLong", ☃, 16);
      } else if (☃.length() == 0) {
         throw new cf("commands.scoreboard.objectives.add.usage");
      } else {
         if (☃.length > ☃) {
            String ☃xxxx = a(☃, ☃, ☃).c();
            if (☃xxxx.length() > 32) {
               throw new cc("commands.scoreboard.objectives.add.displayTooLong", ☃xxxx, 32);
            }

            if (☃xxxx.length() > 0) {
               ☃xx.a(☃, ☃xxx).a(☃xxxx);
            } else {
               ☃xx.a(☃, ☃xxx);
            }
         } else {
            ☃xx.a(☃, ☃xxx);
         }

         a(☃, this, "commands.scoreboard.objectives.add.success", new Object[]{☃});
      }
   }

   protected void c(m var1, String[] var2, int var3) throws bz {
      String ☃ = ☃[☃++];
      auo ☃x = this.d();
      if (☃x.d(☃) != null) {
         throw new bz("commands.scoreboard.teams.add.alreadyExists", ☃);
      } else if (☃.length() > 16) {
         throw new cc("commands.scoreboard.teams.add.tooLong", ☃, 16);
      } else if (☃.length() == 0) {
         throw new cf("commands.scoreboard.teams.add.usage");
      } else {
         if (☃.length > ☃) {
            String ☃xx = a(☃, ☃, ☃).c();
            if (☃xx.length() > 32) {
               throw new cc("commands.scoreboard.teams.add.displayTooLong", ☃xx, 32);
            }

            if (☃xx.length() > 0) {
               ☃x.e(☃).a(☃xx);
            } else {
               ☃x.e(☃);
            }
         } else {
            ☃x.e(☃);
         }

         a(☃, this, "commands.scoreboard.teams.add.success", new Object[]{☃});
      }
   }

   protected void d(m var1, String[] var2, int var3) throws bz {
      aul ☃ = this.e(☃[☃++]);
      if (☃ != null) {
         String ☃x = ☃[☃++].toLowerCase();
         if (!☃x.equalsIgnoreCase("color")
            && !☃x.equalsIgnoreCase("friendlyfire")
            && !☃x.equalsIgnoreCase("seeFriendlyInvisibles")
            && !☃x.equalsIgnoreCase("nametagVisibility")
            && !☃x.equalsIgnoreCase("deathMessageVisibility")) {
            throw new cf("commands.scoreboard.teams.option.usage");
         } else if (☃.length == 4) {
            if (☃x.equalsIgnoreCase("color")) {
               throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(a.a(true, false)));
            } else if (☃x.equalsIgnoreCase("friendlyfire") || ☃x.equalsIgnoreCase("seeFriendlyInvisibles")) {
               throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(Arrays.asList("true", "false")));
            } else if (!☃x.equalsIgnoreCase("nametagVisibility") && !☃x.equalsIgnoreCase("deathMessageVisibility")) {
               throw new cf("commands.scoreboard.teams.option.usage");
            } else {
               throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(auq.a.a()));
            }
         } else {
            String ☃xx = ☃[☃];
            if (☃x.equalsIgnoreCase("color")) {
               a ☃xxx = a.b(☃xx);
               if (☃xxx == null || ☃xxx.c()) {
                  throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(a.a(true, false)));
               }

               ☃.a(☃xxx);
               ☃.b(☃xxx.toString());
               ☃.c(a.v.toString());
            } else if (☃x.equalsIgnoreCase("friendlyfire")) {
               if (!☃xx.equalsIgnoreCase("true") && !☃xx.equalsIgnoreCase("false")) {
                  throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(Arrays.asList("true", "false")));
               }

               ☃.a(☃xx.equalsIgnoreCase("true"));
            } else if (☃x.equalsIgnoreCase("seeFriendlyInvisibles")) {
               if (!☃xx.equalsIgnoreCase("true") && !☃xx.equalsIgnoreCase("false")) {
                  throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(Arrays.asList("true", "false")));
               }

               ☃.b(☃xx.equalsIgnoreCase("true"));
            } else if (☃x.equalsIgnoreCase("nametagVisibility")) {
               auq.a ☃xxx = auq.a.a(☃xx);
               if (☃xxx == null) {
                  throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(auq.a.a()));
               }

               ☃.a(☃xxx);
            } else if (☃x.equalsIgnoreCase("deathMessageVisibility")) {
               auq.a ☃xxx = auq.a.a(☃xx);
               if (☃xxx == null) {
                  throw new cf("commands.scoreboard.teams.option.noValue", ☃x, a(auq.a.a()));
               }

               ☃.b(☃xxx);
            }

            a(☃, this, "commands.scoreboard.teams.option.success", new Object[]{☃x, ☃.b(), ☃xx});
         }
      }
   }

   protected void e(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      aul ☃x = this.e(☃[☃]);
      if (☃x != null) {
         ☃.d(☃x);
         a(☃, this, "commands.scoreboard.teams.remove.success", new Object[]{☃x.b()});
      }
   }

   protected void f(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      if (☃.length > ☃) {
         aul ☃x = this.e(☃[☃]);
         if (☃x == null) {
            return;
         }

         Collection<String> ☃xx = ☃x.d();
         ☃.a(n.a.e, ☃xx.size());
         if (☃xx.size() <= 0) {
            throw new bz("commands.scoreboard.teams.list.player.empty", ☃x.b());
         }

         fb ☃xxx = new fb("commands.scoreboard.teams.list.player.count", ☃xx.size(), ☃x.b());
         ☃xxx.b().a(a.c);
         ☃.a(☃xxx);
         ☃.a(new fa(a(☃xx.toArray())));
      } else {
         Collection<aul> ☃xx = ☃.g();
         ☃.a(n.a.e, ☃xx.size());
         if (☃xx.size() <= 0) {
            throw new bz("commands.scoreboard.teams.list.empty");
         }

         fb ☃xxx = new fb("commands.scoreboard.teams.list.count", ☃xx.size());
         ☃xxx.b().a(a.c);
         ☃.a(☃xxx);

         for (aul ☃xxxx : ☃xx) {
            ☃.a(new fb("commands.scoreboard.teams.list.entry", ☃xxxx.b(), ☃xxxx.c(), ☃xxxx.d().size()));
         }
      }
   }

   protected void g(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      String ☃x = ☃[☃++];
      Set<String> ☃xx = Sets.newHashSet();
      Set<String> ☃xxx = Sets.newHashSet();
      if (☃ instanceof wn && ☃ == ☃.length) {
         String ☃xxxx = b(☃).e_();
         if (☃.a(☃xxxx, ☃x)) {
            ☃xx.add(☃xxxx);
         } else {
            ☃xxx.add(☃xxxx);
         }
      } else {
         while (☃ < ☃.length) {
            String ☃xxxx = ☃[☃++];
            if (☃xxxx.startsWith("@")) {
               for (pk ☃xxxxx : c(☃, ☃xxxx)) {
                  String ☃xxxxxx = e(☃, ☃xxxxx.aK().toString());
                  if (☃.a(☃xxxxxx, ☃x)) {
                     ☃xx.add(☃xxxxxx);
                  } else {
                     ☃xxx.add(☃xxxxxx);
                  }
               }
            } else {
               String ☃xxxxxx = e(☃, ☃xxxx);
               if (☃.a(☃xxxxxx, ☃x)) {
                  ☃xx.add(☃xxxxxx);
               } else {
                  ☃xxx.add(☃xxxxxx);
               }
            }
         }
      }

      if (!☃xx.isEmpty()) {
         ☃.a(n.a.c, ☃xx.size());
         a(☃, this, "commands.scoreboard.teams.join.success", new Object[]{☃xx.size(), ☃x, a(☃xx.toArray(new String[☃xx.size()]))});
      }

      if (!☃xxx.isEmpty()) {
         throw new bz("commands.scoreboard.teams.join.failure", ☃xxx.size(), ☃x, a(☃xxx.toArray(new String[☃xxx.size()])));
      }
   }

   protected void h(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      Set<String> ☃x = Sets.newHashSet();
      Set<String> ☃xx = Sets.newHashSet();
      if (☃ instanceof wn && ☃ == ☃.length) {
         String ☃xxx = b(☃).e_();
         if (☃.f(☃xxx)) {
            ☃x.add(☃xxx);
         } else {
            ☃xx.add(☃xxx);
         }
      } else {
         while (☃ < ☃.length) {
            String ☃xxx = ☃[☃++];
            if (☃xxx.startsWith("@")) {
               for (pk ☃xxxx : c(☃, ☃xxx)) {
                  String ☃xxxxx = e(☃, ☃xxxx.aK().toString());
                  if (☃.f(☃xxxxx)) {
                     ☃x.add(☃xxxxx);
                  } else {
                     ☃xx.add(☃xxxxx);
                  }
               }
            } else {
               String ☃xxxxx = e(☃, ☃xxx);
               if (☃.f(☃xxxxx)) {
                  ☃x.add(☃xxxxx);
               } else {
                  ☃xx.add(☃xxxxx);
               }
            }
         }
      }

      if (!☃x.isEmpty()) {
         ☃.a(n.a.c, ☃x.size());
         a(☃, this, "commands.scoreboard.teams.leave.success", new Object[]{☃x.size(), a(☃x.toArray(new String[☃x.size()]))});
      }

      if (!☃xx.isEmpty()) {
         throw new bz("commands.scoreboard.teams.leave.failure", ☃xx.size(), a(☃xx.toArray(new String[☃xx.size()])));
      }
   }

   protected void i(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      aul ☃x = this.e(☃[☃]);
      if (☃x != null) {
         Collection<String> ☃xx = Lists.newArrayList(☃x.d());
         ☃.a(n.a.c, ☃xx.size());
         if (☃xx.isEmpty()) {
            throw new bz("commands.scoreboard.teams.empty.alreadyEmpty", ☃x.b());
         } else {
            for (String ☃xxx : ☃xx) {
               ☃.a(☃xxx, ☃x);
            }

            a(☃, this, "commands.scoreboard.teams.empty.success", new Object[]{☃xx.size(), ☃x.b()});
         }
      }
   }

   protected void h(m var1, String var2) throws bz {
      auo ☃ = this.d();
      auk ☃x = this.a(☃, false);
      ☃.k(☃x);
      a(☃, this, "commands.scoreboard.objectives.remove.success", new Object[]{☃});
   }

   protected void d(m var1) throws bz {
      auo ☃ = this.d();
      Collection<auk> ☃x = ☃.c();
      if (☃x.size() <= 0) {
         throw new bz("commands.scoreboard.objectives.list.empty");
      } else {
         fb ☃xx = new fb("commands.scoreboard.objectives.list.count", ☃x.size());
         ☃xx.b().a(a.c);
         ☃.a(☃xx);

         for (auk ☃xxx : ☃x) {
            ☃.a(new fb("commands.scoreboard.objectives.list.entry", ☃xxx.b(), ☃xxx.d(), ☃xxx.c().a()));
         }
      }
   }

   protected void j(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      String ☃x = ☃[☃++];
      int ☃xx = auo.i(☃x);
      auk ☃xxx = null;
      if (☃.length == 4) {
         ☃xxx = this.a(☃[☃], false);
      }

      if (☃xx < 0) {
         throw new bz("commands.scoreboard.objectives.setdisplay.invalidSlot", ☃x);
      } else {
         ☃.a(☃xx, ☃xxx);
         if (☃xxx != null) {
            a(☃, this, "commands.scoreboard.objectives.setdisplay.successSet", new Object[]{auo.b(☃xx), ☃xxx.b()});
         } else {
            a(☃, this, "commands.scoreboard.objectives.setdisplay.successCleared", new Object[]{auo.b(☃xx)});
         }
      }
   }

   protected void k(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      if (☃.length > ☃) {
         String ☃x = e(☃, ☃[☃]);
         Map<auk, aum> ☃xx = ☃.c(☃x);
         ☃.a(n.a.e, ☃xx.size());
         if (☃xx.size() <= 0) {
            throw new bz("commands.scoreboard.players.list.player.empty", ☃x);
         }

         fb ☃xxx = new fb("commands.scoreboard.players.list.player.count", ☃xx.size(), ☃x);
         ☃xxx.b().a(a.c);
         ☃.a(☃xxx);

         for (aum ☃xxxx : ☃xx.values()) {
            ☃.a(new fb("commands.scoreboard.players.list.player.entry", ☃xxxx.c(), ☃xxxx.d().d(), ☃xxxx.d().b()));
         }
      } else {
         Collection<String> ☃x = ☃.d();
         ☃.a(n.a.e, ☃x.size());
         if (☃x.size() <= 0) {
            throw new bz("commands.scoreboard.players.list.empty");
         }

         fb ☃xx = new fb("commands.scoreboard.players.list.count", ☃x.size());
         ☃xx.b().a(a.c);
         ☃.a(☃xx);
         ☃.a(new fa(a(☃x.toArray())));
      }
   }

   protected void l(m var1, String[] var2, int var3) throws bz {
      String ☃ = ☃[☃ - 1];
      int ☃x = ☃;
      String ☃xx = e(☃, ☃[☃++]);
      if (☃xx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", ☃xx, 40);
      } else {
         auk ☃xxx = this.a(☃[☃++], true);
         int ☃xxxx = ☃.equalsIgnoreCase("set") ? a(☃[☃++]) : a(☃[☃++], 0);
         if (☃.length > ☃) {
            pk ☃xxxxx = b(☃, ☃[☃x]);

            try {
               dn ☃xxxxxx = ed.a(a(☃, ☃));
               dn ☃xxxxxxx = new dn();
               ☃xxxxx.e(☃xxxxxxx);
               if (!dy.a(☃xxxxxx, ☃xxxxxxx, true)) {
                  throw new bz("commands.scoreboard.players.set.tagMismatch", ☃xx);
               }
            } catch (ec var12) {
               throw new bz("commands.scoreboard.players.set.tagError", var12.getMessage());
            }
         }

         auo ☃xxxxx = this.d();
         aum ☃xxxxxx = ☃xxxxx.c(☃xx, ☃xxx);
         if (☃.equalsIgnoreCase("set")) {
            ☃xxxxxx.c(☃xxxx);
         } else if (☃.equalsIgnoreCase("add")) {
            ☃xxxxxx.a(☃xxxx);
         } else {
            ☃xxxxxx.b(☃xxxx);
         }

         a(☃, this, "commands.scoreboard.players.set.success", new Object[]{☃xxx.b(), ☃xx, ☃xxxxxx.c()});
      }
   }

   protected void m(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      String ☃x = e(☃, ☃[☃++]);
      if (☃.length > ☃) {
         auk ☃xx = this.a(☃[☃++], false);
         ☃.d(☃x, ☃xx);
         a(☃, this, "commands.scoreboard.players.resetscore.success", new Object[]{☃xx.b(), ☃x});
      } else {
         ☃.d(☃x, null);
         a(☃, this, "commands.scoreboard.players.reset.success", new Object[]{☃x});
      }
   }

   protected void n(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      String ☃x = d(☃, ☃[☃++]);
      if (☃x.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", ☃x, 40);
      } else {
         auk ☃xx = this.a(☃[☃], false);
         if (☃xx.c() != auu.c) {
            throw new bz("commands.scoreboard.players.enable.noTrigger", ☃xx.b());
         } else {
            aum ☃xxx = ☃.c(☃x, ☃xx);
            ☃xxx.a(false);
            a(☃, this, "commands.scoreboard.players.enable.success", new Object[]{☃xx.b(), ☃x});
         }
      }
   }

   protected void o(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      String ☃x = e(☃, ☃[☃++]);
      if (☃x.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", ☃x, 40);
      } else {
         auk ☃xx = this.a(☃[☃++], false);
         if (!☃.b(☃x, ☃xx)) {
            throw new bz("commands.scoreboard.players.test.notFound", ☃xx.b(), ☃x);
         } else {
            int ☃xxx = ☃[☃].equals("*") ? Integer.MIN_VALUE : a(☃[☃]);
            ☃++;
            int ☃xxxx = ☃ < ☃.length && !☃[☃].equals("*") ? a(☃[☃], ☃xxx) : Integer.MAX_VALUE;
            aum ☃xxxxx = ☃.c(☃x, ☃xx);
            if (☃xxxxx.c() >= ☃xxx && ☃xxxxx.c() <= ☃xxxx) {
               a(☃, this, "commands.scoreboard.players.test.success", new Object[]{☃xxxxx.c(), ☃xxx, ☃xxxx});
            } else {
               throw new bz("commands.scoreboard.players.test.failed", ☃xxxxx.c(), ☃xxx, ☃xxxx);
            }
         }
      }
   }

   protected void p(m var1, String[] var2, int var3) throws bz {
      auo ☃ = this.d();
      String ☃x = e(☃, ☃[☃++]);
      auk ☃xx = this.a(☃[☃++], true);
      String ☃xxx = ☃[☃++];
      String ☃xxxx = e(☃, ☃[☃++]);
      auk ☃xxxxx = this.a(☃[☃], false);
      if (☃x.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", ☃x, 40);
      } else if (☃xxxx.length() > 40) {
         throw new cc("commands.scoreboard.players.name.tooLong", ☃xxxx, 40);
      } else {
         aum ☃xxxxxx = ☃.c(☃x, ☃xx);
         if (!☃.b(☃xxxx, ☃xxxxx)) {
            throw new bz("commands.scoreboard.players.operation.notFound", ☃xxxxx.b(), ☃xxxx);
         } else {
            aum ☃xxxxxxx = ☃.c(☃xxxx, ☃xxxxx);
            if (☃xxx.equals("+=")) {
               ☃xxxxxx.c(☃xxxxxx.c() + ☃xxxxxxx.c());
            } else if (☃xxx.equals("-=")) {
               ☃xxxxxx.c(☃xxxxxx.c() - ☃xxxxxxx.c());
            } else if (☃xxx.equals("*=")) {
               ☃xxxxxx.c(☃xxxxxx.c() * ☃xxxxxxx.c());
            } else if (☃xxx.equals("/=")) {
               if (☃xxxxxxx.c() != 0) {
                  ☃xxxxxx.c(☃xxxxxx.c() / ☃xxxxxxx.c());
               }
            } else if (☃xxx.equals("%=")) {
               if (☃xxxxxxx.c() != 0) {
                  ☃xxxxxx.c(☃xxxxxx.c() % ☃xxxxxxx.c());
               }
            } else if (☃xxx.equals("=")) {
               ☃xxxxxx.c(☃xxxxxxx.c());
            } else if (☃xxx.equals("<")) {
               ☃xxxxxx.c(Math.min(☃xxxxxx.c(), ☃xxxxxxx.c()));
            } else if (☃xxx.equals(">")) {
               ☃xxxxxx.c(Math.max(☃xxxxxx.c(), ☃xxxxxxx.c()));
            } else {
               if (!☃xxx.equals("><")) {
                  throw new bz("commands.scoreboard.players.operation.invalidOperation", ☃xxx);
               }

               int ☃xxxxxxxx = ☃xxxxxx.c();
               ☃xxxxxx.c(☃xxxxxxx.c());
               ☃xxxxxxx.c(☃xxxxxxxx);
            }

            a(☃, this, "commands.scoreboard.players.operation.success", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"objectives", "players", "teams"});
      } else {
         if (☃[0].equalsIgnoreCase("objectives")) {
            if (☃.length == 2) {
               return a(☃, new String[]{"list", "add", "remove", "setdisplay"});
            }

            if (☃[1].equalsIgnoreCase("add")) {
               if (☃.length == 4) {
                  Set<String> ☃ = auu.a.keySet();
                  return a(☃, ☃);
               }
            } else if (☃[1].equalsIgnoreCase("remove")) {
               if (☃.length == 3) {
                  return a(☃, this.a(false));
               }
            } else if (☃[1].equalsIgnoreCase("setdisplay")) {
               if (☃.length == 3) {
                  return a(☃, auo.h());
               }

               if (☃.length == 4) {
                  return a(☃, this.a(false));
               }
            }
         } else if (☃[0].equalsIgnoreCase("players")) {
            if (☃.length == 2) {
               return a(☃, new String[]{"set", "add", "remove", "reset", "list", "enable", "test", "operation"});
            }

            if (!☃[1].equalsIgnoreCase("set") && !☃[1].equalsIgnoreCase("add") && !☃[1].equalsIgnoreCase("remove") && !☃[1].equalsIgnoreCase("reset")) {
               if (☃[1].equalsIgnoreCase("enable")) {
                  if (☃.length == 3) {
                     return a(☃, MinecraftServer.N().K());
                  }

                  if (☃.length == 4) {
                     return a(☃, this.e());
                  }
               } else if (!☃[1].equalsIgnoreCase("list") && !☃[1].equalsIgnoreCase("test")) {
                  if (☃[1].equalsIgnoreCase("operation")) {
                     if (☃.length == 3) {
                        return a(☃, this.d().d());
                     }

                     if (☃.length == 4) {
                        return a(☃, this.a(true));
                     }

                     if (☃.length == 5) {
                        return a(☃, new String[]{"+=", "-=", "*=", "/=", "%=", "=", "<", ">", "><"});
                     }

                     if (☃.length == 6) {
                        return a(☃, MinecraftServer.N().K());
                     }

                     if (☃.length == 7) {
                        return a(☃, this.a(false));
                     }
                  }
               } else {
                  if (☃.length == 3) {
                     return a(☃, this.d().d());
                  }

                  if (☃.length == 4 && ☃[1].equalsIgnoreCase("test")) {
                     return a(☃, this.a(false));
                  }
               }
            } else {
               if (☃.length == 3) {
                  return a(☃, MinecraftServer.N().K());
               }

               if (☃.length == 4) {
                  return a(☃, this.a(true));
               }
            }
         } else if (☃[0].equalsIgnoreCase("teams")) {
            if (☃.length == 2) {
               return a(☃, new String[]{"add", "remove", "join", "leave", "empty", "list", "option"});
            }

            if (☃[1].equalsIgnoreCase("join")) {
               if (☃.length == 3) {
                  return a(☃, this.d().f());
               }

               if (☃.length >= 4) {
                  return a(☃, MinecraftServer.N().K());
               }
            } else {
               if (☃[1].equalsIgnoreCase("leave")) {
                  return a(☃, MinecraftServer.N().K());
               }

               if (!☃[1].equalsIgnoreCase("empty") && !☃[1].equalsIgnoreCase("list") && !☃[1].equalsIgnoreCase("remove")) {
                  if (☃[1].equalsIgnoreCase("option")) {
                     if (☃.length == 3) {
                        return a(☃, this.d().f());
                     }

                     if (☃.length == 4) {
                        return a(☃, new String[]{"color", "friendlyfire", "seeFriendlyInvisibles", "nametagVisibility", "deathMessageVisibility"});
                     }

                     if (☃.length == 5) {
                        if (☃[3].equalsIgnoreCase("color")) {
                           return a(☃, a.a(true, false));
                        }

                        if (☃[3].equalsIgnoreCase("nametagVisibility") || ☃[3].equalsIgnoreCase("deathMessageVisibility")) {
                           return a(☃, auq.a.a());
                        }

                        if (☃[3].equalsIgnoreCase("friendlyfire") || ☃[3].equalsIgnoreCase("seeFriendlyInvisibles")) {
                           return a(☃, new String[]{"true", "false"});
                        }
                     }
                  }
               } else if (☃.length == 3) {
                  return a(☃, this.d().f());
               }
            }
         }

         return null;
      }
   }

   protected List<String> a(boolean var1) {
      Collection<auk> ☃ = this.d().c();
      List<String> ☃x = Lists.newArrayList();

      for (auk ☃xx : ☃) {
         if (!☃ || !☃xx.c().b()) {
            ☃x.add(☃xx.b());
         }
      }

      return ☃x;
   }

   protected List<String> e() {
      Collection<auk> ☃ = this.d().c();
      List<String> ☃x = Lists.newArrayList();

      for (auk ☃xx : ☃) {
         if (☃xx.c() == auu.c) {
            ☃x.add(☃xx.b());
         }
      }

      return ☃x;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      if (!☃[0].equalsIgnoreCase("players")) {
         return ☃[0].equalsIgnoreCase("teams") ? ☃ == 2 : false;
      } else {
         return ☃.length > 1 && ☃[1].equalsIgnoreCase("operation") ? ☃ == 2 || ☃ == 5 : ☃ == 2;
      }
   }
}
