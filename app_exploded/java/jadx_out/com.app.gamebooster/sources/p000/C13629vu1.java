package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: vu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13629vu1 extends AbstractC9744Uf0 {

    /* renamed from: h */
    public static final C13629vu1 f59394h;

    /* renamed from: i */
    public static final C13196tD0 f59395i = new C13196tD0(20);

    /* renamed from: a */
    public final AbstractC8331vs f59396a;

    /* renamed from: b */
    public int f59397b;

    /* renamed from: c */
    public int f59398c;

    /* renamed from: d */
    public int f59399d;

    /* renamed from: e */
    public EnumC13466uu1 f59400e;

    /* renamed from: f */
    public byte f59401f;

    /* renamed from: g */
    public int f59402g;

    static {
        C13629vu1 c13629vu1 = new C13629vu1();
        f59394h = c13629vu1;
        c13629vu1.f59398c = -1;
        c13629vu1.f59399d = 0;
        c13629vu1.f59400e = EnumC13466uu1.PACKAGE;
    }

    public C13629vu1() {
        this.f59401f = (byte) -1;
        this.f59402g = -1;
        this.f59396a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f59402g;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f59397b & 1) == 1 ? C1774aj.m9315f(1, this.f59398c) : 0;
        if ((this.f59397b & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f59399d);
        }
        if ((this.f59397b & 4) == 4) {
            m9315f += C1774aj.m9314e(3, this.f59400e.f58714a);
        }
        int size = this.f59396a.size() + m9315f;
        this.f59402g = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C13303tu1.m34763e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C13303tu1 m34763e = C13303tu1.m34763e();
        m34763e.m34765f(this);
        return m34763e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f59397b & 1) == 1) {
            c1774aj.m9323A(1, this.f59398c);
        }
        if ((this.f59397b & 2) == 2) {
            c1774aj.m9323A(2, this.f59399d);
        }
        if ((this.f59397b & 4) == 4) {
            c1774aj.m9348z(3, this.f59400e.f58714a);
        }
        c1774aj.m9328F(this.f59396a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f59401f;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f59397b & 2) == 2) {
            this.f59401f = (byte) 1;
            return true;
        }
        this.f59401f = (byte) 0;
        return false;
    }

    public C13629vu1(C6534ez c6534ez) {
        EnumC13466uu1 enumC13466uu1;
        this.f59401f = (byte) -1;
        this.f59402g = -1;
        this.f59398c = -1;
        boolean z = false;
        this.f59399d = 0;
        EnumC13466uu1 enumC13466uu12 = EnumC13466uu1.PACKAGE;
        this.f59400e = enumC13466uu12;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f59397b |= 1;
                            this.f59398c = c6534ez.m29264k();
                        } else if (m29267n == 16) {
                            this.f59397b |= 2;
                            this.f59399d = c6534ez.m29264k();
                        } else if (m29267n != 24) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            int m29264k = c6534ez.m29264k();
                            if (m29264k == 0) {
                                enumC13466uu1 = EnumC13466uu1.CLASS;
                            } else if (m29264k != 1) {
                                enumC13466uu1 = m29264k != 2 ? null : EnumC13466uu1.LOCAL;
                            } else {
                                enumC13466uu1 = enumC13466uu12;
                            }
                            if (enumC13466uu1 == null) {
                                m9322u.m9332J(m29267n);
                                m9322u.m9332J(m29264k);
                            } else {
                                this.f59397b |= 4;
                                this.f59400e = enumC13466uu1;
                            }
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
                    this.f59396a = c8200ts.m34760g();
                    throw th2;
                }
                this.f59396a = c8200ts.m34760g();
                throw th;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f59396a = c8200ts.m34760g();
            throw th3;
        }
        this.f59396a = c8200ts.m34760g();
    }

    public C13629vu1(C13303tu1 c13303tu1) {
        this.f59401f = (byte) -1;
        this.f59402g = -1;
        this.f59396a = c13303tu1.f6518a;
    }
}
