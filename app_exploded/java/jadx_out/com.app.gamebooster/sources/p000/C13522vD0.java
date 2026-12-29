package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: vD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13522vD0 extends AbstractC9744Uf0 {

    /* renamed from: g */
    public static final C13522vD0 f58907g;

    /* renamed from: h */
    public static final C13196tD0 f58908h = new C13196tD0(0);

    /* renamed from: a */
    public final AbstractC8331vs f58909a;

    /* renamed from: b */
    public int f58910b;

    /* renamed from: c */
    public int f58911c;

    /* renamed from: d */
    public int f58912d;

    /* renamed from: e */
    public byte f58913e;

    /* renamed from: f */
    public int f58914f;

    static {
        C13522vD0 c13522vD0 = new C13522vD0();
        f58907g = c13522vD0;
        c13522vD0.f58911c = 0;
        c13522vD0.f58912d = 0;
    }

    public C13522vD0() {
        this.f58913e = (byte) -1;
        this.f58914f = -1;
        this.f58909a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f58914f;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f58910b & 1) == 1 ? C1774aj.m9315f(1, this.f58911c) : 0;
        if ((this.f58910b & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f58912d);
        }
        int size = this.f58909a.size() + m9315f;
        this.f58914f = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return new C13359uD0(0);
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C13359uD0 c13359uD0 = new C13359uD0(0);
        c13359uD0.m34861f(this);
        return c13359uD0;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f58910b & 1) == 1) {
            c1774aj.m9323A(1, this.f58911c);
        }
        if ((this.f58910b & 2) == 2) {
            c1774aj.m9323A(2, this.f58912d);
        }
        c1774aj.m9328F(this.f58909a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        if (this.f58913e == 1) {
            return true;
        }
        this.f58913e = (byte) 1;
        return true;
    }

    public C13522vD0(C6534ez c6534ez) {
        this.f58913e = (byte) -1;
        this.f58914f = -1;
        boolean z = false;
        this.f58911c = 0;
        this.f58912d = 0;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f58910b |= 1;
                            this.f58911c = c6534ez.m29264k();
                        } else if (m29267n != 16) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            this.f58910b |= 2;
                            this.f58912d = c6534ez.m29264k();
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
                    this.f58909a = c8200ts.m34760g();
                    throw th2;
                }
                this.f58909a = c8200ts.m34760g();
                throw th;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f58909a = c8200ts.m34760g();
            throw th3;
        }
        this.f58909a = c8200ts.m34760g();
    }

    public C13522vD0(C13359uD0 c13359uD0) {
        this.f58913e = (byte) -1;
        this.f58914f = -1;
        this.f58909a = c13359uD0.f6518a;
    }
}
