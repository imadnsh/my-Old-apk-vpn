package p000;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: Us1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9771Us1 {

    /* renamed from: a */
    public int f15775a;

    /* renamed from: b */
    public int f15776b;

    /* renamed from: c */
    public int f15777c;

    /* renamed from: d */
    public int f15778d;

    /* renamed from: e */
    public int f15779e;

    /* renamed from: f */
    public int f15780f;

    /* renamed from: g */
    public boolean f15781g;

    /* renamed from: h */
    public final C9960Yf0 f15782h;

    public C9771Us1(C9960Yf0 c9960Yf0) {
        c9960Yf0.getClass();
        this.f15782h = c9960Yf0;
        this.f15777c = 0;
        this.f15776b = 0;
        this.f15778d = 0;
        this.f15780f = 0;
        this.f15779e = 0;
        this.f15775a = 0;
    }

    /* renamed from: a */
    public final boolean m7443a(C12802qq1 c12802qq1) {
        int read;
        int i = this.f15779e;
        while (this.f15775a != 6 && (read = c12802qq1.read()) != -1) {
            try {
                int i2 = this.f15777c;
                this.f15777c = i2 + 1;
                if (this.f15781g) {
                    this.f15775a = 6;
                    this.f15781g = false;
                    return false;
                }
                int i3 = this.f15775a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    this.f15775a = 5;
                                } else if (i3 != 5) {
                                    AbstractC8978Ga2.m2710o(false);
                                } else {
                                    int i4 = ((this.f15776b << 8) + read) - 2;
                                    H02.m2921V(c12802qq1, i4);
                                    this.f15777c += i4;
                                    this.f15775a = 2;
                                }
                            } else if (read == 255) {
                                this.f15775a = 3;
                            } else if (read == 0) {
                                this.f15775a = 2;
                            } else if (read == 217) {
                                this.f15781g = true;
                                int i5 = i2 - 1;
                                int i6 = this.f15778d;
                                if (i6 > 0) {
                                    this.f15780f = i5;
                                }
                                this.f15778d = i6 + 1;
                                this.f15779e = i6;
                                this.f15775a = 2;
                            } else {
                                if (read == 218) {
                                    int i7 = i2 - 1;
                                    int i8 = this.f15778d;
                                    if (i8 > 0) {
                                        this.f15780f = i7;
                                    }
                                    this.f15778d = i8 + 1;
                                    this.f15779e = i8;
                                }
                                if (read != 1 && ((read < 208 || read > 215) && read != 217 && read != 216)) {
                                    this.f15775a = 4;
                                }
                                this.f15775a = 2;
                            }
                        } else if (read == 255) {
                            this.f15775a = 3;
                        }
                    } else if (read == 216) {
                        this.f15775a = 2;
                    } else {
                        this.f15775a = 6;
                    }
                } else if (read == 255) {
                    this.f15775a = 1;
                } else {
                    this.f15775a = 6;
                }
                this.f15776b = read;
            } catch (IOException e) {
                AbstractC1676ZI.m8914N(e);
                throw null;
            }
        }
        return (this.f15775a == 6 || this.f15779e == i) ? false : true;
    }

    /* renamed from: b */
    public final boolean m7444b(F00 f00) {
        if (this.f15775a == 6 || f00.m2057p() <= this.f15777c) {
            return false;
        }
        InputStream m2056i = f00.m2056i();
        m2056i.getClass();
        C9960Yf0 c9960Yf0 = this.f15782h;
        C12802qq1 c12802qq1 = new C12802qq1(m2056i, (byte[]) c9960Yf0.get(16384), c9960Yf0);
        try {
            try {
                H02.m2921V(c12802qq1, this.f15777c);
                return m7443a(c12802qq1);
            } catch (IOException e) {
                AbstractC1676ZI.m8914N(e);
                throw null;
            }
        } finally {
            AbstractC1922az.m10493b(c12802qq1);
        }
    }
}
