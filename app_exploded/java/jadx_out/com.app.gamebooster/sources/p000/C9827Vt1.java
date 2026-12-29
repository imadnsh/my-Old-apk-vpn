package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Vt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9827Vt1 extends AbstractC9744Uf0 {

    /* renamed from: g */
    public static final C9827Vt1 f16555g;

    /* renamed from: h */
    public static final C13196tD0 f16556h = new C13196tD0(9);

    /* renamed from: a */
    public final AbstractC8331vs f16557a;

    /* renamed from: b */
    public int f16558b;

    /* renamed from: c */
    public int f16559c;

    /* renamed from: d */
    public OP0 f16560d;

    /* renamed from: e */
    public byte f16561e;

    /* renamed from: f */
    public int f16562f;

    static {
        C9827Vt1 c9827Vt1 = new C9827Vt1();
        f16555g = c9827Vt1;
        c9827Vt1.f16559c = 0;
        c9827Vt1.f16560d = AbstractC8331vs.f59375a;
    }

    public C9827Vt1() {
        this.f16561e = (byte) -1;
        this.f16562f = -1;
        this.f16557a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f16562f;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f16558b & 1) == 1 ? C1774aj.m9315f(1, this.f16559c) : 0;
        if ((this.f16558b & 2) == 2) {
            OP0 op0 = this.f16560d;
            m9315f += op0.size() + C1774aj.m9319j(op0.size()) + C1774aj.m9321l(2);
        }
        int size = this.f16557a.size() + m9315f;
        this.f16562f = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C9287Lt1 c9287Lt1 = new C9287Lt1(1);
        c9287Lt1.f9002e = AbstractC8331vs.f59375a;
        return c9287Lt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9287Lt1 c9287Lt1 = new C9287Lt1(1);
        c9287Lt1.f9002e = AbstractC8331vs.f59375a;
        c9287Lt1.m4569g(this);
        return c9287Lt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f16558b & 1) == 1) {
            c1774aj.m9323A(1, this.f16559c);
        }
        if ((this.f16558b & 2) == 2) {
            OP0 op0 = this.f16560d;
            c1774aj.m9334L(2, 2);
            c1774aj.m9332J(op0.size());
            c1774aj.m9328F(op0);
        }
        c1774aj.m9328F(this.f16557a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f16561e;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.f16558b;
        if ((i & 1) != 1) {
            this.f16561e = (byte) 0;
            return false;
        }
        if ((i & 2) == 2) {
            this.f16561e = (byte) 1;
            return true;
        }
        this.f16561e = (byte) 0;
        return false;
    }

    public C9827Vt1(C6534ez c6534ez) {
        this.f16561e = (byte) -1;
        this.f16562f = -1;
        boolean z = false;
        this.f16559c = 0;
        this.f16560d = AbstractC8331vs.f59375a;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        while (!z) {
            try {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        if (m29267n != 0) {
                            if (m29267n == 8) {
                                this.f16558b |= 1;
                                this.f16559c = c6534ez.m29264k();
                            } else if (m29267n != 18) {
                                if (!c6534ez.m29270q(m29267n, m9322u)) {
                                }
                            } else {
                                this.f16558b |= 2;
                                this.f16560d = c6534ez.m29258e();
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
                    this.f16557a = c8200ts.m34760g();
                    throw th2;
                }
                this.f16557a = c8200ts.m34760g();
                throw th;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f16557a = c8200ts.m34760g();
            throw th3;
        }
        this.f16557a = c8200ts.m34760g();
    }

    public C9827Vt1(C9287Lt1 c9287Lt1) {
        this.f16561e = (byte) -1;
        this.f16562f = -1;
        this.f16557a = c9287Lt1.f6518a;
    }
}
