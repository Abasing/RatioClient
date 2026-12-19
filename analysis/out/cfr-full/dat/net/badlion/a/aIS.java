/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.At;
import net.badlion.a.Dz;
import net.badlion.a.FC;
import net.badlion.a.FF;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Nt;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.WF;
import net.badlion.a.WY;
import net.badlion.a.Wz;
import net.badlion.a.Xk;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yq;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zi;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.Zr;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aKv;
import net.badlion.a.aQQ;
import net.badlion.a.afj;
import net.badlion.a.aiF;
import net.badlion.a.aiG;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.aiQ;
import net.badlion.a.aiR;
import net.badlion.a.aiS;
import net.badlion.a.aiT;
import net.badlion.a.aiV;
import net.badlion.a.aiW;
import net.badlion.a.aiX;
import net.badlion.a.aiY;
import net.badlion.a.ajA;
import net.badlion.a.ajB;
import net.badlion.a.ajC;
import net.badlion.a.ajD;
import net.badlion.a.ajF;
import net.badlion.a.ajI;
import net.badlion.a.ajY;
import net.badlion.a.aja;
import net.badlion.a.ajc;
import net.badlion.a.ajf;
import net.badlion.a.ajy;
import net.badlion.a.akC;
import net.badlion.a.akI;
import net.badlion.a.akJ;
import net.badlion.a.akK;
import net.badlion.a.akf;
import net.badlion.a.ako;
import net.badlion.a.akx;
import net.badlion.a.ali;
import net.badlion.a.alo;
import net.badlion.a.amC;
import net.badlion.a.amF;
import net.badlion.a.amH;
import net.badlion.a.amL;
import net.badlion.a.amO;
import net.badlion.a.amT;
import net.badlion.a.amU;
import net.badlion.a.amV;
import net.badlion.a.amX;
import net.badlion.a.amc;
import net.badlion.a.amd;
import net.badlion.a.amm;
import net.badlion.a.amy;
import net.badlion.a.anK;
import net.badlion.a.anQ;
import net.badlion.a.anS;
import net.badlion.a.anV;
import net.badlion.a.anW;
import net.badlion.a.anY;
import net.badlion.a.anZ;
import net.badlion.a.ana;
import net.badlion.a.anf;
import net.badlion.a.ann;
import net.badlion.a.anp;
import net.badlion.a.anq;
import net.badlion.a.anr;
import net.badlion.a.ans;
import net.badlion.a.ant;
import net.badlion.a.aoA;
import net.badlion.a.aoE;
import net.badlion.a.aoX;
import net.badlion.a.aob;
import net.badlion.a.aoc;
import net.badlion.a.aod;
import net.badlion.a.aoe;
import net.badlion.a.aof;
import net.badlion.a.aoh;
import net.badlion.a.aoi;
import net.badlion.a.aon;
import net.badlion.a.aou;
import net.badlion.a.aov;
import net.badlion.a.apA;
import net.badlion.a.apB;
import net.badlion.a.apC;
import net.badlion.a.apD;
import net.badlion.a.apE;
import net.badlion.a.apF;
import net.badlion.a.apG;
import net.badlion.a.apJ;
import net.badlion.a.apK;
import net.badlion.a.apL;
import net.badlion.a.apP;
import net.badlion.a.apQ;
import net.badlion.a.apT;
import net.badlion.a.apV;
import net.badlion.a.apW;
import net.badlion.a.apX;
import net.badlion.a.apY;
import net.badlion.a.aph;
import net.badlion.a.api;
import net.badlion.a.apn;
import net.badlion.a.apr;
import net.badlion.a.apt;
import net.badlion.a.apv;
import net.badlion.a.apw;
import net.badlion.a.apx;
import net.badlion.a.apy;
import net.badlion.a.apz;
import net.badlion.a.aqG;
import net.badlion.a.aqH;
import net.badlion.a.aqI;
import net.badlion.a.aqJ;
import net.badlion.a.aqK;
import net.badlion.a.aqL;
import net.badlion.a.aqO;
import net.badlion.a.aqP;
import net.badlion.a.aqQ;
import net.badlion.a.aqR;
import net.badlion.a.aqS;
import net.badlion.a.aqT;
import net.badlion.a.aqU;
import net.badlion.a.aqV;
import net.badlion.a.aqX;
import net.badlion.a.aqc;
import net.badlion.a.arB;
import net.badlion.a.arC;
import net.badlion.a.arD;
import net.badlion.a.arE;
import net.badlion.a.arF;
import net.badlion.a.arG;
import net.badlion.a.arI;
import net.badlion.a.arJ;
import net.badlion.a.arK;
import net.badlion.a.arL;
import net.badlion.a.arN;
import net.badlion.a.arP;
import net.badlion.a.arS;
import net.badlion.a.arU;
import net.badlion.a.arV;
import net.badlion.a.ard;
import net.badlion.a.are;
import net.badlion.a.arf;
import net.badlion.a.arg;
import net.badlion.a.ari;
import net.badlion.a.arj;
import net.badlion.a.ark;
import net.badlion.a.arm;
import net.badlion.a.arn;
import net.badlion.a.aro;
import net.badlion.a.arq;
import net.badlion.a.arr;
import net.badlion.a.ars;
import net.badlion.a.art;
import net.badlion.a.arv;
import net.badlion.a.arx;
import net.badlion.a.arz;
import net.badlion.a.asc;
import net.badlion.a.asd;
import net.badlion.a.asf;
import net.badlion.a.ash;
import net.badlion.a.asj;
import net.badlion.a.ask;
import net.badlion.a.asr;
import net.badlion.a.asv;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.axJ;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eV;
import net.badlion.a.eX;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fR;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fo;
import net.badlion.a.fq;
import net.badlion.a.fu;
import net.badlion.a.gP;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.nG;
import net.badlion.a.nJ;
import net.badlion.a.nd;
import net.badlion.a.oE;
import net.badlion.a.oG;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.E;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.G;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.H;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.M;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.d;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.g;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.j;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.k;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.m;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.n;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.o;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.s;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.t;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.x;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.z;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.A;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.B;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.D;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.N;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.P;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.V;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.W;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.X;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Y;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Z;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aC;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aE;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aF;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aG;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aJ;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ab;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ac;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ad;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ae;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.af;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ag;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ai;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ak;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.al;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.am;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.an;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ao;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ap;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aq;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.as;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.av;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aw;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ay;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.p;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.q;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.bv;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ais
extends Ys {
    public static final Pattern TD = Pattern.compile("\\w{3,16}");
    private static final Logger LOGGER = LogManager.getLogger(ais.class);
    public static final Pattern bgO = Pattern.compile("\u2727?(?<damage>(\\d[,.]?)+)[\u2694+\u2727\u2764\u265e\u2604\u2737]*");
    public static final Pattern bgP = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    public static final Pattern bgQ = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
    private static final Pattern bgR = Pattern.compile("(?:\\[[a-zA-Z0-9_]+\\+*] )?([a-zA-Z0-9_]+) has disbanded the party!");
    private static final Pattern aVw = Pattern.compile("-+\n(?:\\[[a-zA-Z0-9_]+\\+*] )?([a-zA-Z0-9_]+) has invited you to join their party!\nYou have 60 seconds to accept. Click here to join!\n-+");
    public static final Pattern bgS = Pattern.compile("((?<!^,)\\d+(,(?!$)|$))*");
    public static final Pattern bgT = Pattern.compile(" {10,50}(?<boss>BLADESOUL|MAGMA BOSS|BARBARIAN DUKE X|MAGE OUTLAW|ASHFANG) DOWN!");
    public static Xk bgU;
    @aiR
    public final transient ajI bgV = new ajI();
    public final transient List<String> baY;
    public final transient cx<MutableBoolean> refreshSettings = mutableBoolean -> this.refreshSettingsPage();
    @aiR
    public static final anV bgW;
    public static final aQQ bgX;
    public static final aQQ bgY;
    public static final aQQ bgZ;
    @aiR
    public static final u bha;
    @aiR
    public static final z bhb;
    public static final d bhc;
    @aiR
    public static final n bhd;
    @aiR
    public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.f bhe;
    @aiR
    public static final ash bhf;
    @aiR
    public static final asj bhg;
    @aiR
    public static final ask bhh;
    public static final k bhi;
    @aiR
    public static final l bhj;
    @aiR
    public static final r bhk;
    @aiR
    public static final x bhl;
    public static final K bhm;
    @aiR
    public static final F bhn;
    @aiR
    public static final i bho;
    public static final j bhp;
    public static final PersistentValuesManager bhq;
    public static final anQ bhr;
    public static final apn bhs;
    @aiR
    public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.a bht;
    @aiR
    public static final m bhu;
    public static final apr bhv;
    @aiR
    public static final e bhw;
    @aiR
    public static final C bhx;
    public static final E bhy;
    @aiR
    public static final amO bhz;
    @aiR
    public static final aph bhA;
    public static final api bhB;
    public static final G bhC;
    @aiR
    public static final akC bhD;
    @aiR
    public static final w bhE;
    @aiR
    public static final I bhF;
    @aiR
    public static final aoA bhG;
    public static final akx bhH;
    public static final t bhI;
    @aiR
    public static final anK bhJ;
    @aiR
    public static final c bhK;
    @aiR
    public static final amy bhL;
    public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h bhM;
    @aiR
    public static final M bhN;
    @aiR
    public static final g bhO;
    public static final aqI bhP;
    @aiR
    public static final ann bhQ;
    @aiR
    public static final ao bhR;
    @aiR
    public static final amT bhS;
    @aiR
    public static final amU bhT;
    @aiR
    public static final o bhU;
    @aiR
    public static final aqH bhV;
    @aiR
    public static final apW bhW;
    @aiR
    public static final b bhX;
    @aiR
    public static final s bhY;
    @aiR
    public static final ako bhZ;
    @aiR
    public static final aqc bia;
    @aiR
    public static final aqT bib;
    @aiR
    public static final amF bic;
    public static final amL bid;
    @aiR
    public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.k bie;
    @aiR
    public static final aod bif;
    @aiR
    public static final aob big;
    @aiR
    public static final anZ bih;
    @aiR
    public static final aoi bii;
    @aiR
    public static final aoe bij;
    @aiR
    public static final anf bik;
    @aiR
    public static final aoc bil;
    @aiR
    public static final aoh bim;
    @aiR
    public static final anW bio;
    @aiR
    public static final anY bip;
    public static final amd biq;
    @aiR
    public static final amX bir;
    @aiR
    public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.c bis;
    @aiR
    public static final akf bit;
    public static final aF biu;
    @aiR
    public static final amC biv;
    private static int biw;
    private static long bix;
    private static int biy;
    public final transient net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.a biz = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.a();
    @aiR
    @aBP
    public final aqQ m7P5Stuff = new aqQ();
    @aiR
    @aBP
    public final afj customEnchantColorSettings = new afj();
    @aiR
    @aBP
    public final aqR secretCollectIndicator = new aqR();
    @aBP
    public final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.az triviaAskerSolver = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.az();
    @aBP
    public final arV waterRoomSolver = new arV();
    @aBP
    private final MutableBoolean lockInventorySlots = new MutableBoolean(false);
    @aBP
    private final MutableBoolean bindInventorySlots = new MutableBoolean(false);
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.m darkAuctionTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.m();
    @aBP
    private final ak skeletonHelmetCounter = new ak();
    @aBP
    private final apy healthBar = new apy();
    @aBP
    @aiR
    private final apY trophyFishExchange = new apY();
    @aBP
    private final apz healthTextBar = new apz();
    @aBP
    private final apA healthUpdatesBar = new apA();
    @aBP
    private final apJ riftTimeBar = new apJ();
    @aBP
    private final apK riftTimeTextBar = new apK();
    @aBP
    private final apB manaBar = new apB();
    @aBP
    private final apC manaTextBar = new apC();
    @aBP
    private final apw defenceTextBar = new apw();
    @aBP
    private final apv defencePercentageBar = new apv();
    @aBP
    private final apG speedPercentageBar = new apG();
    @aBP
    private final apE skillTextBar = new apE();
    @aBP
    private final W itemPickupLogBar = new W();
    @aBP
    private final apF slayerIndicatorBar = new apF();
    @aBP
    private final aJ zealotCounterMod = new aJ();
    @aBP
    private final ac powerOrbStatus = new ac();
    @aBP
    private final aw totalZealotCount = new aw();
    @aBP
    private final an summoningEyeCount = new an();
    @aBP
    @aiR
    private final aon riftSlayerFeatures = new aon();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.d showAverageZealotsPerEye = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.d();
    @aBP
    private final av tickerChargesDisplay = new av();
    @aBP
    @Deprecated
    private final ap tabEffectTimers = new ap();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f birchParkRainmakerTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f();
    @aBP
    private final asc denRainTimer = new asc();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.j combatTimerDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.j();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C endstoneProtectorDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C();
    @aBP
    private final ars dropshipAlert = new ars();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.e baitList = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.e();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.b adBlock = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.b();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.g breadCrumbs = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.g();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.M ferocityIndicator = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.M();
    @aBP
    private final O heartOfTheMountainShowcase = new O();
    @aBP
    private final aa petDisplay = new aa();
    @aBP
    private final amH skymartCopperValues = new amH();
    @aBP
    private final X jacobsContestTimer = new X();
    @aBP
    private final apD skillBar = new apD();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.s dungeonMap = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.s();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.t dungeonMapTwo = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.t();
    @aBP
    private final ali mapSettings = new ali();
    @aBP
    private final aqJ dungeonRoomName = new aqJ();
    @aBP
    private final q dungeonCollectedEssencesDisplay = new q();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.F essenceDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.F();
    @aBP
    private final ag scathaDisplay = new ag();
    @aBP
    @aiR
    public final aof riftWizardman4InARow = new aof();
    @aBP
    public final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.r dungeonDeathCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.r();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.u dungeonMilestoneDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.u();
    @aBP
    private final A dungeonSecrets = new A();
    @aBP
    @aiR
    private final B dungeonsHealerCooldownDisplay = new B();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.k cookieBuffTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.k();
    @aBP
    private final arF revenantSlayerTracker = new arF();
    @aBP
    private final arJ tarantulaSlayerTracker = new arJ();
    @aBP
    private final arI svenSlayerTracker = new arI();
    @aBP
    private final arK voidgloomSlayerTracker = new arK();
    @aBP
    private final arE demonlordSlayerTracker = new arE();
    @aBP
    private final aH witherImpactTimer = new aH();
    @aBP
    private final Y legionCounter = new Y();
    @aBP
    private final p dragonTrackerDisplay = new p();
    @aBP
    private final af rockPetDisplay = new af();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.o dolphinPetCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.o();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.H expGlobes = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.H();
    @aBP
    private final apL bazaarHelper = new apL();
    @aBP
    private final apP bazaarSuggestions = new apP();
    @aBP
    @aiR
    private final arz keyGuardianTimer = new arz();
    @aBP
    private final arL blazeRoomSolver = new arL();
    @aBP
    private final as ticTacToeSolver = new as();
    @aBP
    private final aG weirdosRiddleSolver = new aG();
    @aBP
    private final ai silverfishPathSolver = new ai();
    @aBP
    private final arU teleportPadSolver = new arU();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l creeperRoom = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l();
    @aBP
    private final arS iceFillSolver = new arS();
    @aBP
    private final arN boulderSolver = new arN();
    @aBP
    private final aq terminalSolver = new aq();
    @aBP
    private final v dungeonProfitCalculator = new v();
    @aBP
    private final FairySoulWaypoints fairySoulWaypoints = new FairySoulWaypoints();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.p gemstoneWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.p();
    @aBP
    private final aqP lividHealthDisplayMod = new aqP();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x dungeonSecretWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x();
    @aBP
    private final asf skyblockStatsDisplay = new asf();
    @aBP
    private final N fishingUtilitiesDisplay = new N();
    @aBP
    private final asd dungeonStatsDisplay = new asd();
    @aBP
    private final DwarvenMinesScoreboard dwarvenMinesScoreboard = new DwarvenMinesScoreboard();
    @aBP
    private final apx drillFuelBar = new apx();
    @aBP
    private final am soulflowShowcase = new am();
    @aBP
    private final aC voidgloomInfo = new aC();
    @aBP
    private final aE voidgloomNukeTimer = new aE();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.l dwarvenMinesWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.l();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a automatonPartsDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a();
    @aBP
    private final ad prehistoricEggDisplay = new ad();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.s miningPassDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.s();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.h dwarvenMinesMap = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.h();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.e crystalHollowsMap = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.e();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.r metalDetectorDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.r();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.a abilityCooldownTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.a();
    @aBP
    private final V invincibilityTimer = new V();
    @aBP
    @aiR
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f crystalHollowsWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.t pickonimbusDurabilityDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.t();
    @aBP
    private final ay treasureChestHelper = new ay();
    @aBP
    private final aqL dungeonTimers = new aqL();
    @aBP
    private final apX kuudraTimers = new apX();
    @aBP
    private final aqK dungeonScoreCalculator = new aqK();
    @aBP
    private final D enhancedMinionMenuDisplay = new D();
    @aBP
    private final apQ bingoMod = new apQ();
    @aBP
    private final apV crimsonIsleMap = new apV();
    @aBP
    private final arq jerryBoxCooldownTimer = new arq();
    @aBP
    private final arr jerryBoxTracker = new arr();
    @aBP
    private final ant glowingMushroomHighlight = new ant();
    @aBP
    private final ans endNodeHighlight = new ans();
    @aBP
    private final akJ mobHealthDisplay = new akJ();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.a gemstoneMiningProfit = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.a();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.j powderMiningTracker = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.j();
    @aBP
    private final akK terminalWaypoints = new akK();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.i chumBucketHider = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.i();
    @aBP
    private final h chatLocation = new h();
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.n disableEndermanTeleportation = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.n();
    @aBP
    public final aou deadCatWaypoints = new aou();
    @aBP
    public final aov enigmaSoulWaypoints = new aov();
    @aBP
    @aiR
    private final aiS exampleMod = new aiS();
    @aBP
    @aiR
    private final aiT exampleGuiComponentMod = new aiT();
    @aBP
    private final ard cropMilestoneTracker = new ard();
    @aBP
    private final arC skillExpTracker = new arC();
    @aBP
    private final arB riftMap = new arB();
    @aBP
    private final Z lobbyDay = new Z();
    @aBP
    private final ax toxicArrowPoisonCounter = new ax();
    @aBP
    private final arD totemOfCorruptionTimer = new arD();
    @aBP
    private final aqU blessingDisplay = new aqU();
    @aBP
    @aiR
    private final ae quiverDisplay = new ae();
    @aBP
    @aiR
    private final arf farmingPestTimer = new arf();
    @aBP
    @aiR
    private final ari gardenVisitorDisplay = new ari();
    @aBP
    @aiR
    private final arj pestRepellentDuration = new arj();
    @aBP
    @aiR
    public final arg farmingTracker = new arg();
    @aBP
    @aiR
    public final apT centuryCakeTimer = new apT();
    @aBP
    @aiR
    public final ark pestsHighlight = new ark();
    @aBP
    @aiR
    public final aqO highlightStarredMobs = new aqO();
    @aBP
    @aiR
    public final arv zombieShootout = new arv();
    @aBP
    @aiR
    public final art minesweeper = new art();
    @aBP
    private final aro chestWorth = new aro();
    @aBP
    @aiR
    public final al skyblockScoreboard = new al();
    @aBP
    @aiR
    public final aqX terminalSolvers = new aqX();
    @aBP
    @aiR
    private final aqS spiritBearHighlight = new aqS();
    @aBP
    @aiR
    public final ana clientSideMining = new ana();
    @aBP
    @aiR
    public final amV smoothAote = new amV();
    @aBP
    @aiR
    private final arx glaciteTunnelsWaypoints = new arx();
    @aBP
    public MutableBoolean fancyFont = new MutableBoolean(false);
    @aBP
    public MutableBoolean hidePlayersNearNPCs = new MutableBoolean(false);
    @aBP
    public MutableBoolean hidePlayersInLobby = new MutableBoolean(false);
    @aBP
    public MutableBoolean ignoreItemFrameClicks = new MutableBoolean(false);
    @aBP
    @Deprecated
    public az showMagmaBossTimer = new az(false);
    @aBP
    @Deprecated
    public MutableBoolean showMagmaBossTimerInOtherGames = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDarkAuctionTimer = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDarkAuctionTimerInOtherGames = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBackpackPreview = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBackpackPreviewShift = new MutableBoolean(false);
    @aBP
    public MutableBoolean makeBackpackInventoriesColored = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideBones = new MutableBoolean(false);
    @aBP
    public MutableBoolean skeletonHelmetBar = new MutableBoolean(false);
    @aBP
    public MutableBoolean avoidBreakingStems = new MutableBoolean(false);
    @aBP
    public MutableBoolean onlyMineOresDeepCavern = new MutableBoolean(false);
    @aBP
    public MutableBoolean stopBowChargeReset = new MutableBoolean(false);
    @aBP
    public MutableBoolean disableEmberRod = new MutableBoolean(false);
    @aBP
    public MutableBoolean dontResetCursorInventory = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideFoodAndArmorBars = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideVanillaHealthBar = new MutableBoolean(false);
    @aBP
    public MutableBoolean showManaBar = new MutableBoolean(false);
    @aBP
    public MutableBoolean showManaText = new MutableBoolean(false);
    @aBP
    public MutableBoolean showHealthBar = new MutableBoolean(false);
    @aBP
    public MutableBoolean showHealthText = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDefenceText = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDefencePercentage = new MutableBoolean(false);
    @aBP
    public MutableBoolean showHealthUpdates = new MutableBoolean(false);
    @aBP
    public MutableBoolean showSpeedPercentage = new MutableBoolean(false);
    @aBP
    public MutableBoolean showCollectionProgress = new MutableBoolean(false);
    @aBP
    public MutableBoolean slayerIndicator = new MutableBoolean(false);
    @aBP
    public MutableBoolean changeBarColorForPotions = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean changeBarColorForAbsorption = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean alertMagmaBoss = new MutableBoolean(false);
    @aBP
    public MutableBoolean alertInventoryFull = new MutableBoolean(false);
    @aBP
    public MutableBoolean alertSummoningEye = new MutableBoolean(false);
    @aBP
    public MutableBoolean alertSpecialZealot = new MutableBoolean(false);
    @aBP
    public aCN alertsColor = new aCN(-43691);
    @aBP
    public MutableBoolean alertStoppedMinions = new MutableBoolean(false);
    @aBP
    public MutableBoolean alertFullMinions = new MutableBoolean(false);
    @aBP
    public aCN minionWarningsColor = new aCN(-43691);
    @aBP
    public MutableDouble warningCooldown = new MutableDouble(4.0);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean showVoidgloomLazerTimer = new MutableBoolean(false);
    @aBP
    public MutableBoolean alertVoidgloomBeacon = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean voidgloomBeaconRedScreen = new MutableBoolean(false);
    @aBP
    public MutableBoolean voidgloomBeaconHighlight = new MutableBoolean(false);
    @aBP
    public aCN voidgloomBeaconColor = new aCN(-855703552);
    @aBP
    public MutableBoolean voidgloomBeaconBeam = new MutableBoolean(false);
    @aBP
    public axJ.b voidgloomBeaconBeamMode = axJ.b.SINGLE;
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean voidgloomBeaconTimer = new MutableBoolean(false);
    @aBP
    public MutableBoolean alertVoidgloomSkull = new MutableBoolean(false);
    @aBP
    public MutableBoolean voidgloomSkullHighlight = new MutableBoolean(false);
    @aBP
    public aCN voidgloomSkullColor = new aCN(-855703552);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showVoidgloomInfo = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean slayerMinibossHighlight = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean slayerMinibossSpawnAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean slayerMinibossSpawnPing = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean slayerAreaMinibossHighlight = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean slayerMinibossDisableWhenBoss = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean colorBlazeSlayer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean enableSoulflowShowcase = new MutableBoolean(false);
    @aBP
    public MutableBoolean showWitherImpactTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="showWitherImpactTimer")
    public aH.a witherImpactDisplayMode = aH.a.FULL;
    @aBP
    @aBX(bpW="3.16", bpX="showWitherImpactTimer")
    public MutableBoolean witherImpactHideWhenReady = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="showWitherImpactTimer")
    public MutableBoolean witherImpact1Dp = new MutableBoolean(false);
    @aBP
    public MutableBoolean showLegionCounter = new MutableBoolean(false);
    @aBP
    public MutableBoolean greenEnderChests = new MutableBoolean(false);
    @aBP
    public MutableBoolean dropConfirmation = new MutableBoolean(false);
    @aBP
    public MutableBoolean dropConfirmationInOtherGames = new MutableBoolean(false);
    @aBP
    public MutableBoolean preventDropSellRareItems = new MutableBoolean(false);
    @aBP
    public az showEnchantmentsReforges = new az(false);
    @aBP
    public MutableBoolean legendarySeaCreatureWarning = new MutableBoolean(false);
    @aBP
    public MutableBoolean onlyBreakLogsPark = new MutableBoolean(false);
    @aBP
    public MutableBoolean bossApproachAlert = new MutableBoolean(false);
    @aBP
    public MutableBoolean disableTeleportPadMessages = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableBaitList = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableAdBlock = new MutableBoolean(false);
    @aBP
    public MutableBoolean enablePetDisplay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public aa.a petDisplayType = aa.a.BOTH;
    @aBP
    public MutableDouble hiddenPlayerRadius = new MutableDouble(0.0);
    @aBP
    public MutableBoolean showJacobContestTimer = new MutableBoolean(false);
    @aBP
    public MutableBoolean showJacobContestTimerInOtherGames = new MutableBoolean(false);
    @aBP
    public MutableBoolean showPersonalCompactorPreview = new MutableBoolean(false);
    @aBP
    public MutableBoolean showExpGlobes = new MutableBoolean(false);
    @aBP
    public MutableBoolean betterBatphone = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableBazaarHelper = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableBazaarSuggestions = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableChestWorth = new MutableBoolean(false);
    @aBP
    public aro.b enableChestWorthWhere = aro.b.WHITELIST;
    @aBP
    public MutableBoolean enableBlazeSolver = new MutableBoolean(false);
    @aBP
    public arL.a blazeSolverMode = arL.a.OUTLINE;
    @aBP
    public aCN blazeSmallTextColor = new aCN(-256);
    @aBP
    public aCN blazeLargeTextColor = new aCN(-16711936);
    @aBP
    public MutableBoolean blazeSolverSimpleMode = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15", bpX="blazeSolverSimpleMode")
    public MutableBoolean blazeSolverRenderLine = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableSilverfishPathSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableTicTacToeSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableTeleportPadSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableIceFillSolver = new MutableBoolean(false);
    @aBP
    public aCN iceFillSolverColor = new aCN(-65536);
    @aBP
    public MutableDouble iceFillSolverLineWidth = new MutableDouble(3.0);
    @aBP
    public MutableBoolean enableBoulderSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean boulderSolverButtons = new MutableBoolean(false);
    @aBP
    public az enableTerminalSolver = new az(false);
    @aBP
    @aBX(bpW="3.17", bpX="enableTerminalSolver")
    public az terminalSolverHideTooltip = new az(true);
    @aBP
    public az enableDungeonProfitCalculator = new az(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean highlightUnopenedCroesusChests = new MutableBoolean(false);
    @aBP
    public v.a dungeonProfitCalculatorType = v.a.LOWEST_BIN;
    @aBP
    public MutableBoolean enableExperimentationSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean autoAcceptRepartyInvites = new MutableBoolean(false);
    @aBP
    public MutableBoolean realLividTracker = new MutableBoolean(false);
    @aBX(bpW="3.16")
    @aBP
    public MutableBoolean lividTrackerOverwriteColor = new MutableBoolean(false);
    @aBX(bpW="3.16")
    @aBP
    public aCN lividTrackerOverwriteColorColor = new aCN(-16711936);
    @aBP
    public MutableBoolean lividHealthDisplay = new MutableBoolean(false);
    @aBP
    public MutableBoolean lividHealthDisplayOnlyInBossRoom = new MutableBoolean(false);
    @aBX(bpW="3.5")
    @aBP
    public MutableBoolean skyMallBuffWarning = new MutableBoolean(false);
    @aBX(bpW="3.5")
    @aBP
    public MutableBoolean radiusShowcase = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showDwarvenMinesMap = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public aCN dwarvenMinesMapColor = new aCN(-65536);
    @aBP
    public Xv.a lockInventorySlotsKey = Xv.a.KEY_O;
    @aBP
    public gm lockInventorySlotKeybinding = new gm(Xv.a.KEY_O, false, false, false);
    @aBP
    public gm bindInventorySlotKeybinding = new gm();
    @aBP
    public Xv.a repartyKey = Xv.a.KEY_UNKNOWN;
    @aBP
    public gm repartyKeybinding = new gm();
    @aBP
    public gm fairySoulWaypointKeybinding = new gm();
    @aBP
    public gm itemsAndRecipeUiKeybinding = new gm();
    @aBP
    public gm sendChatLocation = new gm();
    @aBP
    public gm chatLocationTemporaryWaypoint = new gm();
    @aBP
    private Set<Integer> lockedSlots = new HashSet<Integer>();
    @aBP
    private Set<Integer> lockedSlotsRift = new HashSet<Integer>();
    @aBP
    private Map<Integer, Integer> boundSlots = new HashMap<Integer, Integer>();
    @aBP
    private Map<Integer, Integer> boundSlotsRift = new HashMap<Integer, Integer>();
    @aBP
    public MutableBoolean replaceRomanNumerals = new MutableBoolean(false);
    @aBP
    public MutableBoolean showAnvilUses = new MutableBoolean(false);
    @aBP
    public MutableBoolean fishingSoundIndicator = new MutableBoolean(false);
    @aBP
    public MutableBoolean avoidBlinkingNightVision = new MutableBoolean(false);
    @aBP
    public MutableBoolean disableMinionLocationWarning = new MutableBoolean(false);
    @aBP
    public MutableBoolean disableDungeonsNPCMessages = new MutableBoolean(false);
    @aBP
    public az preventMovementOnDeath = new az(false);
    @aBP
    public MutableBoolean showItemCooldowns = new MutableBoolean(false);
    @aBP
    public MutableBoolean jungleAxeCooldown = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideGreyEnchants = new MutableBoolean(false);
    @aBP
    public MutableBoolean organizeEnchantments = new MutableBoolean(false);
    @aBP
    public MutableBoolean craftingPatterns = new MutableBoolean(false);
    @aBP
    public MutableBoolean itemPickupLog = new MutableBoolean(false);
    @aBP
    public MutableBoolean zealotCounter = new MutableBoolean(false);
    @aBP
    public MutableBoolean zealotCounterNestOnly = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.12")
    public MutableBoolean zealotCounterEndOnly = new MutableBoolean(false);
    @aBP
    public MutableBoolean onlyMineValuablesNether = new MutableBoolean(false);
    @aBP
    public MutableBoolean hidePetHealthBar = new MutableBoolean(false);
    @aBP
    public MutableBoolean disableMagicalSoupMessages = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean hideNightVisionFromTimers = new MutableBoolean(false);
    @aBP
    public MutableBoolean noArrowsLeftAlert = new MutableBoolean(false);
    @aBP
    public MutableBoolean cakeBagPreview = new MutableBoolean(false);
    @aBP
    public MutableBoolean disableSBAMiningMessages = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBrokenFragments = new MutableBoolean(false);
    @aBP
    public MutableBoolean turnBowGreenToxicArrowPoison = new MutableBoolean(false);
    @aBP
    public MutableBoolean toxicArrowPoisonHud = new MutableBoolean(false);
    @aBP
    public ax.a toxicArrowPoisonMode = ax.a.FULL;
    @aBP
    public MutableBoolean fancyWarpMenu = new MutableBoolean(false);
    @aBP
    public MutableBoolean fancyWarpMenuDoubleWarp = new MutableBoolean(false);
    @aBP
    public MutableBoolean showPowerOrbStatus = new MutableBoolean(false);
    @aBP
    public MutableBoolean powerOrbDetailedMode = new MutableBoolean(false);
    @aBP
    public MutableBoolean showTotalZealotCount = new MutableBoolean(false);
    @aBP
    public MutableBoolean showSummoningEyeCount = new MutableBoolean(false);
    @aBP
    public MutableBoolean showShowAverageZealotsPerEye = new MutableBoolean(false);
    @aBP
    public MutableBoolean showTickerChargesDisplay = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean showTabEffectTimers = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBirchParkRainmakerTimer = new MutableBoolean(false);
    @aBP
    public MutableBoolean showCombatTimerDisplay = new MutableBoolean(false);
    @aBP
    public MutableBoolean showEndstoneProtectorDisplay = new MutableBoolean(false);
    @aBP
    public MutableBoolean changeZealotColor = new MutableBoolean(false);
    @aBP
    public MutableBoolean itemRarityShowcase = new MutableBoolean(false);
    @aBP
    public MutableBoolean itemRarityShowcaseRounded = new MutableBoolean(true);
    @aBP
    private final MutableBoolean glowingDroppedItems = new MutableBoolean(false);
    @aBP
    public MutableBoolean glowingDungeonTeammates = new MutableBoolean(false);
    @aBP
    public MutableBoolean showGlowingItemsOnIsland = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBaseStatBoost = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBaseStatBoostColorByRarity = new MutableBoolean(false);
    @aBP
    public MutableBoolean showItemDungeonFloor = new MutableBoolean(false);
    @aBP
    public MutableBoolean showRarityUpgraded = new MutableBoolean(false);
    @aBP
    public MutableBoolean showSwordKills = new MutableBoolean(false);
    @aBP
    public MutableBoolean showExpertiseKills = new MutableBoolean(false);
    @aBP
    public MutableBoolean actionsUntilNextLevel = new MutableBoolean(false);
    @aBP
    public MutableBoolean skillPercentageInsteadOfXP = new MutableBoolean(false);
    @aBP
    public MutableBoolean showSkillXPGained = new MutableBoolean(false);
    @aBP
    public MutableBoolean showSkillBar = new MutableBoolean(false);
    @aBP
    public MutableBoolean stopBonzoStaffSounds = new MutableBoolean(false);
    @aBP
    public MutableBoolean healingCircleOverlay = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideOtherPlayersPresents = new MutableBoolean(false);
    @aBP
    public MutableBoolean easierPresentOpening = new MutableBoolean(false);
    @aBP
    public MutableBoolean compactTabList = new MutableBoolean(false);
    @aBP
    public MutableBoolean muteFishHat = new MutableBoolean(false);
    @aBP
    public MutableBoolean muteStereoPants = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDungeonRoomName = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean rotateMap = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean rotateMapAroundPlayer = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableDouble mapZoom = new MutableDouble(1.0);
    @aBP
    @Deprecated
    public MutableBoolean showPlayerHeadsOnMap = new MutableBoolean(false);
    @aBP
    public MutableBoolean criticalDungeonTeammates = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean dungeonTeamNameHighlight = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDungeonMilestoneDisplay = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDungeonCollectedEssencesDisplay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showScathaCounterHud = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterCooldown = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterSinceLastPet = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterSinceLastScatha = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterTimeFarming = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterScathaStreak = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterTimeAndWall = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterSpawnsTable = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean scathaCounterPetsCounter = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showEssenceHud = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.3")
    public aCN showEssenceHudColor = new aCN(-1);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean essenceHudIslandSpecific = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showWitherEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showSpiderEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showUndeadEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showDragonEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showGoldEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showDiamondEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showIceEssenceInHud = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.3")
    public MutableBoolean showCrimsonEssenceInHud = new MutableBoolean(true);
    @aBP
    public MutableBoolean showDungeonDeathCounter = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDungeonSecretDisplay = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDungeonsHealerCooldownDisplay = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableTriviaAskerSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBoosterCookieTimer = new MutableBoolean(false);
    @aBP
    public MutableBoolean boosterCookieTimeLimit = new MutableBoolean(false);
    @aBP
    public MutableBoolean showBuildersWandOverlay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean showBuildersRulerOverlay = new MutableBoolean(false);
    @aBP
    public MutableBoolean showRockPetCounter = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDolphinPetCounter = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDragonTracker = new MutableBoolean(false);
    @aBP
    public MutableBoolean showDragonTrackerNestOnly = new MutableBoolean(false);
    @aBP
    public MutableBoolean dragonTrackerColorByRarity = new MutableBoolean(true);
    @aBP
    public MutableBoolean enableWeirdosRiddleSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableWaterRoomSolver = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="enableWaterRoomSolver")
    public MutableBoolean enableWaterRoomAdvancedSolver = new MutableBoolean(false);
    @aBP
    public MutableBoolean waterPuzzleRenderLever = new MutableBoolean(false);
    @aBP
    public MutableBoolean findFairySouls = new MutableBoolean(false);
    @aBP
    public MutableBoolean renderFairySoulBeam = new MutableBoolean(true);
    @aBP
    public MutableBoolean secretRoutesEnabled = new MutableBoolean(false);
    @aBP
    public MutableBoolean defaultSecretRoutesEnabled = new MutableBoolean(true);
    @aBP
    public MutableBoolean secretRoutesNamesAtStart = new MutableBoolean(false);
    @aBP
    public aCN secretRoutesNameColor = new aCN(-65536);
    @aBP
    public MutableBoolean secretRoutesAllowPearling = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisableHelpText = new MutableBoolean(false);
    @aBP
    public amm secretRoutesPathType = amm.PARTICLES;
    @aBP
    public MutableBoolean secretRoutesDisableSuperboom = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisableBlock = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisableLever = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisableEtherwarp = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisableSecret = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisableMisc = new MutableBoolean(false);
    @aBP
    public MutableBoolean secretRoutesDisablePearls = new MutableBoolean(false);
    @aBP
    public MutableBoolean dungeonSecretDisplay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayFairysouls = new MutableBoolean(true);
    @aBP
    public MutableBoolean dungeonSecretDisplayBeam = new MutableBoolean(true);
    @aBP
    public MutableBoolean dungeonSecretDisplayBeamThroughWalls = new MutableBoolean(true);
    @aBP
    public MutableBoolean dungeonSecretDisplayName = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayHideClaimedFairysouls = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayBetterFit = new MutableBoolean(false);
    @aBP
    public MutableDouble dungeonSecretWaypointsOpacity = new MutableDouble(0.5);
    @aBP
    @aBX(bpW="3.15", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsHideLever = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsHideEntrance = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.18", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsHideSuperboom = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsBeacon = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsOutLines = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayHighlightWholeCrypt = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideNonCrits = new MutableBoolean(false);
    @aBP
    public MutableBoolean formatDamage = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.12")
    public MutableBoolean updatedCropHitboxes = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.12")
    public MutableBoolean updatedCropHitboxesInOtherGames = new MutableBoolean(false);
    @aBP
    public MutableBoolean dungeonPartyMembersStats = new MutableBoolean(false);
    @aBP
    public aCN dungeonSecretTextColor = new aCN(-1);
    @aBP
    public aCN dungeonSecretBGColor = new aCN(-1);
    @aBP
    public gm removeDungeonEntranceWaypoint = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
    @aBP
    @aBX(bpW="3.7", bpX="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretPartySupport = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showDwarvenMinesWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showTreasureChestHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="showTreasureChestHelper")
    public MutableBoolean treasureChestReplaceParticles = new MutableBoolean(false);
    @aBP
    public MutableBoolean dwarvenMinesWaypointsBadlionFont = new MutableBoolean(false);
    @aBP
    public aCN dwarvenMinesWaypointBackground = new aCN(0x68000000, true);
    @aBP
    public aCN dwarvenMinesWaypointText = new aCN(-16727809);
    @aBP
    public gm dwarvenMinesWaypointToggle = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
    @aBP
    public MutableBoolean dwarvenMinesWaypointsDynamicColor = new MutableBoolean(true);
    @aBP
    public aCN dwarvenMinesWaypointsDistanceColor = new aCN(-16727809);
    @aBP
    public MutableBoolean dwarvenMinesWaypointsTextShadow = new MutableBoolean(true);
    @aBP
    public MutableBoolean dwarvenMinesWaypointsFocusOnAim = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showAutomatonParts = new MutableBoolean(false);
    @aBP
    public MutableBoolean showAutomatonPartsMessage = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showPrehistoricEggSteps = new MutableBoolean(false);
    @aBP
    public MutableBoolean prehistoricDynamicColor = new MutableBoolean(true);
    @aBP
    public aCN prehistoricTextColor = new aCN();
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showMiningPass = new MutableBoolean(false);
    @aBP
    public MutableBoolean dynamicMiningPassColor = new MutableBoolean(true);
    @aBP
    public aCN miningPassColor = new aCN();
    @aBP
    public MutableBoolean digitalMiningPassFormat = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean wormSpawnWarning = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean minesOfDivanMetalDetectorHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean minesOfDivanAllToolsAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean enableBreadCrumbs = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableFerocityIndicator = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableFerocityEnderman = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableFerocityDamageBoost = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableFerocityDecimal = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableBreadCrumbsOnlyDwarvenMines = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableBreadCrumbsOnlyCrystalHollows = new MutableBoolean(false);
    @aBP
    public MutableBoolean breadCrumbsLine = new MutableBoolean(false);
    @aBP
    public MutableDouble breadCrumbsLineThickness = new MutableDouble(2.0);
    @aBP
    public aCN breadCrumbsLineColor = new aCN(-1427749597);
    @aBP
    public MutableDouble breadCrumbsSize = new MutableDouble(0.2);
    @aBP
    public MutableDouble breadCrumbsDuration = new MutableDouble(30.0);
    @aBP
    public MutableDouble breadCrumbsDistance = new MutableDouble(5.0);
    @aBP
    public aCN breadCrumbsColor = new aCN(-1427749597);
    @aBX(bpW="3.6")
    @aBP
    public MutableBoolean mythologicalRitualRedParticles = new MutableBoolean(false);
    @aBX(bpW="3.6")
    @aBP
    public MutableBoolean mythologicalRitualAnnounceMythosLoot = new MutableBoolean(false);
    @aBX(bpW="3.6")
    @aBP
    public MutableBoolean mythologicalRitualShowBurrowInChat = new MutableBoolean(false);
    @aBX(bpW="3.6")
    @aBP
    public MutableBoolean mythologicalRitualPingNearbyParticles = new MutableBoolean(false);
    @aBX(bpW="3.6")
    @aBP
    public MutableBoolean mythologicalRitualShowWaypoints = new MutableBoolean(false);
    @aBX(bpW="3.15")
    @aBP
    public MutableBoolean mythologicalRitualShowGuess = new MutableBoolean(false);
    @aBP
    public gm mythologicalRitualGuessWarp = new gm();
    @aBX(bpW="3.15")
    @aBP
    public MutableBoolean mythologicalRitualGiaShield = new MutableBoolean(false);
    @aBX(bpW="3.6")
    @aBP
    public MutableFloat mythologicalRitualSoundVolume = new MutableFloat(-10.0f);
    @aBX(bpW="3.6")
    @aBP
    public MutableBoolean showCrystalHollowsWaypoints = new MutableBoolean(false);
    @aBX(bpW="3.7")
    @aBP
    public MutableBoolean showCrystalHollowsMap = new MutableBoolean(false);
    @aBP
    public MutableBoolean showCrystalHollowsWaypointOnMap = new MutableBoolean(false);
    @aBP
    public MutableBoolean automaticallyAddWaypoints = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.7")
    public MutableBoolean showPickonimbusDurability = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.7", bpX="showPickonimbusDurability")
    public MutableBoolean showPickonimbusDurabilityBar = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.7", bpX="showPickonimbusDurability")
    public MutableBoolean showPickonimbusDurabilityDisplay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.7", bpX="showPickonimbusDurability")
    public MutableBoolean showPickonimbusDurabilityDisplayWhenHeld = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.7")
    public MutableBoolean enableDungeonTimers = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.7", bpX="enableDungeonTimers")
    public MutableBoolean dungeonTimersNewBestMessage = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.7", bpX="enableDungeonTimers")
    public MutableBoolean dungeonTimersShowStats = new MutableBoolean(false);
    @aBP
    public akI selectedTimer = akI.BLOOD_OPEN;
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableKuudraTimers = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.7")
    public MutableBoolean enableDungeonScoreCalculator = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public aqK.b scoreCalculatorRenderMode = aqK.b.FULL;
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean send270ScoreAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean send300ScoreAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean send270ScoreChat = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean send300ScoreChat = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public String send270ScoreChatMessage = "270 Score!";
    @aBP
    @aBX(bpW="3.15")
    public String send300ScoreChatMessage = "300 Score!";
    @aBP
    @aBX(bpW="3.7", bpX="enableDungeonScoreCalculator")
    public aCN dungeonScoreCalculatorColor = new aCN(WY.AQUA.getModColor().Ay());
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableChumBucketHider = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableChumBucketHiderShowBucket = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableChumBucketHiderShowWhenLooking = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8")
    public MutableBoolean enableItemsUi = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.8", bpX="enableItemsUi")
    public nJ itemUiDisplayType = nJ.PAGINATION;
    @aBP
    @aBX(bpW="3.9", bpX="enableItemsUi")
    public MutableBoolean itemsUiDisplayCosmetics = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8")
    public MutableBoolean enhancedMinionMenu = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8")
    public MutableBoolean bingoHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.9")
    public MutableBoolean bingoHelperShowOnlyInBingo = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8")
    public MutableBoolean enableCrimsonIsleMap = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8", bpX="enableCrimsonIsleMap")
    public aCN crimsonMapMarkerColor = new aCN(WY.DARK_RED.getModColor().Ay());
    @aBP
    @aBX(bpW="3.8", bpX="enableCrimsonIsleMap")
    public MutableDouble crimsonMapMarkerScale = new MutableDouble(1.0);
    @aBP
    @aBX(bpW="3.8.1")
    public MutableBoolean alertFirePillar = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8.1")
    public MutableBoolean firePillarRedScreen = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8.1")
    public MutableBoolean firePillarHighlight = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8.1", bpX="firePillarHighlight")
    public aCN firePillarHighlightColor = new aCN(-855703552);
    @aBP
    @aBX(bpW="3.8.1")
    public MutableBoolean alertFirePit = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8.1")
    public MutableBoolean firePitRedScreen = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8.1")
    public MutableBoolean firePitHighlight = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.8.1", bpX="firePitHighlight")
    public aCN firePitHighlightColor = new aCN(-855703552);
    @aBP
    @aBX(bpW="3.10")
    public MutableBoolean hideFishingRods = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.10")
    public MutableBoolean enableFishTracker = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.10", bpX="enableFishTracker")
    public MutableBoolean playFishNotificationSound = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.10", bpX="enableFishTracker")
    public net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b fishTrackerMarker = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.EXCLAMATION_MARK;
    @aBP
    @aBX(bpW="3.10")
    public MutableBoolean jerrySpawnAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.10")
    public MutableBoolean jerrySpawnTracker = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.10")
    public MutableBoolean jerrySpawnCooldown = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showEtherwarpOverlay = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15", bpX="showEtherwarpOverlay")
    public aCN etherwarpOverlayAllowed = new aCN(-872349952);
    @aBP
    @aBX(bpW="3.15", bpX="showEtherwarpOverlay")
    public aCN etherwarpOverlayDenied = new aCN(-855703552);
    @aBP
    @aBX(bpW="3.16")
    public MutableBoolean showGyroOverlay = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16", bpX="showGyroOverlay")
    public aCN gyroOverlayColor = new aCN(-872349952);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableSendChatLocation = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableChatLocationWaypoints = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableAddOwnChatLocation = new MutableBoolean(true);
    @aBP
    public MutableDouble waypointLength = new MutableDouble(1.0);
    @aBP
    public String sendChatLocationCommand = "sendlocation";
    @aBP
    @aBX(bpW="3.16")
    public MutableBoolean enableDisableEndermanTeleportation = new MutableBoolean(false);
    @aBP
    public Xv.a removeDungeonEntranceWaypointKey = Xv.a.KEY_UNKNOWN;
    @aBP
    @Deprecated
    public aCN magmaBossTimerColor = new aCN(-1);
    @aBP
    public aCN darkAuctionTimerColor = new aCN(-1);
    @aBP
    public aCN jacobsContestTimerColor = new aCN(-1);
    @aBP
    public aCN fairySoulWaypointColor = new aCN(1358916020);
    @aBP
    public aCN radiusShowcaseColor = new aCN(1090473293);
    @aBP
    public WY healthBarColor = WY.RED;
    @aBP
    public WY healthTextBarColor = WY.RED;
    @aBP
    public WY healthUpdatesBarColor = WY.WHITE;
    @aBP
    public WY manaBarColor = WY.BLUE;
    @aBP
    public WY manaTextBarColor = WY.BLUE;
    @aBP
    public WY defenceTextBarColor = WY.GREEN;
    @aBP
    public WY defencePercentageBarColor = WY.GREEN;
    @aBP
    public WY speedPercentageBarColor = WY.WHITE;
    @aBP
    public WY skillBarColor = WY.AQUA;
    @aBP
    public WY skillTextBarColor = WY.AQUA;
    @aBP
    public WY triviaChatHighlightColor = WY.DARK_RED;
    @aBP
    public WY triviaHoloHighlightColor = WY.DARK_RED;
    @aBP
    public aCN slayerIndicatorBarColor = new aCN(-1);
    @aBP
    public aCN zealotCounterModColor = new aCN(-1);
    @aBP
    public aCN totalZealotCountColor = new aCN(-1);
    @aBP
    public aCN summoningEyeCountColor = new aCN(-1);
    @aBP
    public aCN showAverageZealotsPerEyeColor = new aCN(-1);
    @aBP
    @Deprecated
    public aCN tabEffectTimersColor = new aCN(-1);
    @aBP
    public aCN birchParkRainmakerTimerColor = new aCN(-1);
    @aBP
    public aCN combatTimerDisplayColor = new aCN(-1);
    @aBP
    public aCN endstoneProtectorDisplayColor = new aCN(-1);
    @aBP
    public aCN waterPathColor = new aCN(-16711936).dL(0.3f);
    @aBP
    public aCN baitListColor = new aCN(-1);
    @aBP
    public aCN weirdosChestBorderColor = new aCN(-16711936).dL(0.5f);
    @aBP
    public WY showBaseStatBoostColor = WY.RED;
    @aBP
    public WY showExpertiseKillsColor = WY.RED;
    @aBP
    public WY showItemDungeonFloorColor = WY.RED;
    @aBP
    public WY showSwordKillsColor = WY.RED;
    @aBP
    public WY showRarityUpgradedColor = WY.LIGHT_PURPLE;
    @aBP
    public a damageFormat = a.ROUNDED;
    @Deprecated
    @aBP
    public MutableDouble damageFormatDecimalPoint = new MutableDouble(2.0);
    @aBP
    public aCN healingCircleOverlayColor = new aCN(-1);
    @aBP
    public aCN dungeonMapBorderColor = new aCN(-1);
    @aBP
    public aCN collectedEssencesDisplayColor = new aCN(-1);
    @aBP
    public aCN dungeonDeathCounterColor = new aCN(-1);
    @aBP
    public aCN dungeonMilestoneColor = new aCN(-12910787);
    @aBP
    @aBX(bpW="3.15", bpX="showDungeonMilestoneDisplay")
    public aCN dungeonMilestoneValueColor = new aCN(-256);
    @aBP
    public aCN dungeonSecretsColor = new aCN(-1);
    @aBP
    public aCN showBuildersWandOverlayColor = new aCN(Integer.MAX_VALUE);
    @aBP
    public aCN dragonTrackerColor = new aCN(-1);
    @aBP
    public aCN changeZealotColorColor = new aCN(-65281);
    @aBP
    public aCN changeEnderchestColor = new aCN(-16711936);
    @aBP
    public aCN expGlobeInnerColor = new aCN(-16777216);
    @aBP
    public aCN expGlobeExpColor = new aCN(-16711933);
    @aBP
    public aCN expGlobeBorderColor = new aCN(-16777216);
    @aBP
    public aCN healersHudHeaderColor = new aCN(-1);
    @aBP
    public aCN healersHudNamesColor = new aCN(-1);
    @aBP
    public aCN healersHudCooldownColor = new aCN(-3726080);
    @aBP
    public aCN healersHudReviveReadyColor = new aCN(-16711936);
    @aBP
    public aCN teleportPadSolverOutlineColor = new aCN(-855703552);
    @aBP
    public aCN teleportPadSolverCorrectColor = new aCN(-872349952);
    @aBP
    public aCN boosterCookieTimerColor = new aCN(-1);
    @aBP
    public aCN tictactoeIndicatorColor = new aCN(1086849279);
    @aBP
    public aCN boulderSolverIndicatorColor = new aCN(1086849279);
    @aBP
    public aCN terminalSolverIndicatorColor = new aCN(-1056899073);
    @aBP
    public aCN terminalSolverArrowPuzzleTextColor = new aCN(-65536);
    @aBP
    @aBX(bpW="4.4.1")
    public MutableBoolean terminalSolverArrowPuzzleCancelMisclicks = new MutableBoolean(true);
    @aBP
    public aCN experimentationSolverColor = new aCN(-1043857153);
    @aBP
    @aBX(bpW="3.15")
    public final aCN showBuildersRulerOverlayColor = new aCN(0x7F00FF00);
    @aBP
    @aBX(bpW="3.15")
    public final aCN showBuildersRulerOverlayRemoveColor = new aCN(0x7FFF0000);
    @aBP
    public MutableInt hoursLeftToShowCookieTimer = new MutableInt(336);
    @aBP
    @aBX(bpW="3.13")
    public final MutableBoolean guiSearch = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.13")
    public final aCN guiSearchColor = new aCN(-1711341568);
    @aBP
    private boolean migratedKeys = false;
    @aBP
    public MutableBoolean jungleAxeTreecapitatorIndicator = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean auctionHouse = new MutableBoolean(false);
    @aBP
    public MutableBoolean playerViewer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean puzzlerSolver = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    public aCN puzzlerSolverColor = new aCN(-16711936);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showGemstoneBuffs = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showPowerScrollBuffs = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean alwaysShowItemBuffs = new MutableBoolean(false);
    @aBP
    public gm showGemstoneOrPowerScrollKeybind = new gm(Xv.a.KEY_LSHIFT, false, false, false);
    @aBP
    @aBX(bpW="3.6")
    public MutableBoolean showAbilityCooldownTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.6", bpX="showAbilityCooldownTimer")
    public MutableBoolean abilityCooldownItem = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.6", bpX="showAbilityCooldownTimer")
    public MutableBoolean abilityCooldownDynamicColor = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.6", bpX="showAbilityCooldownTimer")
    public aCN abilityCooldownColor = new aCN();
    @aBP
    @aBX(bpW="3.6", bpX="showAbilityCooldownTimer")
    public MutableBoolean hideCooldownMessages = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.6")
    public MutableBoolean dungeonBlockColors = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.6", bpX="dungeonBlockColors")
    public aCN cracakedStoneBrickColor = new aCN(-16711681);
    @aBP
    @aBX(bpW="3.6", bpX="dungeonBlockColors")
    public aCN batColor = new aCN(-15925504);
    @aBP
    @aBX(bpW="3.6", bpX="dungeonBlockColors")
    public aCN chestColor = new aCN(-16711936);
    @aBP
    @aBX(bpW="3.6", bpX="dungeonBlockColors")
    public aCN trappedChestColor = new aCN(-59392);
    @aBP
    @aBX(bpW="3.6", bpX="dungeonBlockColors")
    public aCN tripwireColor = new aCN(-59392);
    @aBP
    @aBX(bpW="3.6", bpX="dungeonBlockColors")
    public aCN dispenserColor = new aCN(-59392);
    @aBP
    public aCN gemstonesWaypointBackground = new aCN(0x68000000, true);
    @aBP
    public aCN gemstonesWaypointText = new aCN(-16727809);
    @aBP
    public Set<String> dungeonRoutesRoomWhitelist = new HashSet<String>();
    @aBP
    public Set<String> dungeonRoutesRoomBlacklist = new HashSet<String>();
    @aBP
    public Map<String, Set<ajY>> profileEnabledChallenges = new HashMap<String, Set<ajY>>();
    @aBP
    public Map<String, Set<String>> profileUnlockedItems = new HashMap<String, Set<String>>();
    @aBP
    public aCN jungleAxeAOEIndicatorColor = new aCN(-2147418128);
    @aBP
    @Deprecated
    public gm activateAuctionHouse = new gm(Xv.a.KEY_I, false, false, false);
    @aBP
    public gm activatePlayerViewer = new gm();
    @aBP
    public Xv.a activateKey = Xv.a.KEY_I;
    @aBP
    public MutableBoolean useCustomEnchantColors = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5", bpX="dungeonSecretDisplay")
    public MutableBoolean customDungeonWaypointColors = new MutableBoolean(false);
    @aBP
    public List<x.d> customDungeonWaypointColorList = new ArrayList<x.d>();
    @aBP
    @aBX(bpW="3.5")
    public MutableBoolean showItemPriceInfo = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.7")
    public MutableBoolean showItemPriceWithKeybind = new MutableBoolean(false);
    @aBP
    public gm showItemStackPrice = new gm(Xv.a.KEY_LSHIFT, false, false, false);
    @aBP
    @Deprecated
    public gm showItemPriceKeybind = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
    @aBP
    public MutableBoolean showGemstoneOrPowerScrollInfo = new MutableBoolean(false);
    @aBP
    @Deprecated
    public MutableBoolean isShowItemStackPrice = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public K.a itemStackPriceMode = K.a.KEYBIND;
    @aBP
    public aCN defaultEnchantColor = new aCN(-11184641);
    @aBP
    public aCN globalHyperMaxColor = new aCN(this.defaultEnchantColor.Ay());
    @aBP
    public aCN globalMaxColor = new aCN(this.defaultEnchantColor.Ay());
    @aBP
    public aCN globalColor = new aCN(this.defaultEnchantColor.Ay());
    @aBP
    private final arP experimentationTableSolver = new arP();
    @aBP
    @aBX(bpW="3.6")
    public MutableBoolean partyFinderInfo = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.6")
    public MutableBoolean partyShowPlayers = new MutableBoolean(true);
    @aBX(bpW="3.13")
    @aBP
    public MutableBoolean allPagesMenu = new MutableBoolean(false);
    @aBP
    public gm openPagesMenu = new gm();
    @aBP
    @aBX(bpW="3.13")
    public MutableBoolean hidePlayersNearFishingBob = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.13")
    public MutableDouble hidePlayersNearFishingBobRadius = new MutableDouble(5.0);
    @aBP
    @aBX(bpW="3.13")
    public MutableBoolean trackGemstoneMine = new MutableBoolean(false);
    @aBP
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.n gemstoneMineTracker = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.n();
    @aBP
    @aBX(bpW="3.13")
    public MutableBoolean enableGemstoneWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    @Deprecated
    public MutableBoolean hyperionBrokenAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showKuudraDropshipAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean showKuudraSupplyWaypoints = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean showKuudraSupplyPiles = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean kuudraCleanVisuals = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean kuudraFreshToolsVisual = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean showKuudraPearlMarkers = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.2.1")
    public MutableBoolean showKuudraHp = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean highlightGlowingMushrooms = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="highlightGlowingMushrooms")
    public aCN glowingMushroomColor = new aCN(-16711936);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean highlightEnderNodes = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="highlightEnderNodes")
    public aCN endNodeColor = new aCN(0x7700FF00);
    @aBX(bpW="3.15")
    @aBP
    public MutableBoolean showM3GuardianHp = new MutableBoolean(false);
    @aBX(bpW="3.15")
    @aBP
    public MutableBoolean showM7DragonHp = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean m7p5DragonBoxes = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean m7ptDragonNearAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean m7p5DragonCountdown = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean m7p5DragonAlert = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean m7p5RelicWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean m7p5DimensionalSlash = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean disableRandomBossbarsF7 = new MutableBoolean(true);
    @aBX(bpW="3.15")
    @aBP
    public MutableBoolean showDungeon3FireFreezeTimer = new MutableBoolean(false);
    @aBX(bpW="3.15")
    @aBP
    public MutableBoolean showDungeon4BearSpawnTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public MutableBoolean showPowderMiningTracker = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showGemstoneMiningProfit = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="showGemstoneMiningProfit")
    public MutableBoolean gemstoneMiningProfitUseNpcPrice = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="showGemstoneMiningProfit")
    public WY gemstoneMiningProfitKeyColor = WY.GOLD;
    @aBP
    @aBX(bpW="3.15", bpX="showGemstoneMiningProfit")
    public WY gemstoneMiningProfitValueColor = WY.WHITE;
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean crimsonMinibossRespawnNotif = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showTerminalWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="showTerminalWaypoints")
    public aCN terminalWaypointsColor = new aCN(-16711936);
    @aBP
    @aBX(bpW="3.15")
    public arm fishingRodCastTimer = new arm();
    @aBP
    @aBX(bpW="3.15")
    public arn fullThunderBottleWarning = new arn();
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableFishBobTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.4.2")
    public MutableBoolean showFishBobTimerOnBob = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showFishBobTimerHUD = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public aCN fishBobPrefixColor = new aCN();
    @aBP
    @aBX(bpW="3.15")
    public aCN fishBobTimerTextColor = new aCN();
    @aBP
    @aBX(bpW="4.4.2")
    public MutableBoolean showFishBobTimerHudPrefix = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean inventoryButtonsEnabled = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="inventoryButtonsEnabled")
    public ArrayList<String> inventoryButtonItems = new ArrayList();
    @aBP
    @aBX(bpW="3.15", bpX="inventoryButtonsEnabled")
    public ArrayList<String> inventoryButtonCommands = new ArrayList();
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showFallenStarTimer = new MutableBoolean();
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean showFallenStarTimerInOtherGames = new MutableBoolean();
    @aBP
    @aBX(bpW="3.15")
    public aCN showFallenStarTimerColor = new aCN();
    @aBP
    @aBX(bpW="3.15")
    private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.m fallenStarTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.m();
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean shareItemInfo = new MutableBoolean(true);
    @aBP
    private final ab potionEffectsDisplay = new ab();
    @aBP
    private final arG slayerTimer = new arG();
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableSlayerTimer = new MutableBoolean();
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableSlayerTimerHUD = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean sendSlayerTimerMessages = new MutableBoolean();
    @aBP
    @aBX(bpW="3.15")
    public WY slayerTimerTitleColor = WY.DARK_AQUA;
    @aBP
    @aBX(bpW="3.15")
    public WY slayerTimerPrefixColor = WY.AQUA;
    @aBP
    @aBX(bpW="3.15")
    public WY slayerTimerStatColor = WY.GRAY;
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean highlightTrashDungeonsLootInTrade = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public aCN highlightTrashDungeonsLootColor = new aCN(-16711681);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean warpTabComplete = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableStatsCommands = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public MutableBoolean enableBloodCampAssist = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="enableBloodCampAssist")
    public MutableBoolean bloodCampAssistShowPingBox = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="enableBloodCampAssist")
    public MutableBoolean bloodCampAssistShowLine = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16")
    public MutableBoolean enableTerracorraRespawnTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean locationShareShareSlayers = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean locationShareShareVanquishers = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean locationShareShareInquisitors = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean locationShareAlertOnInquis = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean blockZapperBuilderRulerTimer = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean showTerminalCompletionCounts = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean showDenRainTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean showDenThunderTimer = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="showDenRainTimer")
    public final MutableBoolean showDenRainTimerBackground = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16", bpX="showDenRainTimer")
    public final MutableBoolean showDenRainTimerOnlyInDen = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean dojoMasteryHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="dojoMasteryHelper")
    public final MutableBoolean dojoMasteryHelperGreen = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean dojoDisciplineHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean dojoTenacityHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean dojoControlHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="dojoControlHelper")
    public final MutableBoolean dojoControlHelperPingAccounting = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16", bpX="dojoControlHelper")
    public final MutableBoolean dojoControlHelperHighlightHover = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean dojoSwiftnessHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean easyVisitorBzGrabEnabled = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean showPotionOverlay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="showPotionOverlay")
    public final MutableBoolean showPotionOverlayBackground = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.15", bpX="showPotionOverlay")
    public final MutableBoolean potionOverlayRomanNumerals = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15", bpX="showPotionOverlay")
    public final MutableBoolean potionOverlayShowDisabled = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.15")
    public final MutableBoolean warningWhenPotionsEnding = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean showHostageWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean customStorageOverlay = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableBoolean storageMenuAnimationsEnabled = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableInt storageMenuChestsPerRow = new MutableInt(1);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableInt storageMenuHeight = new MutableInt(1);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableInt storageMenuStyle = new MutableInt(0);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableInt storageOverlayTheme = new MutableInt(0);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableBoolean storageOverlayAutofocusInputbox = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16", bpX="customStorageOverlay")
    public final MutableInt storageOverlayLockedSlots = new MutableInt(0);
    @aBP
    @aBX(bpW="3.18", bpX="customStorageOverlay")
    public final MutableInt storageOverlayScale = new MutableInt(0);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean fossilExcavatorSolverEnabled = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean middleClickSkyblockGuis = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    public final MutableBoolean toxicRainSlimeRecolor = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean calcInSigns = new MutableBoolean(true);
    @aBP
    public final Deque<String> pastAhSearches = new ArrayDeque<String>();
    @aBP
    public final Deque<String> pastBzSearches = new ArrayDeque<String>();
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean betterBzAhSearch = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean mirrorVerseSolverEnabled = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean twoPlayerEnigmaPuzzleEnabled = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean riftOrbHelper = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean mushroomCollectHelperEnabled = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean riftTerminalHelper = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean riftEnigmaSoulWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean riftDeadCatWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean riftButtonsHelper = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public final MutableBoolean enableRiftTimerBar = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public WY riftTimerBarColor = WY.LIGHT_PURPLE;
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean enableRiftTimerText = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public WY riftTimerTextColor = WY.LIGHT_PURPLE;
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean hideExperienceBarInRift = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean hideHealthBarInRift = new MutableBoolean(true);
    @aBP
    public MutableBoolean hideVanillaHealthBarInRift = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean riftOdonataHighlight = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean riftRuneTreeSolver = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean riftLeechSafe = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean glacialMineshaftCorpseLocations = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean enableCropMilestoneTracker = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.17")
    public MutableBoolean enableExpTracker = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean enableSkymartCopperValues = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.2")
    public MutableBoolean enableVisitorCopperValues = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.17")
    public gm resetCropMilestoneTracker = new gm();
    @aBX(bpW="3.18")
    @aBP
    public MutableBoolean showRiftMap = new MutableBoolean(false);
    @aBX(bpW="3.18")
    @aBP
    public MutableDouble riftMapMarkerScale = new MutableDouble(1.0);
    @aBP
    public aCN riftMapMarkerColor = new aCN(-1);
    @aBX(bpW="4.2")
    @aBP
    public MutableBoolean enableLobbyDay = new MutableBoolean(false);
    @aBX(bpW="4.2")
    @aBP
    public MutableBoolean enableTitaniumAlert = new MutableBoolean(false);
    @aBX(bpW="4.12")
    @aBP
    public final MutableBoolean mouseLock = new MutableBoolean(false);
    @aBX(bpW="4.4.2")
    @aBP
    public final MutableBoolean mouseLockScatha = new MutableBoolean(false);
    @aBX(bpW="4.12")
    @aBP
    public final aCN mouseLockWarningColor = new aCN(-65536);
    @aBP
    public final are mouseLockMod = new are();
    @aBX(bpW="4.2")
    @aBP
    public final MutableBoolean invinciblilityHud = new MutableBoolean(false);
    @aBX(bpW="4.2")
    @aBP
    public final MutableBoolean invinciblilityHudPheonixPetOnlyWhenEquipped = new MutableBoolean(true);
    @aBX(bpW="4.2")
    @aBP
    public final MutableBoolean invinciblilityHudHideWhenReady = new MutableBoolean(false);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean smallPlayersEnabled = new MutableBoolean(false);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean smallPlayersSelfEnabled = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableFloat smallPlayersSelfScale = new MutableFloat(0.5f);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean smallPlayersOthersEnabled = new MutableBoolean(true);
    @aBX(bpW="4.3.2")
    @aBP
    public final MutableBoolean smallPlayersNoNpcs = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableFloat smallPlayersOthersScale = new MutableFloat(0.5f);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean corruptionTotemTimerEnabled = new MutableBoolean(false);
    @aBX(bpW="4.3")
    @aBP
    public final MutableFloat totemTimeLeftForAlert = new MutableFloat(20.0f);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean enableDungeonBlessingDisplay = new MutableBoolean();
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showBlessingDisplayTitle = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showBlessingLevelsRoman = new MutableBoolean();
    @aBX(bpW="4.3")
    @aBP
    public WY blessingDisplayTitleColor = WY.AQUA;
    @aBX(bpW="4.3")
    @aBP
    public WY blessingNameColor = WY.AQUA;
    @aBX(bpW="4.3")
    @aBP
    public WY blessingLevelColor = WY.AQUA;
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showWatcherDoneAlert = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean hideExCoops = new MutableBoolean(false);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showBinItemPrices = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showCurrentLowestBin = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showLowestBinAvg = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showAhAvg = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showCleanLowestBin = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showAhSalesPerDay = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showAhCleanAvg = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showCleanAhSalesPerDay = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showNetworthValue = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showEstimatedPrice = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showBazaarInstaSell = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showBazaarInstaBuy = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showDungeonizationPrice = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showNpcSell = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean showChocolateUpgradeHighlight = new MutableBoolean(true);
    @aBX(bpW="4.3")
    @aBP
    public final MutableBoolean enableWardrobeKeybinds = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.3.2")
    public MutableBoolean showItemTimestamp = new MutableBoolean(false);
    @aBP
    public gm showItemAgeKeybind = new gm(Xv.a.KEY_LSHIFT, false, false, false);
    @aBP
    @aBX(bpW="4.5")
    public gm toggleMouseLockKeybind = new gm();
    @aBP
    @aBX(bpW="4.5")
    public gm warpInfectedGardenPlotKeybind = new gm();
    @aBP
    @aBX(bpW="4.5")
    public MutableBoolean showMiningBoostAlert = new MutableBoolean(false);
    private final transient Set<Class<? extends Event>> registeredEvents = new HashSet<Class<? extends Event>>();
    private final transient List<aiP> biA = new ArrayList<aiP>();
    private final transient Map<aiO, List<aiP>> biB = new HashMap<aiO, List<aiP>>();
    private final transient MutableBoolean biC = new MutableBoolean(false);
    private transient String biD;
    private transient long biE;
    private transient List<String> biF;
    private transient aKv.b biG;
    private transient boolean biH = false;

    public ais() {
        super(LC.cW("Skyblock"), LC.cW("Useful features for Hypixel Skyblock"), false, true, Yv.HYPIXEL, Yv.POPULAR);
        this.iconDimension = new aU(80, 80);
        this.names.addAll(Arrays.asList("SBA", "Skyblock Addons", "Hypixel", "NEU", "Not Enough Updates", "Extras"));
        this.addModCredits(new Yu(LC.cW("Created by Biscuit")).a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCYmE9-052frn0wQwqa6i8_Q").a(Yu.a.TWITTER, "https://twitter.com/bisccut"));
        this.addModCredits(new Yu(LC.cW("Powered by NotEnoughUpdates")).a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCPh-OKmRSS3IQi9p6YppLcw").a(Yu.a.TWITTER, "https://twitter.com/moulberry"));
        this.addModCredits(new Yu(LC.cW("Adapted, improved and reworked by the Badlion team")));
        this.setWikiUrl("https://badlion.net/wiki/skyblock-add-ons");
        this.baY = Arrays.asList("custom", "ultimate");
        this.forceAddMod = true;
    }

    private void aCu() {
        this.biA.clear();
        aiF.f(this.getClass(), aiR.class).forEach(field -> {
            try {
                field.setAccessible(true);
                aiP aiP2 = (aiP)field.get(this);
                this.biA.add(aiP2);
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new RuntimeException(illegalAccessException);
            }
        });
    }

    public Optional<aiQ> f(f f2) {
        return this.biA.stream().flatMap(aiP2 -> Stream.concat(Stream.of(aiP2), aiP2.aDW())).filter(aiP2 -> aiP2 instanceof aiQ).map(aiP2 -> (aiQ)aiP2).filter(aiQ2 -> aiQ2.mz() == f2).findFirst();
    }

    public void w(Class<? extends Event> clazz) {
        this.registeredEvents.add(clazz);
    }

    public static boolean aCv() {
        return System.currentTimeMillis() - bix > 3000L;
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.lockInventorySlotKeybinding.b(this.lockInventorySlotsKey);
            this.migratedKeys = true;
        }
        this.lockInventorySlotKeybinding.c(Xv.a.KEY_L);
        this.activateAuctionHouse.c(Xv.a.KEY_I);
        this.removeDungeonEntranceWaypoint.c(Xv.a.KEY_Z);
        super.registerKeybinds(yr2);
        for (aiP aiP2 : this.biA) {
            aiP2.registerKeybinds(yr2);
        }
        yr2.a(new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Remove Entrance waypoint", new Object[0]), this.removeDungeonEntranceWaypoint, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.isEnabled() && asw.isInDungeon()) {
                this.dungeonSecretWaypoints.aTp();
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Lock Inventory Slot", new Object[0]), this.lockInventorySlotKeybinding, null), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Bind Inventory Slots (held)", new Object[0]), this.bindInventorySlotKeybinding, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (asw.isOnSkyblock() && this.isEnabled()) {
                bhk.fg((boolean)bl2);
                return true;
            }
            return false;
        })), new gn(LC.b("Player Viewer", new Object[0]), LC.b("Open Player Viewer", new Object[0]), this.activatePlayerViewer, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.isEnabled() && this.playerViewer.getValue().booleanValue() && asw.isOnSkyblock() && db.minecraft.US() == null) {
                db.getInstance().fI().k(oG.class);
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Reparty Dungeon's Party", new Object[0]), this.repartyKeybinding, (Function<Boolean, Boolean>)((Function)bl2 -> {
            UP uP2 = db.minecraft.UP();
            if (bl2.booleanValue() && this.isEnabled() && asw.isOnSkyblock() && uP2 != null) {
                this.aCw();
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Toggle Fairysoul Waypoints", new Object[0]), this.fairySoulWaypointKeybinding, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.isEnabled() && asw.isOnSkyblock()) {
                this.findFairySouls.setValue(!this.findFairySouls.booleanValue());
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Show Temporary Chat Location Waypoints", new Object[0]), this.chatLocationTemporaryWaypoint, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.aDr().isEnabled() && this.isEnabled() && asw.isOnSkyblock()) {
                this.aDr().fN(!this.aDr().aTe());
            }
            return true;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Send Location In Chat", new Object[0]), this.sendChatLocation, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (db.minecraft.US() != null) {
                return true;
            }
            if (db.getInstance().fI().Ab() != null) {
                return true;
            }
            if (bl2.booleanValue() && this.aDr().isEnabled() && this.isEnabled() && asw.isOnSkyblock()) {
                this.aDr().aTd();
            }
            return true;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Toggle Mining Island Waypoints", new Object[0]), this.dwarvenMinesWaypointToggle, (Function<Boolean, Boolean>)((Function)bl2 -> {
            asw asw2 = asw.getCurrentLocation();
            if (bl2.booleanValue() && this.isEnabled() && asw2 != null) {
                if (asw2.isDwarvenMines() && !asw2.isCrystalHollows()) {
                    this.showDwarvenMinesWaypoints.setValue(!this.showDwarvenMinesWaypoints.booleanValue());
                    return true;
                }
                if (asw2.isCrystalHollows()) {
                    this.showCrystalHollowsWaypoints.setValue(!this.showCrystalHollowsWaypoints.booleanValue());
                    return true;
                }
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Toggle Items/Recipe UI", new Object[0]), this.itemsAndRecipeUiKeybinding, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.isEnabled() && asw.isOnSkyblock()) {
                this.enableItemsUi.setValue(!this.enableItemsUi.booleanValue());
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Open Skyblock Pages Menu", new Object[0]), this.openPagesMenu, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.isEnabled() && this.allPagesMenu.getValue().booleanValue() && asw.isOnSkyblock() && db.minecraft.US() == null) {
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Reset Crop Milestone Tracker", new Object[0]), this.resetCropMilestoneTracker, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && this.isEnabled() && this.enableCropMilestoneTracker.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() == asw.THE_GARDEN) {
                biv.axI();
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Warp to Nearest To Mythological Guess Waypoint", new Object[0]), this.mythologicalRitualGuessWarp, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (asw.isOnSkyblock() && this.isEnabled() && bl2.booleanValue()) {
                bhQ.aPP();
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Toggle Mouse Lock For Farming Or Scatha Hunting", new Object[0]), this.toggleMouseLockKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (asw.isOnSkyblock() && this.isEnabled() && bl2.booleanValue()) {
                this.mouseLockMod.aYp();
                return true;
            }
            return false;
        })), new gn(LC.b("SkyblockAddons", new Object[0]), LC.b("Warp To Infected Plots In Your Garden", new Object[0]), this.warpInfectedGardenPlotKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (asw.isOnSkyblock() && this.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && bl2.booleanValue()) {
                this.pestsHighlight.aZd();
                return true;
            }
            return false;
        })));
    }

    @Override
    public void init() {
        super.init();
        this.aCu();
        this.biB.clear();
        for (aiP aiP2 : this.biA) {
            try {
                aiP2.init();
            }
            catch (Exception exception) {
                LOGGER.error("Failed to init skyblock feature!", (Throwable)exception);
                this.biH = true;
            }
            if (aiP2.aDU() == null) continue;
            this.biB.computeIfAbsent(aiP2.aDU(), aiO2 -> new ArrayList()).add(aiP2);
        }
        this.showEnchantmentsReforges.a(false, LC.cW("This mod is disallowed"));
        this.preventMovementOnDeath.a(false, LC.cW("This mod is disallowed"));
        for (net.badlion.clientcommon.event.a a2 : net.badlion.clientcommon.event.a.values()) {
            this.registerEvent(a2);
        }
        this.showMagmaBossTimer.a(false, LC.b("The magma boss spawn logic has been fully changed with the Crimson Isle update.", new Object[0]));
        db.minecraft.Vl().a(new aiW());
        db.minecraft.Vl().a(new aiV());
        db.minecraft.Vl().a(new aja());
        db.minecraft.Vl().a(new ajc());
        db.minecraft.Vl().a(new aiY());
        db.minecraft.Vl().a(new ajy());
        db.minecraft.Vl().a(new ajD());
        db.minecraft.Vl().a(new ajA());
        db.minecraft.Vl().a(new ajC());
        db.minecraft.Vl().a(new ajB());
        db.minecraft.Vl().a(new ajF());
        db.minecraft.Vl().a(new ajf());
        db.minecraft.Vl().a(new aiX());
        this.defaultEnchantColor.init();
        this.globalMaxColor.init();
        this.globalColor.init();
        bhG.aRB();
        this.q(this.boundSlots);
        this.q(this.boundSlotsRift);
        this.deadCatWaypoints.aRu();
        this.enigmaSoulWaypoints.aRu();
    }

    private void q(Map<Integer, Integer> map) {
        ArrayList<Map.Entry<Integer, Integer>> arrayList = new ArrayList<Map.Entry<Integer, Integer>>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (map.containsKey(entry.getValue())) continue;
            arrayList.add(entry);
        }
        for (Map.Entry<Integer, Integer> entry : arrayList) {
            map.put(entry.getValue(), entry.getKey());
        }
    }

    @Override
    public void reset() {
        this.biA.forEach(aiP::reset);
        bhq.aFe().aFg();
        this.fancyFont.setValue(false);
        this.hidePlayersNearNPCs.setValue(false);
        this.hidePlayersInLobby.setValue(false);
        this.hiddenPlayerRadius.setValue(0.0);
        this.ignoreItemFrameClicks.setValue(false);
        this.showMagmaBossTimer.setValue(false);
        this.showMagmaBossTimerInOtherGames.setValue(false);
        this.showDarkAuctionTimer.setValue(false);
        this.showDarkAuctionTimerInOtherGames.setValue(false);
        this.showJacobContestTimer.setValue(false);
        this.showJacobContestTimerInOtherGames.setValue(false);
        this.showBackpackPreview.setValue(false);
        this.showBackpackPreviewShift.setValue(false);
        this.showPersonalCompactorPreview.setValue(false);
        this.hideBones.setValue(false);
        this.skeletonHelmetBar.setValue(false);
        this.avoidBreakingStems.setValue(false);
        this.onlyMineOresDeepCavern.setValue(false);
        this.stopBowChargeReset.setValue(false);
        this.disableEmberRod.setValue(false);
        this.dontResetCursorInventory.setValue(false);
        this.hideFoodAndArmorBars.setValue(false);
        this.hideVanillaHealthBar.setValue(false);
        this.showSkillBar.setValue(false);
        this.showManaBar.setValue(false);
        this.showManaText.setValue(false);
        this.showHealthBar.setValue(false);
        this.showHealthText.setValue(false);
        this.showDefenceText.setValue(false);
        this.showDefencePercentage.setValue(false);
        this.showHealthUpdates.setValue(false);
        this.showSpeedPercentage.setValue(false);
        this.showCollectionProgress.setValue(false);
        this.showExpGlobes.setValue(false);
        this.slayerIndicator.setValue(false);
        this.changeBarColorForPotions.setValue(false);
        this.changeBarColorForAbsorption.setValue(false);
        this.alertMagmaBoss.setValue(false);
        this.alertInventoryFull.setValue(false);
        this.alertSummoningEye.setValue(false);
        this.alertSpecialZealot.setValue(false);
        this.alertsColor.setColor(-43691);
        this.alertStoppedMinions.setValue(false);
        this.alertFullMinions.setValue(false);
        this.minionWarningsColor.setColor(-43691);
        this.warningCooldown.setValue(4.0);
        this.showVoidgloomLazerTimer.setValue(false);
        this.alertVoidgloomBeacon.setValue(false);
        this.voidgloomBeaconRedScreen.setValue(false);
        this.voidgloomBeaconHighlight.setValue(false);
        this.voidgloomBeaconColor.setColor(-855703552);
        this.voidgloomBeaconBeam.setValue(false);
        this.voidgloomBeaconBeamMode = axJ.b.SINGLE;
        this.voidgloomBeaconTimer.setValue(false);
        this.alertVoidgloomSkull.setValue(false);
        this.voidgloomSkullHighlight.setValue(false);
        this.voidgloomSkullColor.setColor(-855703552);
        this.showVoidgloomInfo.setValue(false);
        this.slayerMinibossHighlight.setValue(false);
        this.slayerMinibossSpawnAlert.setValue(false);
        this.slayerMinibossSpawnPing.setValue(false);
        this.slayerAreaMinibossHighlight.setValue(false);
        this.slayerMinibossDisableWhenBoss.setValue(false);
        this.colorBlazeSlayer.setValue(false);
        this.enableSoulflowShowcase.setValue(false);
        this.showWitherImpactTimer.setValue(false);
        this.witherImpactDisplayMode = aH.a.FULL;
        this.witherImpactHideWhenReady.setValue(false);
        this.witherImpact1Dp.setValue(false);
        this.showLegionCounter.setValue(false);
        this.hideNonCrits.setValue(false);
        this.formatDamage.setValue(false);
        this.updatedCropHitboxes.setValue(true);
        this.updatedCropHitboxesInOtherGames.setValue(false);
        this.greenEnderChests.setValue(false);
        this.dropConfirmation.setValue(false);
        this.dropConfirmationInOtherGames.setValue(false);
        this.preventDropSellRareItems.setValue(false);
        this.showEnchantmentsReforges.setValue(false);
        this.lockInventorySlots.setValue(false);
        this.bindInventorySlots.setValue(false);
        this.lockInventorySlotKeybinding.reset();
        this.bindInventorySlotKeybinding.reset();
        this.lockedSlots.clear();
        this.lockedSlotsRift.clear();
        this.boundSlots.clear();
        this.boundSlotsRift.clear();
        this.replaceRomanNumerals.setValue(false);
        this.showAnvilUses.setValue(false);
        this.fishingSoundIndicator.setValue(false);
        this.avoidBlinkingNightVision.setValue(false);
        this.disableMinionLocationWarning.setValue(false);
        this.preventMovementOnDeath.setValue(false);
        this.showItemCooldowns.setValue(false);
        this.jungleAxeCooldown.setValue(false);
        this.hideGreyEnchants.setValue(false);
        this.organizeEnchantments.setValue(false);
        this.craftingPatterns.setValue(false);
        this.itemPickupLog.setValue(false);
        this.zealotCounter.setValue(false);
        this.zealotCounterNestOnly.setValue(false);
        this.zealotCounterEndOnly.setValue(false);
        this.onlyMineValuablesNether.setValue(false);
        this.hidePetHealthBar.setValue(false);
        this.disableMagicalSoupMessages.setValue(false);
        this.noArrowsLeftAlert.setValue(false);
        this.cakeBagPreview.setValue(false);
        this.disableSBAMiningMessages.setValue(false);
        this.disableDungeonsNPCMessages.setValue(false);
        this.showBrokenFragments.setValue(false);
        this.turnBowGreenToxicArrowPoison.setValue(false);
        this.toxicArrowPoisonHud.setValue(false);
        this.toxicArrowPoisonMode = ax.a.FULL;
        this.fancyWarpMenu.setValue(false);
        this.fancyWarpMenuDoubleWarp.setValue(false);
        this.showPowerOrbStatus.setValue(false);
        this.powerOrbDetailedMode.setValue(false);
        this.showTotalZealotCount.setValue(false);
        this.showSummoningEyeCount.setValue(false);
        this.showShowAverageZealotsPerEye.setValue(false);
        this.showTickerChargesDisplay.setValue(false);
        this.showBirchParkRainmakerTimer.setValue(false);
        this.showCombatTimerDisplay.setValue(false);
        this.showEndstoneProtectorDisplay.setValue(false);
        this.legendarySeaCreatureWarning.setValue(false);
        this.onlyBreakLogsPark.setValue(false);
        this.bossApproachAlert.setValue(false);
        this.disableTeleportPadMessages.setValue(false);
        this.enableBaitList.setValue(false);
        this.enableAdBlock.setValue(false);
        this.compactTabList.setValue(false);
        this.hideOtherPlayersPresents.setValue(false);
        this.easierPresentOpening.setValue(false);
        this.muteFishHat.setValue(false);
        this.muteStereoPants.setValue(false);
        this.enableBazaarHelper.setValue(false);
        this.enableBazaarSuggestions.setValue(false);
        this.enableChestWorth.setValue(false);
        this.enableChestWorthWhere = aro.b.WHITELIST;
        this.blazeSolverMode = arL.a.OUTLINE;
        this.enableBlazeSolver.setValue(false);
        this.blazeSmallTextColor.setColor(-65536);
        this.blazeLargeTextColor.setColor(-16711936);
        this.blazeSolverSimpleMode.setValue(true);
        this.blazeSolverRenderLine.setValue(false);
        this.enablePetDisplay.setValue(false);
        this.petDisplayType = aa.a.BOTH;
        this.enableTriviaAskerSolver.setValue(false);
        this.enableSilverfishPathSolver.setValue(false);
        this.enableTerminalSolver.setValue(false);
        this.terminalSolverHideTooltip.setValue(true);
        this.enableTicTacToeSolver.setValue(false);
        this.enableTeleportPadSolver.setValue(false);
        this.teleportPadSolverOutlineColor.setColor(-855703552);
        this.teleportPadSolverCorrectColor.setColor(-872349952);
        this.enableWaterRoomSolver.setValue(false);
        this.enableWaterRoomAdvancedSolver.setValue(false);
        this.waterPuzzleRenderLever.setValue(false);
        this.findFairySouls.setValue(false);
        this.renderFairySoulBeam.setValue(true);
        this.fairySoulWaypointKeybinding.reset();
        this.dungeonSecretDisplay.setValue(false);
        this.dungeonPartyMembersStats.setValue(false);
        this.waterPathColor.setColor(-16711936);
        this.waterPathColor.dL(0.3f);
        this.enableIceFillSolver.setValue(false);
        this.iceFillSolverColor.setColor(-65536);
        this.iceFillSolverLineWidth.setValue(3.0);
        this.dungeonSecretBGColor.setColor(-1);
        this.dungeonSecretTextColor.setColor(-1);
        this.magmaBossTimerColor.setColor(-1);
        this.darkAuctionTimerColor.setColor(-1);
        this.jacobsContestTimerColor.setColor(-1);
        this.fairySoulWaypointColor.setColor(1358916020);
        this.healthBarColor = WY.RED;
        this.healthTextBarColor = WY.RED;
        this.healthUpdatesBarColor = WY.WHITE;
        this.manaBarColor = WY.BLUE;
        this.manaTextBarColor = WY.BLUE;
        this.defenceTextBarColor = WY.GREEN;
        this.defencePercentageBarColor = WY.GREEN;
        this.speedPercentageBarColor = WY.WHITE;
        this.skillBarColor = WY.AQUA;
        this.skillTextBarColor = WY.AQUA;
        this.triviaChatHighlightColor = WY.DARK_RED;
        this.triviaHoloHighlightColor = WY.DARK_RED;
        this.riftTimerBarColor = WY.LIGHT_PURPLE;
        this.riftTimerTextColor = WY.LIGHT_PURPLE;
        this.slayerIndicatorBarColor.setColor(-1);
        this.zealotCounterModColor.setColor(-1);
        this.totalZealotCountColor.setColor(-1);
        this.summoningEyeCountColor.setColor(-1);
        this.showAverageZealotsPerEyeColor.setColor(-1);
        this.birchParkRainmakerTimerColor.setColor(-1);
        this.combatTimerDisplayColor.setColor(-1);
        this.endstoneProtectorDisplayColor.setColor(-1);
        this.baitListColor.setColor(-1);
        this.itemRarityShowcase.setValue(false);
        this.itemRarityShowcaseRounded.setValue(true);
        this.highlightTrashDungeonsLootInTrade.setValue(false);
        this.highlightTrashDungeonsLootColor.setColor(-16711681);
        this.changeZealotColor.setValue(false);
        this.changeZealotColorColor.setColor(-65281);
        this.changeEnderchestColor.setColor(-16711936);
        this.glowingDroppedItems.setValue(false);
        this.glowingDungeonTeammates.setValue(false);
        this.showGlowingItemsOnIsland.setValue(false);
        this.enableBoulderSolver.setValue(false);
        this.expGlobeInnerColor.setColor(-16777216);
        this.expGlobeExpColor.setColor(-16711933);
        this.expGlobeBorderColor.setColor(-16777216);
        this.enableBloodCampAssist.setValue(false);
        this.bloodCampAssistShowPingBox.setValue(false);
        this.bloodCampAssistShowLine.setValue(true);
        this.enableTerracorraRespawnTimer.setValue(false);
        this.boosterCookieTimerColor.setColor(-1);
        this.showBoosterCookieTimer.setValue(false);
        this.boosterCookieTimeLimit.setValue(false);
        this.hoursLeftToShowCookieTimer.setValue(336);
        this.enableDungeonProfitCalculator.setValue(false);
        this.highlightUnopenedCroesusChests.setValue(false);
        this.darkAuctionTimer.reset();
        this.skeletonHelmetCounter.reset();
        this.healthBar.reset();
        this.healthTextBar.reset();
        this.healthUpdatesBar.reset();
        this.riftTimeBar.reset();
        this.riftTimeTextBar.reset();
        this.manaBar.reset();
        this.manaTextBar.reset();
        this.defenceTextBar.reset();
        this.defencePercentageBar.reset();
        this.speedPercentageBar.reset();
        this.skillTextBar.reset();
        this.itemPickupLogBar.reset();
        this.slayerIndicatorBar.reset();
        this.zealotCounterMod.reset();
        this.powerOrbStatus.reset();
        this.totalZealotCount.reset();
        this.summoningEyeCount.reset();
        this.showAverageZealotsPerEye.reset();
        this.tickerChargesDisplay.reset();
        this.birchParkRainmakerTimer.reset();
        this.denRainTimer.reset();
        this.combatTimerDisplay.reset();
        this.endstoneProtectorDisplay.reset();
        this.baitList.reset();
        this.breadCrumbs.reset();
        this.ferocityIndicator.reset();
        this.heartOfTheMountainShowcase.reset();
        this.petDisplay.reset();
        this.skymartCopperValues.reset();
        this.jacobsContestTimer.reset();
        this.skillBar.reset();
        this.dungeonMap.reset();
        this.dungeonMapTwo.reset();
        this.mapSettings.reset();
        this.dungeonRoomName.reset();
        this.dungeonCollectedEssencesDisplay.reset();
        this.essenceDisplay.reset();
        this.scathaDisplay.reset();
        this.dungeonDeathCounter.reset();
        this.dungeonMilestoneDisplay.reset();
        this.dungeonSecrets.reset();
        this.cookieBuffTimer.reset();
        this.revenantSlayerTracker.reset();
        this.revenantSlayerTracker.setEnabled(false);
        this.tarantulaSlayerTracker.reset();
        this.tarantulaSlayerTracker.setEnabled(false);
        this.svenSlayerTracker.reset();
        this.svenSlayerTracker.setEnabled(false);
        this.voidgloomSlayerTracker.reset();
        this.voidgloomSlayerTracker.setEnabled(false);
        this.demonlordSlayerTracker.reset();
        this.demonlordSlayerTracker.setEnabled(false);
        this.dragonTrackerDisplay.reset();
        this.rockPetDisplay.reset();
        this.dolphinPetCounter.reset();
        this.expGlobes.reset();
        this.bazaarHelper.reset();
        this.bazaarSuggestions.reset();
        this.lividHealthDisplayMod.reset();
        this.skyblockStatsDisplay.reset();
        this.fishingUtilitiesDisplay.reset();
        this.dungeonStatsDisplay.reset();
        this.dwarvenMinesScoreboard.reset();
        this.drillFuelBar.reset();
        this.soulflowShowcase.reset();
        this.voidgloomInfo.reset();
        this.voidgloomNukeTimer.reset();
        this.dwarvenMinesWaypoints.reset();
        this.dwarvenMinesMap.reset();
        this.crystalHollowsMap.reset();
        this.treasureChestHelper.reset();
        this.riftMap.reset();
        this.toxicArrowPoisonCounter.reset();
        this.totemOfCorruptionTimer.reset();
        this.riftMapMarkerScale.setValue(1.0);
        this.riftMapMarkerColor.setColor(-1);
        this.riftMapMarkerColor.d(aCN.a.STATIC);
        this.chestWorth.reset();
        this.blessingDisplay.reset();
        this.blessingDisplay.setDisabled();
        this.showBlessingDisplayTitle.setTrue();
        this.showBlessingLevelsRoman.setFalse();
        this.blessingDisplayTitleColor = WY.AQUA;
        this.blessingNameColor = WY.AQUA;
        this.blessingLevelColor = WY.AQUA;
        this.enableWeirdosRiddleSolver.setValue(false);
        this.weirdosChestBorderColor.setColor(-16711936);
        this.weirdosChestBorderColor.dL(0.5f);
        this.silverfishPathSolver.reset();
        this.ticTacToeSolver.reset();
        this.tictactoeIndicatorColor.setColor(1086849279);
        this.boulderSolver.reset();
        this.boulderSolverIndicatorColor.setColor(1086849279);
        this.boulderSolverButtons.setValue(false);
        this.creeperRoom.creeperLineColor.setColor(-1);
        this.creeperRoom.creeperLineWidth.setValue(3.0);
        this.creeperRoom.doCreeperRoom.setValue(false);
        this.creeperRoom.mode = l.b.BOTH;
        this.blazeRoomSolver.reset();
        this.iceFillSolver.reset();
        this.terminalSolver.reset();
        this.terminalSolverIndicatorColor.setColor(-1056899073);
        this.terminalSolverArrowPuzzleTextColor.setColor(-65536);
        this.terminalSolverArrowPuzzleCancelMisclicks.setTrue();
        this.experimentationTableSolver.aUM();
        this.enableExperimentationSolver.setValue(false);
        this.experimentationSolverColor.setColor(-1043857153);
        this.dungeonRoutesRoomWhitelist.clear();
        this.dungeonRoutesRoomBlacklist.clear();
        this.jungleAxeTreecapitatorIndicator.setValue(false);
        this.profileEnabledChallenges.clear();
        this.profileUnlockedItems.clear();
        this.jungleAxeAOEIndicatorColor.setColor(-2147418128);
        this.activateAuctionHouse.reset();
        this.removeDungeonEntranceWaypoint.reset();
        this.dungeonSecretPartySupport.setValue(true);
        this.activatePlayerViewer.reset();
        this.useCustomEnchantColors.setValue(false);
        this.customDungeonWaypointColors.setValue(false);
        this.showItemPriceInfo.setValue(false);
        this.itemStackPriceMode = K.a.KEYBIND;
        this.showItemStackPrice.reset();
        this.customDungeonWaypointColorList.clear();
        this.defaultEnchantColor.setColor(-11184641);
        this.globalMaxColor.b(this.defaultEnchantColor.Ay());
        this.globalColor.b(this.defaultEnchantColor.Ay());
        this.makeBackpackInventoriesColored.setValue(false);
        this.betterBatphone.setValue(false);
        this.lockInventorySlotsKey = Xv.a.KEY_O;
        this.repartyKey = Xv.a.KEY_UNKNOWN;
        this.repartyKeybinding = new gm();
        this.showBaseStatBoost.setValue(false);
        this.showBaseStatBoostColorByRarity.setValue(false);
        this.showItemDungeonFloor.setValue(false);
        this.showRarityUpgraded.setValue(false);
        this.showSwordKills.setValue(false);
        this.showExpertiseKills.setValue(false);
        this.actionsUntilNextLevel.setValue(false);
        this.skillPercentageInsteadOfXP.setValue(false);
        this.showSkillXPGained.setValue(false);
        this.stopBonzoStaffSounds.setValue(false);
        this.healingCircleOverlay.setValue(false);
        this.showDungeonRoomName.setValue(false);
        this.dungeonSecretDisplayHideClaimedFairysouls.setValue(false);
        this.dungeonSecretDisplayBetterFit.setValue(false);
        this.dungeonSecretDisplayHighlightWholeCrypt.setValue(false);
        this.criticalDungeonTeammates.setValue(false);
        this.dungeonTeamNameHighlight.setValue(false);
        this.showDungeonMilestoneDisplay.setValue(false);
        this.showDungeonCollectedEssencesDisplay.setValue(false);
        this.showScathaCounterHud.setValue(false);
        this.scathaCounterCooldown.setValue(true);
        this.scathaCounterSinceLastPet.setValue(true);
        this.scathaCounterSinceLastScatha.setValue(true);
        this.scathaCounterTimeFarming.setValue(true);
        this.scathaCounterScathaStreak.setValue(true);
        this.scathaCounterTimeAndWall.setValue(true);
        this.scathaCounterSpawnsTable.setValue(true);
        this.scathaCounterPetsCounter.setValue(true);
        this.showEssenceHud.setValue(false);
        this.showEssenceHudColor.setColor(-1);
        this.essenceHudIslandSpecific.setValue(true);
        this.showWitherEssenceInHud.setValue(true);
        this.showSpiderEssenceInHud.setValue(true);
        this.showUndeadEssenceInHud.setValue(true);
        this.showDragonEssenceInHud.setValue(true);
        this.showGoldEssenceInHud.setValue(true);
        this.showDiamondEssenceInHud.setValue(true);
        this.showIceEssenceInHud.setValue(true);
        this.showCrimsonEssenceInHud.setValue(true);
        this.showDungeonDeathCounter.setValue(false);
        this.showDungeonSecretDisplay.setValue(false);
        this.showDungeonsHealerCooldownDisplay.setValue(false);
        this.showBuildersWandOverlay.setValue(false);
        this.showRockPetCounter.setValue(false);
        this.showDolphinPetCounter.setValue(false);
        this.showDragonTracker.setValue(false);
        this.showDragonTrackerNestOnly.setValue(false);
        this.dragonTrackerColorByRarity.setValue(true);
        this.showBaseStatBoostColor = WY.RED;
        this.showExpertiseKillsColor = WY.RED;
        this.showItemDungeonFloorColor = WY.RED;
        this.showSwordKillsColor = WY.RED;
        this.showRarityUpgradedColor = WY.LIGHT_PURPLE;
        this.damageFormat = a.ROUNDED;
        this.damageFormatDecimalPoint.setValue(2.0);
        this.healingCircleOverlayColor.setColor(-1);
        this.dungeonMapBorderColor.setColor(-1);
        this.collectedEssencesDisplayColor.setColor(-1);
        this.dungeonDeathCounterColor.setColor(-1);
        this.dungeonMilestoneColor.setColor(-12910787);
        this.dungeonMilestoneValueColor.setColor(-256);
        this.dungeonSecretsColor.setColor(-1);
        this.showBuildersWandOverlayColor.setColor(Integer.MAX_VALUE);
        this.showBuildersRulerOverlay.setValue(false);
        this.showBuildersRulerOverlayColor.setColor(0x7F00FF00);
        this.showBuildersRulerOverlayColor.d(aCN.a.STATIC);
        this.showBuildersRulerOverlayRemoveColor.setColor(0x7FFF0000);
        this.showBuildersRulerOverlayRemoveColor.d(aCN.a.STATIC);
        this.dragonTrackerColor.setColor(-1);
        this.healersHudHeaderColor.setColor(-1);
        this.healersHudNamesColor.setColor(-1);
        this.healersHudCooldownColor.setColor(-3726080);
        this.healersHudReviveReadyColor.setColor(-16711936);
        this.auctionHouse.setValue(false);
        this.playerViewer.setValue(false);
        this.puzzlerSolver.setValue(false);
        this.puzzlerSolverColor.setColor(-16711936);
        this.activateKey = Xv.a.KEY_I;
        this.dungeonProfitCalculatorType = v.a.LOWEST_BIN;
        this.autoAcceptRepartyInvites.setValue(false);
        this.realLividTracker.setValue(false);
        this.lividTrackerOverwriteColor.setValue(false);
        this.lividTrackerOverwriteColorColor.setColor(-16711936);
        this.lividHealthDisplay.setValue(false);
        this.lividHealthDisplayOnlyInBossRoom.setValue(false);
        this.dungeonSecretWaypointsHideLever.setValue(false);
        this.dungeonSecretWaypointsBeacon.setValue(false);
        this.dungeonSecretWaypointsOutLines.setValue(false);
        this.dungeonSecretWaypointsHideEntrance.setValue(false);
        this.dungeonSecretWaypointsHideSuperboom.setValue(false);
        this.dungeonSecretWaypointsOpacity.setValue(0.5);
        this.dungeonSecretDisplayFairysouls.setValue(true);
        this.dungeonSecretDisplayBeam.setValue(true);
        this.dungeonSecretDisplayBeamThroughWalls.setValue(true);
        this.dungeonSecretDisplayName.setValue(true);
        this.radiusShowcase.setValue(false);
        this.radiusShowcaseColor.setColor(1090473293);
        this.skyMallBuffWarning.setValue(false);
        this.showDwarvenMinesWaypoints.setValue(false);
        this.enableGemstoneWaypoints.setValue(false);
        this.showKuudraDropshipAlert.setValue(false);
        this.showKuudraSupplyWaypoints.setValue(true);
        this.showKuudraSupplyPiles.setValue(true);
        this.kuudraCleanVisuals.setValue(false);
        this.kuudraFreshToolsVisual.setValue(true);
        this.showKuudraPearlMarkers.setValue(true);
        this.showKuudraHp.setValue(true);
        this.gemstonesWaypointText.setColor(-16727809);
        this.gemstonesWaypointBackground.setColor(0x68000000);
        this.showTreasureChestHelper.setValue(false);
        this.treasureChestReplaceParticles.setValue(false);
        this.dwarvenMinesWaypointsBadlionFont.setValue(false);
        this.dwarvenMinesWaypointBackground.setColor(0x68000000);
        this.dwarvenMinesWaypointBackground.setEnabled(true);
        this.dwarvenMinesWaypointBackground.d(aCN.a.STATIC);
        this.dwarvenMinesWaypointText.setColor(-16727809);
        this.dwarvenMinesWaypointToggle.reset();
        this.dwarvenMinesWaypointsDynamicColor.setValue(true);
        this.dwarvenMinesWaypointsDistanceColor.setColor(-16727809);
        this.dwarvenMinesWaypointsTextShadow.setValue(true);
        this.dwarvenMinesWaypointsFocusOnAim.setValue(true);
        this.showAutomatonParts.setValue(false);
        this.showAutomatonPartsMessage.setValue(true);
        this.automatonPartsDisplay.reset();
        this.prehistoricEggDisplay.reset();
        this.showPrehistoricEggSteps.setValue(false);
        this.prehistoricDynamicColor.setValue(true);
        this.prehistoricTextColor.setColor(-1);
        this.miningPassDisplay.reset();
        this.showMiningPass.setValue(false);
        this.dynamicMiningPassColor.setValue(true);
        this.miningPassColor.setColor(-1);
        this.digitalMiningPassFormat.setValue(true);
        this.enableBreadCrumbs.setValue(false);
        this.enableFerocityIndicator.setValue(false);
        this.enableFerocityEnderman.setValue(false);
        this.enableFerocityDamageBoost.setValue(false);
        this.enableFerocityDecimal.setValue(false);
        this.enableBreadCrumbsOnlyDwarvenMines.setValue(false);
        this.enableBreadCrumbsOnlyCrystalHollows.setValue(false);
        this.breadCrumbsLine.setValue(false);
        this.breadCrumbsLineColor.setColor(-1427749597);
        this.breadCrumbsSize.setValue(0.2);
        this.breadCrumbsLineThickness.setValue(2.0);
        this.breadCrumbsDistance.setValue(5.0);
        this.breadCrumbsDuration.setValue(30.0);
        this.breadCrumbsColor.setColor(-1427749597);
        this.showDwarvenMinesMap.setValue(false);
        this.dwarvenMinesMapColor.setColor(-65536);
        this.wormSpawnWarning.setValue(false);
        this.showMiningBoostAlert.setValue(false);
        this.minesOfDivanMetalDetectorHelper.setValue(false);
        this.minesOfDivanAllToolsAlert.setValue(false);
        this.metalDetectorDisplay.reset();
        this.showGemstoneBuffs.setValue(true);
        this.showPowerScrollBuffs.setValue(true);
        this.alwaysShowItemBuffs.setValue(false);
        this.showGemstoneOrPowerScrollKeybind.reset();
        this.showAbilityCooldownTimer.setValue(false);
        this.abilityCooldownItem.setValue(true);
        this.abilityCooldownDynamicColor.setValue(true);
        this.abilityCooldownColor.setColor(-1);
        this.abilityCooldownTimer.reset();
        this.invincibilityTimer.reset();
        this.hideCooldownMessages.setValue(false);
        this.partyFinderInfo.setValue(true);
        this.partyShowPlayers.setValue(true);
        this.mythologicalRitualRedParticles.setValue(false);
        this.mythologicalRitualAnnounceMythosLoot.setValue(false);
        this.mythologicalRitualShowBurrowInChat.setValue(false);
        this.mythologicalRitualPingNearbyParticles.setValue(false);
        this.mythologicalRitualShowWaypoints.setValue(false);
        this.mythologicalRitualShowGuess.setValue(false);
        this.mythologicalRitualGuessWarp.reset();
        this.mythologicalRitualGiaShield.setValue(false);
        this.mythologicalRitualSoundVolume.setValue(-10.0f);
        this.dungeonBlockColors.setValue(false);
        this.cracakedStoneBrickColor.setColor(-16711681);
        this.batColor.setColor(-16711936);
        this.chestColor.setColor(-16711936);
        this.trappedChestColor.setColor(-59392);
        this.tripwireColor.setColor(-59392);
        this.dispenserColor.setColor(-59392);
        this.crystalHollowsWaypoints.reset();
        this.showCrystalHollowsWaypoints.setValue(false);
        this.showCrystalHollowsMap.setValue(false);
        this.showCrystalHollowsWaypointOnMap.setValue(false);
        this.automaticallyAddWaypoints.setValue(true);
        this.pickonimbusDurabilityDisplay.reset();
        this.showPickonimbusDurability.setValue(true);
        this.showPickonimbusDurabilityBar.setValue(true);
        this.showPickonimbusDurabilityDisplay.setValue(false);
        this.showPickonimbusDurabilityDisplayWhenHeld.setValue(false);
        this.dungeonTimers.reset();
        this.kuudraTimers.reset();
        this.enableDungeonTimers.setValue(false);
        this.dungeonTimersNewBestMessage.setValue(true);
        this.dungeonTimersShowStats.setValue(false);
        this.selectedTimer = akI.BLOOD_OPEN;
        this.enableKuudraTimers.setValue(false);
        this.dungeonScoreCalculator.reset();
        this.bingoMod.reset();
        this.enableDungeonScoreCalculator.setValue(false);
        this.scoreCalculatorRenderMode = aqK.b.FULL;
        this.send270ScoreAlert.setValue(false);
        this.send300ScoreAlert.setValue(false);
        this.send270ScoreChat.setValue(false);
        this.send300ScoreChat.setValue(false);
        this.enableChumBucketHiderShowBucket.setValue(false);
        this.enableChumBucketHider.setValue(false);
        this.enableChumBucketHiderShowWhenLooking.setValue(false);
        this.send270ScoreChatMessage = "270 Score!";
        this.send300ScoreChatMessage = "300 Score!";
        this.dungeonScoreCalculatorColor = new aCN(WY.AQUA.getModColor().Ay());
        this.enableItemsUi.setValue(true);
        this.itemsAndRecipeUiKeybinding.reset();
        this.itemUiDisplayType = nJ.PAGINATION;
        this.itemsUiDisplayCosmetics.setValue(false);
        this.enhancedMinionMenu.setValue(false);
        this.bingoHelper.setValue(false);
        this.bingoHelperShowOnlyInBingo.setValue(false);
        this.crimsonIsleMap.reset();
        this.enableCrimsonIsleMap.setValue(false);
        this.crimsonMapMarkerColor = new aCN(WY.DARK_RED.getModColor().Ay());
        this.crimsonMapMarkerScale.setValue(1.0);
        this.waypointLength.setValue(1.0);
        this.alertFirePillar.setValue(false);
        this.firePillarRedScreen.setValue(false);
        this.firePillarHighlight.setValue(false);
        this.firePillarHighlightColor.setColor(-855703552);
        this.alertFirePit.setValue(false);
        this.firePitRedScreen.setValue(false);
        this.firePitHighlight.setValue(false);
        this.firePitHighlightColor.setColor(-855703552);
        this.hideFishingRods.setValue(false);
        this.enableFishTracker.setValue(false);
        this.playFishNotificationSound.setValue(true);
        this.fishTrackerMarker = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.EXCLAMATION_MARK;
        this.jerrySpawnAlert.setValue(false);
        this.jerrySpawnTracker.setValue(false);
        this.jerrySpawnCooldown.setValue(false);
        this.jerryBoxCooldownTimer.reset();
        this.jerryBoxTracker.reset();
        this.hidePlayersNearFishingBob.setValue(false);
        this.hidePlayersNearFishingBobRadius.setValue(5.0);
        this.showGyroOverlay.setValue(true);
        this.gyroOverlayColor.setColor(-872349952);
        this.showEtherwarpOverlay.setValue(false);
        this.enableSendChatLocation.setValue(false);
        this.enableAddOwnChatLocation.setValue(true);
        this.enableChatLocationWaypoints.setValue(false);
        this.enableDisableEndermanTeleportation.setValue(false);
        this.etherwarpOverlayAllowed.setColor(-872349952);
        this.etherwarpOverlayAllowed.setColor(-872349952);
        this.etherwarpOverlayDenied.setColor(-855703552);
        this.highlightGlowingMushrooms.setValue(false);
        this.highlightEnderNodes.setValue(false);
        this.crimsonMinibossRespawnNotif.setValue(false);
        this.glowingMushroomColor.setColor(-16711936);
        this.endNodeColor.setColor(0x7700FF00);
        this.showM3GuardianHp.setValue(false);
        this.showM7DragonHp.setValue(false);
        this.m7p5DragonBoxes.setValue(false);
        this.m7ptDragonNearAlert.setValue(false);
        this.m7p5DragonCountdown.setValue(false);
        this.m7p5DragonAlert.setValue(false);
        this.m7p5RelicWaypoints.setValue(false);
        this.m7p5DimensionalSlash.setValue(false);
        this.disableRandomBossbarsF7.setValue(true);
        this.showDungeon3FireFreezeTimer.setValue(false);
        this.showDungeon4BearSpawnTimer.setValue(false);
        this.gemstoneMiningProfitUseNpcPrice.setValue(false);
        this.showGemstoneMiningProfit.setValue(false);
        this.showPowderMiningTracker.setValue(true);
        this.gemstoneMiningProfitKeyColor = WY.GOLD;
        this.gemstoneMiningProfitValueColor = WY.WHITE;
        this.showTerminalWaypoints.setValue(false);
        this.terminalWaypointsColor.setColor(-16711936);
        this.inventoryButtonsEnabled.setValue(false);
        this.inventoryButtonCommands.clear();
        this.inventoryButtonItems.clear();
        this.allPagesMenu.setValue(false);
        this.openPagesMenu.reset();
        this.trackGemstoneMine.setValue(false);
        this.gemstoneMineTracker.reset();
        this.guiSearch.setValue(true);
        this.guiSearchColor.setColor(-1711341568);
        this.guiSearchColor.d(aCN.a.STATIC);
        asv.baQ();
        this.enableFishBobTimer.setFalse();
        this.showFishBobTimerOnBob.setTrue();
        this.showFishBobTimerHUD.setTrue();
        this.fishBobPrefixColor.setColor(-1);
        this.fishBobTimerTextColor.setColor(-1);
        this.showFishBobTimerHudPrefix.setTrue();
        this.fishingRodCastTimer.reset();
        this.showFallenStarTimer.setValue(false);
        this.showFallenStarTimerInOtherGames.setValue(false);
        this.showFallenStarTimerColor.d(aCN.a.STATIC);
        this.showFallenStarTimerColor.setColor(-1);
        this.fallenStarTimer.reset();
        this.shareItemInfo.setValue(true);
        this.enableSlayerTimer.setValue(false);
        this.enableSlayerTimerHUD.setValue(true);
        this.sendSlayerTimerMessages.setValue(false);
        this.slayerTimerTitleColor = WY.DARK_AQUA;
        this.slayerTimerPrefixColor = WY.AQUA;
        this.slayerTimerStatColor = WY.GRAY;
        this.slayerTimer.reset();
        this.warpTabComplete.setValue(true);
        this.enableStatsCommands.setValue(true);
        this.locationShareShareSlayers.setValue(true);
        this.locationShareShareVanquishers.setValue(true);
        this.locationShareShareInquisitors.setValue(true);
        this.locationShareAlertOnInquis.setValue(true);
        this.blockZapperBuilderRulerTimer.setValue(true);
        this.showTerminalCompletionCounts.setValue(false);
        this.dojoMasteryHelper.setValue(false);
        this.dojoMasteryHelperGreen.setValue(true);
        this.dojoDisciplineHelper.setValue(false);
        this.dojoTenacityHelper.setValue(false);
        this.dojoControlHelper.setValue(false);
        this.dojoControlHelperPingAccounting.setValue(true);
        this.dojoControlHelperHighlightHover.setValue(false);
        this.dojoSwiftnessHelper.setValue(false);
        this.showDenRainTimer.setValue(false);
        this.showDenThunderTimer.setValue(false);
        this.showDenRainTimerBackground.setValue(true);
        this.showDenRainTimerOnlyInDen.setValue(false);
        this.easyVisitorBzGrabEnabled.setValue(false);
        this.showPotionOverlay.setValue(false);
        this.showPotionOverlayBackground.setValue(true);
        this.potionOverlayRomanNumerals.setValue(false);
        this.potionOverlayShowDisabled.setValue(false);
        this.warningWhenPotionsEnding.setValue(false);
        this.showHostageWaypoints.setValue(false);
        this.customStorageOverlay.setValue(false);
        this.storageMenuAnimationsEnabled.setValue(true);
        this.storageMenuHeight.setValue(1);
        this.storageMenuChestsPerRow.setValue(1);
        this.storageMenuStyle.setValue(0);
        this.storageOverlayTheme.setValue(0);
        this.storageOverlayAutofocusInputbox.setValue(false);
        this.storageOverlayLockedSlots.setValue(0);
        this.calcInSigns.setValue(true);
        this.toxicRainSlimeRecolor.setValue(false);
        this.middleClickSkyblockGuis.setValue(false);
        this.betterBzAhSearch.setValue(false);
        this.mirrorVerseSolverEnabled.setValue(true);
        this.twoPlayerEnigmaPuzzleEnabled.setValue(true);
        this.riftOrbHelper.setValue(false);
        this.enableRiftTimerBar.setValue(false);
        this.enableRiftTimerText.setValue(false);
        this.hideExperienceBarInRift.setValue(false);
        this.mushroomCollectHelperEnabled.setValue(true);
        this.riftTerminalHelper.setValue(true);
        this.riftEnigmaSoulWaypoints.setValue(false);
        this.riftDeadCatWaypoints.setValue(false);
        this.riftButtonsHelper.setValue(true);
        this.hideHealthBarInRift.setValue(true);
        this.hideVanillaHealthBarInRift.setValue(false);
        this.riftOdonataHighlight.setValue(true);
        this.riftRuneTreeSolver.setValue(true);
        this.riftLeechSafe.setValue(true);
        this.enableCropMilestoneTracker.setValue(false);
        this.enableExpTracker.setValue(false);
        this.enableSkymartCopperValues.setValue(false);
        this.enableVisitorCopperValues.setValue(false);
        this.cropMilestoneTracker.reset();
        this.skillExpTracker.reset();
        this.resetCropMilestoneTracker.reset();
        this.showRiftMap.setValue(false);
        this.secretRoutesEnabled.setValue(false);
        this.defaultSecretRoutesEnabled.setValue(true);
        this.secretRoutesNamesAtStart.setValue(false);
        this.secretRoutesNameColor.setColor(-65536);
        this.secretRoutesDisableHelpText.setValue(false);
        this.secretRoutesPathType = amm.PARTICLES;
        this.secretRoutesDisableSuperboom.setValue(false);
        this.secretRoutesDisableBlock.setValue(false);
        this.secretRoutesDisableLever.setValue(false);
        this.secretRoutesDisableEtherwarp.setValue(false);
        this.secretRoutesDisableSecret.setValue(false);
        this.secretRoutesDisableMisc.setValue(false);
        this.secretRoutesAllowPearling.setValue(false);
        this.secretRoutesDisablePearls.setValue(false);
        this.dungeonSecretDisplay.setValue(false);
        this.enableLobbyDay.setValue(false);
        this.lobbyDay.reset();
        this.invinciblilityHud.setValue(false);
        this.invinciblilityHudPheonixPetOnlyWhenEquipped.setValue(true);
        this.invinciblilityHudHideWhenReady.setValue(false);
        this.smallPlayersEnabled.setValue(false);
        this.smallPlayersSelfEnabled.setValue(true);
        this.smallPlayersSelfScale.setValue(0.5f);
        this.smallPlayersOthersEnabled.setValue(true);
        this.smallPlayersNoNpcs.setValue(true);
        this.smallPlayersOthersScale.setValue(0.5f);
        this.fossilExcavatorSolverEnabled.setValue(true);
        this.showWatcherDoneAlert.setValue(true);
        this.glacialMineshaftCorpseLocations.setValue(true);
        this.mouseLock.setFalse();
        this.mouseLockScatha.setFalse();
        this.mouseLockWarningColor.setColor(-65536);
        this.mouseLockWarningColor.setEnabled(false);
        this.mouseLockMod.reset();
        this.hideExCoops.setFalse();
        this.showBinItemPrices.setTrue();
        this.showCurrentLowestBin.setTrue();
        this.showLowestBinAvg.setTrue();
        this.showAhAvg.setTrue();
        this.showAhCleanAvg.setTrue();
        this.showCleanAhSalesPerDay.setTrue();
        this.showNetworthValue.setTrue();
        this.showEstimatedPrice.setTrue();
        this.showBazaarInstaSell.setTrue();
        this.showBazaarInstaBuy.setTrue();
        this.showDungeonizationPrice.setTrue();
        this.showNpcSell.setTrue();
        this.showChocolateUpgradeHighlight.setTrue();
        this.enableWardrobeKeybinds.setFalse();
        this.showItemTimestamp.setFalse();
        this.showItemAgeKeybind.reset();
        this.toggleMouseLockKeybind.reset();
        this.refreshSettingsPage();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        Object object;
        YN<?, ?>[] yNArray;
        alo alo2;
        Object object2;
        alo alo3;
        YO yO2 = new YO(this, f3);
        YQ yQ2 = yO2.a(YJ.NONE);
        YQ yQ3 = yQ2.b(LC.b("Auctions / Bazaar", new Object[0]), gP.xt);
        yQ3.a(new alo(LC.b("Bazaar", new Object[0]), "sba_bazaar", this::refreshSettingsPage).b(new YN[]{new Zh(LC.b("Bazaar Helper", new Object[0]), this.enableBazaarHelper), new Zh(LC.b("Bazaar Suggestions", new Object[0]), this.enableBazaarSuggestions), new Zh(LC.b("Better Bazaar And Auctions Search", new Object[0]), this.betterBzAhSearch).ff("betterBzAhSearch")}), new alo((YN)new Zh(LC.b("Show Item Price Info", new Object[0]), this.showItemPriceInfo, this.refreshSettings), "sba_item_price", this::refreshSettingsPage).b(this.showItemPriceInfo.isTrue(), new Ze<K.a>(LC.b("Show Stack Price For Items", new Object[0]), this.itemStackPriceMode, K.a.values(), a2 -> {
            if (this.itemStackPriceMode != a2) {
                this.itemStackPriceMode = a2;
                this.refreshSettingsPage();
            }
        }), new alo(LC.b("Customize Shown Prices", new Object[0]), "sba_item_price_toggles", this::refreshSettingsPage).b(new Zh(LC.b("Current Lowest BIN", new Object[0]), this.showCurrentLowestBin), new Zh(LC.b("Lowest BIN Average", new Object[0]), this.showLowestBinAvg), new Zh(LC.b("AH Average", new Object[0]), this.showAhAvg), new Zh(LC.b("Clean Lowest BIN Average", new Object[0]), this.showCleanLowestBin), new Zh(LC.b("AH Clean Average", new Object[0]), this.showAhCleanAvg), new Zh(LC.b("AH Sales", new Object[0]), this.showAhSalesPerDay), new Zh(LC.b("Clean AH Sales", new Object[0]), this.showCleanAhSalesPerDay), new Zh(LC.b("Networth Value", new Object[0]), this.showNetworthValue), new Zh(LC.b("Estimated Price", new Object[0]), this.showEstimatedPrice), new Zh(LC.b("Bazaar Insta-Sell", new Object[0]), this.showBazaarInstaSell), new Zh(LC.b("Bazaar Insta-Buy", new Object[0]), this.showBazaarInstaBuy), new Zh(LC.b("Dungenization Price", new Object[0]), this.showDungeonizationPrice), new Zh(LC.b("NPC Sell Price", new Object[0]), this.showNpcSell))).b(this.showItemPriceInfo.isTrue() && this.itemStackPriceMode == K.a.KEYBIND, new Zp(LC.b("Show Stack Price - Keybind", new Object[0]), this.showItemStackPrice))).a(this.a(aiO.AUCTIONS_BAZZAR));
        YN<?, ?>[] yNArray2 = this.a(aiO.AUCTIONS_BAZZAR_OTHER);
        if (yNArray2.length > 0) {
            yQ3.a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(yNArray2)});
        }
        YQ yQ4 = yQ2.b(LC.b("Combat", new Object[0]), gP.xu);
        yQ4.a(new alo((YN)new Zh(LC.b("Show Sword Kills", new Object[0]), this.showSwordKills, this.refreshSettings), "sba_combat_swordkills", this::refreshSettingsPage).b(this.showSwordKills.isTrue(), new Zi(LC.b("Show Sword Kills - Color", new Object[0]), this.showSwordKillsColor, wY2 -> {
            this.showSwordKillsColor = wY2;
        })), new alo(LC.b("Skeleton Helmet", new Object[0]), "sba_combat_skeleton_helmet", this::refreshSettingsPage).b(new Zh(LC.b("Hide Skeleton Helmet Bones", new Object[0]), this.hideBones), new Zh(LC.b("Skeleton Helmet Bones Bar", new Object[0]), this.skeletonHelmetBar)), new alo((YN)new Zh(LC.b("Ferocity Indicator", new Object[0]), this.enableFerocityIndicator, this.refreshSettings), "sba_combat_ferocity", this::refreshSettingsPage).b(this.enableFerocityIndicator.isTrue(), new Zh(LC.b("Ferocity Number For Endermen", new Object[0]), this.enableFerocityEnderman), new Zh(LC.b("Show Decimal Points For Ferocity", new Object[0]), this.enableFerocityDecimal), new Zh(LC.b("Show Ferocity Hit Boost", new Object[0]), this.enableFerocityDamageBoost)), new alo((YN)new Zh(LC.b("Format Damage", new Object[0]), this.formatDamage, this.refreshSettings), "sba_combat_dmgformat", this::refreshSettingsPage).b(this.formatDamage.isTrue(), new Ze<a>(LC.b("Damage Format", new Object[0]), this.damageFormat, a.supportedValues(), a2 -> {
            this.damageFormat = a2;
        }, a2 -> ((a)a2).name)), new alo(LC.b("Toxic Arrow Poison", new Object[0]), "sba_combat_toxicarrowpoison", this::refreshSettingsPage).b(new Zh(LC.b("Turn Bow Green When Using Toxic Arrow Poison", new Object[0]), this.turnBowGreenToxicArrowPoison), new Zh(LC.b("Toxic Arrow Poison HUD Element", new Object[0]), this.toxicArrowPoisonHud)).b(this.toxicArrowPoisonHud.isTrue(), new Ze<ax.a>(LC.b("Toxic Arrow Poison HUD Render Mode", new Object[0]), this.toxicArrowPoisonMode, ax.a.values(), a2 -> {
            this.toxicArrowPoisonMode = a2;
        }, ax.a::getPrettyName)), new alo((YN)new Zh(LC.b("Invincibility HUD", new Object[0]), this.invinciblilityHud, mutableBoolean -> this.refreshSettingsPage()), "sba_combat_invincibilityhud", this::refreshSettingsPage).b(this.invinciblilityHud.isTrue(), new Zh(LC.b("Hide Ready Abilities", new Object[0]), this.invinciblilityHudHideWhenReady), new Zh(LC.b("Show Phoenix Pet Only When Equipped", new Object[0]), this.invinciblilityHudPheonixPetOnlyWhenEquipped))).a(this.a(aiO.COMBAT)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Stop Bow Charge From Resetting", new Object[0]), this.stopBowChargeReset), new Zh(LC.b("Hide Non Crits", new Object[0]), this.hideNonCrits), !db.getInstance().fr().is1_14AndUp() ? new Zh(LC.b("Disable Enderman Teleportation", new Object[0]), this.enableDisableEndermanTeleportation).ff("enableDisableEndermanTeleportation") : null, new Zh(LC.b("Toxic Rain Slime Highlight", new Object[0]), this.toxicRainSlimeRecolor)).b(this.a(aiO.COMBAT_OTHER))});
        YQ yQ5 = yQ2.b(LC.b("Dungeons", new Object[0]), gP.xw);
        yQ5.a(new alo((YN)new Zh(LC.b("Real Livid Tracker", new Object[0]), this.realLividTracker, this.refreshSettings), "sba_dungeons_livid", this::refreshSettingsPage).b(this.realLividTracker.isTrue(), new alo((YN)new Zh(LC.b("Custom Color", new Object[0]), this.lividTrackerOverwriteColor, this.refreshSettings), "sba_dungeons_livid_customcolor", this::refreshSettingsPage).b(this.lividTrackerOverwriteColor.isTrue(), new Zj(LC.b("Real Livid Tracker - Custom Color - Color", new Object[0]), this.lividTrackerOverwriteColorColor)), new Zh(LC.b("Livid Health Display", new Object[0]), this.lividHealthDisplay), new Zh(LC.b("Livid Health Display - Only In Boss Room", new Object[0]), this.lividHealthDisplayOnlyInBossRoom)), new alo(LC.b("Party Utilities", new Object[0]), "sba_dungeons_party", this::refreshSettingsPage).b(new alo(LC.b("Reparty", new Object[0]), "sba_dungeons_party_reparty", this::refreshSettingsPage).b(new Zp(LC.b("Reparty Keybind", new Object[0]), this.repartyKeybinding), new Zh(LC.b("Auto Accept Reparty Invites", new Object[0]), this.autoAcceptRepartyInvites)), new Zh(LC.b("Party Member Stats", new Object[0]), this.dungeonPartyMembersStats), new Zh(LC.b("Party Finder Info", new Object[0]), this.partyFinderInfo, this.refreshSettings), new Zh(LC.b("Party Player Count", new Object[0]), this.partyShowPlayers)), new alo(LC.b("Teammate Utilities", new Object[0]), "sba_dungeons_team", this::refreshSettingsPage).b(db.getInstance().fr() == aBS.v1_8, new Zh(LC.b("Glowing Dungeon Teammates", new Object[0]), this.glowingDungeonTeammates)).b(new YN[]{new Zh(LC.b("Critical Dungeon Teammates", new Object[0]), this.criticalDungeonTeammates), new Zh(LC.b("Teammate Name Highlight", new Object[0]), this.dungeonTeamNameHighlight).ff("dungeonTeamNameHighlight")}), new alo((YN)new Zh(LC.b("Show Item Dungeon Floor", new Object[0]), this.showItemDungeonFloor, this.refreshSettings), "sba_dungeons_itemdngfloor", this::refreshSettingsPage).b(this.showItemDungeonFloor.isTrue(), new Zi(LC.b("Show Item Dungeon Floor - Color", new Object[0]), this.showItemDungeonFloorColor, wY2 -> {
            this.showItemDungeonFloorColor = wY2;
        })), new alo((YN)new Zh(LC.b("Highlight Trash Dungeon Items in Trade Menus", new Object[0]), this.highlightTrashDungeonsLootInTrade, this.refreshSettings), "sba_dungeons_trashitems", this::refreshSettingsPage).b(this.highlightTrashDungeonsLootInTrade.isTrue(), new YN[]{new Zj(LC.b("Highlight Trash Dunegeon Items Color", new Object[0]), this.highlightTrashDungeonsLootColor).aoK().ff("highlightTrashDungeonsLootColor")}), new alo((YN)new Zh(LC.b("Healing Circle Overlay", new Object[0]), this.healingCircleOverlay, this.refreshSettings), "sba_dungeons_healingcircle", this::refreshSettingsPage).b(this.healingCircleOverlay.isTrue(), new Zj(LC.b("Healing Circle Overlay - Color", new Object[0]), this.healingCircleOverlayColor).aoK()), new alo((YN)new Zh(LC.b("Milestone Display", new Object[0]), this.showDungeonMilestoneDisplay, this.refreshSettings), "sba_dungeons_milestone", this::refreshSettingsPage).b(this.showDungeonMilestoneDisplay.isTrue(), new Zj(LC.b("Milestone Color", new Object[0]), this.dungeonMilestoneColor), new Zj(LC.b("Milestone Value Color", new Object[0]), this.dungeonMilestoneValueColor).aoK()), new alo((YN)new Zh(LC.b("Blessing Display", new Object[0]), this.enableDungeonBlessingDisplay, this.refreshSettings), "sba_dungeons_blessings", this::refreshSettingsPage).b(this.enableDungeonBlessingDisplay.isTrue(), new alo(LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Show Title", new Object[0]), this.showBlessingDisplayTitle, this.refreshSettings), new Zh(LC.b("Show Levels As Roman Numerals", new Object[0]), this.showBlessingLevelsRoman)), new alo(LC.b("Colors", new Object[0]), (MutableBoolean)null, null).b(this.showBlessingDisplayTitle.isTrue(), new Zi(LC.b("Title", new Object[0]), this.blessingDisplayTitleColor, wY2 -> {
            this.blessingDisplayTitleColor = wY2;
        })).b(new Zi(LC.b("Blessing Name", new Object[0]), this.blessingNameColor, wY2 -> {
            this.blessingNameColor = wY2;
        }), new Zi(LC.b("Blessing Level", new Object[0]), this.blessingLevelColor, wY2 -> {
            this.blessingLevelColor = wY2;
        })), new alo(LC.b("Enabled Blessings", new Object[0]), (MutableBoolean)null, null).a(this.enableDungeonBlessingDisplay.isTrue(), "", new FC(this, f3 - (float)(db.getInstance().fu().hl() == nd.CENTER ? 20 : 16), new ArrayList<aqV>(this.blessingDisplay.aXJ().values()), null, null))), new alo((YN)new Zh(LC.b("Collected Essences Display", new Object[0]), this.showDungeonCollectedEssencesDisplay, this.refreshSettings), "sba_dungeons_essences", this::refreshSettingsPage).b(this.showDungeonCollectedEssencesDisplay.isTrue(), new Zj(LC.b("Collected Essences Display - Color", new Object[0]), this.collectedEssencesDisplayColor)), new alo((YN)new Zh(LC.b("Death Counter", new Object[0]), this.showDungeonDeathCounter, this.refreshSettings), "sba_dungeons_deaths", this::refreshSettingsPage).b(this.showDungeonDeathCounter.isTrue(), new Zj(LC.b("Dungeon Death Counter - Color", new Object[0]), this.dungeonDeathCounterColor)), alo3 = new alo((YN)new Zh(LC.b("Block Colors", new Object[0]), this.dungeonBlockColors, mutableBoolean -> {
            if (asw.isInDungeon()) {
                db.minecraft.Vg();
            }
            this.refreshSettingsPage();
        }), "sba_dungeons_blockcolors", this::refreshSettingsPage).b(this.dungeonBlockColors.isTrue(), new alo(LC.b("Block Colors - Blocks", new Object[0]), (MutableBoolean)null, null).b(new Zj(LC.b("Cracked Stone Bricks", new Object[0]), this.cracakedStoneBrickColor).aoK(), new Zj(LC.b("Chests", new Object[0]), this.chestColor).aoK(), new Zj(LC.b("Trapped Chests", new Object[0]), this.trappedChestColor).aoK(), new Zj(LC.b("Bats", new Object[0]), this.batColor).aoK(), new Zj(LC.b("Tripwires", new Object[0]), this.tripwireColor).aoK(), new Zj(LC.b("Dispensers", new Object[0]), this.dispenserColor).aoK())), new alo((YN)new Zh(LC.b("Timers", new Object[0]), this.enableDungeonTimers, this.refreshSettings), "sba_dungeons_timers", this::refreshSettingsPage).b(this.enableDungeonTimers.isTrue(), new Zh(LC.b("Notify When New Best", new Object[0]), this.dungeonTimersNewBestMessage), new alo((YN)new Zh(LC.b("Show Timer Stats", new Object[0]), this.dungeonTimersShowStats, this.refreshSettings), "sba_dungeons_timers_stats", this::refreshSettingsPage).b(this.dungeonTimersShowStats.isTrue(), new Ze<akI>(LC.b("Select Timer", new Object[0]), this.selectedTimer, akI.values(), akI2 -> {
            if (this.selectedTimer != akI2) {
                this.selectedTimer = akI2;
            }
        }, akI2 -> {
            String string = "";
            if (akI2.name().startsWith("F")) {
                string = akI2.name().split("_")[0] + " ";
            }
            return string + akI2.getName();
        }))), new alo(LC.b("Score Calculator", new Object[0]), "sba_dungeons_calcs", this::refreshSettingsPage).b(new alo((YN)new Zh(LC.b("Score Calculator HUD", new Object[0]), LC.b("Estimates what your final dungeon score will be. Note that this feature does not guarantee the score it predicts.", new Object[0]), this.enableDungeonScoreCalculator, this.refreshSettings), "sba_dungeons_calcs_score", this::refreshSettingsPage).b(this.enableDungeonScoreCalculator.isTrue(), new Zj(LC.b("Color", new Object[0]), this.dungeonScoreCalculatorColor), new Ze<aqK.b>(LC.b("Display Mode", new Object[0]), this.scoreCalculatorRenderMode, aqK.b.values(), b2 -> {
            if (this.scoreCalculatorRenderMode != b2) {
                this.scoreCalculatorRenderMode = b2;
            }
        })), new Zh(LC.b("270 Score Alert", new Object[0]), this.send270ScoreAlert), new Zh(LC.b("300 Score Alert", new Object[0]), this.send300ScoreAlert), new alo((YN)new Zh(LC.b("Send 270 Score Chat Message", new Object[0]), this.send270ScoreChat, this.refreshSettings), "sba_dungeons_timers_stats", this::refreshSettingsPage).b(this.send270ScoreChat.isTrue(), new Zr(LC.b("270 Message", new Object[0]), this.send270ScoreChatMessage, string -> {
            this.send270ScoreChatMessage = string;
        })), new alo((YN)new Zh(LC.b("Send 300 Score Chat Message", new Object[0]), this.send300ScoreChat, this.refreshSettings), "sba_dungeons_timers_stats", this::refreshSettingsPage).b(this.send300ScoreChat.isTrue(), new Zr(LC.b("Dungeon Score Calculator - 300 Message", new Object[0]), this.send300ScoreChatMessage, string -> {
            this.send300ScoreChatMessage = string;
        }))), new alo((YN)new Zh(LC.b("Terminal Waypoints", new Object[0]), this.showTerminalWaypoints, this.refreshSettings), "sba_dungeons_waypoints", this::refreshSettingsPage).b(this.showTerminalWaypoints.isTrue(), new Zj(LC.b("Waypoint Color", new Object[0]), this.terminalWaypointsColor)), new alo((YN)new Zh(LC.b("Blood Camp Assist", new Object[0]), this.enableBloodCampAssist, this.refreshSettings), "sba_dungeons_bca", this::refreshSettingsPage).b(this.enableBloodCampAssist.isTrue(), new Zh(LC.b("Draw Ping Box", new Object[0]), this.bloodCampAssistShowPingBox), new Zh(LC.b("Draw Line", new Object[0]), this.bloodCampAssistShowLine)), new alo(LC.b("Dungeon Floor Utilities", new Object[0]), "sba_dungeons_floors", this::refreshSettingsPage).b(new alo(LC.b("M3/F3", new Object[0]), "sba_dungeons_m3f3", this::refreshSettingsPage).b(new Zh(LC.b("Guardian HP", new Object[0]), this.showM3GuardianHp), new Zh(LC.b("Fire Freeze Timer", new Object[0]), this.showDungeon3FireFreezeTimer)), new Zh(LC.b("M4/F4 Spirit Bear Spawn Timer", new Object[0]), this.showDungeon4BearSpawnTimer), new Zh(LC.b("Hide Random 'Ender Dragon' / 'Wither' Bossbars In F7/M7", new Object[0]), this.disableRandomBossbarsF7), this.m7P5Stuff.G(this::refreshSettingsPage))).a(this.a(aiO.DUNGEONS)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Disable Mort And Dungeon Boss Messages", new Object[0]), this.disableDungeonsNPCMessages), new Zh(LC.b("Show Terminal Completion Counts", new Object[0]), this.showTerminalCompletionCounts), new Zh(LC.b("Terracotta Respawn Timer", new Object[0]), this.enableTerracorraRespawnTimer), new Zh(LC.b("Watcher Finished Spawning Mobs Alert", new Object[0]), this.showWatcherDoneAlert)).b(this.a(aiO.DUNGEONS_OTHER))});
        if (this.dungeonBlockColors.isTrue()) {
            alo3.c(LC.b("Refresh Colors", new Object[0]), LC.b("Press to refresh block colors in the game.", new Object[0]), () -> db.minecraft.Vg());
        }
        YQ yQ6 = yQ2.b(LC.b("Dungeon Map", new Object[0]), gP.xw);
        this.mapSettings.a(yQ6, this);
        YQ yQ7 = yQ2.b(LC.b("Enchants", new Object[0]), gP.xx);
        yQ7.a(this.customEnchantColorSettings.D(this::refreshSettingsPage).toArray(new YN[0]));
        yQ7.a(this.a(aiO.ENCHANTS));
        yQ7.a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Replace Roman Numerals", new Object[0]), this.replaceRomanNumerals), new Zh(LC.b("Show Item Anvil Uses", new Object[0]), this.showAnvilUses), new Zh(LC.b("Hide Grey Enchants", new Object[0]), this.hideGreyEnchants), new Zh(LC.b("Organize Long Enchantment Lists", new Object[0]), this.organizeEnchantments)).b(this.a(aiO.ENCHANTS_OTHER))});
        YQ yQ8 = yQ2.b(LC.b("Events", new Object[0]), gP.xL);
        aBS aBS2 = db.getInstance().fr();
        yQ8.a(new alo(LC.b("Mythological Ritual", new Object[0]), "sba_events_mythrit", this::refreshSettingsPage).b(aBS2 == aBS.v1_8 || aBS2 == aBS.v1_12, new Zh(LC.b("Red Particles", new Object[0]), this.mythologicalRitualRedParticles)).b(new alo((YN)new Zh(LC.b("Show Waypoints", new Object[0]), LC.b("Will only show up when Diana is elected", new Object[0]), this.mythologicalRitualShowWaypoints, this.refreshSettings), "sba_events_mythritwp", this::refreshSettingsPage).b(this.mythologicalRitualShowWaypoints.isTrue(), new Zh(LC.b("Sync Inquisitor Waypoints Through BLC Party", new Object[0]), this.locationShareShareInquisitors, this.refreshSettings)).b(this.mythologicalRitualShowWaypoints.isTrue() && this.locationShareShareInquisitors.isTrue(), new Zh(LC.b("Alert When An Inquisitor Is Synced Through BLC Party", new Object[0]), this.locationShareAlertOnInquis)), new Zh(LC.b("Show Guess", new Object[0]), this.mythologicalRitualShowGuess, this.refreshSettings)).b(this.mythologicalRitualShowGuess.isTrue(), new Zp("Warp To Nearest Warp To Guess", this.mythologicalRitualGuessWarp)).b(new Zh(LC.b("Announce Mythos Loot", new Object[0]), this.mythologicalRitualAnnounceMythosLoot), new Zh(LC.b("Show Burrow In Chat", new Object[0]), LC.b("Will only show up when Diana is elected", new Object[0]), this.mythologicalRitualShowBurrowInChat), new Zh(LC.b("Ping Nearby Particles", new Object[0]), LC.b("Will only show up when Diana is elected", new Object[0]), this.mythologicalRitualPingNearbyParticles), new Zh(LC.b("Show Gaia Construct's Shield", new Object[0]), this.mythologicalRitualGiaShield), new Zl(LC.b("Sound Volume", new Object[0]), (iq2, f2) -> this.mythologicalRitualSoundVolume.setValue(f2 - 20.0f), this.mythologicalRitualSoundVolume.floatValue() + 20.0f, 1.0f, 50.0f, 1.0f)), new alo(LC.b("Jerry Mayor", new Object[0]), "sba_events_jerry", this::refreshSettingsPage).b(new Zh(LC.b("Jerry Spawn Alert", new Object[0]), this.jerrySpawnAlert), new Zh(LC.b("Jerry Spawn Tracker", new Object[0]), LC.b("Will only show up when Jerry is elected", new Object[0]), this.jerrySpawnTracker), new Zh(LC.b("Jerry Spawn Cooldown", new Object[0]), LC.b("Will only show up when Jerry is elected", new Object[0]), this.jerrySpawnCooldown))).a(this.a(aiO.EVENTS)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zh(LC.b("Show Best Chocolate Factory Upgrade", new Object[0]), LC.b("Shows a green highlight on the most optimal Chocolate Factory upgrade in the menu", new Object[0]), this.showChocolateUpgradeHighlight)}).b(this.a(aiO.EVENTS_OTHER))});
        YQ yQ9 = yQ2.b(LC.b("Fairy Souls", new Object[0]), gP.xz);
        alo alo4 = new alo((YN)new Zh(LC.b("Fairy Soul Waypoints", new Object[0]), this.findFairySouls, this.refreshSettings), "sba_fairysouls_wp", this::refreshSettingsPage).b(this.findFairySouls.isTrue(), new Zh(LC.b("Render Waypoint Beam", new Object[0]), this.renderFairySoulBeam), new Zj(LC.b("Waypoint Color", new Object[0]), this.fairySoulWaypointColor).aoK(), new Zp(LC.b("Toggle Waypoints Keybind", new Object[0]), this.fairySoulWaypointKeybinding)).b(this.findFairySouls.isTrue(), LC.b("Reset Obtained Fairy Souls", new Object[0]), () -> {
            qk qk2 = new qk(LC.b("Reset Fairy Souls", new Object[0]), LC.b("Are you sure you want to reset all your obtained fairy soul waypoints for the profile {0}?", bhA.getProfileName()), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
                if (!bl2.booleanValue()) {
                    return;
                }
                this.fairySoulWaypoints.aTP();
                this.fairySoulWaypoints.save();
            });
            db.getInstance().fI().a((yM)qk2, true);
        });
        yQ9.a((YN<?, ?>)alo4);
        for (asw object32 : this.fairySoulWaypoints.aTQ().keySet()) {
            object2 = () -> {
                this.fairySoulWaypoints.e(object32);
                this.fairySoulWaypoints.save();
                this.refreshSettingsPage();
            };
            alo4.c(LC.b("Reset Obtained Fairy Souls in {0}", object32.getScoreboardName()), (At.a)object2);
        }
        YQ yQ10 = yQ2.b(LC.b("Fishing", new Object[0]), gP.xA);
        yQ10.a(new alo((YN)new Zh(LC.b("Fishing Utilities", new Object[0]), this.fishingUtilitiesDisplay.aUe(), this.refreshSettings), "sba_fishing_utils", this::refreshSettingsPage).b(this.fishingUtilitiesDisplay.aUe().isTrue(), new Zs(LC.b("Background", new Object[0]), this.fishingUtilitiesDisplay.getGraphicModeSettings().jg()), new Zs(LC.b("Border", new Object[0]), this.fishingUtilitiesDisplay.getGraphicModeSettings().jh())), new alo((YN)new Zh(LC.b("Bait List", new Object[0]), this.enableBaitList, mutableBoolean -> {
            this.refreshSettingsPage();
            if (this.enableBaitList.isTrue()) {
                bhw.aEo();
            }
        }), "sba_fishing_baitlist", this::refreshSettingsPage).b(this.enableBaitList.isTrue(), new Zj(LC.b("Color", new Object[0]), this.baitListColor)), new alo((YN)new Zh(LC.b("Show Expertise Kills", new Object[0]), this.showExpertiseKills, this.refreshSettings), "sba_fishing_expertisekc", this::refreshSettingsPage).b(this.showExpertiseKills.isTrue(), new Zi(LC.b("Show Expertise Kills - Color", new Object[0]), this.showExpertiseKillsColor, wY2 -> {
            this.showExpertiseKillsColor = wY2;
        })), new alo((YN)new Zh(LC.b("Enable Fish Tracker", new Object[0]), LC.b("Attempts to track the fish movement and notify you when a fish is on your hook.", new Object[0]), this.enableFishTracker, this.refreshSettings), "sba_fishing_tracker", this::refreshSettingsPage).b(this.enableFishTracker.isTrue(), new Zh(LC.b("Play Sounds", new Object[0]), this.playFishNotificationSound), new Ze<net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b>(LC.b("Marker Type", new Object[0]), this.fishTrackerMarker, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.values(), b2 -> {
            this.fishTrackerMarker = b2;
        }, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b::getName)), new alo((YN)new Zh(LC.b("Hide Players Near Fishing Bobber", new Object[0]), this.hidePlayersNearFishingBob, this.refreshSettings).ff("hidePlayersNearFishingBob"), "sba_fishing_hidenearbob", this::refreshSettingsPage).b(this.hidePlayersNearFishingBob.isTrue(), new YN[]{new Zl(LC.b("Hide Players Near Fishing Bobber Radius", new Object[0]), this.hidePlayersNearFishingBobRadius, 1.0f, 10.0f, 1.0f).ff("hidePlayersNearFishingBobRadius")}), new alo((YN)new Zh(LC.b("Rod Cast Timer", new Object[0]), this.enableFishBobTimer, this.refreshSettings).ff("enableFishBobTimer"), "sba_fishing_bobtimer", this::refreshSettingsPage).b(this.enableFishBobTimer.isTrue(), new Zj(LC.b("Timer Color", new Object[0]), this.fishBobTimerTextColor), new Zh(LC.b("Show Timer On Bob", new Object[0]), this.showFishBobTimerOnBob), new alo((YN)new Zh(LC.b("Show Timer HUD", new Object[0]), this.showFishBobTimerHUD, this.refreshSettings), "sba_fishing_bobtimerhud", this::refreshSettingsPage).b(this.showFishBobTimerHUD.isTrue(), new Zh(LC.b("Show HUD prefix", new Object[0]), this.showFishBobTimerHudPrefix, mutableBoolean -> this.refreshSettingsPage())).b(this.showFishBobTimerHUD.isTrue() && this.showFishBobTimerHudPrefix.isTrue(), new Zj(LC.b("HUD Prefix Color", new Object[0]), this.fishBobPrefixColor)).b(this.showFishBobTimerHUD.isTrue(), new Zj(LC.b("HUD Background Color", new Object[0]), this.fishingRodCastTimer.getGraphicModeSettings().jg()).eA(true), new Zj(LC.b("HUD Border Color", new Object[0]), this.fishingRodCastTimer.getGraphicModeSettings().jh()).eA(true))), new alo((YN)new Zh(LC.b("Chum Bucket Hider", new Object[0]), this.enableChumBucketHider, this.refreshSettings).ff("enableChumBucketHider"), "sba_fishing_chumbucket", this::refreshSettingsPage).b(this.enableChumBucketHider.isTrue(), new YN[]{new Zh(LC.b("Hide Only Chum Bucket Text", new Object[0]), this.enableChumBucketHiderShowBucket).ff("enableChumBucketHiderShowBucket"), new Zh(LC.b("Show Chum Bucket When Looking At It", new Object[0]), this.enableChumBucketHiderShowWhenLooking).ff("enableChumBucketHiderShowBucket")})).a(this.a(aiO.FISHING)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Fishing Sound Indicator", new Object[0]), this.fishingSoundIndicator), new Zh(LC.b("Legendary Sea Creature Warning", new Object[0]), this.legendarySeaCreatureWarning), new Zh(LC.b("Hide Fishing Rods", new Object[0]), LC.b("Hide other players' fishing bobbers and lines when you are fishing", new Object[0]), this.hideFishingRods)).b(this.a(aiO.FISHING_OTHER))});
        YQ yQ11 = yQ2.b(LC.b("HUD", new Object[0]), gP.xB);
        yQ11.a(this.a(aiO.HUD_START));
        yQ11.a(new alo((YN)new Zh(LC.b("Fancy Warp Menu", new Object[0]), this.fancyWarpMenu, this.refreshSettingsPageCallback()), "sba_hud_fancywarp", this::refreshSettingsPage).b(this.fancyWarpMenu.isTrue(), new Zh(LC.b("Fancy Warp Menu - Warp Twice", new Object[0]), this.fancyWarpMenuDoubleWarp)), new alo((YN)new Zh(LC.b("Dark Auction Timer", new Object[0]), this.showDarkAuctionTimer, this.refreshSettingsPageCallback()), "sba_hud_darkauction", this::refreshSettingsPage).b(this.showDarkAuctionTimer.isTrue(), new Zh(LC.b("Dark Auction Timer in Other Games", new Object[0]), this.showDarkAuctionTimerInOtherGames), new Zj(LC.b("Dark Auction Timer - Color", new Object[0]), this.darkAuctionTimerColor)), new alo((YN)new Zh(LC.b("Farming Contest Timer", new Object[0]), this.showJacobContestTimer, this.refreshSettingsPageCallback()), "sba_hud_farmingcontest", this::refreshSettingsPage).b(this.showJacobContestTimer.isTrue(), new Zh(LC.b("Jacob's Farming Contest Timer in Other Games", new Object[0]), this.showJacobContestTimerInOtherGames), new Zj(LC.b("Jacob's Farming Contest - Color", new Object[0]), this.jacobsContestTimerColor)), new alo(LC.b("Status Bars", new Object[0]), "sba_hud_bars", this::refreshSettingsPage).b(new Zh(LC.b("Hide Food & Armor Bar", new Object[0]), this.hideFoodAndArmorBars), new Zh(LC.b("Hide Vanilla Health Bar", new Object[0]), this.hideVanillaHealthBar), new alo((YN)new Zh(LC.b("Mana Bar", new Object[0]), this.showManaBar, this.refreshSettingsPageCallback()), "sba_hud_bars_mana", this::refreshSettingsPage).b(this.showManaBar.isTrue(), new Zi(LC.b("Bar Color", new Object[0]), this.manaBarColor, wY2 -> {
            this.manaBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Mana Number", new Object[0]), this.showManaText, this.refreshSettingsPageCallback()), "sba_hud_bars_mananumber", this::refreshSettingsPage).b(this.showManaText.isTrue(), new Zi(LC.b("Number Color", new Object[0]), this.manaTextBarColor, wY2 -> {
            this.manaTextBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Health Bar", new Object[0]), this.showHealthBar, this.refreshSettingsPageCallback()), "sba_hud_bars_health", this::refreshSettingsPage).b(this.showHealthBar.isTrue(), new Zi(LC.b("Bar Color", new Object[0]), this.healthBarColor, wY2 -> {
            this.healthBarColor = wY2;
        }), new Zh(LC.b("Change Health Bar Color for Wither & Poison", new Object[0]), this.changeBarColorForPotions), new Zh(LC.b("Change Health Bar Color for Absorption", new Object[0]), this.changeBarColorForAbsorption)), new alo((YN)new Zh(LC.b("Health Number", new Object[0]), this.showHealthText, this.refreshSettingsPageCallback()), "sba_hud_bars_healthnumber", this::refreshSettingsPage).b(this.showHealthText.isTrue(), new Zi(LC.b("Number Color", new Object[0]), this.healthTextBarColor, wY2 -> {
            this.healthTextBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Defence Number", new Object[0]), this.showDefenceText, this.refreshSettingsPageCallback()), "sba_hud_bars_defence", this::refreshSettingsPage).b(this.showDefenceText.isTrue(), new Zi(LC.b("Number Color", new Object[0]), this.defenceTextBarColor, wY2 -> {
            this.defenceTextBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Defence Percentage", new Object[0]), this.showDefencePercentage, this.refreshSettingsPageCallback()), "sba_hud_bars_defencepct", this::refreshSettingsPage).b(this.showDefencePercentage.isTrue(), new Zi(LC.b("Percentage Color", new Object[0]), this.defencePercentageBarColor, wY2 -> {
            this.defencePercentageBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Show Health Updates", new Object[0]), this.showHealthUpdates, this.refreshSettingsPageCallback()), "sba_hud_bars_healthupdate", this::refreshSettingsPage).b(this.showHealthUpdates.isTrue(), new Zi(LC.b("Health Update Color", new Object[0]), this.healthUpdatesBarColor, wY2 -> {
            this.healthUpdatesBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Speed Percentage", new Object[0]), this.showSpeedPercentage, this.refreshSettingsPageCallback()), "sba_hud_bars_speed", this::refreshSettingsPage).b(this.showSpeedPercentage.isTrue(), new Zi(LC.b("Percentage Color", new Object[0]), this.speedPercentageBarColor, wY2 -> {
            this.speedPercentageBarColor = wY2;
        }))), new alo((YN)new Zh(LC.b("Booster Cookie Timer", new Object[0]), this.showBoosterCookieTimer, this.refreshSettingsPageCallback()), "sba_hud_boostercookie", this::refreshSettingsPage).b(this.showBoosterCookieTimer.isTrue(), new Zh(LC.b("Booster Cookie Timer - Minimal Time", new Object[0]), this.boosterCookieTimeLimit, this.refreshSettingsPageCallback())).b(this.showBoosterCookieTimer.isTrue() && this.boosterCookieTimeLimit.isTrue(), new Zl(LC.b("Booster Cookie Timer - Hours Left To Show Timer", new Object[0]), (iq2, f2) -> this.hoursLeftToShowCookieTimer.setValue((int)f2), this.hoursLeftToShowCookieTimer.floatValue(), 1.0f, 336.0f, 1.0f)).b(this.showBoosterCookieTimer.isTrue(), new Zj(LC.b("Booster Cookie Timer - Color", new Object[0]), this.boosterCookieTimerColor)), new alo((YN)new Zh(LC.b("Pet Display", new Object[0]), this.enablePetDisplay, mutableBoolean -> this.refreshSettingsPage()), "sba_hud_petdisplay", this::refreshSettingsPage).b(this.enablePetDisplay.isTrue(), new Ze<aa.a>(LC.b("Pet Display Type", new Object[0]), this.petDisplayType, aa.a.values(), a2 -> {
            this.petDisplayType = a2;
        }, aa.a::getDisplayName)), new alo((YN)new Zh(LC.b("Show Power Orb Status", new Object[0]), this.showPowerOrbStatus, this.refreshSettings), "sba_hud_powerorb", this::refreshSettingsPage).b(this.showPowerOrbStatus.isTrue(), new Zh(LC.b("Detailed Mode", new Object[0]), this.powerOrbDetailedMode)), new alo(LC.b("Builders Wand / Ruler", new Object[0]), "sba_hud_wandruler", this::refreshSettingsPage).b(new alo((YN)new Zh(LC.b("Builders Wand Overlay", new Object[0]), this.showBuildersWandOverlay), "sba_hud_builderwand", this::refreshSettingsPage).b(this.showBuildersWandOverlay.isTrue(), new Zj(LC.b("Overlay Color", new Object[0]), this.showBuildersWandOverlayColor)), new alo((YN)new Zh(LC.b("Ruler Overlay", new Object[0]), this.showBuildersRulerOverlay), "sba_hud_builderruler", this::refreshSettingsPage).b(this.showBuildersRulerOverlay.isTrue(), new YN[]{new Zj(LC.b("Build Color", new Object[0]), this.showBuildersRulerOverlayColor).ff("showBuildersRulerOverlayColor"), new Zj(LC.b("Remove Color", new Object[0]), this.showBuildersRulerOverlayRemoveColor).ff("showBuildersRulerOverlayRemoveColor")})), new alo((YN)new Zh(LC.b("Wither Impact Timer", new Object[0]), this.showWitherImpactTimer, this.refreshSettings), "sba_hud_witherimpact", this::refreshSettingsPage).b(this.showWitherImpactTimer.isTrue(), new Ze<aH.a>(LC.b("Timer Display Mode", new Object[0]), this.witherImpactDisplayMode, aH.a.values(), a2 -> {
            if (this.witherImpactDisplayMode != a2) {
                this.witherImpactDisplayMode = a2;
            }
        }), new Zh(LC.b("Hide When Ready", new Object[0]), this.witherImpactHideWhenReady), new Zh(LC.b("Show 1 Decimal Place", new Object[0]), this.witherImpact1Dp)), new alo((YN)new Zh(LC.b("Prehistoric Egg Blocks Walked", new Object[0]), this.showPrehistoricEggSteps, this.refreshSettingsPageCallback()), "sba_hud_preheggs", this::refreshSettingsPage).b(this.showPrehistoricEggSteps.isTrue(), new Zh(LC.b("Rarity Color", new Object[0]), this.prehistoricDynamicColor), new Zj(LC.b("Color", new Object[0]), this.prehistoricTextColor)), new alo((YN)new Zh(LC.b("Bingo Helper", new Object[0]), this.bingoHelper, mutableBoolean -> {
            this.refreshSettings.update((MutableBoolean)mutableBoolean);
            this.bingoMod.aVz();
        }), "sba_hud_bingohelper", this::refreshSettingsPage).b(this.bingoHelper.isTrue(), new Zh(LC.b("Show Only In Bingo Profile", new Object[0]), this.bingoHelperShowOnlyInBingo)), new alo((YN)new Zh(LC.b("Fallen Star Cult Meeting Timer", new Object[0]), this.showFallenStarTimer, this.refreshSettingsPageCallback()), "sba_hud_fallenstar", this::refreshSettingsPage).b(this.showFallenStarTimer.isTrue(), new Zh(LC.b("Show Timer In Other Games", new Object[0]), this.showFallenStarTimerInOtherGames), new Zj(LC.b("Timer Color", new Object[0]), this.showFallenStarTimerColor)), new alo((YN)new Zh(LC.b("Potion Overlay", new Object[0]), this.showPotionOverlay, this.refreshSettingsPageCallback()), "sba_hud_potionoverlay", this::refreshSettingsPage).b(this.showPotionOverlay.isTrue(), new Zh(LC.b("Show Background", new Object[0]), this.showPotionOverlayBackground), new Zh(LC.b("Show As Roman Numerals", new Object[0]), this.potionOverlayRomanNumerals), new Zh(LC.b("Show Disabled Potions", new Object[0]), this.potionOverlayShowDisabled)), new alo((YN)new Zh(LC.b("Show Current Lobby Day", new Object[0]), this.enableLobbyDay, this.refreshSettingsPageCallback()), "sba_hud_lobby_day", this::refreshSettingsPage).b(this.enableLobbyDay.isTrue(), new Zh(LC.b("Show Current Lobby Day ONLY when under day 30", new Object[0]), this.lobbyDay.showLobbyDayUnder30)), new alo((YN)new Zh(LC.b("Essence HUD Element", new Object[0]), this.showEssenceHud, this.refreshSettings), "sba_hud_essence", this::refreshSettingsPage).b(this.showEssenceHud.isTrue(), new Zj(LC.b("Text Color", new Object[0]), this.showEssenceHudColor), new Zh(LC.b("Show Essence Based On Island", new Object[0]), this.essenceHudIslandSpecific, this.refreshSettings)).b(this.showEssenceHud.isTrue() && this.essenceHudIslandSpecific.isFalse(), new Zh(LC.b("Show Wither Essence", new Object[0]), this.showWitherEssenceInHud), new Zh(LC.b("Show Spider Essence", new Object[0]), this.showSpiderEssenceInHud), new Zh(LC.b("Show Undead Essence", new Object[0]), this.showUndeadEssenceInHud), new Zh(LC.b("Show Dragon Essence", new Object[0]), this.showDragonEssenceInHud), new Zh(LC.b("Show Gold Essence", new Object[0]), this.showGoldEssenceInHud), new Zh(LC.b("Show Diamond Essence", new Object[0]), this.showDiamondEssenceInHud), new Zh(LC.b("Show Ice Essence", new Object[0]), this.showIceEssenceInHud), new Zh(LC.b("Show Crimson Essence", new Object[0]), this.showCrimsonEssenceInHud))).a(this.a(aiO.HUD)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Badlion Font", new Object[0]), this.fancyFont), new Zh(LC.b("Warning When Potions About To End", new Object[0]), this.warningWhenPotionsEnding), new Zh(LC.b("Legion Player Counter", new Object[0]), this.showLegionCounter), new Zh(LC.b("Item Pickup Log", new Object[0]), this.itemPickupLog), new Zh(LC.b("Show Ticker Charges", new Object[0]), this.showTickerChargesDisplay), new Zh(LC.b("Rock Pet Counter", new Object[0]), this.showRockPetCounter), new Zh(LC.b("Dolphin Pet Counter", new Object[0]), this.showDolphinPetCounter), new Zh(LC.b("Hide Pet Health Bar", new Object[0]), this.hidePetHealthBar)).b(this.a(aiO.HUD_OTHER))});
        object2 = yQ2.b(LC.b("Items / Inventory", new Object[0]), gP.xC);
        ((YQ)object2).a(new alo((YN)new Zh(LC.b("Item Search", new Object[0]), LC.b("Searches for items by name {0}lore: Searches items by lore", "\n"), this.guiSearch, this.refreshSettingsPageCallback()).ff("guiSearch"), "sba_itemsinv_itemsearch", this::refreshSettingsPage).b(this.guiSearch.isTrue(), ((Zj)new Zj(LC.b("Highlight Color", new Object[0]), this.guiSearchColor).ff("guiSearchColor")).aoK()), new alo((YN)new Zh(LC.b("Backpack Preview", new Object[0]), LC.b("Shows the contents in your backpacks.", new Object[0]), this.showBackpackPreview, this.refreshSettingsPageCallback()), "sba_itemsinv_backpackprev", this::refreshSettingsPage).b(this.showBackpackPreview.isTrue(), new Zh(LC.b("Show Only By Pressing Shift", new Object[0]), this.showBackpackPreviewShift)), new alo((YN)new Zh(LC.b("Item Rarity Showcase", new Object[0]), this.itemRarityShowcase, this.refreshSettingsPageCallback()), "sba_itemsinv_itemrarity", this::refreshSettingsPage).b(this.itemRarityShowcase.isTrue(), new Zh(LC.b("Rounded Edges", new Object[0]), this.itemRarityShowcaseRounded)), new alo((YN)new Zh(LC.b("Hotbar Drop Confirmation", new Object[0]), this.dropConfirmation, this.refreshSettingsPageCallback()), "sba_itemsinv_dropconfirm", this::refreshSettingsPage).b(this.dropConfirmation.isTrue(), new Zh(LC.b("Activate In Other Games", new Object[0]), this.dropConfirmationInOtherGames)), new alo((YN)new Zh(LC.b("Inventory Slot Locking", new Object[0]), this.lockInventorySlots, this.refreshSettingsPageCallback()), "sba_itemsinv_slotlock", this::refreshSettingsPage).b(this.lockInventorySlots.isTrue(), new Zp(LC.b("Locking Keybind", new Object[0]), this.lockInventorySlotKeybinding)), new alo((YN)new Zh(LC.b("Inventory Slot Binding", new Object[0]), this.bindInventorySlots, this.refreshSettings), "sba_itemsinv_slotbind", this::refreshSettingsPage).b(this.bindInventorySlots.isTrue(), new Zp(LC.b("Binding Keybind (held)", new Object[0]), this.bindInventorySlotKeybinding)), new alo((YN)new Zh(LC.b("Show Item Base Stat Boost", new Object[0]), this.showBaseStatBoost, this.refreshSettings), "sba_itemsinv_basestatboost", this::refreshSettingsPage).b(this.showBaseStatBoost.isTrue(), new Zi(LC.b("Color", new Object[0]), this.showBaseStatBoostColor, wY2 -> {
            this.showBaseStatBoostColor = wY2;
        }), new Zh(LC.b("Color Base Stat Boost By Rarity", new Object[0]), this.showBaseStatBoostColorByRarity)), new alo((YN)new Zh(LC.b("Show If Item Is Recombobulated", new Object[0]), this.showRarityUpgraded, this.refreshSettingsPageCallback()), "sba_itemsinv_recombob", this::refreshSettingsPage).b(this.showRarityUpgraded.isTrue(), new Zi(LC.b("Color", new Object[0]), this.showRarityUpgradedColor, wY2 -> {
            this.showRarityUpgradedColor = wY2;
        })), new alo(LC.b("Gemstone / Power Scroll Buffs", new Object[0]), "sba_itemsinv_gemscrollbuff", this::refreshSettingsPage).b(new Zh(LC.b("Show Gemstone Buffs", new Object[0]), this.showGemstoneBuffs, this.refreshSettings), new Zh(LC.b("Show Power Scroll Buffs", new Object[0]), this.showPowerScrollBuffs, this.refreshSettings)), new alo((YN)new Zh(LC.b("Ability Cooldown Timer", new Object[0]), this.showAbilityCooldownTimer, this.refreshSettings), "sba_itemsinv_abilitycooldown", this::refreshSettingsPage).b(this.showAbilityCooldownTimer.isTrue(), new Zh(LC.b("Show Item", new Object[0]), this.abilityCooldownItem), new alo((YN)new Zh(LC.b("Dynamic Color", new Object[0]), this.abilityCooldownDynamicColor, this.refreshSettings), "sba_itemsinv_abilitycooldown_dynamic_color", this::refreshSettingsPage).b(this.abilityCooldownDynamicColor.isFalse(), new Zj(LC.b("Static Timer Color", new Object[0]), this.abilityCooldownColor)), new Zs(LC.b("Background", new Object[0]), this.abilityCooldownTimer.getGraphicModeSettings().jg()), new Zs(LC.b("Border", new Object[0]), this.abilityCooldownTimer.getGraphicModeSettings().jh()), new Zh(LC.b("Hide Cooldown Messages", new Object[0]), this.hideCooldownMessages)), new alo((YN)new Zh(LC.b("Items/Recipe UI", new Object[0]), this.enableItemsUi), "sba_itemsinv_itemsrecipeui", this::refreshSettingsPage).b(this.enableItemsUi.isTrue(), new Zp(LC.b("Toggle Keybind", new Object[0]), this.itemsAndRecipeUiKeybinding), new Ze<nJ>(LC.b("Display Type", new Object[0]), this.itemUiDisplayType, nJ.values(), nJ2 -> {
            if (this.itemUiDisplayType != nJ2) {
                this.itemUiDisplayType = nJ2;
            }
        }, nJ::getName), new Zh(LC.b("Render Item Cosmetics", new Object[0]), this.itemsUiDisplayCosmetics)), new alo((YN)new Zh(LC.b("Etherwarp Overlay", new Object[0]), this.showEtherwarpOverlay, this.refreshSettingsPageCallback()), "sba_itemsinv_etherwarp", this::refreshSettingsPage).b(this.showEtherwarpOverlay.isTrue(), new Zj(LC.b("Allowed Color", new Object[0]), this.etherwarpOverlayAllowed), new Zj(LC.b("Denied Color", new Object[0]), this.etherwarpOverlayDenied)), new alo((YN)new Zh(LC.b("Gyrokinetic Wand Overlay", new Object[0]), this.showGyroOverlay, this.refreshSettingsPageCallback()), "sba_itemsinv_gyrokinwand", this::refreshSettingsPage).b(this.showGyroOverlay.isTrue(), new Zj(LC.b("Overlay Color", new Object[0]), this.gyroOverlayColor)), new alo((YN)new Zh(LC.b("Inventory Buttons", new Object[0]), this.inventoryButtonsEnabled, this.refreshSettingsPageCallback()), "sba_itemsinv_buttons", this::refreshSettingsPage).b(this.inventoryButtonsEnabled.isTrue(), LC.b("Edit Inventory Buttons", new Object[0]), () -> db.getInstance().fI().d(new P(true), true)), new alo((YN)new Zh(LC.b("Chest Value", new Object[0]), LC.b("Shows how much all items are worth in the open chest", new Object[0]), this.enableChestWorth, this.refreshSettings), "sba_itemsinv_chestvalue", this::refreshSettingsPage).b(this.enableChestWorth.isTrue(), new Ze<aro.b>(LC.b("Show Value In What Gui's", new Object[0]), this.enableChestWorthWhere, aro.b.values(), b2 -> {
            this.enableChestWorthWhere = b2;
        }, aro.b::getText))).a(this.a(aiO.ITEMS_INVENTORY)).a(new alo((YN)new Zh(LC.b("Show Item TimeStamp", new Object[0]), this.showItemTimestamp, this.refreshSettings), "sba_item_timestamp", this::refreshSettingsPage).b(this.showItemTimestamp.isTrue(), new Zp(LC.b("Show Item Age", new Object[0]), this.showItemAgeKeybind)), new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zh(LC.b("Storage Overlay", new Object[0]), LC.b("Custom overlay for the storage menu", new Object[0]), this.customStorageOverlay).ff("customStorageOverlay"), new Zh(LC.b("Make Backpack Inventories Colored", new Object[0]), this.makeBackpackInventoriesColored), new Zh(LC.b("Show Personal Compactor Preview", new Object[0]), this.showPersonalCompactorPreview), new Zh(LC.b("Don't Reset Cursor Between Inventories", new Object[0]), this.dontResetCursorInventory), new Zh(LC.b("Choose Crafting Patterns", new Object[0]), this.craftingPatterns), new Zh(LC.b("Enhanced Minion Menu", new Object[0]), this.enhancedMinionMenu), new Zh(LC.b("Cake Bag Preview", new Object[0]), this.cakeBagPreview), new Zh(LC.b("Share Item Info In Chat", new Object[0]), LC.b("Allows you to type [item] in chat, and other users on BLC can hover over this message to view the name & lore of your currently held item.", new Object[0]), this.shareItemInfo), new Zh(LC.b("Block Zapper / Builders Ruler Fatigue Timer", new Object[0]), LC.b("When its fatigued just go to hub then wait for it to no longer be!", new Object[0]), this.blockZapperBuilderRulerTimer)}).b(db.getInstance().fr() == aBS.v1_8, new Zh(LC.b("Prevent Selling/Dropping Rare Items", new Object[0]), this.preventDropSellRareItems), new Zh(LC.b("Show Glowing Items On Island", new Object[0]), this.showGlowingItemsOnIsland), new Zh(LC.b("Glowing Dropped Items", new Object[0]), this.glowingDroppedItems, mutableBoolean -> {
            this.glowingDroppedItems.setValue(mutableBoolean.getValue());
            if (mutableBoolean.getValue().booleanValue() && WF.aic()) {
                qk qk2 = new qk(LC.b("Fast Render Notice", new Object[0]), LC.b("This feature does not work with fast render enabled.{0}In order to use this feature, disable fast render by going to Options > Video Settings > Performance.", "\n\n"), LC.b("Okay", new Object[0]), null, null);
                db.getInstance().fI().a((yM)qk2, true);
            }
        })).b(this.a(aiO.ITEMS_INVENTORY_OTHER)));
        YQ yQ12 = yQ2.b(LC.b("Mining", new Object[0]), gP.xD);
        yQ12.a(new alo((YN)new Zh(LC.b("Crystal Hollows Mouse Lock", new Object[0]), LC.b("Locks your in-game mouse so that it does not move anymore to make tunnel mining easier in the Crystal Hollows.", new Object[0]), this.mouseLockScatha, this.refreshSettings), "sba_mining_mouse_lock", this::refreshSettingsPage).b(this.mouseLockScatha.isTrue(), new Zp(LC.b("Toggle Mouse Lock", new Object[0]), this.toggleMouseLockKeybind), new Zs(LC.b("Mouse Lock Warning Text", new Object[0]), LC.b("Shows a warning if you have mouse lock enabled. This can be moved & resized just like other mods.", new Object[0]), this.mouseLockWarningColor)), new alo((YN)new Zh(LC.b("Mining Islands Scoreboard", new Object[0]), this.dwarvenMinesScoreboard.aXV(), this.refreshSettingsPageCallback()), "sba_mining_dwarvenMinesScoreboard", this::refreshSettingsPage).b(this.dwarvenMinesScoreboard.aXV().isTrue(), new Ze<DwarvenMinesScoreboard.DrillDisplayMode>(LC.b("Drill Fuel Display", new Object[0]), this.dwarvenMinesScoreboard.aXW(), DwarvenMinesScoreboard.DrillDisplayMode.values(), drillDisplayMode -> {
            if (this.aDb().aXW() != drillDisplayMode) {
                this.aDb().b((DwarvenMinesScoreboard.DrillDisplayMode)((Object)((Object)drillDisplayMode)));
            }
        }, DwarvenMinesScoreboard.DrillDisplayMode::getName), new Ze<DwarvenMinesScoreboard.ProgressDisplayType>(LC.b("Commission Progress Display", new Object[0]), this.dwarvenMinesScoreboard.aXX(), DwarvenMinesScoreboard.ProgressDisplayType.values(), progressDisplayType -> {
            if (this.aDb().aXX() != progressDisplayType) {
                this.aDb().b((DwarvenMinesScoreboard.ProgressDisplayType)((Object)((Object)progressDisplayType)));
            }
        }, DwarvenMinesScoreboard.ProgressDisplayType::getName), new Zs(LC.b("Background", new Object[0]), this.dwarvenMinesScoreboard.getGraphicModeSettings().jg()), new Zs(LC.b("Border", new Object[0]), this.dwarvenMinesScoreboard.getGraphicModeSettings().jh()), new Zh(LC.b("Show Commissions", new Object[0]), this.dwarvenMinesScoreboard.showCommissions), new Zh(LC.b("Show Drill", new Object[0]), this.dwarvenMinesScoreboard.showDrill), new Zh(LC.b("Show Forges", new Object[0]), this.dwarvenMinesScoreboard.showForges), new Zh(LC.b("Show Event", new Object[0]), this.dwarvenMinesScoreboard.showEvent), new Zh(LC.b("Show Powders", new Object[0]), this.dwarvenMinesScoreboard.showPowders)), new alo((YN)new Zh(LC.b("Minion Buff Crystal Radius Showcase", new Object[0]), this.radiusShowcase, this.refreshSettingsPageCallback()), "sba_mining_radiusShowcase", this::refreshSettingsPage).b(this.radiusShowcase.isTrue(), new Zj(LC.b("Color", new Object[0]), this.radiusShowcaseColor).aoK()), new alo(LC.b("Waypoints", new Object[0]), "sba_mining_waypoints", this::refreshSettingsPage).b(new Zh(LC.b("Dwarven Mines", new Object[0]), this.showDwarvenMinesWaypoints, this.refreshSettings), new alo((YN)new Zh(LC.b("Crystal Hollows", new Object[0]), this.showCrystalHollowsWaypoints, this.refreshSettings), "sba_mining_waypoints_ch", this::refreshSettingsPage).b(this.showCrystalHollowsWaypoints.isTrue(), new Zh(LC.b("Add Waypoints Automatically", new Object[0]), this.automaticallyAddWaypoints), new Zh(LC.b("Show Waypoints On Map", new Object[0]), this.showCrystalHollowsWaypointOnMap), new alo((YN)new Zh(LC.b("Gemstone Waypoints", new Object[0]), this.enableGemstoneWaypoints, this.refreshSettings), "sba_mining_waypoints_chgems", this::refreshSettingsPage).b(this.enableGemstoneWaypoints.isTrue(), new Zj(LC.b("Waypoint Background Color", new Object[0]), this.gemstonesWaypointBackground), new Zj(LC.b("Waypoint Text Color", new Object[0]), this.gemstonesWaypointText))), new alo(LC.b("Global Settings", new Object[0]), "sba_mining_waypoints_global", this::refreshSettingsPage).b(this.showCrystalHollowsWaypoints.isTrue() || this.showDwarvenMinesWaypoints.isTrue(), new Zj(LC.b("Waypoint Background Color", new Object[0]), this.dwarvenMinesWaypointBackground), new Zj(LC.b("Waypoint Text Color", new Object[0]), this.dwarvenMinesWaypointText), new alo((YN)new Zh(LC.b("Dynamic Waypoint Color", new Object[0]), this.dwarvenMinesWaypointsDynamicColor, this.refreshSettingsPageCallback()), "sba_mining_waypoints_global_dynamiccolor", this::refreshSettingsPage).b(this.dwarvenMinesWaypointsDynamicColor.isFalse(), new Zj(LC.b("Waypoint Distance Color", new Object[0]), this.dwarvenMinesWaypointsDistanceColor)), new Zh(LC.b("Waypoint Focus On Aim", new Object[0]), this.dwarvenMinesWaypointsFocusOnAim), new Zp(LC.b("Waypoint Toggle Keybind", new Object[0]), this.dwarvenMinesWaypointToggle))), new alo((YN)new Zh(LC.b("Automaton Parts Showcase", new Object[0]), LC.b("Displays Automaton parts held in inventory after first interaction with {0} in the Precursor City", "Professor Robot"), this.showAutomatonParts, this.refreshSettings), "sba_mining_automaton", this::refreshSettingsPage).b(this.showAutomatonParts.isTrue(), new Zh(LC.b("Automaton Parts - Message When In Inventory", new Object[0]), this.showAutomatonPartsMessage)).b(this.showAutomatonParts.isTrue(), LC.b("Reset Automaton Data", new Object[0]), () -> {
            qk qk2 = new qk(LC.b("Reset Automaton Data", new Object[0]), LC.b("Are you sure you want to reset all your automaton parts data for the profile {0}?", bhA.getProfileName()), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
                if (!bl2.booleanValue()) {
                    return;
                }
                aoE.aRT().aRR().w(DwarvenMinesData.aOW());
            });
            db.getInstance().fI().a((yM)qk2, true);
        }), new alo((YN)new Zh(LC.b("Mining Duration Pass Showcase", new Object[0]), this.showMiningPass, this.refreshSettings), "sba_mining_durationpass", this::refreshSettingsPage).b(this.showMiningPass.isTrue(), new alo((YN)new Zh(LC.b("Dynamic Color", new Object[0]), this.dynamicMiningPassColor, this.refreshSettings), "sba_mining_durationpass", this::refreshSettingsPage).b(this.dynamicMiningPassColor.isFalse(), new Zj(LC.b("Mining Duration Pass - Color", new Object[0]), this.miningPassColor)), new Zh(LC.b("Digital Format", new Object[0]), this.digitalMiningPassFormat)), new alo(LC.b("Minimaps", new Object[0]), "sba_mining_minimaps", this::refreshSettingsPage).b(new Zh(LC.b("Crystal Hollows Map", new Object[0]), this.showCrystalHollowsMap), new alo((YN)new Zh(LC.b("Dwarven Mines Map", new Object[0]), this.showDwarvenMinesMap, this.refreshSettings), "sba_mining_minimaps_dwarf", this::refreshSettingsPage).b(this.showDwarvenMinesMap.isTrue(), new Zj(LC.b("Marker Color", new Object[0]), this.dwarvenMinesMapColor).aoK())), new alo(LC.b("Mines Of Divan", new Object[0]), "sba_mining_divan", this::refreshSettingsPage).b(new Zh(LC.b("Metal Detector Helper", new Object[0]), this.minesOfDivanMetalDetectorHelper), new Zh(LC.b("All Tools Alert", new Object[0]), this.minesOfDivanAllToolsAlert)), new alo((YN)new Zh(LC.b("Treasure Chest Helper", new Object[0]), this.showTreasureChestHelper, this.refreshSettings), "sba_mining_treasurechest", this::refreshSettingsPage).b(this.showTreasureChestHelper.isTrue(), new Zh(LC.b("Replace Particles", new Object[0]), this.treasureChestReplaceParticles)), new alo((YN)new Zh(LC.b("Pickonimbus Durability Display", new Object[0]), this.showPickonimbusDurability, this.refreshSettings), "sba_mining_pickonimbus", this::refreshSettingsPage).b(this.showPickonimbusDurability.isTrue(), new Zh(LC.b("Show Durability Bar", new Object[0]), this.showPickonimbusDurabilityBar), new Zh(LC.b("Show Display", new Object[0]), this.showPickonimbusDurabilityDisplay), new Zh(LC.b("Show Display Only When Held", new Object[0]), this.showPickonimbusDurabilityDisplayWhenHeld)), new alo(LC.b("Mining Trackers", new Object[0]), "sba_mining_trackers", this::refreshSettingsPage).b(new YN[]{new Zh(LC.b("Gemstone Mine Tracker", new Object[0]), this.trackGemstoneMine).ff("trackGemstoneMine"), new Zh(LC.b("Show Powder Mining Tracker", new Object[0]), this.showPowderMiningTracker), new alo((YN)new Zh(LC.b("Gemstone Mining Profit Display", new Object[0]), this.showGemstoneMiningProfit, this.refreshSettingsPageCallback()), "sba_mining_trackers_profit", this::refreshSettingsPage).b(this.showGemstoneMiningProfit.isTrue(), new Zh(LC.b("Use NPC Sell Price", new Object[0]), this.gemstoneMiningProfitUseNpcPrice), new Zi(LC.b("Key Color", new Object[0]), this.gemstoneMiningProfitKeyColor, wY2 -> {
            this.gemstoneMiningProfitKeyColor = wY2;
            this.gemstoneMiningProfit.aPb();
        }), new Zi(LC.b("Value Color", new Object[0]), this.gemstoneMiningProfitValueColor, wY2 -> {
            this.gemstoneMiningProfitValueColor = wY2;
            this.gemstoneMiningProfit.aPb();
        }))}), new alo((YN)new Zh(LC.b("Scatha Tracker", new Object[0]), this.showScathaCounterHud, this.refreshSettings), "sba_mining_scathas", this::refreshSettingsPage).b(this.showScathaCounterHud.isTrue(), new Zh(LC.b("Show Cooldown", new Object[0]), this.scathaCounterCooldown), new Zh(LC.b("Show Since Last Pet", new Object[0]), this.scathaCounterSinceLastPet), new Zh(LC.b("Show Since Last Scatha", new Object[0]), this.scathaCounterSinceLastScatha), new Zh(LC.b("Show Time Farming", new Object[0]), this.scathaCounterTimeFarming), new Zh(LC.b("Show Scatha Streak", new Object[0]), this.scathaCounterScathaStreak), new Zh(LC.b("Show Lobby Time & Progress To Wall", new Object[0]), this.scathaCounterTimeAndWall), new Zh(LC.b("Show Spawns Table", new Object[0]), this.scathaCounterSpawnsTable), new Zh(LC.b("Show Pet Drops", new Object[0]), this.scathaCounterPetsCounter))).a(this.a(aiO.MINING)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Only Mine Ores in the Deep Caverns", new Object[0]), this.onlyMineOresDeepCavern), new Zh(LC.b("Only Mine Valuables in the Nether", new Object[0]), this.onlyMineValuablesNether), new Zh(LC.b("Disable SkyblockAddons Mining Messages", new Object[0]), this.disableSBAMiningMessages), new Zh(LC.b("Sky Mall Buff Alert", new Object[0]), this.skyMallBuffWarning), new Zh(LC.b("Worm Spawn Warning", new Object[0]), this.wormSpawnWarning), new Zh(LC.b("Show Mining Boost Alert", new Object[0]), this.showMiningBoostAlert), new Zh(LC.b("Titanium Spawn Alert", new Object[0]), this.enableTitaniumAlert), new Zh(LC.b("Fossil Excavator Solver", new Object[0]), this.fossilExcavatorSolverEnabled), new Zh(LC.b("Glacial Mineshaft Corpse Waypoints", new Object[0]), this.glacialMineshaftCorpseLocations)).b(this.a(aiO.MINING_OTHER))});
        YQ yQ13 = yQ2.b(LC.b("Other", new Object[0]), gP.xE);
        yQ13.a("Skyblock Challenges", () -> db.getInstance().fI().l(nG.class));
        yQ13.a(new alo((YN)new Zh(LC.b("Small Players", new Object[0]), this.smallPlayersEnabled, this.refreshSettings), "sba_other_smallplayers", this::refreshSettingsPage).b(this.smallPlayersEnabled.isTrue(), new Zh(LC.b("Change Self Size", new Object[0]), this.smallPlayersSelfEnabled, this.refreshSettings)).b(this.smallPlayersEnabled.isTrue() && this.smallPlayersSelfEnabled.isTrue(), new Zl(LC.b("Self Size", new Object[0]), this.smallPlayersSelfScale, 0.1f, 1.0f, 0.1f)).b(this.smallPlayersEnabled.isTrue(), new Zh(LC.b("Change Others Size", new Object[0]), this.smallPlayersOthersEnabled, this.refreshSettings)).b(this.smallPlayersEnabled.isTrue() && this.smallPlayersOthersEnabled.isTrue(), new Zl(LC.b("Others Size", new Object[0]), this.smallPlayersOthersScale, 0.1f, 1.0f, 0.1f), new Zh(LC.b("Don't Make NPCs Small", new Object[0]), this.smallPlayersNoNpcs)), new alo((YN)new Zh(LC.b("Show Birch Park Rainmaker Timer", new Object[0]), this.showBirchParkRainmakerTimer, this.refreshSettings), "sba_other_rainmaker", this::refreshSettingsPage).b(this.showBirchParkRainmakerTimer.isTrue(), new Zj(LC.b("Show Birch Park Rainmaker Timer - Color", new Object[0]), this.birchParkRainmakerTimerColor)), new alo((YN)new Zh(LC.b("Combat Timer Display", new Object[0]), this.showCombatTimerDisplay, this.refreshSettings), "sba_other_combattimer", this::refreshSettingsPage).b(this.showCombatTimerDisplay.isTrue(), new Zj(LC.b("Color", new Object[0]), this.combatTimerDisplayColor)), new alo((YN)new Zh(LC.b("Highlight Glowing Mushrooms", new Object[0]), this.highlightGlowingMushrooms, this.refreshSettingsPageCallback()), "sba_other_glowingmushroom", this::refreshSettingsPage).b(this.highlightGlowingMushrooms.isTrue(), new Zj(LC.b("Mushroom Color", new Object[0]), this.glowingMushroomColor)), new alo(LC.b("Spider's Den Rain/Thunder Timers", new Object[0]), "sba_other_rainthunder", this::refreshSettingsPage).b(new Zh(LC.b("Spider's Den Thunder Timer", new Object[0]), this.showDenThunderTimer, this.refreshSettingsPageCallback()), new Zh(LC.b("Spider's Den Rain Timer", new Object[0]), this.showDenRainTimer, this.refreshSettingsPageCallback())).b(this.showDenRainTimer.isTrue() || this.showDenThunderTimer.isTrue(), new Zh(LC.b("Spider's Den Rain/Thunder Timer Background", new Object[0]), this.showDenRainTimerBackground), new Zh(LC.b("Spider's Den Rain/Thunder Timer Only In Den", new Object[0]), this.showDenRainTimerOnlyInDen)), new alo(LC.b("BLC Party Sync", new Object[0]), "sba_other_blcparty", this::refreshSettingsPage).b(new Zh(LC.b("Sync Slayer Waypoints Through BLC Party", new Object[0]), this.locationShareShareSlayers), new Zh(LC.b("Sync Vanquisher Waypoints Through BLC Party", new Object[0]), this.locationShareShareVanquishers))).a(this.a(aiO.OTHER)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Disable Teleport Pad Messages", new Object[0]), this.disableTeleportPadMessages), new Zh(LC.b("Enchants & Reforges", new Object[0]), this.showEnchantmentsReforges), new Zh(LC.b("Disable Night Vision Potion Blinking", new Object[0]), this.avoidBlinkingNightVision), new Zh(LC.b("No Arrows Left Alert", new Object[0]), this.noArrowsLeftAlert), new Zh(LC.b("Show Broken Dragon Fragments", new Object[0]), this.showBrokenFragments), new Zh(LC.b("Middle Click Skyblock GUIs", new Object[0]), this.middleClickSkyblockGuis), new Zh(LC.b("Calculator In Signs", new Object[0]), this.calcInSigns)).b(this.a(aiO.OTHER_OTHER))});
        YQ yQ14 = yQ2.b(LC.b("Player Stats", new Object[0]), gP.xF);
        YN[] yNArray3 = new YN[2];
        yNArray3[0] = new alo((YN)new Zh(LC.b("Player Viewer", new Object[0]), this.playerViewer, this.refreshSettingsPageCallback()), "sba_playerstats_playerviewer", this::refreshSettingsPage).b(this.playerViewer.isTrue(), new Zp(LC.b("Open Player Viewer", new Object[0]), this.activatePlayerViewer));
        YN[] yNArray4 = new YN[6];
        yNArray4[0] = new Zh(LC.b("Enable Stats Showcase", new Object[0]), this.skyblockStatsDisplay.ban());
        yNArray4[1] = new Ze<asf.a>(LC.b("Display Option", new Object[0]), this.skyblockStatsDisplay.bap(), asf.a.values(), this.skyblockStatsDisplay::b, asf.a::getNiceName);
        yNArray4[2] = new alo((YN)new Zh(LC.b("Dungeon Stats", new Object[0]), this.dungeonStatsDisplay.bai(), this.refreshSettingsPageCallback()), "sba_playerstats_statsshowcase_dungeons", this::refreshSettingsPage).b(this.dungeonStatsDisplay.bai().isTrue(), new alo((YN)new Zh(LC.b("Separate Dungeon Stats", new Object[0]), LC.b("If enabled, the dungeon stats will be separated into a new HUD on the screen.", new Object[0]), this.dungeonStatsDisplay.baj(), this.refreshSettingsPageCallback()), "sba_playerstats_statsshowcase_dungeons_seperate", this::refreshSettingsPage).b(this.dungeonStatsDisplay.baj().isTrue(), new Zs(LC.b("Stats Showcase - Dungeon Stats Background", new Object[0]), this.dungeonStatsDisplay.getGraphicModeSettings().jg()), new Zs(LC.b("Stats Showcase - Dungeon Stats Border", new Object[0]), this.dungeonStatsDisplay.getGraphicModeSettings().jh())));
        yNArray4[3] = new Zh(LC.b("Update Dynamically", new Object[0]), LC.b("When enabled, the stats display will dynamically update based on your location or what you're doing.", new Object[0]), this.skyblockStatsDisplay.bao());
        yNArray4[4] = new Zh(LC.b("Session Only", new Object[0]), LC.b("When disabled, stats will always show total. Otherwise it updates appropriately to your progress in your sessions.", new Object[0]), this.skyblockStatsDisplay.baq(), this.refreshSettingsPageCallback());
        yNArray4[5] = new alo((YN)new Zh(LC.b("Split Display", new Object[0]), this.skyblockStatsDisplay.bar(), this.refreshSettings), "sba_playerstats_statsshowcase_split", this::refreshSettingsPage).b(this.skyblockStatsDisplay.bar().isTrue(), new Zs(LC.b("Background", new Object[0]), this.skyblockStatsDisplay.getGraphicModeSettings().jg()), new Zs(LC.b("Border", new Object[0]), this.skyblockStatsDisplay.getGraphicModeSettings().jh()));
        yNArray3[1] = new alo(LC.b("Stats Showcase", new Object[0]), "sba_playerstats_statsshowcase", this::refreshSettingsPage).b(yNArray4).c(LC.b("Reset Session Data", new Object[0]), () -> {
            qk qk2 = new qk(LC.b("Reset Session Data", new Object[0]), LC.b("Are you sure you want to reset your current session data? No total stats will be lost.", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
                if (!bl2.booleanValue()) {
                    return;
                }
                asf.aRT().aRS();
            });
            db.getInstance().fI().a((yM)qk2, true);
        });
        yQ14.a(yNArray3).a(this.a(aiO.PLAYER_STATS)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zh(LC.b("Stats Commands", new Object[0]), this.enableStatsCommands)}).b(this.a(aiO.PLAYER_STATS_OTHER))});
        YQ yQ15 = yQ2.b(LC.b("Profit Calculator", new Object[0]), gP.xG);
        yQ15.a(new YN[]{new alo((YN)new Zh(LC.b("Enable Dungeon Profit Calculator", new Object[0]), this.enableDungeonProfitCalculator, this.refreshSettings), "sba_profitcalc_dungeon", this::refreshSettingsPage).b(this.enableDungeonProfitCalculator.isTrue(), new Ze<v.a>(LC.b("Dungeon Profit Calculator - Calculate By", new Object[0]), this.dungeonProfitCalculatorType, v.a.values(), a2 -> {
            this.dungeonProfitCalculatorType = a2;
        }, v.a::getName))}).a(this.a(aiO.PROFIT_CALC)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zh(LC.b("Highlight Unopened Chests At Croesus", new Object[0]), this.highlightUnopenedCroesusChests)}).b(this.a(aiO.PROFIT_CALC_OTHER))});
        YQ yQ16 = yQ2.b(LC.b("QoL", new Object[0]), gP.xH);
        if (db.getInstance().fr().is1_8()) {
            yQ16.a(new YN[]{new alo((YN)new Zh(LC.b("Update Crop Hitboxes To 1.12", new Object[0]), this.updatedCropHitboxes, mutableBoolean -> {
                this.refreshSettings.update((MutableBoolean)mutableBoolean);
                if (mutableBoolean.isFalse()) {
                    this.updatedCropHitboxesInOtherGames.setValue(false);
                }
            }).ff("updatedCropHitboxes"), "sba_qol_crophitbox", this::refreshSettingsPage).b(this.updatedCropHitboxes.isTrue(), new YN[]{new Zh(LC.b("Update Crop Hitboxes To 1.12 In Other Games", new Object[0]), this.updatedCropHitboxesInOtherGames).ff("updatedCropHitboxesInOtherGames")})});
        }
        yQ16.a(new alo(LC.b("Entity Hider", new Object[0]), "sba_qol_playerhider", this::refreshSettingsPage).b(new Zh(LC.b("Hide Players Near NPCs", new Object[0]), this.hidePlayersNearNPCs), new alo((YN)new Zh(LC.b("Hide Far Entities In Lobby", new Object[0]), this.hidePlayersInLobby, this.refreshSettingsPageCallback()), "sba_qol_playerhider_farentities", this::refreshSettingsPage).b(this.hidePlayersInLobby.isTrue(), new Zl(LC.b("Hide Close Players In Lobby", new Object[0]), this.hiddenPlayerRadius, 0.0f, 7.0f, 0.5f))), new alo(LC.b("Jungle Axe / Treecapitator", new Object[0]), "sba_qol_axes", this::refreshSettingsPage).b(new Zh(LC.b("Jungle Axe Cooldown", new Object[0]), this.jungleAxeCooldown), new alo((YN)new Zh(LC.b("Jungle Axe/Treecapitator Overlay", new Object[0]), this.jungleAxeTreecapitatorIndicator, this.refreshSettingsPageCallback()), "sba_qol_axes_overlay", this::refreshSettingsPage).b(this.jungleAxeTreecapitatorIndicator.isTrue(), new Zj(LC.b("Overlay Color", new Object[0]), this.jungleAxeAOEIndicatorColor).aoK())), new alo(LC.b("Warnings", new Object[0]), "sba_qol_warnings", this::refreshSettingsPage).b(new Zh(LC.b("Full Inventory Warning", new Object[0]), this.alertInventoryFull), new alo(LC.b("Minion Warnings", new Object[0]), "sba_qol_warnings_minion", this::refreshSettingsPage).b(this.alertsColor.isEnabled(), new Zh(LC.b("\"Minion Cannot Reach\" Warning", new Object[0]), this.alertStoppedMinions), new Zh(LC.b("Full Minion Warning", new Object[0]), this.alertFullMinions), new Zj(LC.b("Minion Warnings Color", new Object[0]), this.minionWarningsColor).aoK(), new Zh(LC.b("Disable Minion Location Warning", new Object[0]), this.disableMinionLocationWarning)), new alo((YN)new Zj(LC.b("Warnings Color", new Object[0]), this.alertsColor).aoK().K((V aCN2) -> this.refreshSettingsPage()), "sba_qol_warnings_warningscolor", this::refreshSettingsPage).b(this.alertsColor.isEnabled(), new Zl(LC.b("Warning Duration", new Object[0]), this.warningCooldown, 0.0f, 100.0f, 1.0f))), new alo(LC.b("Sounds Muting", new Object[0]), "sba_qol_sounds", this::refreshSettingsPage).b(new Zh(LC.b("Fish Hat", new Object[0]), this.muteFishHat), new Zh(LC.b("Stereo Pants", new Object[0]), this.muteStereoPants), new Zh(LC.b("Bonzo Staff Sounds", new Object[0]), this.stopBonzoStaffSounds)), new alo((YN)new Zh(LC.b("Breadcrumbs", new Object[0]), this.enableBreadCrumbs, this.refreshSettingsPageCallback()), "sba_qol_breadcrumbs", this::refreshSettingsPage).b(this.enableBreadCrumbs.isTrue(), new Zh(LC.b("Only In The Dwarven Mines", new Object[0]), this.enableBreadCrumbsOnlyDwarvenMines), new Zh(LC.b("Only In The Crystal Hollows", new Object[0]), this.enableBreadCrumbsOnlyCrystalHollows), new alo((YN)new Zh(LC.b("Draw Line Between Breadcrumbs", new Object[0]), this.breadCrumbsLine, this.refreshSettingsPageCallback()), "sba_qol_breadcrumbs_line", this::refreshSettingsPage).b(this.breadCrumbsLine.isTrue(), new Zl(LC.b("Line Thickness", new Object[0]), this.breadCrumbsLineThickness, 1.0f, 10.0f, 1.0f), new Zj(LC.b("Line Color", new Object[0]), this.breadCrumbsLineColor)), new Zl(LC.b("Size", new Object[0]), this.breadCrumbsSize, 0.1f, 1.0f, 0.1f), new Zl(LC.b("Distance Between Breadcrumbs", new Object[0]), this.breadCrumbsDistance, 1.0f, 100.0f, 1.0f), new Zl(LC.b("Duration", new Object[0]), this.breadCrumbsDuration, 5.0f, 90.0f, 5.0f), new Zj(LC.b("Color", new Object[0]), this.breadCrumbsColor)), new alo((YN)new Zh(LC.b("Send Location In Chat", new Object[0]), this.enableSendChatLocation, this.refreshSettingsPageCallback()).ff("enableSendChatLocation"), "sba_qol_locationchat", this::refreshSettingsPage).b(this.enableSendChatLocation.isTrue(), new Zh(LC.b("Always Show Temporary Chat Location Waypoints", new Object[0]), this.enableChatLocationWaypoints), new Zh(LC.b("Add Own Chat Location", new Object[0]), this.enableAddOwnChatLocation), new Zl(LC.b("Chat Location Waypoints Duration", new Object[0]), this.waypointLength, 1.0f, 10.0f), new Zp(LC.b("Temporary Chat Location Waypoints", new Object[0]), this.chatLocationTemporaryWaypoint), new Zp(LC.b("Send Location In Chat Keybind", new Object[0]), this.sendChatLocation), new Zr(LC.b("Send Location Command", new Object[0]), LC.b("Set a command to send current location in chat", new Object[0]), this.sendChatLocationCommand, null).P(string -> {
            this.sendChatLocationCommand = string.replace("/", "");
        }))).a(this.a(aiO.QOL)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zh(LC.b("Enable Wardrobe Hotbar Hotkey Swapping", new Object[0]), LC.b("Allows you to swap between outfits in wardrobe using your hotbar hotkeys.", new Object[0]), this.enableWardrobeKeybinds), new Zh(LC.b("Hide Ex-Coop Members From Collections", new Object[0]), this.hideExCoops), new Zh(LC.b("Compact Tab List", new Object[0]), this.compactTabList), new Zh(LC.b("Avoid Breaking Stems", new Object[0]), this.avoidBreakingStems), new Zh(LC.b("Only Break Logs In The Park", new Object[0]), this.onlyBreakLogsPark), new Zh(LC.b("Show Item Cooldowns", new Object[0]), this.showItemCooldowns), new Zh(LC.b("Disable Ember Rod On Island", new Object[0]), this.disableEmberRod), new Zh(LC.b("Ignore Item Frame Clicks", new Object[0]), this.ignoreItemFrameClicks), new Zh(LC.b("Disable Magical Soup Messages", new Object[0]), this.disableMagicalSoupMessages), new Zh(LC.b("Hide Other Player's Presents", new Object[0]), this.hideOtherPlayersPresents, mutableBoolean -> {
            if (mutableBoolean.isFalse()) {
                anS.aQP();
            }
        }), new Zh(LC.b("Open Presents Easier", new Object[0]), this.easierPresentOpening), new Zh(LC.b("Prevent Walking After Death", new Object[0]), this.preventMovementOnDeath), new Zh(LC.b("Enable Ad Blocker", new Object[0]), this.enableAdBlock), new Zh(LC.b("Tab Complete Warps", new Object[0]), this.warpTabComplete).ff("warpTabComplete")}).b(this.a(aiO.QOL_OTHER))});
        YQ yQ17 = yQ2.b(LC.b("Secrets Guide", new Object[0]), gP.xv);
        yQ17.a(new YN[]{new alo((YN)new Zh(LC.b("Secret Display", new Object[0]), this.showDungeonSecretDisplay, this.refreshSettingsPageCallback()), "sba_secretsguide_display", this::refreshSettingsPage).b(this.showDungeonSecretDisplay.isTrue(), new Zj(LC.b("Color", new Object[0]), this.dungeonSecretsColor))});
        if (db.minecraft.UP() != null) {
            alo2 = new alo((YN)new Zh(LC.b("Secret Routes", new Object[0]), this.secretRoutesEnabled, mutableBoolean -> {
                this.refreshSettings.update((MutableBoolean)mutableBoolean);
                Nt.aAP.dn(mutableBoolean.booleanValue());
            }), this.biC, this::refreshSettingsPage);
            yQ17.a((YN<?, ?>)alo2);
            if (this.secretRoutesEnabled.isTrue()) {
                alo2.hC(LC.b("Do /route help inside a dungeon for more info on how to record a route", new Object[0]));
                alo2.b(new Zh(LC.b("Enable Default Routes (Provided By FlameOfWar & HIHIE)", new Object[0]), this.defaultSecretRoutesEnabled), new Zh(LC.b("Show Route Name At Starting Location", new Object[0]), this.secretRoutesNamesAtStart, this.refreshSettings));
                if (this.secretRoutesNamesAtStart.isTrue()) {
                    alo2.b((YN<?, ?>)new Zj(LC.b("Color Of Route Name", new Object[0]), this.secretRoutesNameColor));
                }
                alo2.b(new Zh(LC.b("Disable Interaction Text", new Object[0]), this.secretRoutesDisableHelpText), new Ze<amm>(LC.b("Path Display Type", new Object[0]), this.secretRoutesPathType, amm.values(), amm2 -> {
                    this.secretRoutesPathType = amm2;
                }, amm::getDisplayName), new Zh(LC.b("Allow Pearling In Routes", new Object[0]), LC.b("Only Enable If You Know The Pearling Tech", new Object[0]), this.secretRoutesAllowPearling));
                alo2.b(new Zh(LC.b("Disable Superboom Locations", new Object[0]), this.secretRoutesDisableSuperboom), new Zh(LC.b("Disable Block Break Locations", new Object[0]), this.secretRoutesDisableBlock), new Zh(LC.b("Disable Lever Locations", new Object[0]), this.secretRoutesDisableLever), new Zh(LC.b("Disable Etherwarp Locations", new Object[0]), this.secretRoutesDisableEtherwarp), new Zh(LC.b("Disable Secret Locations", new Object[0]), this.secretRoutesDisableSecret), new Zh(LC.b("Disable Misc Locations (Eg Mushroom)", new Object[0]), this.secretRoutesDisableMisc), new Zh(LC.b("Disable Pearl Locations", new Object[0]), this.secretRoutesDisablePearls));
            }
        }
        YN[] yNArray5 = new YN[1];
        YN[] yNArray6 = new YN[12];
        yNArray6[0] = new alo((YN)new Zh(LC.b("Show Waypoint", new Object[0]), this.dungeonSecretDisplayBeam, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints_wp", this::refreshSettingsPage).b(this.dungeonSecretDisplayBeam.isTrue(), new alo((YN)new Zh(LC.b("Show Name", new Object[0]), this.dungeonSecretDisplayName, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints_wp_names", this::refreshSettingsPage).b(this.dungeonSecretDisplayName.isTrue(), new Zj(LC.b("Text Color", new Object[0]), this.dungeonSecretTextColor).aoK(), new Zs(LC.b("Background Color", new Object[0]), this.dungeonSecretBGColor).aoK()), new Zh(LC.b("Show Through Walls", new Object[0]), this.dungeonSecretDisplayBeamThroughWalls), new Zh(LC.b("Hide Beacon", new Object[0]), this.dungeonSecretWaypointsBeacon), new Zh(LC.b("Show Outline", new Object[0]), this.dungeonSecretWaypointsOutLines), new Zl(LC.b("Waypoint Opacity", new Object[0]), this.dungeonSecretWaypointsOpacity, 0.0f, 1.0f, 0.1f));
        yNArray6[1] = new Zh(LC.b("Show Fairy Souls", new Object[0]), this.dungeonSecretDisplayFairysouls);
        yNArray6[2] = new Zh(LC.b("Hide Obtained Fairy Souls", new Object[0]), this.dungeonSecretDisplayHideClaimedFairysouls);
        yNArray6[3] = new Zh(LC.b("Better Block Fit", new Object[0]), this.dungeonSecretDisplayBetterFit);
        yNArray6[4] = new Zh(LC.b("Highlight Whole Crypt", new Object[0]), this.dungeonSecretDisplayHighlightWholeCrypt);
        yNArray6[5] = new Zh(LC.b("Hide Lever Waypoints", new Object[0]), this.dungeonSecretWaypointsHideLever);
        yNArray6[6] = new Zh(LC.b("Hide Entrance Waypoints", new Object[0]), this.dungeonSecretWaypointsHideEntrance);
        yNArray6[7] = new Zh(LC.b("Hide Superboom Waypoints", new Object[0]), this.dungeonSecretWaypointsHideSuperboom);
        yNArray6[8] = new Zp(LC.b("Remove Secret Guide Waypoint Key", new Object[0]), this.removeDungeonEntranceWaypoint);
        yNArray6[9] = new Zh(LC.b("Secret Guide Integrate Badlion Parties", new Object[0]), this.dungeonSecretPartySupport);
        yNArray6[10] = new Zh(LC.b("Show Dungeon Room Name", new Object[0]), this.showDungeonRoomName);
        alo2 = new alo((YN)new Zh(LC.b("Custom Waypoint Colors", new Object[0]), this.customDungeonWaypointColors, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints_customcolor", this::refreshSettingsPage);
        yNArray6[11] = alo2;
        yNArray5[0] = new alo((YN)new Zh(LC.b("Secret Waypoints", new Object[0]), this.dungeonSecretDisplay, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints", this::refreshSettingsPage).b(this.dungeonSecretDisplay.isTrue(), yNArray6);
        yQ17.a(yNArray5);
        if (this.dungeonSecretDisplay.getValue().booleanValue() && this.customDungeonWaypointColors.isTrue()) {
            yNArray = LC.b("Add Waypoint Color", new Object[0]);
            object = LC.b("Add All Waypoints", new Object[0]);
            if (!this.customDungeonWaypointColorList.isEmpty()) {
                Collections.sort(this.customDungeonWaypointColorList, (d2, d3) -> Integer.compare(d3.secretNumber, d2.secretNumber));
            }
            if (db.getInstance().fu().hl() != nd.CENTER) {
                alo2.L((zu<?>)((zt)((zt)new zt().bT("mod-options-sba-enchant")).h(f3 - 20.0f, 50.0f, f3 - 20.0f, 200.0f)).d(new zu[]{((AO)new AO((String)yNArray).bT("mod-options-sba-enchant-button")).f(() -> {
                    this.customDungeonWaypointColorList.add(new x.d(this.customDungeonWaypointColorList.size() + 1, x.c.ENTRANCE));
                    this.refreshSettingsPage();
                }), ((AO)new AO((String)object).bT("mod-options-sba-enchant-button")).f(this::aCT)}));
            } else {
                alo2.c((String)yNArray, () -> {
                    this.customDungeonWaypointColorList.add(new x.d(1, x.c.ENTRANCE));
                    this.refreshSettingsPage();
                });
                alo2.c((String)object, this::aCT);
            }
            alo2.L(new FC(this, f3, Lists.reverse(this.customDungeonWaypointColorList), aHf2 -> {
                if (aHf2 instanceof x.d) {
                    this.customDungeonWaypointColorList.remove(aHf2);
                }
            }, (aHf2, f2) -> {
                ArrayList arrayList = new ArrayList();
                if (!(aHf2 instanceof x.d)) {
                    return arrayList;
                }
                x.d d2 = (x.d)aHf2;
                arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Waypoint Number", new Object[0])).bT("mod-list-options-option-sub-option-label"), new Dz<String>(String.valueOf(d2.secretNumber), new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}, string -> {
                    d2.gq(Integer.parseInt(string));
                    this.refreshSettingsPage();
                }).bT("mod-list-options-option-sub-option-dropdown")}));
                arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), new Ar((Function<Boolean, Boolean>)((Function)bl2 -> {
                    d2.color.setEnabled((boolean)bl2);
                    return bl2;
                }), d2.color.isEnabled()).bT("mod-list-options-option-sub-option-color-checkbox"), new AY(d2.color).bT("mod-list-options-option-sub-option-color-picker")}));
                return arrayList;
            }));
        }
        yQ17.a(this.a(aiO.SECRETS));
        yNArray = this.a(aiO.SECRETS_OTHER);
        if (yNArray.length > 0) {
            yQ17.a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(yNArray)});
        }
        object = yQ2.b(LC.b("Skills", new Object[0]), gP.xI);
        ((YQ)object).a(new alo((YN)new Zh(LC.b("XP Globes", new Object[0]), this.showExpGlobes, this.refreshSettingsPageCallback()), "sba_skills_globes", this::refreshSettingsPage).b(this.showExpGlobes.isTrue(), new Zj(LC.b("Inner Color", new Object[0]), this.expGlobeInnerColor), new Zj(LC.b("XP Color", new Object[0]), this.expGlobeExpColor), new Zj(LC.b("Border Color", new Object[0]), this.expGlobeBorderColor)), new alo((YN)new Zh(LC.b("Skill Bar", new Object[0]), this.showSkillBar, this.refreshSettingsPageCallback()), "sba_skills_bar", this::refreshSettingsPage).b(this.showSkillBar.isTrue(), new Zi(LC.b("Color", new Object[0]), this.skillBarColor, wY2 -> {
            this.skillBarColor = wY2;
        })), new alo((YN)new Zh(LC.b("Skill XP Tracker", new Object[0]), this.enableExpTracker), (MutableBoolean)null, null), new alo((YN)new Zh(LC.b("Skill Hotbar Progress Display", new Object[0]), this.showCollectionProgress, this.refreshSettingsPageCallback()), "sba_skills_progress", this::refreshSettingsPage).b(this.showCollectionProgress.isTrue(), new Zi(LC.b("Color", new Object[0]), this.skillTextBarColor, wY2 -> {
            this.skillTextBarColor = wY2;
        }), new Zh(LC.b("Show Actions Until Next Level", new Object[0]), this.actionsUntilNextLevel), new Zh(LC.b("Percentage Mode", new Object[0]), this.skillPercentageInsteadOfXP), new Zh(LC.b("Show Skill XP Gained", new Object[0]), this.showSkillXPGained))).a(this.a(aiO.SKILLS));
        YN<?, ?>[] yNArray7 = this.a(aiO.SKILLS_OTHER);
        if (yNArray7.length > 0) {
            ((YQ)object).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(yNArray7)});
        }
        YQ yQ18 = yQ2.b(LC.b("Slayer", new Object[0]), gP.xJ);
        yQ18.a(new alo((YN)new Zh(LC.b("Slayer Armor Progress Indicator", new Object[0]), this.slayerIndicator, this.refreshSettings), "sba_slayer_armorprogress", this::refreshSettingsPage).b(this.slayerIndicator.isTrue(), new Zj(LC.b("Color", new Object[0]), this.slayerIndicatorBarColor)), new alo(LC.b("Slayer Trackers", new Object[0]), "sba_slayer_trackers", this::refreshSettingsPage).L(new FC(this, f3 - (float)(db.getInstance().fu().hl() == nd.CENTER ? 16 : 12), Arrays.asList(this.revenantSlayerTracker.aSt(), this.tarantulaSlayerTracker.aSt(), this.svenSlayerTracker.aSt(), this.voidgloomSlayerTracker.aSt(), this.demonlordSlayerTracker.aSt()), null, (aHf2, f2) -> {
            if (aHf2 instanceof aoX.a) {
                aoX.a a2 = (aoX.a)aHf2;
                ArrayList arrayList = new ArrayList();
                arrayList.add(new FF(f2.floatValue(), a2.aSu(), a2.aSv(), gb2 -> {
                    a2.b((gb)((Object)((Object)((Object)gb2))));
                    a2.aSw();
                    a2.aSx();
                    this.refreshSettingsPage();
                }));
                YO yO2 = new YO(this, f2.floatValue());
                a2.a(yO2, (Float)f2, false);
                for (Map<zu<?>, String> map : yO2.r(this).values()) {
                    for (Map.Entry<zu<?>, String> entry : map.entrySet()) {
                        arrayList.add(entry.getKey());
                    }
                }
                return arrayList;
            }
            return Collections.emptyList();
        })), new alo(LC.b("Voidgloom", new Object[0]), "sba_slayer_voidgloom", this::refreshSettingsPage).b(new Zh(LC.b("Voidgloom Beacon Alert", new Object[0]), this.alertVoidgloomBeacon), new Zh(LC.b("Voidgloom Beacon Red Screen", new Object[0]), this.voidgloomBeaconRedScreen), new Zh(LC.b("Voidgloom Beacon Highlight", new Object[0]), this.voidgloomBeaconHighlight), new Zj(LC.b("Voidgloom Beacon Highlight Color", new Object[0]), this.voidgloomBeaconColor), new Zh(LC.b("Voidgloom Beacon Beam", new Object[0]), this.voidgloomBeaconBeam), new Ze<axJ.b>(LC.b("Voidgloom Beacon Beam Mode", new Object[0]), this.voidgloomBeaconBeamMode, axJ.b.values(), b2 -> {
            this.voidgloomBeaconBeamMode = b2;
        }, Enum::name), new Zh(LC.b("Voidgloom Skull Alert", new Object[0]), this.alertVoidgloomSkull), new Zh(LC.b("Voidgloom Beacon Timer", new Object[0]), this.voidgloomBeaconTimer), new Zh(LC.b("Voidgloom Skull Highlight", new Object[0]), this.voidgloomSkullHighlight), new Zj(LC.b("Voidgloom Skull Highlight Color", new Object[0]), this.voidgloomSkullColor), new Zh(LC.b("Voidgloom Info", new Object[0]), this.showVoidgloomInfo), new Zh(LC.b("Voidgloom Laser Phase Timer", new Object[0]), this.showVoidgloomLazerTimer)), new alo(LC.b("Minibosses", new Object[0]), "sba_slayer_miniboss", this::refreshSettingsPage).b(new Zh(LC.b("Slayer Miniboss Highlight", new Object[0]), this.slayerMinibossHighlight), new Zh(LC.b("Slayer Miniboss Spawn Alert", new Object[0]), this.slayerMinibossSpawnAlert), new Zh(LC.b("Slayer Miniboss Spawn Ping", new Object[0]), this.slayerMinibossSpawnPing), new Zh(LC.b("Slayer Area Miniboss Highlight", new Object[0]), this.slayerAreaMinibossHighlight), new Zh(LC.b("Disable Slayer Miniboss Stuff When Boss Spawned", new Object[0]), this.slayerMinibossDisableWhenBoss)), new alo((YN)new Zh(LC.b("Slayer Boss Timer", new Object[0]), this.enableSlayerTimer, this.refreshSettings), "sba_slayer_bosstimer", this::refreshSettingsPage).b(this.enableSlayerTimer.isTrue(), new Zh(LC.b("Slayer Boss Timer - HUD", new Object[0]), this.enableSlayerTimerHUD), new Zh(LC.b("Slayer Boss Timer - Info In Chat After Task", new Object[0]), this.sendSlayerTimerMessages), new Zi(LC.b("Slayer Boss Timer - Title Color", new Object[0]), this.slayerTimerTitleColor, wY2 -> {
            this.slayerTimerTitleColor = wY2;
        }), new Zi(LC.b("Slayer Boss Timer - Prefix Color", new Object[0]), this.slayerTimerPrefixColor, wY2 -> {
            this.slayerTimerPrefixColor = wY2;
        }), new Zi(LC.b("Slayer Boss Timer - Statistic Color", new Object[0]), this.slayerTimerStatColor, wY2 -> {
            this.slayerTimerStatColor = wY2;
        }), new Zj(LC.b("Slayer Boss Timer - Background Color", new Object[0]), this.slayerTimer.getGraphicModeSettings().jg()).eA(true), new Zj(LC.b("Slayer Boss Timer - Border Color", new Object[0]), this.slayerTimer.getGraphicModeSettings().jh()).eA(true))).a(this.a(aiO.SLAYER)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Better Batphone", new Object[0]), this.betterBatphone), new Zh(LC.b("Slayer Boss Approach Alert", new Object[0]), this.bossApproachAlert), new Zh(LC.b("Color Blaze Slayer", new Object[0]), this.colorBlazeSlayer), new Zh(LC.b("Soulflow Showcase", new Object[0]), this.enableSoulflowShowcase)).b(this.a(aiO.SLAYER_OTHER))});
        YQ yQ19 = yQ2.b(LC.b("Solvers", new Object[0]), gP.xK);
        yQ19.a(new alo((YN)new Zh(LC.b("Experimentation Table Solver", new Object[0]), this.enableExperimentationSolver, this.refreshSettingsPageCallback()), "sba_solvers_exptable", this::refreshSettingsPage).b(this.enableExperimentationSolver.isTrue(), new Zj(LC.b("Color", new Object[0]), this.experimentationSolverColor)), new alo((YN)new Zh(LC.b("Enable Blaze Room Solver", new Object[0]), this.enableBlazeSolver, this.refreshSettingsPageCallback()), "sba_solvers_blazeroom", this::refreshSettingsPage).b(this.enableBlazeSolver.isTrue(), new Ze<arL.a>(LC.b("Solver Mode", new Object[0]), this.blazeSolverMode, arL.a.values(), a2 -> {
            this.blazeSolverMode = a2;
        }, Enum::name), new Zj(LC.b("First Blaze Highlight Color", new Object[0]), this.blazeLargeTextColor).aoK(), new alo((YN)new Zh(LC.b("Simple Mode", new Object[0]), this.blazeSolverSimpleMode, this.refreshSettingsPageCallback()), "sba_solvers_blazeroom_simple", this::refreshSettingsPage).b(this.blazeSolverSimpleMode.isFalse(), new Zj(LC.b("Second Blaze Highlight Color", new Object[0]), this.blazeSmallTextColor), new Zh(LC.b("Draw Line Between Blazes", new Object[0]), this.blazeSolverRenderLine))), new alo((YN)new Zh(LC.b("Puzzler Solver", new Object[0]), this.puzzlerSolver, this.refreshSettings), "sba_solvers_puzzler", this::refreshSettingsPage).b(this.puzzlerSolver.isTrue(), new Zj(LC.b("Puzzler Solver Color", new Object[0]), this.puzzlerSolverColor).aoK()), new alo((YN)new Zh(LC.b("Trivia Asker Solver", new Object[0]), this.enableTriviaAskerSolver, this.refreshSettingsPageCallback()), "sba_solvers_trivia", this::refreshSettingsPage).b(this.enableTriviaAskerSolver.isTrue(), new Zi(LC.b("Trivia Asker Solver - Chat Highlight", new Object[0]), this.triviaChatHighlightColor, wY2 -> {
            this.triviaChatHighlightColor = wY2;
        }), new Zi(LC.b("Trivia Asker Solver - Hologram Highlight", new Object[0]), this.triviaHoloHighlightColor, wY2 -> {
            this.triviaHoloHighlightColor = wY2;
        })), new alo((YN)new Zh(LC.b("Weirdos Riddle Solver", new Object[0]), this.enableWeirdosRiddleSolver, this.refreshSettingsPageCallback()), "sba_solvers_weirdos", this::refreshSettingsPage).b(this.enableWeirdosRiddleSolver.isTrue(), new Zj(LC.b("Chest Color", new Object[0]), this.weirdosChestBorderColor).aoK()), new alo((YN)new Zh(LC.b("Enable Silverfish Path Solver", new Object[0]), this.enableSilverfishPathSolver), (MutableBoolean)null, null), new alo((YN)new Zh(LC.b("TicTacToe Solver", new Object[0]), this.enableTicTacToeSolver, this.refreshSettingsPageCallback()), "sba_solvers_tictactoe", this::refreshSettingsPage).b(this.enableTicTacToeSolver.isTrue(), new Zj(LC.b("Color", new Object[0]), this.tictactoeIndicatorColor).aoK()), new alo((YN)new Zh(LC.b("Dungeon Teleport Pad Solver", new Object[0]), this.enableTeleportPadSolver, this.refreshSettingsPageCallback()), "sba_solvers_tppad", this::refreshSettingsPage).b(this.enableTeleportPadSolver.isTrue(), new Zj(LC.b("Outline", new Object[0]), this.teleportPadSolverOutlineColor).aoK(), new Zj(LC.b("Correct Teleporter", new Object[0]), this.teleportPadSolverCorrectColor).aoK()), new alo((YN)new Zh(LC.b("Water Board Solver", new Object[0]), this.enableWaterRoomSolver, this.refreshSettingsPageCallback()), "sba_solvers_waterboard", this::refreshSettingsPage).b(this.enableWaterRoomSolver.isTrue(), new Zh(LC.b("Water Board Solver - Render Lever", new Object[0]), this.waterPuzzleRenderLever), new Zh(LC.b("Water Board Solver - Advanced (1 Flow) Mode", new Object[0]), this.enableWaterRoomAdvancedSolver)));
        this.creeperRoom.a(yQ19);
        yQ19.a(new alo((YN)new Zh(LC.b("Ice Fill Solver", new Object[0]), this.enableIceFillSolver, this.refreshSettingsPageCallback()), "sba_solvers_icefill", this::refreshSettingsPage).b(this.enableIceFillSolver.isTrue(), new Zj(LC.b("Color", new Object[0]), this.iceFillSolverColor), new Zl(LC.b("Line Width", new Object[0]), this.iceFillSolverLineWidth, 1.0f, 10.0f)), new alo((YN)new Zh(LC.b("Terminal Solvers", new Object[0]), this.enableTerminalSolver, this.refreshSettingsPageCallback()), "sba_solvers_terminal", this::refreshSettingsPage).b(this.enableTerminalSolver.isTrue(), new Zh(LC.b("Hide Tooltip", new Object[0]), this.terminalSolverHideTooltip), new Zj(LC.b("Color", new Object[0]), this.terminalSolverIndicatorColor), new Zj(LC.b("Arrow Puzzle Text Color", new Object[0]), this.terminalSolverArrowPuzzleTextColor), new Zh(LC.b("Arrow Puzzle Cancel Mis-Clicks", new Object[0]), LC.b("Hold control to overwrite!", new Object[0]), this.terminalSolverArrowPuzzleCancelMisclicks)), new alo((YN)new Zh(LC.b("Boulder Solver", new Object[0]), this.enableBoulderSolver, this.refreshSettingsPageCallback()), "sba_solvers_boulder", this::refreshSettingsPage).b(this.enableBoulderSolver.isTrue(), new Zj(LC.b("Color", new Object[0]), this.boulderSolverIndicatorColor), new Zh(LC.b("Buttons", new Object[0]), this.boulderSolverButtons))).a(this.a(aiO.SOLVERS));
        YN<?, ?>[] yNArray8 = this.a(aiO.SOLVERS_OTHER);
        if (yNArray8.length > 0) {
            yQ19.a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(yNArray8)});
        }
        YQ yQ20 = yQ2.b(LC.b("The End", new Object[0]), gP.xy);
        yQ20.a(new alo((YN)new Zh(LC.b("Change Ender Chest Color", new Object[0]), this.greenEnderChests, this.refreshSettingsPageCallback()), "sba_end_echest", this::refreshSettingsPage).b(this.greenEnderChests.isTrue(), new Zj(LC.b("Color", new Object[0]), this.changeEnderchestColor).aoK()), new alo(LC.b("Zealot Utilities", new Object[0]), "sba_end_zealot", this::refreshSettingsPage).b(new Zh(LC.b("Special Zealot Alert", new Object[0]), this.alertSpecialZealot), new Zh(LC.b("Summoning Eye Alert", new Object[0]), this.alertSummoningEye), new alo((YN)new Zh(LC.b("Change Zealot Color", new Object[0]), this.changeZealotColor, this.refreshSettingsPageCallback()), "sba_end_zealot_color", this::refreshSettingsPage).b(this.changeZealotColor.isTrue(), new Zj(LC.b("Change Zealot Color - Color", new Object[0]), this.changeZealotColorColor, false).aoK()), new alo((YN)new Zh(LC.b("Zealot Counter", new Object[0]), this.zealotCounter, this.refreshSettingsPageCallback()), "sba_end_zealot_counter", this::refreshSettingsPage).b(this.zealotCounter.isTrue(), new Zh(LC.b("Nest Only", new Object[0]), this.zealotCounterNestOnly), new Zj(LC.b("Color", new Object[0]), this.zealotCounterModColor)), new alo((YN)new Zh(LC.b("Total Zealot Counter", new Object[0]), this.showTotalZealotCount, this.refreshSettingsPageCallback()), "sba_end_zealot_totalcounter", this::refreshSettingsPage).b(this.showTotalZealotCount.isTrue(), new Zj(LC.b("Color", new Object[0]), this.totalZealotCountColor)), new alo((YN)new Zh(LC.b("Summoning Eye Counter", new Object[0]), this.showSummoningEyeCount, this.refreshSettingsPageCallback()), "sba_end_zealot_summoneyecount", this::refreshSettingsPage).b(this.showSummoningEyeCount.isTrue(), new Zj(LC.b("Color", new Object[0]), this.summoningEyeCountColor)), new alo((YN)new Zh(LC.b("Average Zealots Per Eye Counter", new Object[0]), this.showShowAverageZealotsPerEye, this.refreshSettingsPageCallback()), "sba_end_zealot_avgzealoteyes", this::refreshSettingsPage).b(this.showShowAverageZealotsPerEye.isTrue(), new Zj(LC.b("Color", new Object[0]), this.showAverageZealotsPerEyeColor))).b(this.zealotCounter.getValue() != false || this.showTotalZealotCount.getValue() != false || this.showSummoningEyeCount.getValue() != false || this.showShowAverageZealotsPerEye.getValue() != false, new YN[]{new Zh(LC.b("Zealot Counters - End Only", new Object[0]), this.zealotCounterEndOnly).ff("zealotCounterEndOnly")}).c(LC.b("Reset Zealot Counter", new Object[0]), () -> {
            qk qk2 = new qk(LC.b("Reset Zealot Counter", new Object[0]), LC.b("Are you sure you want to reset your zealot counter?", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
                if (!bl2.booleanValue()) {
                    return;
                }
                PersistentValuesManager.a a2 = bhq.aFe();
                a2.aFg();
                bhq.save();
            });
            db.getInstance().fI().a((yM)qk2, true);
        }), new alo((YN)new Zh(LC.b("Endstone Protector Display", new Object[0]), this.showEndstoneProtectorDisplay, this.refreshSettingsPageCallback()), "sba_end_endstoneprotect", this::refreshSettingsPage).b((boolean)this.showEndstoneProtectorDisplay.getValue(), new Zj(LC.b("Color", new Object[0]), this.endstoneProtectorDisplayColor)), new alo((YN)new Zh(LC.b("Dragon Tracker Display", new Object[0]), this.showDragonTracker, this.refreshSettings), "sba_end_dragontracker", this::refreshSettingsPage).b((boolean)this.showDragonTracker.getValue(), new Zh(LC.b("Nest Only", new Object[0]), this.showDragonTrackerNestOnly), new Zh(LC.b("Color By Rarity", new Object[0]), this.dragonTrackerColorByRarity), new Zj(LC.b("Color", new Object[0]), this.dragonTrackerColor)), new alo((YN)new Zh(LC.b("Highlight Ender Nodes", new Object[0]), this.highlightEnderNodes, this.refreshSettingsPageCallback()), "sba_end_endnodes", this::refreshSettingsPage).b((boolean)this.highlightEnderNodes.getValue(), new Zj(LC.b("Color", new Object[0]), this.endNodeColor).aoK())).a(this.a(aiO.END));
        YN<?, ?>[] yNArray9 = this.a(aiO.END_OTHER);
        if (yNArray9.length > 0) {
            yQ19.a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(yNArray9)});
        }
        YQ yQ21 = yQ2.b(LC.b("Crimson Isle", new Object[0]), gP.xN);
        yQ21.a(new alo((YN)new Zh(LC.b("Crimson Isle Map", new Object[0]), this.enableCrimsonIsleMap, this.refreshSettings), "sba_crimsonisle_map", this::refreshSettingsPage).b(this.enableCrimsonIsleMap.isTrue(), new Zj(LC.b("Marker Color", new Object[0]), this.crimsonMapMarkerColor).aoK(), new Zl(LC.b("Marker Scale", new Object[0]), this.crimsonMapMarkerScale, 0.5f, 2.5f, 0.1f)), new alo(LC.b("Blaze Slayer", new Object[0]), "sba_crimsonisle_blazeslayer", this::refreshSettingsPage).b(new Zh(LC.b("Alert Fire Pillar", new Object[0]), this.alertFirePillar), new Zh(LC.b("Fire Pillar Red Screen", new Object[0]), this.firePillarRedScreen), new alo((YN)new Zh(LC.b("Highlight Fire Pillar", new Object[0]), this.firePillarHighlight, this.refreshSettings), "sba_crimsonisle_blazeslayer_pillarhighlight", this::refreshSettingsPage).b(this.firePillarHighlight.isTrue(), new Zj(LC.b("Color", new Object[0]), this.firePillarHighlightColor)), new Zh(LC.b("Alert Fire Pit", new Object[0]), this.alertFirePit), new Zh(LC.b("Fire Pit Red Screen", new Object[0]), this.firePitRedScreen), new alo((YN)new Zh(LC.b("Highlight Fire Pit", new Object[0]), this.firePitHighlight, this.refreshSettings), "sba_crimsonisle_blazeslayer_firepithighlight", this::refreshSettingsPage).b(this.firePitHighlight.isTrue(), new Zj(LC.b("Color", new Object[0]), this.firePitHighlightColor))), new alo(LC.b("Dojo Utilities", new Object[0]), "sba_crimsonisle_dojo", this::refreshSettingsPage).b(new alo((YN)new Zh(LC.b("Dojo Mastery Helper", new Object[0]), this.dojoMasteryHelper, this.refreshSettings), "sba_crimsonisle_dojo_mastery", this::refreshSettingsPage).b(this.dojoMasteryHelper.isTrue(), new Zh(LC.b("Green When Low Time (ping accounted)", new Object[0]), this.dojoMasteryHelperGreen)), new Zh(LC.b("Dojo Discipline Helper", new Object[0]), this.dojoDisciplineHelper), new Zh(LC.b("Dojo Tenacity Helper", new Object[0]), this.dojoTenacityHelper), new alo((YN)new Zh(LC.b("Dojo Control Helper", new Object[0]), this.dojoControlHelper, this.refreshSettings), "sba_crimsonisle_dojo_control", this::refreshSettingsPage).b(this.dojoControlHelper.isTrue(), new Zh(LC.b("Account For Ping", new Object[0]), this.dojoControlHelperPingAccounting), new Zh(LC.b("Highlight On Hover", new Object[0]), this.dojoControlHelperHighlightHover)), new Zh(LC.b("Dojo Swiftness Helper", new Object[0]), this.dojoSwiftnessHelper)), new alo((YN)new Zh(LC.b("Corruption Totem Expiration Timer", new Object[0]), this.corruptionTotemTimerEnabled, this.refreshSettings), "sba_crimsonisle_corruptiontotem", this::refreshSettingsPage).b(this.corruptionTotemTimerEnabled.isTrue(), new Zl(LC.b("Seconds Left Before Alert", new Object[0]), this.totemTimeLeftForAlert, 5.0f, 30.0f, 1.0f))).a(this.a(aiO.CRIMSON_ISLE)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Show Hostage Waypoints", new Object[0]), this.showHostageWaypoints), new Zh(LC.b("Magma Boss Warning", new Object[0]), this.alertMagmaBoss, this.refreshSettingsPageCallback()), new Zh(LC.b("Crimson Isle Miniboss Respawn Alert", new Object[0]), this.crimsonMinibossRespawnNotif)).b(this.a(aiO.CRIMSON_ISLE_OTHER))});
        YQ yQ22 = yQ2.b(LC.b("Kuudra", new Object[0]), gP.xO);
        yQ22.a(new YN[]{new alo("Waypoints", "sba_kuudra_waypoints", this::refreshSettingsPage).b(new Zh(LC.b("Kuudra Supply Waypoints", new Object[0]), this.showKuudraSupplyWaypoints), new Zh(LC.b("Kuudra Supply Piles", new Object[0]), this.showKuudraSupplyPiles), new Zh(LC.b("Kuudra Pearl Markers", new Object[0]), this.showKuudraPearlMarkers))}).a(this.a(aiO.KUUDRA)).a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Kuudra HP", new Object[0]), this.showKuudraHp), new Zh(LC.b("Kuudra Dropship Alert", new Object[0]), this.showKuudraDropshipAlert), new Zh(LC.b("Kuudra Splits", new Object[0]), this.enableKuudraTimers), new Zh(LC.b("Kuudra Clean Visuals", new Object[0]), this.kuudraCleanVisuals), new Zh(LC.b("Kuudra Fresh Tools Visuals", new Object[0]), this.kuudraFreshToolsVisual)).b(this.a(aiO.KUUDRA_OTHER))});
        YQ yQ23 = yQ2.b(LC.b("Rift", new Object[0]), gP.xP);
        yQ23.a(new alo((YN)new Zh(LC.b("Rift Map", new Object[0]), this.showRiftMap, this.refreshSettings).ff("showRiftMap"), "sba_rift_map", this::refreshSettingsPage).b(this.showRiftMap.isTrue(), new Zj(LC.b("Marker Color", new Object[0]), this.riftMapMarkerColor).aoK(), new Zl(LC.b("Marker Scale", new Object[0]), this.riftMapMarkerScale, 0.5f, 2.5f, 0.1f)), new alo(LC.b("Rift HUDs", new Object[0]), "sba_rift_huds", this::refreshSettingsPage).b(new YN[]{new alo((YN)new Zh(LC.b("Rift Timer Bar", new Object[0]), this.enableRiftTimerBar, this.refreshSettings).ff("enableRiftTimerBar"), "sba_rift_timer_bar", this::refreshSettingsPage).b(this.enableRiftTimerBar.isTrue(), new YN[]{new Zi(LC.b("Color", new Object[0]), this.riftTimerBarColor, wY2 -> {
            this.riftTimerBarColor = wY2;
        }).ff("riftTimerBarColor")}), new alo((YN)new Zh(LC.b("Rift Timer Text", new Object[0]), this.enableRiftTimerText, this.refreshSettings).ff("enableRiftTimerText"), "sba_rift_timer_text", this::refreshSettingsPage).b(this.enableRiftTimerText.isTrue(), new YN[]{new Zi(LC.b("Rift Timer Text - Color", new Object[0]), this.riftTimerTextColor, wY2 -> {
            this.riftTimerTextColor = wY2;
        }).ff("riftTimerTextColor")}), new Zh(LC.b("Hide Experience Bar In Rift", new Object[0]), this.hideExperienceBarInRift).ff("hideExperienceBarInRift"), new Zh(LC.b("Hide (Custom) Health Bar In Rift", new Object[0]), LC.b("Bar Will Still Show In Vampire Slayer", new Object[0]), this.hideHealthBarInRift).ff("hideHealthBarInRift"), new Zh(LC.b("Hide (Vanilla) Health Bar In Rift", new Object[0]), LC.b("Bar Will Still Show In Vampire Slayer", new Object[0]), this.hideVanillaHealthBarInRift).ff("hideVanillaHealthBarInRift")}), new alo(LC.b("Solvers", new Object[0]), "sba_rift_solvers", this::refreshSettingsPage).b(new Zh(LC.b("Mirrorverse", new Object[0]), this.mirrorVerseSolverEnabled), new Zh(LC.b("Two Player Enigma Puzzle", new Object[0]), this.twoPlayerEnigmaPuzzleEnabled), new Zh(LC.b("Rune Tree", new Object[0]), this.riftRuneTreeSolver), this.riftWizardman4InARow.B(this::refreshSettingsPage)), new alo(LC.b("Helpers", new Object[0]), "sba_rift_helpers", this::refreshSettingsPage).b(new Zh(LC.b("Mushroom Collect", new Object[0]), this.mushroomCollectHelperEnabled), new Zh(LC.b("Rift Kloon Terminal", new Object[0]), this.riftTerminalHelper), new Zh(LC.b("Rift 56 Buttons", new Object[0]), this.riftButtonsHelper)), new alo(LC.b("Waypoints", new Object[0]), "sba_rift_waypoints", this::refreshSettingsPage).b(new Zh(LC.b("Enigma Soul", new Object[0]), this.riftEnigmaSoulWaypoints), new Zh(LC.b("Dead Cat", new Object[0]), this.riftDeadCatWaypoints)), new alo(LC.b("Highlights", new Object[0]), "sba_rift_highlights", this::refreshSettingsPage).b(new Zh(LC.b("Orb Center", new Object[0]), this.riftOrbHelper), new Zh(LC.b("Odonata", new Object[0]), this.riftOdonataHighlight), new Zh(LC.b("Leech Boss Safe Location", new Object[0]), this.riftLeechSafe))).a(this.a(aiO.RIFT));
        YN<?, ?>[] yNArray10 = this.a(aiO.RIFT_OTHER);
        if (yNArray10.length > 0) {
            yQ19.a(new YN[]{new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(yNArray10)});
        }
        YQ yQ24 = yQ2.b(LC.b("Farming", new Object[0]), gP.xQ);
        yQ24.a(new alo((YN)new Zh(LC.b("Crop Milestone Tracker", new Object[0]), this.enableCropMilestoneTracker, this.refreshSettings).ff("enableCropMilestoneTracker"), "sba_farming_cropmilestone", this::refreshSettingsPage).b(this.enableCropMilestoneTracker.isTrue(), new Zp(LC.b("Reset Tracker Keybind", new Object[0]), this.resetCropMilestoneTracker)), new alo((YN)new Zh(LC.b("Mouse Lock", new Object[0]), LC.b("Locks your in-game mouse so that it does not move anymore to make farming easier.", new Object[0]), this.mouseLock, this.refreshSettings), "sba_farming_mouse_lock", this::refreshSettingsPage).b(this.mouseLock.isTrue(), new Zp(LC.b("Toggle Mouse Lock", new Object[0]), this.toggleMouseLockKeybind), new Zs(LC.b("Mouse Lock Warning Text", new Object[0]), LC.b("Shows a warning if you have mouse lock enabled. This can be moved & resized just like other mods.", new Object[0]), this.mouseLockWarningColor))).a(this.a(aiO.FARMING)).a((YN<?, ?>)new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Easy Visitor BZ Grab", new Object[0]), this.easyVisitorBzGrabEnabled), new Zh(LC.b("Skymart Copper Values", new Object[0]), this.enableSkymartCopperValues), new Zh(LC.b("Visitor Copper Values", new Object[0]), this.enableVisitorCopperValues)).b(this.a(aiO.FARMING_OTHER)));
        return yO2.r(this);
    }

    private YN<?, ?>[] a(aiO aiO3) {
        return this.biB.computeIfAbsent(aiO3, aiO2 -> new ArrayList()).stream().flatMap(aiP2 -> aiP2.D(this::refreshSettingsPage).stream()).collect(Collectors.toList()).toArray(new YN[0]);
    }

    @Override
    public void onEvent(Event event, aiG.a a2) {
        Class<?> clazz = event.getClass();
        if (this.registeredEvents.contains(clazz)) {
            for (aiP aiP2 : this.biA) {
                aiP2.b(a2, event, clazz);
            }
        }
        super.onEvent(event, a2);
    }

    @Override
    public void onEvent(Event event) {
        fo fo2;
        Object object;
        if (asw.isOnSkyblock() && event instanceof fR) {
            amc.b((fR)event);
        }
        if (event instanceof fu) {
            amc.B(((fu)event).kw());
        }
        if (event instanceof fT) {
            this.deadCatWaypoints.KO();
            this.enigmaSoulWaypoints.KO();
            amc.KO();
            if (asw.isInDungeon()) {
                if (this.enableBlazeSolver.isTrue()) {
                    this.blazeRoomSolver.tick();
                }
                if (this.enableSilverfishPathSolver.getValue().booleanValue()) {
                    this.silverfishPathSolver.run();
                }
                if (this.enableTicTacToeSolver.getValue().booleanValue()) {
                    this.ticTacToeSolver.run();
                }
                if (this.enableWaterRoomSolver.getValue().booleanValue()) {
                    this.waterRoomSolver.run();
                }
                if (this.enableIceFillSolver.isTrue()) {
                    this.iceFillSolver.aZt();
                }
                if (this.enableBoulderSolver.isTrue()) {
                    this.boulderSolver.aZB();
                }
            }
            if (this.gemstoneWaypoints.isEnabled()) {
                this.gemstoneWaypoints.KO();
            }
        }
        if (event instanceof fY) {
            float f2 = db.minecraft.UR().ake();
            this.deadCatWaypoints.cZ(f2);
            this.enigmaSoulWaypoints.cZ(f2);
            bij.cZ(f2);
            amc.cZ(f2);
            if (asw.isInDungeon()) {
                if (this.enableSilverfishPathSolver.getValue().booleanValue()) {
                    this.silverfishPathSolver.render();
                }
                if (this.enableWeirdosRiddleSolver.isTrue()) {
                    this.weirdosRiddleSolver.aVd();
                }
                if (this.enableBlazeSolver.isTrue()) {
                    this.blazeRoomSolver.cM(f2);
                }
                if (this.enableTicTacToeSolver.isTrue()) {
                    this.ticTacToeSolver.render();
                }
                if (this.enableWaterRoomSolver.isTrue()) {
                    this.waterRoomSolver.cM(f2);
                }
                if (this.enableIceFillSolver.isTrue()) {
                    this.iceFillSolver.render();
                }
                if (this.enableBoulderSolver.isTrue()) {
                    this.boulderSolver.aZC();
                }
                if (this.enableTerminalSolver.isTrue()) {
                    this.terminalSolver.cM(f2);
                }
                if (this.dungeonSecretDisplay.isTrue()) {
                    this.dungeonSecretWaypoints.render();
                }
            }
            if (this.findFairySouls.isTrue()) {
                this.fairySoulWaypoints.render();
            }
            if (this.enableGemstoneWaypoints.isTrue()) {
                this.gemstoneWaypoints.render();
            }
            if (this.showDwarvenMinesWaypoints.isTrue()) {
                this.dwarvenMinesWaypoints.render();
            }
        }
        if (event instanceof fC) {
            this.alertsColor.awq();
            this.minionWarningsColor.awq();
            this.magmaBossTimerColor.awq();
            this.darkAuctionTimerColor.awq();
            this.jacobsContestTimerColor.awq();
            this.fairySoulWaypointColor.awq();
            this.radiusShowcaseColor.awq();
            this.slayerIndicatorBarColor.awq();
            this.zealotCounterModColor.awq();
            this.totalZealotCountColor.awq();
            this.summoningEyeCountColor.awq();
            this.showAverageZealotsPerEyeColor.awq();
            this.birchParkRainmakerTimerColor.awq();
            this.combatTimerDisplayColor.awq();
            this.endstoneProtectorDisplayColor.awq();
            this.baitListColor.awq();
            this.changeZealotColorColor.awq();
            this.changeEnderchestColor.awq();
            this.healingCircleOverlayColor.awq();
            this.dungeonMapBorderColor.awq();
            this.collectedEssencesDisplayColor.awq();
            this.dungeonDeathCounterColor.awq();
            this.dungeonMilestoneColor.awq();
            this.dungeonMilestoneValueColor.awq();
            this.dungeonSecretsColor.awq();
            this.showBuildersWandOverlayColor.awq();
            this.showBuildersRulerOverlayColor.awq();
            this.showBuildersRulerOverlayRemoveColor.awq();
            this.dragonTrackerColor.awq();
            this.voidgloomBeaconColor.awq();
            this.voidgloomSkullColor.awq();
            this.expGlobeInnerColor.awq();
            this.expGlobeExpColor.awq();
            this.expGlobeBorderColor.awq();
            this.healersHudHeaderColor.awq();
            this.healersHudNamesColor.awq();
            this.healersHudCooldownColor.awq();
            this.healersHudReviveReadyColor.awq();
            this.boosterCookieTimerColor.awq();
            this.blazeLargeTextColor.awq();
            this.blazeSmallTextColor.awq();
            this.weirdosChestBorderColor.awq();
            this.tictactoeIndicatorColor.awq();
            this.teleportPadSolverOutlineColor.awq();
            this.teleportPadSolverCorrectColor.awq();
            this.waterPathColor.awq();
            this.iceFillSolverColor.awq();
            this.boulderSolverIndicatorColor.awq();
            this.terminalSolverIndicatorColor.awq();
            this.terminalSolverArrowPuzzleTextColor.awq();
            this.experimentationSolverColor.awq();
            this.dwarvenMinesMapColor.awq();
            this.puzzlerSolverColor.awq();
            if (this.dwarvenMinesWaypointBackground.isEnabled()) {
                this.dwarvenMinesWaypointBackground.awq();
            }
            this.dungeonSecretTextColor.awq();
            this.dungeonSecretBGColor.awq();
            this.dwarvenMinesWaypointText.awq();
            this.dwarvenMinesWaypointsDistanceColor.awq();
            this.prehistoricTextColor.awq();
            this.miningPassColor.awq();
            this.breadCrumbsLineColor.awq();
            this.breadCrumbsColor.awq();
            this.abilityCooldownColor.awq();
            this.jungleAxeAOEIndicatorColor.awq();
            this.globalColor.awq();
            this.globalMaxColor.awq();
            this.defaultEnchantColor.awq();
            this.dungeonScoreCalculatorColor.awq();
            this.crimsonMapMarkerColor.awq();
            this.firePillarHighlightColor.awq();
            this.firePitHighlightColor.awq();
            this.fishBobTimerTextColor.awq();
            this.guiSearchColor.awq();
            if (this.aDe()) {
                this.cracakedStoneBrickColor.awq();
                this.batColor.awq();
                this.chestColor.awq();
                this.trappedChestColor.awq();
                this.tripwireColor.awq();
                this.dispenserColor.awq();
            }
            this.showFallenStarTimerColor.awq();
        }
        if (event instanceof fI) {
            db.getInstance().getActiveModProfile().getShowPing().e(event);
        }
        if (event instanceof fq) {
            db.getInstance().getActiveModProfile().getShowPing().e(event);
            if (++biw % 20 == 0) {
                this.aDb().aQk();
            }
            if (biw % 5 == 0) {
                asw.updateLocation();
                asr.update();
                aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
                object = aKv2.bEb();
                if (object != null && (this.biG == null || this.biG.equals(object))) {
                    anS.aQP();
                    this.biG = object;
                }
                if (this.hideOtherPlayersPresents.isTrue()) {
                    anS.aQQ();
                }
                this.totemOfCorruptionTimer.aZq();
            } else if (biw > 20) {
                H.aGE().aGF();
                biw = 1;
            }
        }
        if (event instanceof eO && this.isEnabled()) {
            Matcher matcher;
            Object object2;
            eO eO2 = (eO)event;
            if (asw.isInDungeon() && eO2.kE() != null) {
                this.aCR().jc(WY.getTextWithoutFormattingCodes(eO2.kE().ajo()));
            }
            object = WY.getTextWithoutFormattingCodes(((eO)event).kE().ajo());
            if (asw.getCurrentLocation() == asw.KUUDRAS_HOLLOW) {
                this.kuudraTimers.jc((String)object);
            }
            this.fairySoulWaypoints.A(((eO)event).kE());
            this.dwarvenMinesScoreboard.hB((String)object);
            this.deadCatWaypoints.in((String)object);
            this.enigmaSoulWaypoints.in((String)object);
            if (this.autoAcceptRepartyInvites.isTrue() && asw.isOnSkyblock()) {
                long l2 = System.currentTimeMillis();
                if (this.biD != null && this.biE < l2 - 20000L) {
                    this.biD = null;
                }
                if (((Matcher)(object2 = bgR.matcher((CharSequence)object))).matches()) {
                    this.biD = ((Matcher)object2).group(1);
                    this.biE = l2;
                } else if (this.biD != null && ((Matcher)(object2 = aVw.matcher((CharSequence)object))).matches() && this.biD.equals(((Matcher)object2).group(1))) {
                    db.minecraft.UP().dP("/party accept " + this.biD);
                    this.biD = null;
                }
            }
            if (this.enableWeirdosRiddleSolver.isTrue() && asw.isInDungeon() && ((String)object).startsWith("[NPC] ")) {
                this.weirdosRiddleSolver.A(((eO)event).kE());
            }
            if (this.disableDungeonsNPCMessages.isTrue() && asw.isInDungeon()) {
                if (((String)object).startsWith("[NPC] ")) {
                    String string;
                    String[] stringArray = ((String)object).split(" ");
                    if (stringArray.length > 1 && stringArray[1].endsWith(":") && (string = stringArray[1].replace(":", "")).equalsIgnoreCase("Mort")) {
                        event.setCancelled(true);
                    }
                } else if (((String)object).startsWith("[BOSS] ")) {
                    event.setCancelled(true);
                }
            }
            if (this.enableTriviaAskerSolver.isTrue()) {
                this.triviaAskerSolver.A(((eO)event).kE());
            }
            if (this.showAutomatonParts.isTrue()) {
                this.automatonPartsDisplay.jF((String)object);
            }
            if (this.showAbilityCooldownTimer.isTrue()) {
                this.abilityCooldownTimer.e((eO)event);
            }
            if (this.crimsonMinibossRespawnNotif.isTrue() && (matcher = bgT.matcher((CharSequence)object)).matches()) {
                int n2 = biy;
                object2 = net.badlion.clientcommon.util.ad.mt(matcher.group("boss"));
                db.jp.b(() -> this.h(n2, (String)object2), 110000L);
            }
            if (!event.isCancelled() && this.adBlock.iI((String)object)) {
                event.setCancelled(true);
            }
        }
        if (event instanceof fo && (fo2 = (fo)event).kw().lb()) {
            this.dungeonTimers.aXz();
            ++biy;
            bix = System.currentTimeMillis();
            bhu.reset();
            this.waterRoomSolver.aZQ();
            amc.aMq();
            this.blazeRoomSolver.reset();
            this.iceFillSolver.reset();
            object = oE.tx();
            if (object != null) {
                oE.a(null);
                db.minecraft.UP().dP("/warp " + ((apt)((Object)object)).getWarpName());
            }
            asy.baS().clear();
            if (this.trackGemstoneMine.isTrue()) {
                this.gemstoneMineTracker.aYe();
            }
            if (this.biH) {
                this.biH = false;
                db.jp.b(() -> db.getInstance().fI().a((yM)new qk(LC.b("Something is broken!", new Object[0]), LC.b("A developer made a mistake and some skyblock features failed to load!{0}Please make a bug report with the button at the bottom of the launcher!", "\n"), LC.b("Confirm", new Object[0]), null, null), true), 1000L);
            }
        }
        if (event instanceof eV) {
            eV eV2 = (eV)event;
            if (asw.isInDungeon() && this.enableBlazeSolver.isTrue() && eV2.kw().WQ()) {
                this.blazeRoomSolver.aZs();
            }
        }
        if (event instanceof eX) {
            asy.baS().remove(((eX)event).kw().WI());
            if (asw.isInDungeon() && this.enableBlazeSolver.isTrue() && ((eX)event).kw().WQ()) {
                this.blazeRoomSolver.aZs();
            }
        }
        if (this.creeperRoom.doCreeperRoom.isTrue()) {
            this.creeperRoom.onEvent(event);
        }
        super.onEvent(event);
    }

    public void M(List<Yq> list) {
        list.add(this.darkAuctionTimer);
        list.add(this.jacobsContestTimer);
        list.add(this.skeletonHelmetCounter);
        list.add(this.healthBar);
        list.add(this.riftTimeBar);
        list.add(this.riftTimeTextBar);
        list.add(this.manaBar);
        list.add(this.skillBar);
        list.add(this.manaTextBar);
        list.add(this.healthTextBar);
        list.add(this.defenceTextBar);
        list.add(this.defencePercentageBar);
        list.add(this.healthUpdatesBar);
        list.add(this.speedPercentageBar);
        list.add(this.skillTextBar);
        list.add(this.itemPickupLogBar);
        list.add(this.slayerIndicatorBar);
        list.add(this.zealotCounterMod);
        list.add(this.powerOrbStatus);
        list.add(this.totalZealotCount);
        list.add(this.summoningEyeCount);
        list.add(this.showAverageZealotsPerEye);
        list.add(this.tickerChargesDisplay);
        list.add(this.birchParkRainmakerTimer);
        list.add(this.denRainTimer);
        list.add(this.combatTimerDisplay);
        list.add(this.endstoneProtectorDisplay);
        list.add(this.baitList);
        list.add(this.adBlock);
        list.add(this.breadCrumbs);
        list.add(this.ferocityIndicator);
        list.add(this.heartOfTheMountainShowcase);
        list.add(this.petDisplay);
        list.add(this.skymartCopperValues);
        list.add(this.bazaarHelper);
        list.add(this.dungeonProfitCalculator);
        list.add(this.bazaarSuggestions);
        list.add(this.dungeonMap);
        list.add(this.dungeonMapTwo);
        list.add(this.dungeonRoomName);
        list.add(this.dungeonCollectedEssencesDisplay);
        list.add(this.essenceDisplay);
        list.add(this.scathaDisplay);
        list.add(this.dungeonDeathCounter);
        list.add(this.dungeonMilestoneDisplay);
        list.add(this.dungeonSecrets);
        list.add(this.revenantSlayerTracker);
        list.add(this.tarantulaSlayerTracker);
        list.add(this.svenSlayerTracker);
        list.add(this.voidgloomSlayerTracker);
        list.add(this.demonlordSlayerTracker);
        list.add(this.witherImpactTimer);
        list.add(this.legionCounter);
        list.add(this.dragonTrackerDisplay);
        list.add(this.rockPetDisplay);
        list.add(this.dolphinPetCounter);
        list.add(this.triviaAskerSolver);
        list.add(this.teleportPadSolver);
        list.add(this.expGlobes);
        list.add(this.cookieBuffTimer);
        list.add(this.weirdosRiddleSolver);
        list.add(this.waterRoomSolver);
        list.add(this.experimentationTableSolver);
        list.add(this.fairySoulWaypoints);
        list.add(this.gemstoneWaypoints);
        list.add(this.terminalSolver);
        list.add(this.lividHealthDisplayMod);
        list.add(this.skyblockStatsDisplay);
        list.add(this.fishingUtilitiesDisplay);
        list.add(this.dungeonStatsDisplay);
        list.add(this.dungeonSecretWaypoints);
        list.add(this.dwarvenMinesScoreboard);
        list.add(this.drillFuelBar);
        list.add(this.soulflowShowcase);
        list.add(this.voidgloomInfo);
        list.add(this.voidgloomNukeTimer);
        list.add(this.dwarvenMinesWaypoints);
        list.add(this.automatonPartsDisplay);
        list.add(this.prehistoricEggDisplay);
        list.add(this.miningPassDisplay);
        list.add(this.dwarvenMinesMap);
        list.add(this.crystalHollowsMap);
        list.add(this.metalDetectorDisplay);
        list.add(this.treasureChestHelper);
        list.add(this.abilityCooldownTimer);
        list.add(this.invincibilityTimer);
        list.add(this.pickonimbusDurabilityDisplay);
        list.add(this.dungeonTimers);
        list.add(this.kuudraTimers);
        list.add(this.dungeonScoreCalculator);
        list.add(this.enhancedMinionMenuDisplay);
        list.add(this.bingoMod);
        list.add(this.crimsonIsleMap);
        list.add(this.jerryBoxCooldownTimer);
        list.add(this.jerryBoxTracker);
        list.add(this.gemstoneMineTracker);
        list.add(this.dropshipAlert);
        list.add(this.glowingMushroomHighlight);
        list.add(this.endNodeHighlight);
        list.add(this.mobHealthDisplay);
        list.add(this.gemstoneMiningProfit);
        list.add(this.powderMiningTracker);
        list.add(this.terminalWaypoints);
        list.add(this.chatLocation);
        list.add(this.disableEndermanTeleportation);
        list.add(this.fallenStarTimer);
        list.add(this.slayerTimer);
        list.add(this.potionEffectsDisplay);
        list.add(this.fishingRodCastTimer);
        list.add(this.cropMilestoneTracker);
        list.add(this.skillExpTracker);
        list.add(this.riftMap);
        list.add(this.lobbyDay);
        list.add(this.mouseLockMod);
        list.add(this.toxicArrowPoisonCounter);
        list.add(this.totemOfCorruptionTimer);
        list.add(this.blessingDisplay);
        list.add(this.chestWorth);
    }

    public boolean r(UI uI2) {
        if (uI2.WL() && uI2.WM()) {
            boolean bl2;
            boolean bl3 = bl2 = this.hideNonCrits.getValue() != false || this.formatDamage.getValue() != false;
            if (bl2) {
                String string = WY.getTextWithoutFormattingCodes(uI2.WN());
                String string2 = uI2.WN().replace("\u00a7r", "");
                Matcher matcher = bgO.matcher(string);
                boolean bl4 = string.startsWith("\u2727");
                if (this.hideNonCrits.isTrue() && !bl4 && bgS.matcher(string).matches()) {
                    return false;
                }
                if (!matcher.matches()) {
                    return true;
                }
                if (this.formatDamage.isTrue()) {
                    long l2;
                    String string3 = matcher.group("damage");
                    string3 = string3.replace(",", "");
                    StringBuilder stringBuilder = new StringBuilder();
                    if (this.damageFormat == a.TRUNCATED) {
                        try {
                            string = bv.aL(Long.parseLong(string3));
                        }
                        catch (NumberFormatException numberFormatException) {
                            LOGGER.error("Failed to parse damage", (Throwable)numberFormatException);
                            return true;
                        }
                    }
                    if (this.damageFormat == a.ROUNDED) {
                        try {
                            string = bv.aK(Long.parseLong(string3));
                        }
                        catch (NumberFormatException numberFormatException) {
                            LOGGER.error("Failed to parse damage", (Throwable)numberFormatException);
                            return true;
                        }
                    }
                    try {
                        l2 = Integer.parseInt(string3);
                    }
                    catch (NumberFormatException numberFormatException) {
                        LOGGER.error("Failed to parse damage", (Throwable)numberFormatException);
                        return true;
                    }
                    double d2 = Math.pow(10.0, Math.floor(Math.log10(l2) - 1.0));
                    double d3 = Math.floor(((double)l2 + d2 / 2.0) / d2) * d2;
                    string = "" + (long)d3;
                    if (!bl4) {
                        stringBuilder.append("\u00a77").append(string);
                    } else {
                        char[] cArray = string.toCharArray();
                        stringBuilder.append("\u2727");
                        for (int i2 = 0; i2 < cArray.length; ++i2) {
                            if (i2 == 1) {
                                stringBuilder.append("\u00a7e");
                            } else if (i2 == 2) {
                                stringBuilder.append("\u00a76");
                            } else if (i2 > 0) {
                                stringBuilder.append("\u00a7c");
                            }
                            stringBuilder.append(cArray[i2]);
                        }
                        stringBuilder.append("\u00a7r\u2727");
                    }
                    uI2.dO(stringBuilder.append("\u00a7r").toString());
                    return true;
                }
            }
        }
        return true;
    }

    public void aCw() {
        aKv aKv2 = db.iS;
        if (aKv2.bEf() == null || aKv2.bEe() == null) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("You are not in a party!", new Object[0])).lN(LC.b("Reparty only works if you are in a party!", new Object[0])).hw(true).a(aHH.a.WARNING).byS());
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        String string = WY.getTextWithoutFormattingCodes(uP2.getName());
        if (aKv2.bEe().equals(string)) {
            int n2 = 1;
            db.jp.a(() -> {
                if (asw.isOnSkyblock()) {
                    db.minecraft.UP().dP("/party disband");
                }
            }, 500L * (long)n2++);
            for (String string2 : aKv2.bEf()) {
                if (string2.equals(db.minecraft.UP().getName())) continue;
                db.jp.a(() -> {
                    if (asw.isOnSkyblock()) {
                        db.minecraft.UP().dP("/party invite " + string2);
                    }
                }, 500L * (long)n2++);
            }
        } else {
            db.getInstance().fJ().a(new aHI().lM(LC.b("You are not the party leader!", new Object[0])).lN(LC.b("Only the party leader can reparty!", new Object[0])).hw(true).a(aHH.a.WARNING).byS());
        }
    }

    public arN aCx() {
        return this.boulderSolver;
    }

    public boolean aCy() {
        return this.glowingDroppedItems.isTrue() && !WF.aic();
    }

    public apL aCz() {
        return this.bazaarHelper;
    }

    public aa aCA() {
        return this.petDisplay;
    }

    public amH aCB() {
        return this.skymartCopperValues;
    }

    public boolean aCC() {
        return this.isEnabled() && this.preventDropSellRareItems.isTrue();
    }

    public boolean aCD() {
        if (aqG.aWR()) {
            return false;
        }
        return this.isEnabled() && this.lockInventorySlots.isTrue();
    }

    public boolean aCE() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.storageOverlayLockedSlots.getValue() == 2) {
            return false;
        }
        return this.isEnabled() && this.lockInventorySlots.isTrue();
    }

    public boolean aCF() {
        return this.isEnabled() && this.bindInventorySlots.isTrue();
    }

    public gm aCG() {
        return this.lockInventorySlotKeybinding;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f aCH() {
        return this.birchParkRainmakerTimer;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.s aCI() {
        return this.dungeonMap;
    }

    public ali aCJ() {
        return this.mapSettings;
    }

    public aq aCK() {
        return this.terminalSolver;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x aCL() {
        return this.dungeonSecretWaypoints;
    }

    public arP aCM() {
        return this.experimentationTableSolver;
    }

    public q aCN() {
        return this.dungeonCollectedEssencesDisplay;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.F aCO() {
        return this.essenceDisplay;
    }

    public ag aCP() {
        return this.scathaDisplay;
    }

    public arU aCQ() {
        return this.teleportPadSolver;
    }

    public aqL aCR() {
        return this.dungeonTimers;
    }

    public apX aCS() {
        return this.kuudraTimers;
    }

    private void aCT() {
        qk qk2 = new qk(LC.b("Add All Waypoints", new Object[0]), LC.b("Are you sure you want add all the waypoints?", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), bl2 -> {
            if (!bl2.booleanValue()) {
                return;
            }
            for (int i2 = 1; i2 <= 10; ++i2) {
                if (this.fc(i2)) continue;
                this.customDungeonWaypointColorList.add(new x.d(i2, x.c.ENTRANCE));
            }
            this.refreshSettingsPage();
        });
        db.getInstance().fI().a((yM)qk2, true);
    }

    private boolean fc(int n2) {
        for (x.d d2 : this.customDungeonWaypointColorList) {
            if (d2.secretNumber != n2) continue;
            return true;
        }
        return false;
    }

    public boolean aCU() {
        if (db.getInstance().fr().is1_8()) {
            return this.fishingSoundIndicator.isTrue() || this.playFishNotificationSound.isTrue();
        }
        return false;
    }

    public aCN aCV() {
        return this.globalColor;
    }

    public aCN aCW() {
        return this.globalMaxColor;
    }

    public FairySoulWaypoints aCX() {
        return this.fairySoulWaypoints;
    }

    public asf aCY() {
        return this.skyblockStatsDisplay;
    }

    public N aCZ() {
        return this.fishingUtilitiesDisplay;
    }

    public asd aDa() {
        return this.dungeonStatsDisplay;
    }

    public DwarvenMinesScoreboard aDb() {
        return this.dwarvenMinesScoreboard;
    }

    public apx aDc() {
        return this.drillFuelBar;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a aDd() {
        return this.automatonPartsDisplay;
    }

    public boolean aDe() {
        return this.isEnabled() && this.dungeonBlockColors.isTrue() && asw.isInDungeon();
    }

    public boolean aDf() {
        return this.isEnabled() && this.colorBlazeSlayer.isTrue();
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f aDg() {
        return this.crystalHollowsWaypoints;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.t aDh() {
        return this.pickonimbusDurabilityDisplay;
    }

    public aqK aDi() {
        return this.dungeonScoreCalculator;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.k aDj() {
        return this.cookieBuffTimer;
    }

    public arF aDk() {
        return this.revenantSlayerTracker;
    }

    public p aDl() {
        return this.dragonTrackerDisplay;
    }

    public arS aDm() {
        return this.iceFillSolver;
    }

    public arV aDn() {
        return this.waterRoomSolver;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.n aDo() {
        return this.gemstoneMineTracker;
    }

    public af aDp() {
        return this.rockPetDisplay;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.i aDq() {
        return this.chumBucketHider;
    }

    public h aDr() {
        return this.chatLocation;
    }

    public aJ aDs() {
        return this.zealotCounterMod;
    }

    public static Xk aDt() {
        if (bgU == null) {
            bgU = db.minecraft.Vr().T(7, 77, 34);
        }
        return bgU;
    }

    public arG aDu() {
        return this.slayerTimer;
    }

    public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.M aDv() {
        return this.ferocityIndicator;
    }

    public asc aDw() {
        return this.denRainTimer;
    }

    public ard aDx() {
        return this.cropMilestoneTracker;
    }

    public static boolean aDy() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.disableRandomBossbarsF7.isTrue() && asw.isInDungeon();
    }

    public static boolean aDz() {
        return false;
    }

    @Override
    public Set<String> getToggledCategories() {
        if (this.toggledCategories == null) {
            this.toggledCategories = new HashSet();
            this.toggledCategories.add(LC.b("Slayer", new Object[0]));
            this.toggledCategories.add(LC.b("Skilling", new Object[0]));
            this.toggledCategories.add(LC.b("The End & Nether", new Object[0]));
            this.toggledCategories.add(LC.b("Combat", new Object[0]));
            this.toggledCategories.add(LC.b("General", new Object[0]));
            this.toggledCategories.add(LC.b("Modify Enchantment Colors", new Object[0]));
            this.toggledCategories.add(LC.b("HUD", new Object[0]));
            this.toggledCategories.add(LC.b("Dungeons", new Object[0]));
            this.toggledCategories.add(LC.b("Minions", new Object[0]));
        }
        return this.toggledCategories;
    }

    public Set<Integer> aDA() {
        if (asw.isInTheRift()) {
            return this.lockedSlotsRift;
        }
        return this.lockedSlots;
    }

    public Map<Integer, Integer> aDB() {
        if (asw.isInTheRift()) {
            return this.boundSlotsRift;
        }
        return this.boundSlots;
    }

    public apE aDC() {
        return this.skillTextBar;
    }

    public aro aDD() {
        return this.chestWorth;
    }

    public static boolean s(UI uI2) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!asw.isOnSkyblock() || !ais2.isEnabled() || ais2.smallPlayersEnabled.isFalse()) {
            return false;
        }
        if (uI2.lb()) {
            return ais2.smallPlayersSelfEnabled.isTrue();
        }
        if (uI2.Wz() && (ais2.smallPlayersNoNpcs.isFalse() || !ais.j((UP)uI2))) {
            return ais2.smallPlayersOthersEnabled.isTrue();
        }
        return false;
    }

    public static float t(UI uI2) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (uI2.lb()) {
            return ais2.smallPlayersSelfScale.getValue().floatValue();
        }
        if (uI2.Wz()) {
            return ais2.smallPlayersOthersScale.getValue().floatValue();
        }
        return 1.0f;
    }

    private static boolean j(UP uP2) {
        if (uP2.YW() == null) {
            return false;
        }
        return uP2.YW().agl() == Wz.a.NEVER;
    }

    private /* synthetic */ void h(int n2, String string) {
        if (n2 != biy || this.crimsonMinibossRespawnNotif.isFalse()) {
            return;
        }
        db.getInstance().fJ().a(new aHI().lM(LC.b("Miniboss about to respawn", new Object[0])).lN(LC.b("The {0} is going to respawn in 10s!", string)).hw(true).a(aHH.a.INFO).byS());
    }

    static {
        bgW = new anV();
        bgX = new aQQ(H::he, new anr(), new JsonArray());
        bgY = new aQQ(new anp(), new anr(), new JsonArray());
        bgZ = new aQQ(new anq(), new anr(), new JsonArray());
        bha = new u();
        bhb = new z();
        bhc = new d();
        bhd = new n();
        bhe = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.f();
        bhf = new ash();
        bhg = new asj();
        bhh = new ask();
        bhi = new k();
        bhj = new l();
        bhk = new r();
        bhl = new x();
        bhm = new K();
        bhn = new F();
        bho = new i();
        bhp = new j();
        bhq = new PersistentValuesManager();
        bhr = new anQ();
        bhs = new apn();
        bht = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.a();
        bhu = new m();
        bhv = new apr();
        bhw = new e();
        bhx = new C();
        bhy = new E();
        bhz = new amO();
        bhA = new aph();
        bhB = new api();
        bhC = new G();
        bhD = new akC();
        bhE = new w();
        bhF = new I();
        bhG = new aoA();
        bhH = new akx();
        bhI = new t();
        bhJ = new anK();
        bhK = new c();
        bhL = new amy();
        bhM = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h();
        bhN = new M();
        bhO = new g();
        bhP = new aqI();
        bhQ = new ann();
        bhR = new ao();
        bhS = new amT();
        bhT = new amU();
        bhU = new o();
        bhV = new aqH();
        bhW = new apW();
        bhX = new b();
        bhY = new s();
        bhZ = new ako();
        bia = new aqc();
        bib = new aqT();
        bic = new amF();
        bid = new amL();
        bie = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.k();
        bif = new aod();
        big = new aob();
        bih = new anZ();
        bii = new aoi();
        bij = new aoe();
        bik = new anf();
        bil = new aoc();
        bim = new aoh();
        bio = new anW();
        bip = new anY();
        biq = new amd();
        bir = new amX();
        bis = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.c();
        bit = new akf();
        biu = new aF();
        biv = new amC();
        biw = 1;
        bix = System.currentTimeMillis();
        biy = 0;
    }

    public static enum a {
        ROUNDED(LC.cW("3 Sig Figs")),
        COMMAS(LC.cW("With Commas")),
        TRUNCATED(LC.cW("2 Decimal Places"));

        private final String name;

        private a(String string2) {
            this.name = string2;
        }

        public static a[] supportedValues() {
            return new a[]{ROUNDED, TRUNCATED};
        }
    }
}

