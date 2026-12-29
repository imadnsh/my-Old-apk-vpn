package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: Eu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8911Eu1 extends AbstractC9420Of0 {

    /* renamed from: p */
    public static final C8911Eu1 f3796p;

    /* renamed from: q */
    public static final C13196tD0 f3797q = new C13196tD0(24);

    /* renamed from: b */
    public final AbstractC8331vs f3798b;

    /* renamed from: c */
    public int f3799c;

    /* renamed from: d */
    public int f3800d;

    /* renamed from: e */
    public int f3801e;

    /* renamed from: f */
    public List f3802f;

    /* renamed from: g */
    public C8803Cu1 f3803g;

    /* renamed from: h */
    public int f3804h;

    /* renamed from: i */
    public C8803Cu1 f3805i;

    /* renamed from: j */
    public int f3806j;

    /* renamed from: k */
    public List f3807k;

    /* renamed from: l */
    public List f3808l;

    /* renamed from: m */
    public List f3809m;

    /* renamed from: n */
    public byte f3810n;

    /* renamed from: o */
    public int f3811o;

    static {
        C8911Eu1 c8911Eu1 = new C8911Eu1();
        f3796p = c8911Eu1;
        c8911Eu1.f3800d = 6;
        c8911Eu1.f3801e = 0;
        List list = Collections.EMPTY_LIST;
        c8911Eu1.f3802f = list;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c8911Eu1.f3803g = c8803Cu1;
        c8911Eu1.f3804h = 0;
        c8911Eu1.f3805i = c8803Cu1;
        c8911Eu1.f3806j = 0;
        c8911Eu1.f3807k = list;
        c8911Eu1.f3808l = list;
        c8911Eu1.f3809m = list;
    }

    public C8911Eu1(C8857Du1 c8857Du1) {
        super(c8857Du1);
        this.f3810n = (byte) -1;
        this.f3811o = -1;
        this.f3798b = c8857Du1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f3811o;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f3799c & 1) == 1 ? C1774aj.m9315f(1, this.f3800d) : 0;
        if ((this.f3799c & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f3801e);
        }
        for (int i2 = 0; i2 < this.f3802f.size(); i2++) {
            m9315f += C1774aj.m9317h(3, (AbstractC0200D1) this.f3802f.get(i2));
        }
        if ((this.f3799c & 4) == 4) {
            m9315f += C1774aj.m9317h(4, this.f3803g);
        }
        if ((this.f3799c & 8) == 8) {
            m9315f += C1774aj.m9315f(5, this.f3804h);
        }
        if ((this.f3799c & 16) == 16) {
            m9315f += C1774aj.m9317h(6, this.f3805i);
        }
        if ((this.f3799c & 32) == 32) {
            m9315f += C1774aj.m9315f(7, this.f3806j);
        }
        for (int i3 = 0; i3 < this.f3807k.size(); i3++) {
            m9315f += C1774aj.m9317h(8, (AbstractC0200D1) this.f3807k.get(i3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f3808l.size(); i5++) {
            i4 += C1774aj.m9316g(((Integer) this.f3808l.get(i5)).intValue());
        }
        int size = (this.f3808l.size() * 2) + m9315f + i4;
        for (int i6 = 0; i6 < this.f3809m.size(); i6++) {
            size += C1774aj.m9317h(32, (AbstractC0200D1) this.f3809m.get(i6));
        }
        int size2 = this.f3798b.size() + m5307h() + size;
        this.f3811o = size2;
        return size2;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C8857Du1.m1669f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C8857Du1 m1669f = C8857Du1.m1669f();
        m1669f.m1671g(this);
        return m1669f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f3799c & 1) == 1) {
            c1774aj.m9323A(1, this.f3800d);
        }
        if ((this.f3799c & 2) == 2) {
            c1774aj.m9323A(2, this.f3801e);
        }
        for (int i = 0; i < this.f3802f.size(); i++) {
            c1774aj.m9325C(3, (AbstractC0200D1) this.f3802f.get(i));
        }
        if ((this.f3799c & 4) == 4) {
            c1774aj.m9325C(4, this.f3803g);
        }
        if ((this.f3799c & 8) == 8) {
            c1774aj.m9323A(5, this.f3804h);
        }
        if ((this.f3799c & 16) == 16) {
            c1774aj.m9325C(6, this.f3805i);
        }
        if ((this.f3799c & 32) == 32) {
            c1774aj.m9323A(7, this.f3806j);
        }
        for (int i2 = 0; i2 < this.f3807k.size(); i2++) {
            c1774aj.m9325C(8, (AbstractC0200D1) this.f3807k.get(i2));
        }
        for (int i3 = 0; i3 < this.f3808l.size(); i3++) {
            c1774aj.m9323A(31, ((Integer) this.f3808l.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.f3809m.size(); i4++) {
            c1774aj.m9325C(32, (AbstractC0200D1) this.f3809m.get(i4));
        }
        c11197gz2.m29972w(200, c1774aj);
        c1774aj.m9328F(this.f3798b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f3796p;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f3810n;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f3799c & 2) != 2) {
            this.f3810n = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.f3802f.size(); i++) {
            if (!((C9073Hu1) this.f3802f.get(i)).isInitialized()) {
                this.f3810n = (byte) 0;
                return false;
            }
        }
        if ((this.f3799c & 4) == 4 && !this.f3803g.isInitialized()) {
            this.f3810n = (byte) 0;
            return false;
        }
        if ((this.f3799c & 16) == 16 && !this.f3805i.isInitialized()) {
            this.f3810n = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.f3807k.size(); i2++) {
            if (!((C9611Rt1) this.f3807k.get(i2)).isInitialized()) {
                this.f3810n = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.f3809m.size(); i3++) {
            if (!((C9827Vt1) this.f3809m.get(i3)).isInitialized()) {
                this.f3810n = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f3810n = (byte) 1;
            return true;
        }
        this.f3810n = (byte) 0;
        return false;
    }

    public C8911Eu1() {
        this.f3810n = (byte) -1;
        this.f3811o = -1;
        this.f3798b = AbstractC8331vs.f59375a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public C8911Eu1(C6534ez c6534ez, X40 x40) {
        this.f3810n = (byte) -1;
        this.f3811o = -1;
        this.f3800d = 6;
        boolean z = false;
        this.f3801e = 0;
        List list = Collections.EMPTY_LIST;
        this.f3802f = list;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        this.f3803g = c8803Cu1;
        this.f3804h = 0;
        this.f3805i = c8803Cu1;
        this.f3806j = 0;
        this.f3807k = list;
        this.f3808l = list;
        this.f3809m = list;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        int i = 0;
        while (true) {
            ?? r5 = 128;
            if (!z) {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        C8749Bu1 c8749Bu1 = null;
                        switch (m29267n) {
                            case 0:
                                z = true;
                            case 8:
                                this.f3799c |= 1;
                                this.f3800d = c6534ez.m29264k();
                            case 16:
                                this.f3799c |= 2;
                                this.f3801e = c6534ez.m29264k();
                            case 26:
                                if ((i & 4) != 4) {
                                    this.f3802f = new ArrayList();
                                    i |= 4;
                                }
                                this.f3802f.add(c6534ez.m29260g(C9073Hu1.f6068n, x40));
                            case 34:
                                if ((this.f3799c & 4) == 4) {
                                    C8803Cu1 c8803Cu12 = this.f3803g;
                                    c8803Cu12.getClass();
                                    c8749Bu1 = C8803Cu1.m1414p(c8803Cu12);
                                }
                                C8803Cu1 c8803Cu13 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                                this.f3803g = c8803Cu13;
                                if (c8749Bu1 != null) {
                                    c8749Bu1.m924g(c8803Cu13);
                                    this.f3803g = c8749Bu1.m923e();
                                }
                                this.f3799c |= 4;
                            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                                this.f3799c |= 8;
                                this.f3804h = c6534ez.m29264k();
                            case 50:
                                if ((this.f3799c & 16) == 16) {
                                    C8803Cu1 c8803Cu14 = this.f3805i;
                                    c8803Cu14.getClass();
                                    c8749Bu1 = C8803Cu1.m1414p(c8803Cu14);
                                }
                                C8803Cu1 c8803Cu15 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                                this.f3805i = c8803Cu15;
                                if (c8749Bu1 != null) {
                                    c8749Bu1.m924g(c8803Cu15);
                                    this.f3805i = c8749Bu1.m923e();
                                }
                                this.f3799c |= 16;
                            case AD_VISIBILITY_VALUE:
                                this.f3799c |= 32;
                                this.f3806j = c6534ez.m29264k();
                            case BLACK_SCREEN_IS_DETECTED_VALUE:
                                if ((i & 128) != 128) {
                                    this.f3807k = new ArrayList();
                                    i |= 128;
                                }
                                this.f3807k.add(c6534ez.m29260g(C9611Rt1.f13426h, x40));
                            case TelnetCommand.f54356EL /* 248 */:
                                if ((i & 256) != 256) {
                                    this.f3808l = new ArrayList();
                                    i |= 256;
                                }
                                this.f3808l.add(Integer.valueOf(c6534ez.m29264k()));
                            case 250:
                                int m29257d = c6534ez.m29257d(c6534ez.m29264k());
                                if ((i & 256) != 256 && c6534ez.m29255b() > 0) {
                                    this.f3808l = new ArrayList();
                                    i |= 256;
                                }
                                while (c6534ez.m29255b() > 0) {
                                    this.f3808l.add(Integer.valueOf(c6534ez.m29264k()));
                                }
                                c6534ez.m29256c(m29257d);
                                break;
                            case 258:
                                if ((i & 512) != 512) {
                                    this.f3809m = new ArrayList();
                                    i |= 512;
                                }
                                this.f3809m.add(c6534ez.m29260g(C9827Vt1.f16556h, x40));
                            default:
                                r5 = m5311l(c6534ez, m9322u, x40, m29267n);
                                if (r5 == 0) {
                                    z = true;
                                }
                        }
                    } catch (InvalidProtocolBufferException e) {
                        e.f51159a = this;
                        throw e;
                    } catch (IOException e2) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                        invalidProtocolBufferException.f51159a = this;
                        throw invalidProtocolBufferException;
                    }
                } catch (Throwable th) {
                    if ((i & 4) == 4) {
                        this.f3802f = Collections.unmodifiableList(this.f3802f);
                    }
                    if ((i & 128) == r5) {
                        this.f3807k = Collections.unmodifiableList(this.f3807k);
                    }
                    if ((i & 256) == 256) {
                        this.f3808l = Collections.unmodifiableList(this.f3808l);
                    }
                    if ((i & 512) == 512) {
                        this.f3809m = Collections.unmodifiableList(this.f3809m);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f3798b = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f3798b = c8200ts.m34760g();
                    m5310k();
                    throw th;
                }
            } else {
                if ((i & 4) == 4) {
                    this.f3802f = Collections.unmodifiableList(this.f3802f);
                }
                if ((i & 128) == 128) {
                    this.f3807k = Collections.unmodifiableList(this.f3807k);
                }
                if ((i & 256) == 256) {
                    this.f3808l = Collections.unmodifiableList(this.f3808l);
                }
                if ((i & 512) == 512) {
                    this.f3809m = Collections.unmodifiableList(this.f3809m);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused2) {
                } catch (Throwable th3) {
                    this.f3798b = c8200ts.m34760g();
                    throw th3;
                }
                this.f3798b = c8200ts.m34760g();
                m5310k();
                return;
            }
        }
    }
}
