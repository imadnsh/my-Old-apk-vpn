package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Iu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9127Iu1 extends AbstractC9744Uf0 {

    /* renamed from: g */
    public static final C9127Iu1 f6678g;

    /* renamed from: h */
    public static final C13196tD0 f6679h = new C13196tD0(26);

    /* renamed from: a */
    public final AbstractC8331vs f6680a;

    /* renamed from: b */
    public int f6681b;

    /* renamed from: c */
    public List f6682c;

    /* renamed from: d */
    public int f6683d;

    /* renamed from: e */
    public byte f6684e;

    /* renamed from: f */
    public int f6685f;

    static {
        C9127Iu1 c9127Iu1 = new C9127Iu1();
        f6678g = c9127Iu1;
        c9127Iu1.f6682c = Collections.EMPTY_LIST;
        c9127Iu1.f6683d = -1;
    }

    public C9127Iu1() {
        this.f6684e = (byte) -1;
        this.f6685f = -1;
        this.f6680a = AbstractC8331vs.f59375a;
    }

    /* renamed from: g */
    public static C9557Qt1 m3695g(C9127Iu1 c9127Iu1) {
        C9557Qt1 m6107f = C9557Qt1.m6107f();
        m6107f.m6111h(c9127Iu1);
        return m6107f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f6685f;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6682c.size(); i3++) {
            i2 += C1774aj.m9317h(1, (AbstractC0200D1) this.f6682c.get(i3));
        }
        if ((this.f6681b & 1) == 1) {
            i2 += C1774aj.m9315f(2, this.f6683d);
        }
        int size = this.f6680a.size() + i2;
        this.f6685f = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C9557Qt1.m6107f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        return m3695g(this);
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        for (int i = 0; i < this.f6682c.size(); i++) {
            c1774aj.m9325C(1, (AbstractC0200D1) this.f6682c.get(i));
        }
        if ((this.f6681b & 1) == 1) {
            c1774aj.m9323A(2, this.f6683d);
        }
        c1774aj.m9328F(this.f6680a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f6684e;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f6682c.size(); i++) {
            if (!((C8803Cu1) this.f6682c.get(i)).isInitialized()) {
                this.f6684e = (byte) 0;
                return false;
            }
        }
        this.f6684e = (byte) 1;
        return true;
    }

    public C9127Iu1(C6534ez c6534ez, X40 x40) {
        this.f6684e = (byte) -1;
        this.f6685f = -1;
        this.f6682c = Collections.EMPTY_LIST;
        this.f6683d = -1;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        if (m29267n != 0) {
                            if (m29267n == 10) {
                                if (!z2) {
                                    this.f6682c = new ArrayList();
                                    z2 = true;
                                }
                                this.f6682c.add(c6534ez.m29260g(C8803Cu1.f2270u, x40));
                            } else if (m29267n != 16) {
                                if (!c6534ez.m29270q(m29267n, m9322u)) {
                                }
                            } else {
                                this.f6681b |= 1;
                                this.f6683d = c6534ez.m29264k();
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
                if (z2) {
                    this.f6682c = Collections.unmodifiableList(this.f6682c);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f6680a = c8200ts.m34760g();
                    throw th2;
                }
                this.f6680a = c8200ts.m34760g();
                throw th;
            }
        }
        if (z2) {
            this.f6682c = Collections.unmodifiableList(this.f6682c);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f6680a = c8200ts.m34760g();
            throw th3;
        }
        this.f6680a = c8200ts.m34760g();
    }

    public C9127Iu1(C9557Qt1 c9557Qt1) {
        this.f6684e = (byte) -1;
        this.f6685f = -1;
        this.f6680a = c9557Qt1.f6518a;
    }
}
