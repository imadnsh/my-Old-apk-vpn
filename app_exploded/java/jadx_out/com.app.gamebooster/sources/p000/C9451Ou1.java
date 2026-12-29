package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Ou1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9451Ou1 extends AbstractC9744Uf0 {

    /* renamed from: k */
    public static final C9451Ou1 f11241k;

    /* renamed from: l */
    public static final C13196tD0 f11242l = new C13196tD0(28);

    /* renamed from: a */
    public final AbstractC8331vs f11243a;

    /* renamed from: b */
    public int f11244b;

    /* renamed from: c */
    public int f11245c;

    /* renamed from: d */
    public int f11246d;

    /* renamed from: e */
    public EnumC9343Mu1 f11247e;

    /* renamed from: f */
    public int f11248f;

    /* renamed from: g */
    public int f11249g;

    /* renamed from: h */
    public EnumC9397Nu1 f11250h;

    /* renamed from: i */
    public byte f11251i;

    /* renamed from: j */
    public int f11252j;

    static {
        C9451Ou1 c9451Ou1 = new C9451Ou1();
        f11241k = c9451Ou1;
        c9451Ou1.f11245c = 0;
        c9451Ou1.f11246d = 0;
        c9451Ou1.f11247e = EnumC9343Mu1.ERROR;
        c9451Ou1.f11248f = 0;
        c9451Ou1.f11249g = 0;
        c9451Ou1.f11250h = EnumC9397Nu1.LANGUAGE_VERSION;
    }

    public C9451Ou1() {
        this.f11251i = (byte) -1;
        this.f11252j = -1;
        this.f11243a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f11252j;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f11244b & 1) == 1 ? C1774aj.m9315f(1, this.f11245c) : 0;
        if ((this.f11244b & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f11246d);
        }
        if ((this.f11244b & 4) == 4) {
            m9315f += C1774aj.m9314e(3, this.f11247e.f9745a);
        }
        if ((this.f11244b & 8) == 8) {
            m9315f += C1774aj.m9315f(4, this.f11248f);
        }
        if ((this.f11244b & 16) == 16) {
            m9315f += C1774aj.m9315f(5, this.f11249g);
        }
        if ((this.f11244b & 32) == 32) {
            m9315f += C1774aj.m9314e(6, this.f11250h.f10533a);
        }
        int size = this.f11243a.size() + m9315f;
        this.f11252j = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C9289Lu1.m4575e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9289Lu1 m4575e = C9289Lu1.m4575e();
        m4575e.m4577f(this);
        return m4575e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f11244b & 1) == 1) {
            c1774aj.m9323A(1, this.f11245c);
        }
        if ((this.f11244b & 2) == 2) {
            c1774aj.m9323A(2, this.f11246d);
        }
        if ((this.f11244b & 4) == 4) {
            c1774aj.m9348z(3, this.f11247e.f9745a);
        }
        if ((this.f11244b & 8) == 8) {
            c1774aj.m9323A(4, this.f11248f);
        }
        if ((this.f11244b & 16) == 16) {
            c1774aj.m9323A(5, this.f11249g);
        }
        if ((this.f11244b & 32) == 32) {
            c1774aj.m9348z(6, this.f11250h.f10533a);
        }
        c1774aj.m9328F(this.f11243a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        if (this.f11251i == 1) {
            return true;
        }
        this.f11251i = (byte) 1;
        return true;
    }

    public C9451Ou1(C6534ez c6534ez) {
        this.f11251i = (byte) -1;
        this.f11252j = -1;
        boolean z = false;
        this.f11245c = 0;
        this.f11246d = 0;
        EnumC9343Mu1 enumC9343Mu1 = EnumC9343Mu1.ERROR;
        this.f11247e = enumC9343Mu1;
        this.f11248f = 0;
        this.f11249g = 0;
        EnumC9397Nu1 enumC9397Nu1 = EnumC9397Nu1.LANGUAGE_VERSION;
        this.f11250h = enumC9397Nu1;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f11244b |= 1;
                            this.f11245c = c6534ez.m29264k();
                        } else if (m29267n != 16) {
                            EnumC9397Nu1 enumC9397Nu12 = null;
                            EnumC9343Mu1 enumC9343Mu12 = null;
                            if (m29267n == 24) {
                                int m29264k = c6534ez.m29264k();
                                if (m29264k == 0) {
                                    enumC9343Mu12 = EnumC9343Mu1.WARNING;
                                } else if (m29264k == 1) {
                                    enumC9343Mu12 = enumC9343Mu1;
                                } else if (m29264k == 2) {
                                    enumC9343Mu12 = EnumC9343Mu1.HIDDEN;
                                }
                                if (enumC9343Mu12 == null) {
                                    m9322u.m9332J(m29267n);
                                    m9322u.m9332J(m29264k);
                                } else {
                                    this.f11244b |= 4;
                                    this.f11247e = enumC9343Mu12;
                                }
                            } else if (m29267n == 32) {
                                this.f11244b |= 8;
                                this.f11248f = c6534ez.m29264k();
                            } else if (m29267n == 40) {
                                this.f11244b |= 16;
                                this.f11249g = c6534ez.m29264k();
                            } else if (m29267n != 48) {
                                if (!c6534ez.m29270q(m29267n, m9322u)) {
                                }
                            } else {
                                int m29264k2 = c6534ez.m29264k();
                                if (m29264k2 == 0) {
                                    enumC9397Nu12 = enumC9397Nu1;
                                } else if (m29264k2 == 1) {
                                    enumC9397Nu12 = EnumC9397Nu1.COMPILER_VERSION;
                                } else if (m29264k2 == 2) {
                                    enumC9397Nu12 = EnumC9397Nu1.API_VERSION;
                                }
                                if (enumC9397Nu12 == null) {
                                    m9322u.m9332J(m29267n);
                                    m9322u.m9332J(m29264k2);
                                } else {
                                    this.f11244b |= 32;
                                    this.f11250h = enumC9397Nu12;
                                }
                            }
                        } else {
                            this.f11244b |= 2;
                            this.f11246d = c6534ez.m29264k();
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    e.f51159a = this;
                    throw e;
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
                    this.f11243a = c8200ts.m34760g();
                    throw th2;
                }
                this.f11243a = c8200ts.m34760g();
                throw th;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f11243a = c8200ts.m34760g();
            throw th3;
        }
        this.f11243a = c8200ts.m34760g();
    }

    public C9451Ou1(C9289Lu1 c9289Lu1) {
        this.f11251i = (byte) -1;
        this.f11252j = -1;
        this.f11243a = c9289Lu1.f6518a;
    }
}
