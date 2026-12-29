package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Pt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9503Pt1 extends AbstractC9744Uf0 {

    /* renamed from: g */
    public static final C9503Pt1 f11991g;

    /* renamed from: h */
    public static final C13196tD0 f11992h = new C13196tD0(6);

    /* renamed from: a */
    public final AbstractC8331vs f11993a;

    /* renamed from: b */
    public int f11994b;

    /* renamed from: c */
    public int f11995c;

    /* renamed from: d */
    public C9449Ot1 f11996d;

    /* renamed from: e */
    public byte f11997e;

    /* renamed from: f */
    public int f11998f;

    static {
        C9503Pt1 c9503Pt1 = new C9503Pt1();
        f11991g = c9503Pt1;
        c9503Pt1.f11995c = 0;
        c9503Pt1.f11996d = C9449Ot1.f11193p;
    }

    public C9503Pt1() {
        this.f11997e = (byte) -1;
        this.f11998f = -1;
        this.f11993a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f11998f;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f11994b & 1) == 1 ? C1774aj.m9315f(1, this.f11995c) : 0;
        if ((this.f11994b & 2) == 2) {
            m9315f += C1774aj.m9317h(2, this.f11996d);
        }
        int size = this.f11993a.size() + m9315f;
        this.f11998f = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C9287Lt1 c9287Lt1 = new C9287Lt1(0);
        c9287Lt1.f9002e = C9449Ot1.f11193p;
        return c9287Lt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9287Lt1 c9287Lt1 = new C9287Lt1(0);
        c9287Lt1.f9002e = C9449Ot1.f11193p;
        c9287Lt1.m4568f(this);
        return c9287Lt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f11994b & 1) == 1) {
            c1774aj.m9323A(1, this.f11995c);
        }
        if ((this.f11994b & 2) == 2) {
            c1774aj.m9325C(2, this.f11996d);
        }
        c1774aj.m9328F(this.f11993a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f11997e;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.f11994b;
        if ((i & 1) != 1) {
            this.f11997e = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.f11997e = (byte) 0;
            return false;
        }
        if (this.f11996d.isInitialized()) {
            this.f11997e = (byte) 1;
            return true;
        }
        this.f11997e = (byte) 0;
        return false;
    }

    public C9503Pt1(C6534ez c6534ez, X40 x40) {
        C9341Mt1 c9341Mt1;
        this.f11997e = (byte) -1;
        this.f11998f = -1;
        boolean z = false;
        this.f11995c = 0;
        this.f11996d = C9449Ot1.f11193p;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        while (!z) {
            try {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        if (m29267n != 0) {
                            if (m29267n == 8) {
                                this.f11994b |= 1;
                                this.f11995c = c6534ez.m29264k();
                            } else if (m29267n != 18) {
                                if (!c6534ez.m29270q(m29267n, m9322u)) {
                                }
                            } else {
                                if ((this.f11994b & 2) == 2) {
                                    C9449Ot1 c9449Ot1 = this.f11996d;
                                    c9449Ot1.getClass();
                                    c9341Mt1 = C9449Ot1.m5426h(c9449Ot1);
                                } else {
                                    c9341Mt1 = null;
                                }
                                C9449Ot1 c9449Ot12 = (C9449Ot1) c6534ez.m29260g(C9449Ot1.f11194q, x40);
                                this.f11996d = c9449Ot12;
                                if (c9341Mt1 != null) {
                                    c9341Mt1.m4837f(c9449Ot12);
                                    this.f11996d = c9341Mt1.m4836d();
                                }
                                this.f11994b |= 2;
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        e.f51159a = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                    invalidProtocolBufferException.f51159a = this;
                    throw invalidProtocolBufferException;
                }
            } catch (Throwable th) {
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f11993a = c8200ts.m34760g();
                    throw th2;
                }
                this.f11993a = c8200ts.m34760g();
                throw th;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f11993a = c8200ts.m34760g();
            throw th3;
        }
        this.f11993a = c8200ts.m34760g();
    }

    public C9503Pt1(C9287Lt1 c9287Lt1) {
        this.f11997e = (byte) -1;
        this.f11998f = -1;
        this.f11993a = c9287Lt1.f6518a;
    }
}
