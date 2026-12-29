package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: xu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13955xu1 extends AbstractC9744Uf0 {

    /* renamed from: e */
    public static final C13955xu1 f60734e;

    /* renamed from: f */
    public static final C13196tD0 f60735f = new C13196tD0(21);

    /* renamed from: a */
    public final AbstractC8331vs f60736a;

    /* renamed from: b */
    public LM0 f60737b;

    /* renamed from: c */
    public byte f60738c;

    /* renamed from: d */
    public int f60739d;

    static {
        C13955xu1 c13955xu1 = new C13955xu1();
        f60734e = c13955xu1;
        c13955xu1.f60737b = HM0.f5668b;
    }

    public C13955xu1() {
        this.f60738c = (byte) -1;
        this.f60739d = -1;
        this.f60736a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f60739d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f60737b.size(); i3++) {
            AbstractC8331vs mo3065C = this.f60737b.mo3065C(i3);
            i2 += mo3065C.size() + C1774aj.m9319j(mo3065C.size());
        }
        int size = this.f60736a.size() + this.f60737b.size() + i2;
        this.f60739d = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C9989Yt1 c9989Yt1 = new C9989Yt1(3);
        c9989Yt1.f18885d = HM0.f5668b;
        return c9989Yt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9989Yt1 c9989Yt1 = new C9989Yt1(3);
        c9989Yt1.f18885d = HM0.f5668b;
        c9989Yt1.m8716j(this);
        return c9989Yt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        for (int i = 0; i < this.f60737b.size(); i++) {
            AbstractC8331vs mo3065C = this.f60737b.mo3065C(i);
            c1774aj.m9334L(1, 2);
            c1774aj.m9332J(mo3065C.size());
            c1774aj.m9328F(mo3065C);
        }
        c1774aj.m9328F(this.f60736a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        if (this.f60738c == 1) {
            return true;
        }
        this.f60738c = (byte) 1;
        return true;
    }

    public C13955xu1(C6534ez c6534ez) {
        this.f60738c = (byte) -1;
        this.f60739d = -1;
        this.f60737b = HM0.f5668b;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n != 10) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            OP0 m29258e = c6534ez.m29258e();
                            if (!z2) {
                                this.f60737b = new HM0();
                                z2 = true;
                            }
                            this.f60737b.mo3066D(m29258e);
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.f60737b = this.f60737b.mo3068e();
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f60736a = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f60736a = c8200ts.m34760g();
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
        if (z2) {
            this.f60737b = this.f60737b.mo3068e();
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f60736a = c8200ts.m34760g();
            throw th3;
        }
        this.f60736a = c8200ts.m34760g();
    }

    public C13955xu1(C9989Yt1 c9989Yt1) {
        this.f60738c = (byte) -1;
        this.f60739d = -1;
        this.f60736a = c9989Yt1.f6518a;
    }
}
