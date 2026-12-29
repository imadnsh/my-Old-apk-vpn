package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Ku1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9235Ku1 extends AbstractC9420Of0 {

    /* renamed from: n */
    public static final C9235Ku1 f8261n;

    /* renamed from: o */
    public static final C13196tD0 f8262o = new C13196tD0(27);

    /* renamed from: b */
    public final AbstractC8331vs f8263b;

    /* renamed from: c */
    public int f8264c;

    /* renamed from: d */
    public int f8265d;

    /* renamed from: e */
    public int f8266e;

    /* renamed from: f */
    public C8803Cu1 f8267f;

    /* renamed from: g */
    public int f8268g;

    /* renamed from: h */
    public C8803Cu1 f8269h;

    /* renamed from: i */
    public int f8270i;

    /* renamed from: j */
    public List f8271j;

    /* renamed from: k */
    public C9449Ot1 f8272k;

    /* renamed from: l */
    public byte f8273l;

    /* renamed from: m */
    public int f8274m;

    static {
        C9235Ku1 c9235Ku1 = new C9235Ku1();
        f8261n = c9235Ku1;
        c9235Ku1.f8265d = 0;
        c9235Ku1.f8266e = 0;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c9235Ku1.f8267f = c8803Cu1;
        c9235Ku1.f8268g = 0;
        c9235Ku1.f8269h = c8803Cu1;
        c9235Ku1.f8270i = 0;
        c9235Ku1.f8271j = Collections.EMPTY_LIST;
        c9235Ku1.f8272k = C9449Ot1.f11193p;
    }

    public C9235Ku1(C9181Ju1 c9181Ju1) {
        super(c9181Ju1);
        this.f8273l = (byte) -1;
        this.f8274m = -1;
        this.f8263b = c9181Ju1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f8274m;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f8264c & 1) == 1 ? C1774aj.m9315f(1, this.f8265d) : 0;
        if ((this.f8264c & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f8266e);
        }
        if ((this.f8264c & 4) == 4) {
            m9315f += C1774aj.m9317h(3, this.f8267f);
        }
        if ((this.f8264c & 16) == 16) {
            m9315f += C1774aj.m9317h(4, this.f8269h);
        }
        if ((this.f8264c & 8) == 8) {
            m9315f += C1774aj.m9315f(5, this.f8268g);
        }
        if ((this.f8264c & 32) == 32) {
            m9315f += C1774aj.m9315f(6, this.f8270i);
        }
        for (int i2 = 0; i2 < this.f8271j.size(); i2++) {
            m9315f += C1774aj.m9317h(7, (AbstractC0200D1) this.f8271j.get(i2));
        }
        if ((this.f8264c & 64) == 64) {
            m9315f += C1774aj.m9317h(8, this.f8272k);
        }
        int size = this.f8263b.size() + m5307h() + m9315f;
        this.f8274m = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C9181Ju1.m3927f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9181Ju1 m3927f = C9181Ju1.m3927f();
        m3927f.m3929g(this);
        return m3927f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f8264c & 1) == 1) {
            c1774aj.m9323A(1, this.f8265d);
        }
        if ((this.f8264c & 2) == 2) {
            c1774aj.m9323A(2, this.f8266e);
        }
        if ((this.f8264c & 4) == 4) {
            c1774aj.m9325C(3, this.f8267f);
        }
        if ((this.f8264c & 16) == 16) {
            c1774aj.m9325C(4, this.f8269h);
        }
        if ((this.f8264c & 8) == 8) {
            c1774aj.m9323A(5, this.f8268g);
        }
        if ((this.f8264c & 32) == 32) {
            c1774aj.m9323A(6, this.f8270i);
        }
        for (int i = 0; i < this.f8271j.size(); i++) {
            c1774aj.m9325C(7, (AbstractC0200D1) this.f8271j.get(i));
        }
        if ((this.f8264c & 64) == 64) {
            c1774aj.m9325C(8, this.f8272k);
        }
        c11197gz2.m29972w(200, c1774aj);
        c1774aj.m9328F(this.f8263b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f8261n;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f8273l;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.f8264c;
        if ((i & 2) != 2) {
            this.f8273l = (byte) 0;
            return false;
        }
        if ((i & 4) == 4 && !this.f8267f.isInitialized()) {
            this.f8273l = (byte) 0;
            return false;
        }
        if ((this.f8264c & 16) == 16 && !this.f8269h.isInitialized()) {
            this.f8273l = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.f8271j.size(); i2++) {
            if (!((C9611Rt1) this.f8271j.get(i2)).isInitialized()) {
                this.f8273l = (byte) 0;
                return false;
            }
        }
        if ((this.f8264c & 64) == 64 && !this.f8272k.isInitialized()) {
            this.f8273l = (byte) 0;
            return false;
        }
        if (m5306g()) {
            this.f8273l = (byte) 1;
            return true;
        }
        this.f8273l = (byte) 0;
        return false;
    }

    /* renamed from: n */
    public final C9181Ju1 m4205n() {
        C9181Ju1 m3927f = C9181Ju1.m3927f();
        m3927f.m3929g(this);
        return m3927f;
    }

    public C9235Ku1() {
        this.f8273l = (byte) -1;
        this.f8274m = -1;
        this.f8263b = AbstractC8331vs.f59375a;
    }

    public C9235Ku1(C6534ez c6534ez, X40 x40) {
        this.f8273l = (byte) -1;
        this.f8274m = -1;
        boolean z = false;
        this.f8265d = 0;
        this.f8266e = 0;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        this.f8267f = c8803Cu1;
        this.f8268g = 0;
        this.f8269h = c8803Cu1;
        this.f8270i = 0;
        this.f8271j = Collections.EMPTY_LIST;
        this.f8272k = C9449Ot1.f11193p;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f8264c |= 1;
                            this.f8265d = c6534ez.m29264k();
                        } else if (m29267n != 16) {
                            C9341Mt1 c9341Mt1 = null;
                            C8749Bu1 c8749Bu1 = null;
                            C8749Bu1 c8749Bu12 = null;
                            if (m29267n == 26) {
                                if ((this.f8264c & 4) == 4) {
                                    C8803Cu1 c8803Cu12 = this.f8267f;
                                    c8803Cu12.getClass();
                                    c8749Bu1 = C8803Cu1.m1414p(c8803Cu12);
                                }
                                C8803Cu1 c8803Cu13 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                                this.f8267f = c8803Cu13;
                                if (c8749Bu1 != null) {
                                    c8749Bu1.m924g(c8803Cu13);
                                    this.f8267f = c8749Bu1.m923e();
                                }
                                this.f8264c |= 4;
                            } else if (m29267n == 34) {
                                if ((this.f8264c & 16) == 16) {
                                    C8803Cu1 c8803Cu14 = this.f8269h;
                                    c8803Cu14.getClass();
                                    c8749Bu12 = C8803Cu1.m1414p(c8803Cu14);
                                }
                                C8803Cu1 c8803Cu15 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                                this.f8269h = c8803Cu15;
                                if (c8749Bu12 != null) {
                                    c8749Bu12.m924g(c8803Cu15);
                                    this.f8269h = c8749Bu12.m923e();
                                }
                                this.f8264c |= 16;
                            } else if (m29267n == 40) {
                                this.f8264c |= 8;
                                this.f8268g = c6534ez.m29264k();
                            } else if (m29267n == 48) {
                                this.f8264c |= 32;
                                this.f8270i = c6534ez.m29264k();
                            } else if (m29267n == 58) {
                                int i = (c == true ? 1 : 0) & '@';
                                c = c;
                                if (i != 64) {
                                    this.f8271j = new ArrayList();
                                    c = '@';
                                }
                                this.f8271j.add(c6534ez.m29260g(C9611Rt1.f13426h, x40));
                            } else if (m29267n != 66) {
                                if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                                }
                            } else {
                                if ((this.f8264c & 64) == 64) {
                                    C9449Ot1 c9449Ot1 = this.f8272k;
                                    c9449Ot1.getClass();
                                    c9341Mt1 = C9449Ot1.m5426h(c9449Ot1);
                                }
                                C9449Ot1 c9449Ot12 = (C9449Ot1) c6534ez.m29260g(C9449Ot1.f11194q, x40);
                                this.f8272k = c9449Ot12;
                                if (c9341Mt1 != null) {
                                    c9341Mt1.m4837f(c9449Ot12);
                                    this.f8272k = c9341Mt1.m4836d();
                                }
                                this.f8264c |= 64;
                            }
                        } else {
                            this.f8264c |= 2;
                            this.f8266e = c6534ez.m29264k();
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
                if (((c == true ? 1 : 0) & '@') == 64) {
                    this.f8271j = Collections.unmodifiableList(this.f8271j);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f8263b = c8200ts.m34760g();
                    throw th2;
                }
                this.f8263b = c8200ts.m34760g();
                m5310k();
                throw th;
            }
        }
        if (((c == true ? 1 : 0) & '@') == 64) {
            this.f8271j = Collections.unmodifiableList(this.f8271j);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f8263b = c8200ts.m34760g();
            throw th3;
        }
        this.f8263b = c8200ts.m34760g();
        m5310k();
    }
}
