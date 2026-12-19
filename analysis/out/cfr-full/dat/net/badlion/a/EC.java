/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.eB;
import net.badlion.a.eE;

public class eC {
    public byte pQ;
    public byte pR;
    public List<eE> pS = new ArrayList<eE>();

    public eC(String string, int n2) {
        this.pQ = this.aj(string);
        this.pR = (byte)n2;
    }

    private byte aj(String string) {
        switch (string) {
            case "location": {
                return 1;
            }
            case "rotation": {
                return 2;
            }
            case "scale": {
                return 3;
            }
        }
        return 0;
    }

    public float v(float f2) {
        int n2 = this.pS.size();
        if (n2 <= 0) {
            return 0.0f;
        }
        if (n2 == 1) {
            return this.pS.get((int)0).value;
        }
        eE eE2 = this.pS.get(0);
        if ((float)eE2.pT > f2) {
            return eE2.value;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            eE2 = this.pS.get(i2);
            if (!((float)eE2.pT > f2) || i2 == 0) continue;
            eE eE3 = this.pS.get(i2 - 1);
            float f3 = (f2 - (float)eE3.pT) / (float)(eE2.pT - eE3.pT);
            return eE3.a(f3, eE2);
        }
        return eE2.value;
    }

    public eE b(float f2, boolean bl2) {
        int n2 = this.pS.size();
        if (n2 == 0) {
            return null;
        }
        if (n2 == 1) {
            return this.pS.get(0);
        }
        eE eE2 = null;
        for (int i2 = 0; i2 < n2; ++i2) {
            eE2 = this.pS.get(i2);
            if (!((float)eE2.pT > f2) || i2 == 0) continue;
            return bl2 ? eE2 : this.pS.get(i2 - 1);
        }
        return eE2;
    }

    public void a(eB eB2, float f2) {
        if (this.pQ == 1) {
            if (this.pR == 0) {
                eB2.x = this.v(f2);
            } else if (this.pR == 1) {
                eB2.y = this.v(f2);
            } else if (this.pR == 2) {
                eB2.z = this.v(f2);
            }
        } else if (this.pQ == 2) {
            if (this.pR == 0) {
                eB2.pA = this.v(f2);
            } else if (this.pR == 1) {
                eB2.pB = this.v(f2);
            } else if (this.pR == 2) {
                eB2.pC = this.v(f2);
            }
        } else if (this.pQ == 3) {
            if (this.pR == 0) {
                eB2.dK = this.v(f2);
            } else if (this.pR == 1) {
                eB2.dL = this.v(f2);
            } else if (this.pR == 2) {
                eB2.dM = this.v(f2);
            }
        }
    }

    public void a(eB eB2, float f2, float f3) {
        float f4 = this.v(f2);
        if (this.pQ == 1) {
            if (this.pR == 0) {
                eB2.x = f4 + (eB2.x - f4) * f3;
            } else if (this.pR == 1) {
                eB2.y = f4 + (eB2.y - f4) * f3;
            } else if (this.pR == 2) {
                eB2.z = f4 + (eB2.z - f4) * f3;
            }
        } else if (this.pQ == 2) {
            if (this.pR == 0) {
                eB2.pA = f4 + (eB2.pA - f4) * f3;
            } else if (this.pR == 1) {
                eB2.pB = f4 + (eB2.pB - f4) * f3;
            } else if (this.pR == 2) {
                eB2.pC = f4 + (eB2.pC - f4) * f3;
            }
        } else if (this.pQ == 3) {
            if (this.pR == 0) {
                eB2.dK = f4 + (eB2.dK - f4) * f3;
            } else if (this.pR == 1) {
                eB2.dL = f4 + (eB2.dL - f4) * f3;
            } else if (this.pR == 2) {
                eB2.dM = f4 + (eB2.dM - f4) * f3;
            }
        }
    }
}

