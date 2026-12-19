/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.LC;
import net.badlion.a.aGa;
import net.badlion.a.aGe;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aJc;
import net.badlion.a.ayZ;
import net.badlion.a.azA;
import net.badlion.a.azB;
import net.badlion.a.azC;
import net.badlion.a.azD;
import net.badlion.a.azF;
import net.badlion.a.azH;
import net.badlion.a.azI;
import net.badlion.a.azJ;
import net.badlion.a.azL;
import net.badlion.a.azO;
import net.badlion.a.azP;
import net.badlion.a.aza;
import net.badlion.a.azb;
import net.badlion.a.azc;
import net.badlion.a.azh;
import net.badlion.a.azi;
import net.badlion.a.azl;
import net.badlion.a.azp;
import net.badlion.a.azr;
import net.badlion.a.azs;
import net.badlion.a.azt;
import net.badlion.a.azu;
import net.badlion.a.azv;
import net.badlion.a.azw;
import net.badlion.a.azy;
import net.badlion.a.db;
import net.badlion.a.qk;
import net.badlion.a.yC;
import net.badlion.a.yD;
import net.badlion.a.yE;
import net.badlion.a.yH;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yw;
import net.badlion.clientcommon.util.cf;
import net.badlion.clientcommon.util.co;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class azk {
    public static final co<String> cpm = () -> db.minecraft.lT().getUsername() + "'s Room";
    private final aJc coD;
    private final azi coB;
    private final Set<azh> cpn = new LinkedHashSet<azh>();
    private final Set<azC> cpo = new LinkedHashSet<azC>();
    private final cf cpp = new cf(3500L, TimeUnit.MILLISECONDS);

    public azk(aJc aJc2, azi azi2) {
        this.coD = aJc2;
        this.coB = azi2;
        this.coD.b(azv.class, this::a);
        this.coD.b(azs.class, this::a);
        this.coD.a(new azJ(), azw.class, (I azw2) -> {
            if (azw2.isSuccess()) {
                azw2.bop().stream().map(azh::new).forEach(this.cpn::add);
            }
            new ayZ("sessionManager", "fetchBlockedUsers").j("response", db.iR.toJson(azw2)).execute();
        });
    }

    public void bnX() {
        if (this.cpp.bDa() && db.getInstance().fI().p(yC.class)) {
            this.cpp.bDb();
            this.O(() -> {
                yM yM2 = db.getInstance().fI().Ac();
                if (yM2 != null && yM2.getClass().equals(yC.class)) {
                    ((yC)yM2).b(this.boo());
                }
            });
        }
    }

    private void O(Runnable runnable) {
        this.coD.a(new azL(), azy.class, (I azy2) -> {
            if (!azy2.isSuccess()) {
                new ayZ("sessionManager", "ListRoomsResponseError").j("error", azy2.getError()).execute();
                return;
            }
            this.cpo.clear();
            this.cpo.addAll(azy2.boA());
            db.jp.m(runnable);
        });
    }

    public void a(azC azC2, @Nullable String string) {
        if (this.bom().isPresent()) {
            aza.bnA().a(aHH.a.ERROR, LC.b("Unable to join room; you are already in a room.", new Object[0]));
            return;
        }
        this.coD.a(new azI(azC2.aLL(), string), azu.class, (I azu2) -> {
            if (!azu2.isSuccess()) {
                if ("ROOM_CAPACITY_REACHED".equals(azu2.getError())) {
                    aza.bnA().a(aHH.a.ERROR, LC.b("The room you tried to join is full!", new Object[0]));
                    return;
                }
                aza.bnA().a(aHH.a.ERROR, LC.b("Error while joining {0}: {1}", azC2.aLL(), azu2.getError()));
                return;
            }
            if (!this.coB.a(azu2.bow(), azC2)) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Unknown error while joining {0}", azC2.aLL()));
            }
        });
    }

    public void lk(@Nullable String string) {
        if (this.bon().isPresent()) {
            aza.bnA().a(aHH.a.ERROR, LC.b("Unable to create room; you are already in a room.", new Object[0]));
            return;
        }
        this.coD.a(new azF(cpm.get(), string), azr.class, (I azr2) -> {
            if (!azr2.isSuccess()) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Error while creating room: {0}", azr2.getError()));
                return;
            }
            azC azC2 = azr2.bnH();
            if (azC2 == null) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Error while creating room: No room data", new Object[0]));
                return;
            }
            aza.bnA().a(azC2, 0);
            this.cpo.add(azC2);
            this.a(azC2, string);
        });
    }

    public boolean bol() {
        Optional<azc> optional = this.bom();
        if (!optional.isPresent()) {
            aza.bnA().a(aHH.a.ERROR, LC.b("Unable to leave room; you are not in a room.", new Object[0]));
            return false;
        }
        if (!this.coB.bnV()) {
            aza.bnA().a(aHH.a.ERROR, LC.b("Unknown error trying to leave room", new Object[0]));
            return false;
        }
        db.jp.m(() -> {
            yQ yQ2 = db.getInstance().fI();
            yE yE2 = yQ2.r(yE.class);
            if (yE2 != null) {
                yQ2.o(yE.class);
                yQ2.a((yM)new yC(yQ2.Ac(), this.boo()), true);
            }
        });
        return true;
    }

    public void ll(@Nullable String string) {
        Optional<azC> optional = this.bon();
        if (!optional.isPresent()) {
            aza.bnA().a(aHH.a.ERROR, LC.b("Unable to update pin; no room found.", new Object[0]));
            return;
        }
        String string2 = optional.get().aLL();
        this.coD.a(new azP(string2, string), azB.class, (I azB2) -> aza.bnA().a(!azB2.isSuccess() ? aHH.a.ERROR : aHH.a.SUCCESS, !azB2.isSuccess() ? LC.b("Error while updating Room Security Pin for {0}: {1}", string2, azB2.getError()) : LC.b("Updated Room Security Pin for {0}", string2)));
    }

    public void a(azb azb2, azl azl2) {
        if (!azb2.bnE().isPresent()) {
            aza.bnA().a(aHH.a.ERROR, LC.b("Error while banning user: No peer data!", new Object[0]));
            return;
        }
        UUID uUID = azb2.bnD();
        String string = azb2.bnE().get().getUsername();
        this.coD.a(new azD(uUID, azl2), azp.class, (I azp2) -> {
            if (!azp2.isSuccess()) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Error while banning {0}: {1}", string, azp2.getError()));
            } else {
                this.cpn.add(new azh(uUID, string));
            }
        });
    }

    public void c(azh azh2) {
        String string = azh2.getUsername();
        this.coD.a(new azO(azh2.getUuid()), azA.class, (I azA2) -> {
            aza.bnA().a(!azA2.isSuccess() ? aHH.a.ERROR : aHH.a.SUCCESS, !azA2.isSuccess() ? LC.b("Error trying to unban {0}: {1}", string, azA2.getError()) : LC.b("{0} has been unbanned", string));
            if (!azA2.isSuccess()) {
                return;
            }
            this.cpn.remove(azh2);
            db.jp.m(() -> {
                yD yD2 = db.getInstance().fI().r(yD.class);
                if (yD2 != null) {
                    yD2.b(this.bop());
                }
            });
        });
    }

    public void lm(String string) {
        Optional<azc> optional = this.bom();
        if (!optional.isPresent()) {
            aza.bnA().a(aHH.a.ERROR, "Can't invite player to room; no room exists");
            return;
        }
        azc azc2 = optional.get();
        if (azc2.bnI().size() >= azc2.bnH().boE()) {
            aza.bnA().a(azc2.bnH(), azc2.bnI().size());
            return;
        }
        Optional<aGa> optional2 = db.getInstance().eZ().LE().stream().filter(aGa2 -> aGa2.getUsername().equalsIgnoreCase(string)).findAny();
        if (!optional2.isPresent()) {
            qk qk2 = new qk(LC.b("Voice", new Object[0]), LC.b("You are only allowed to invite your friends to your Voice room. {0} is not on your friend list, do you want to send them a friend request instead?", string), LC.b("Send", new Object[0]), LC.b("Cancel", new Object[0]), bl2 -> {
                if (bl2.booleanValue()) {
                    db.getInstance().eZ().cN(string);
                }
            });
            db.getInstance().fI().a((yM)qk2, true);
            return;
        }
        if (optional2.get().bxo() == aGe.OFFLINE || optional2.get().bxo() == aGe.INVISIBLE) {
            aza.bnA().a(aHH.a.INFO, LC.b("{0} is not online!", optional2.get().getUsername()));
            return;
        }
        this.coD.a(new azH(optional2.get().getUuid(), azc2.bnH().aLL()), azt.class, (I azt2) -> {
            if ("ALREADY_INVITED".equals(azt2.getError())) {
                aza.bnA().a(aHH.a.ERROR, LC.b("You have already invited {0} to your room. You can send a new invite every 5 minutes.", ((aGa)optional2.get()).getUsername()));
                return;
            }
            aza.bnA().a(!azt2.isSuccess() ? aHH.a.ERROR : aHH.a.SUCCESS, !azt2.isSuccess() ? LC.b("Error trying to invite {0}: {1}", string, azt2.getError()) : LC.b("{0} has been invited to your room", string));
        });
    }

    private void a(azv azv2) {
        if (!azv2.box().equals(db.minecraft.lT().getPlayerUUID())) {
            return;
        }
        azl azl2 = azv2.boy();
        this.bol();
        db.jp.m(() -> {
            db.getInstance().fI().o(yE.class);
            db.getInstance().fI().a((yM)new yH(LC.b("You have been banned from the room.{0}Reason: {1}", "\n", azl2.getLocalizedName())), true);
        });
    }

    private void a(azs azs2) {
        AtomicReference<aHH> atomicReference = new AtomicReference<aHH>();
        aHH aHH2 = new aHI().aC(TimeUnit.MINUTES.toMillis(5L)).e(LC.b("Accept Invite", new Object[0]), () -> {
            new ayZ("sessionManager", "acceptRoomInvitePre").execute();
            if (!aza.bnx().boa()) {
                aza.bnA().a(aHH.a.INFO, LC.b("Voice Mod is disabled, attempting to enable automatically...", new Object[0]));
                aza.bnA().setEnabled(true);
            }
            aza.cox.execute(() -> db.jp.m(() -> {
                new ayZ("sessionManager", "acceptRoomInvitePost").execute();
                if (!aza.bnx().boa()) {
                    return;
                }
                this.O(() -> {
                    Optional<azC> optional = this.cpo.stream().filter(azC2 -> azC2.aLL().equals(azs2.aLL())).findFirst();
                    if (!optional.isPresent()) {
                        aza.bnA().a(aHH.a.ERROR, LC.b("{0} doesn't exist anymore!", azs2.aLL()));
                        return;
                    }
                    if (optional.get().boD() >= optional.get().boE()) {
                        aza.bnA().a(aHH.a.ERROR, LC.b("{0} is full!", optional.get().aLL()));
                        return;
                    }
                    if (this.bom().isPresent() && !this.bol()) {
                        return;
                    }
                    new yw(optional.get()).aD(true);
                });
            }));
        }).e(LC.b("Reject Invite", new Object[0]), () -> {}).hw(true).a(aHH.a.INFO).lM(LC.b("Voice Room Invite", new Object[0])).lN(LC.b("You have been invited to join {0}!", azs2.aLL())).byS();
        atomicReference.set(aHH2);
        db.getInstance().fJ().a(aHH2);
    }

    public Optional<azc> bom() {
        azc azc2 = this.coB.bnW();
        return azc2 == null ? Optional.empty() : Optional.of(azc2);
    }

    public Optional<azC> bon() {
        return this.boo().stream().filter(azC::bnJ).findFirst();
    }

    @NotNull
    public Set<azC> boo() {
        return new LinkedHashSet<azC>(this.cpo);
    }

    @NotNull
    public Set<azh> bop() {
        return new LinkedHashSet<azh>(this.cpn);
    }
}

