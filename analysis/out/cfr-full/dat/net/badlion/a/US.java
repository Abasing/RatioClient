/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import net.badlion.a.UC;
import net.badlion.a.UI;
import net.badlion.a.UJ;
import net.badlion.a.UL;
import net.badlion.a.UP;
import net.badlion.a.VA;
import net.badlion.a.VB;
import net.badlion.a.VC;
import net.badlion.a.VF;
import net.badlion.a.VI;
import net.badlion.a.VL;
import net.badlion.a.VM;
import net.badlion.a.VT;
import net.badlion.a.VU;
import net.badlion.a.VV;
import net.badlion.a.Vc;
import net.badlion.a.Vf;
import net.badlion.a.Vg;
import net.badlion.a.Vp;
import net.badlion.a.Vq;
import net.badlion.a.Vt;
import net.badlion.a.Vu;
import net.badlion.a.Vv;
import net.badlion.a.Vw;
import net.badlion.a.Vx;
import net.badlion.a.Vy;
import net.badlion.a.WB;
import net.badlion.a.WC;
import net.badlion.a.WJ;
import net.badlion.a.WM;
import net.badlion.a.Wd;
import net.badlion.a.Wm;
import net.badlion.a.Wr;
import net.badlion.a.XB;
import net.badlion.a.XK;
import net.badlion.a.XU;
import net.badlion.a.XX;
import net.badlion.a.Xh;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Xw;
import net.badlion.a.Yb;
import net.badlion.a.Yc;
import net.badlion.a.Ye;
import net.badlion.a.Yf;
import net.badlion.a.aAg;
import net.badlion.a.aBP;
import net.badlion.a.aJr;
import net.badlion.a.aJs;
import net.badlion.a.aJt;
import net.badlion.a.asO;
import net.badlion.clientcommon.util.ck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Us {
    public boolean UC();

    public void UD();

    public File UE();

    public int UF();

    public int UG();

    public int UH();

    public int UI();

    public int UJ();

    public int UK();

    @aBP
    public WC getGameSettings();

    public VL lT();

    public void e(VL var1);

    public int UL();

    public VB UM();

    public WM dG(String var1);

    public Vx UN();

    public Vt UO();

    public UP UP();

    public UP UQ();

    public XB UR();

    @Nullable
    public Wr US();

    public void k(Wr var1);

    public Wm UT();

    public Xw UU();

    public boolean isUnicode();

    public Wd UV();

    public Vf UW();

    public Vc UX();

    public VF UY();

    public Vy UZ();

    public VU Va();

    public String d(String var1, Object ... var2);

    public boolean dH(String var1);

    public Yc kA();

    public void Vb();

    @aBP
    public Vw getRenderManager();

    public VT Vc();

    public long Vd();

    public Vu Ve();

    public boolean Vf();

    public void Vg();

    public void Vh();

    public void a(aAg var1);

    public void shutdown();

    public boolean Vi();

    public UI Vj();

    public void d(UI var1);

    public void Vk();

    public Vq Vl();

    public String Vm();

    public File Vn();

    public int kY();

    public int kZ();

    public boolean cG(int var1);

    public boolean isKeyDown(int var1);

    public String getKeyName(int var1);

    public void dw(boolean var1);

    public void setCursorPosition(int var1, int var2);

    public int Vo();

    public void dI(String var1);

    public void b(URI var1);

    public void k(File var1);

    public VM Vp();

    public Yb Vq();

    public Ye Vr();

    public boolean Vs();

    public boolean Vt();

    public boolean Vu();

    public void a(String var1, String var2, String var3, String var4, Xh var5);

    public VV Vv();

    public XK Vw();

    public void frameResize(int var1, int var2);

    public void frameReset();

    public void tick();

    public void cT(boolean var1);

    public VA Vx();

    public void n(float var1, float var2, float var3);

    public void o(float var1, float var2, float var3);

    public void a(WJ var1, float var2);

    public void a(WJ var1, float var2, float var3, float var4, float var5, float var6);

    public boolean b(WJ var1, float var2);

    public void c(WJ var1, float var2);

    public void a(ck var1, float var2);

    public void q(Runnable var1);

    public String Vy();

    public int Vz();

    public void dx(boolean var1);

    @aBP
    public boolean isMainThread();

    public VC a(XX var1, Yc var2, Xk var3);

    public Vv VA();

    public void a(String var1, String var2, Object var3, aJs var4, aJt var5, aJr var6, boolean var7, boolean var8, boolean var9);

    public String dJ(String var1);

    public void VB();

    public boolean VC();

    public void cH(int var1);

    public void b(String var1, byte[] var2);

    public void k(String var1, String var2);

    public UL VD();

    public Vp VE();

    public void VF();

    public Collection<UJ> VG();

    public boolean VH();

    public int VI();

    public int VJ();

    public int getProtocolVersion();

    public String getVersionName();

    public InetSocketAddress j(String var1, int var2);

    public String VK();

    public VI VL();

    public UC VM();

    public void dK(String var1);

    public String[] VN();

    public String VO();

    public boolean dL(String var1);

    public void VP();

    public void VQ();

    public boolean VR();

    @NotNull
    public int[] VS();

    public void aQ(int var1, int var2);

    public void a(@Nullable Xl var1, @Nullable Xl var2, int var3, int var4, int var5);

    public int k(WJ var1);

    public XU e(UI var1);

    public void a(Yf var1, int var2);

    public void a(XU var1, @Nullable float[] var2);

    public float VT();

    public int VU();

    public List<String> VV();

    public Optional<Xk> VW();

    public List<asO.a> a(int var1, Vg var2, boolean var3);

    public WB VX();

    default public int VY() {
        return 0;
    }
}

