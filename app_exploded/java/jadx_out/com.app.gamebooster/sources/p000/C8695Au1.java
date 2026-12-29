package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Au1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8695Au1 extends AbstractC9744Uf0 {

    /* renamed from: h */
    public static final C8695Au1 f643h;

    /* renamed from: i */
    public static final C13196tD0 f644i = new C13196tD0(23);

    /* renamed from: a */
    public final AbstractC8331vs f645a;

    /* renamed from: b */
    public int f646b;

    /* renamed from: c */
    public EnumC14279zu1 f647c;

    /* renamed from: d */
    public C8803Cu1 f648d;

    /* renamed from: e */
    public int f649e;

    /* renamed from: f */
    public byte f650f;

    /* renamed from: g */
    public int f651g;

    static {
        C8695Au1 c8695Au1 = new C8695Au1();
        f643h = c8695Au1;
        c8695Au1.f647c = EnumC14279zu1.INV;
        c8695Au1.f648d = C8803Cu1.f2269t;
        c8695Au1.f649e = 0;
    }

    public C8695Au1() {
        this.f650f = (byte) -1;
        this.f651g = -1;
        this.f645a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f651g;
        if (i != -1) {
            return i;
        }
        int m9314e = (this.f646b & 1) == 1 ? C1774aj.m9314e(1, this.f647c.f62113a) : 0;
        if ((this.f646b & 2) == 2) {
            m9314e += C1774aj.m9317h(2, this.f648d);
        }
        if ((this.f646b & 4) == 4) {
            m9314e += C1774aj.m9315f(3, this.f649e);
        }
        int size = this.f645a.size() + m9314e;
        this.f651g = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C14117yu1.m36227e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C14117yu1 m36227e = C14117yu1.m36227e();
        m36227e.m36229f(this);
        return m36227e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f646b & 1) == 1) {
            c1774aj.m9348z(1, this.f647c.f62113a);
        }
        if ((this.f646b & 2) == 2) {
            c1774aj.m9325C(2, this.f648d);
        }
        if ((this.f646b & 4) == 4) {
            c1774aj.m9323A(3, this.f649e);
        }
        c1774aj.m9328F(this.f645a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f650f;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f646b & 2) != 2 || this.f648d.isInitialized()) {
            this.f650f = (byte) 1;
            return true;
        }
        this.f650f = (byte) 0;
        return false;
    }

    public C8695Au1(C6534ez c6534ez, X40 x40) {
        this.f650f = (byte) -1;
        this.f651g = -1;
        EnumC14279zu1 enumC14279zu1 = EnumC14279zu1.INV;
        this.f647c = enumC14279zu1;
        this.f648d = C8803Cu1.f2269t;
        boolean z = false;
        this.f649e = 0;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        C8749Bu1 c8749Bu1 = null;
                        EnumC14279zu1 enumC14279zu12 = null;
                        if (m29267n == 8) {
                            int m29264k = c6534ez.m29264k();
                            if (m29264k == 0) {
                                enumC14279zu12 = EnumC14279zu1.IN;
                            } else if (m29264k == 1) {
                                enumC14279zu12 = EnumC14279zu1.OUT;
                            } else if (m29264k == 2) {
                                enumC14279zu12 = enumC14279zu1;
                            } else if (m29264k == 3) {
                                enumC14279zu12 = EnumC14279zu1.STAR;
                            }
                            if (enumC14279zu12 == null) {
                                m9322u.m9332J(m29267n);
                                m9322u.m9332J(m29264k);
                            } else {
                                this.f646b |= 1;
                                this.f647c = enumC14279zu12;
                            }
                        } else if (m29267n == 18) {
                            if ((this.f646b & 2) == 2) {
                                C8803Cu1 c8803Cu1 = this.f648d;
                                c8803Cu1.getClass();
                                c8749Bu1 = C8803Cu1.m1414p(c8803Cu1);
                            }
                            C8803Cu1 c8803Cu12 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                            this.f648d = c8803Cu12;
                            if (c8749Bu1 != null) {
                                c8749Bu1.m924g(c8803Cu12);
                                this.f648d = c8749Bu1.m923e();
                            }
                            this.f646b |= 2;
                        } else if (m29267n != 24) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            this.f646b |= 4;
                            this.f649e = c6534ez.m29264k();
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f645a = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f645a = c8200ts.m34760g();
                    throw th;
                }
            } catch (InvalidProtocolBufferException e) {
                e.f51159a = this;
                throw e;
            } catch (IOException e2) {
                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                invalidProtocolBufferException.f51159a = this;
                throw invalidProtocolBufferException;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f645a = c8200ts.m34760g();
            throw th3;
        }
        this.f645a = c8200ts.m34760g();
    }

    public C8695Au1(C14117yu1 c14117yu1) {
        this.f650f = (byte) -1;
        this.f651g = -1;
        this.f645a = c14117yu1.f6518a;
    }
}
