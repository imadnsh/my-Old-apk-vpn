package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Cu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8803Cu1 extends AbstractC9420Of0 {

    /* renamed from: t */
    public static final C8803Cu1 f2269t;

    /* renamed from: u */
    public static final C13196tD0 f2270u = new C13196tD0(22);

    /* renamed from: b */
    public final AbstractC8331vs f2271b;

    /* renamed from: c */
    public int f2272c;

    /* renamed from: d */
    public List f2273d;

    /* renamed from: e */
    public boolean f2274e;

    /* renamed from: f */
    public int f2275f;

    /* renamed from: g */
    public C8803Cu1 f2276g;

    /* renamed from: h */
    public int f2277h;

    /* renamed from: i */
    public int f2278i;

    /* renamed from: j */
    public int f2279j;

    /* renamed from: k */
    public int f2280k;

    /* renamed from: l */
    public int f2281l;

    /* renamed from: m */
    public C8803Cu1 f2282m;

    /* renamed from: n */
    public int f2283n;

    /* renamed from: o */
    public C8803Cu1 f2284o;

    /* renamed from: p */
    public int f2285p;

    /* renamed from: q */
    public int f2286q;

    /* renamed from: r */
    public byte f2287r;

    /* renamed from: s */
    public int f2288s;

    static {
        C8803Cu1 c8803Cu1 = new C8803Cu1();
        f2269t = c8803Cu1;
        c8803Cu1.m1416o();
    }

    public C8803Cu1(C8749Bu1 c8749Bu1) {
        super(c8749Bu1);
        this.f2287r = (byte) -1;
        this.f2288s = -1;
        this.f2271b = c8749Bu1.f6518a;
    }

    /* renamed from: p */
    public static C8749Bu1 m1414p(C8803Cu1 c8803Cu1) {
        C8749Bu1 m922f = C8749Bu1.m922f();
        m922f.m924g(c8803Cu1);
        return m922f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f2288s;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f2272c & 4096) == 4096 ? C1774aj.m9315f(1, this.f2286q) : 0;
        for (int i2 = 0; i2 < this.f2273d.size(); i2++) {
            m9315f += C1774aj.m9317h(2, (AbstractC0200D1) this.f2273d.get(i2));
        }
        if ((this.f2272c & 1) == 1) {
            m9315f += C1774aj.m9321l(3) + 1;
        }
        if ((this.f2272c & 2) == 2) {
            m9315f += C1774aj.m9315f(4, this.f2275f);
        }
        if ((this.f2272c & 4) == 4) {
            m9315f += C1774aj.m9317h(5, this.f2276g);
        }
        if ((this.f2272c & 16) == 16) {
            m9315f += C1774aj.m9315f(6, this.f2278i);
        }
        if ((this.f2272c & 32) == 32) {
            m9315f += C1774aj.m9315f(7, this.f2279j);
        }
        if ((this.f2272c & 8) == 8) {
            m9315f += C1774aj.m9315f(8, this.f2277h);
        }
        if ((this.f2272c & 64) == 64) {
            m9315f += C1774aj.m9315f(9, this.f2280k);
        }
        if ((this.f2272c & 256) == 256) {
            m9315f += C1774aj.m9317h(10, this.f2282m);
        }
        if ((this.f2272c & 512) == 512) {
            m9315f += C1774aj.m9315f(11, this.f2283n);
        }
        if ((this.f2272c & 128) == 128) {
            m9315f += C1774aj.m9315f(12, this.f2281l);
        }
        if ((this.f2272c & 1024) == 1024) {
            m9315f += C1774aj.m9317h(13, this.f2284o);
        }
        if ((this.f2272c & 2048) == 2048) {
            m9315f += C1774aj.m9315f(14, this.f2285p);
        }
        int size = this.f2271b.size() + m5307h() + m9315f;
        this.f2288s = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C8749Bu1.m922f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f2272c & 4096) == 4096) {
            c1774aj.m9323A(1, this.f2286q);
        }
        for (int i = 0; i < this.f2273d.size(); i++) {
            c1774aj.m9325C(2, (AbstractC0200D1) this.f2273d.get(i));
        }
        if ((this.f2272c & 1) == 1) {
            boolean z = this.f2274e;
            c1774aj.m9334L(3, 0);
            c1774aj.m9327E(z ? 1 : 0);
        }
        if ((this.f2272c & 2) == 2) {
            c1774aj.m9323A(4, this.f2275f);
        }
        if ((this.f2272c & 4) == 4) {
            c1774aj.m9325C(5, this.f2276g);
        }
        if ((this.f2272c & 16) == 16) {
            c1774aj.m9323A(6, this.f2278i);
        }
        if ((this.f2272c & 32) == 32) {
            c1774aj.m9323A(7, this.f2279j);
        }
        if ((this.f2272c & 8) == 8) {
            c1774aj.m9323A(8, this.f2277h);
        }
        if ((this.f2272c & 64) == 64) {
            c1774aj.m9323A(9, this.f2280k);
        }
        if ((this.f2272c & 256) == 256) {
            c1774aj.m9325C(10, this.f2282m);
        }
        if ((this.f2272c & 512) == 512) {
            c1774aj.m9323A(11, this.f2283n);
        }
        if ((this.f2272c & 128) == 128) {
            c1774aj.m9323A(12, this.f2281l);
        }
        if ((this.f2272c & 1024) == 1024) {
            c1774aj.m9325C(13, this.f2284o);
        }
        if ((this.f2272c & 2048) == 2048) {
            c1774aj.m9323A(14, this.f2285p);
        }
        c11197gz2.m29972w(200, c1774aj);
        c1774aj.m9328F(this.f2271b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f2269t;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f2287r;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f2273d.size(); i++) {
            if (!((C8695Au1) this.f2273d.get(i)).isInitialized()) {
                this.f2287r = (byte) 0;
                return false;
            }
        }
        if ((this.f2272c & 4) == 4 && !this.f2276g.isInitialized()) {
            this.f2287r = (byte) 0;
            return false;
        }
        if ((this.f2272c & 256) == 256 && !this.f2282m.isInitialized()) {
            this.f2287r = (byte) 0;
            return false;
        }
        if ((this.f2272c & 1024) == 1024 && !this.f2284o.isInitialized()) {
            this.f2287r = (byte) 0;
            return false;
        }
        if (m5306g()) {
            this.f2287r = (byte) 1;
            return true;
        }
        this.f2287r = (byte) 0;
        return false;
    }

    /* renamed from: n */
    public final boolean m1415n() {
        return (this.f2272c & 16) == 16;
    }

    /* renamed from: o */
    public final void m1416o() {
        this.f2273d = Collections.EMPTY_LIST;
        this.f2274e = false;
        this.f2275f = 0;
        C8803Cu1 c8803Cu1 = f2269t;
        this.f2276g = c8803Cu1;
        this.f2277h = 0;
        this.f2278i = 0;
        this.f2279j = 0;
        this.f2280k = 0;
        this.f2281l = 0;
        this.f2282m = c8803Cu1;
        this.f2283n = 0;
        this.f2284o = c8803Cu1;
        this.f2285p = 0;
        this.f2286q = 0;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final C8749Bu1 mo371c() {
        return m1414p(this);
    }

    public C8803Cu1() {
        this.f2287r = (byte) -1;
        this.f2288s = -1;
        this.f2271b = AbstractC8331vs.f59375a;
    }

    public C8803Cu1(C6534ez c6534ez, X40 x40) {
        this.f2287r = (byte) -1;
        this.f2288s = -1;
        m1416o();
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    C13196tD0 c13196tD0 = f2270u;
                    C8749Bu1 c8749Bu1 = null;
                    switch (m29267n) {
                        case 0:
                            break;
                        case 8:
                            this.f2272c |= 4096;
                            this.f2286q = c6534ez.m29264k();
                            continue;
                        case 18:
                            if (!z2) {
                                this.f2273d = new ArrayList();
                                z2 = true;
                            }
                            this.f2273d.add(c6534ez.m29260g(C8695Au1.f644i, x40));
                            continue;
                        case 24:
                            this.f2272c |= 1;
                            this.f2274e = c6534ez.m29265l() != 0;
                            continue;
                        case 32:
                            this.f2272c |= 2;
                            this.f2275f = c6534ez.m29264k();
                            continue;
                        case 42:
                            if ((this.f2272c & 4) == 4) {
                                C8803Cu1 c8803Cu1 = this.f2276g;
                                c8803Cu1.getClass();
                                c8749Bu1 = m1414p(c8803Cu1);
                            }
                            C8803Cu1 c8803Cu12 = (C8803Cu1) c6534ez.m29260g(c13196tD0, x40);
                            this.f2276g = c8803Cu12;
                            if (c8749Bu1 != null) {
                                c8749Bu1.m924g(c8803Cu12);
                                this.f2276g = c8749Bu1.m923e();
                            }
                            this.f2272c |= 4;
                            continue;
                        case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                            this.f2272c |= 16;
                            this.f2278i = c6534ez.m29264k();
                            continue;
                        case AD_VISIBILITY_VALUE:
                            this.f2272c |= 32;
                            this.f2279j = c6534ez.m29264k();
                            continue;
                        case 64:
                            this.f2272c |= 8;
                            this.f2277h = c6534ez.m29264k();
                            continue;
                        case VM_TEMPLATE_CACHE_HIT_VALUE:
                            this.f2272c |= 64;
                            this.f2280k = c6534ez.m29264k();
                            continue;
                        case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                            if ((this.f2272c & 256) == 256) {
                                C8803Cu1 c8803Cu13 = this.f2282m;
                                c8803Cu13.getClass();
                                c8749Bu1 = m1414p(c8803Cu13);
                            }
                            C8803Cu1 c8803Cu14 = (C8803Cu1) c6534ez.m29260g(c13196tD0, x40);
                            this.f2282m = c8803Cu14;
                            if (c8749Bu1 != null) {
                                c8749Bu1.m924g(c8803Cu14);
                                this.f2282m = c8749Bu1.m923e();
                            }
                            this.f2272c |= 256;
                            continue;
                        case ILRD_CALLBACK_RESULT_VALUE:
                            this.f2272c |= 512;
                            this.f2283n = c6534ez.m29264k();
                            continue;
                        case 96:
                            this.f2272c |= 128;
                            this.f2281l = c6534ez.m29264k();
                            continue;
                        case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                            if ((this.f2272c & 1024) == 1024) {
                                C8803Cu1 c8803Cu15 = this.f2284o;
                                c8803Cu15.getClass();
                                c8749Bu1 = m1414p(c8803Cu15);
                            }
                            C8803Cu1 c8803Cu16 = (C8803Cu1) c6534ez.m29260g(c13196tD0, x40);
                            this.f2284o = c8803Cu16;
                            if (c8749Bu1 != null) {
                                c8749Bu1.m924g(c8803Cu16);
                                this.f2284o = c8749Bu1.m923e();
                            }
                            this.f2272c |= 1024;
                            continue;
                        case 112:
                            this.f2272c |= 2048;
                            this.f2285p = c6534ez.m29264k();
                            continue;
                        default:
                            if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                                break;
                            } else {
                                break;
                            }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.f2273d = Collections.unmodifiableList(this.f2273d);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f2271b = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f2271b = c8200ts.m34760g();
                    m5310k();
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
            this.f2273d = Collections.unmodifiableList(this.f2273d);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f2271b = c8200ts.m34760g();
            throw th3;
        }
        this.f2271b = c8200ts.m34760g();
        m5310k();
    }
}
