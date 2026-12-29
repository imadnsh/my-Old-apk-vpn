package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Xt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9935Xt1 extends AbstractC9420Of0 {

    /* renamed from: k */
    public static final C9935Xt1 f18062k;

    /* renamed from: l */
    public static final C13196tD0 f18063l = new C13196tD0(10);

    /* renamed from: b */
    public final AbstractC8331vs f18064b;

    /* renamed from: c */
    public int f18065c;

    /* renamed from: d */
    public int f18066d;

    /* renamed from: e */
    public List f18067e;

    /* renamed from: f */
    public List f18068f;

    /* renamed from: g */
    public List f18069g;

    /* renamed from: h */
    public List f18070h;

    /* renamed from: i */
    public byte f18071i;

    /* renamed from: j */
    public int f18072j;

    static {
        C9935Xt1 c9935Xt1 = new C9935Xt1();
        f18062k = c9935Xt1;
        c9935Xt1.f18066d = 6;
        List list = Collections.EMPTY_LIST;
        c9935Xt1.f18067e = list;
        c9935Xt1.f18068f = list;
        c9935Xt1.f18069g = list;
        c9935Xt1.f18070h = list;
    }

    public C9935Xt1(C9881Wt1 c9881Wt1) {
        super(c9881Wt1);
        this.f18071i = (byte) -1;
        this.f18072j = -1;
        this.f18064b = c9881Wt1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f18072j;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f18065c & 1) == 1 ? C1774aj.m9315f(1, this.f18066d) : 0;
        for (int i2 = 0; i2 < this.f18067e.size(); i2++) {
            m9315f += C1774aj.m9317h(2, (AbstractC0200D1) this.f18067e.get(i2));
        }
        for (int i3 = 0; i3 < this.f18070h.size(); i3++) {
            m9315f += C1774aj.m9317h(3, (AbstractC0200D1) this.f18070h.get(i3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f18068f.size(); i5++) {
            i4 += C1774aj.m9316g(((Integer) this.f18068f.get(i5)).intValue());
        }
        int size = (this.f18068f.size() * 2) + m9315f + i4;
        for (int i6 = 0; i6 < this.f18069g.size(); i6++) {
            size += C1774aj.m9317h(32, (AbstractC0200D1) this.f18069g.get(i6));
        }
        int size2 = this.f18064b.size() + m5307h() + size;
        this.f18072j = size2;
        return size2;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C9881Wt1.m8030f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9881Wt1 m8030f = C9881Wt1.m8030f();
        m8030f.m8032g(this);
        return m8030f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f18065c & 1) == 1) {
            c1774aj.m9323A(1, this.f18066d);
        }
        for (int i = 0; i < this.f18067e.size(); i++) {
            c1774aj.m9325C(2, (AbstractC0200D1) this.f18067e.get(i));
        }
        for (int i2 = 0; i2 < this.f18070h.size(); i2++) {
            c1774aj.m9325C(3, (AbstractC0200D1) this.f18070h.get(i2));
        }
        for (int i3 = 0; i3 < this.f18068f.size(); i3++) {
            c1774aj.m9323A(31, ((Integer) this.f18068f.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.f18069g.size(); i4++) {
            c1774aj.m9325C(32, (AbstractC0200D1) this.f18069g.get(i4));
        }
        c11197gz2.m29972w(19000, c1774aj);
        c1774aj.m9328F(this.f18064b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f18062k;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f18071i;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f18067e.size(); i++) {
            if (!((C9235Ku1) this.f18067e.get(i)).isInitialized()) {
                this.f18071i = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.f18069g.size(); i2++) {
            if (!((C9827Vt1) this.f18069g.get(i2)).isInitialized()) {
                this.f18071i = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.f18070h.size(); i3++) {
            if (!((C9611Rt1) this.f18070h.get(i3)).isInitialized()) {
                this.f18071i = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f18071i = (byte) 1;
            return true;
        }
        this.f18071i = (byte) 0;
        return false;
    }

    public C9935Xt1() {
        this.f18071i = (byte) -1;
        this.f18072j = -1;
        this.f18064b = AbstractC8331vs.f59375a;
    }

    public C9935Xt1(C6534ez c6534ez, X40 x40) {
        this.f18071i = (byte) -1;
        this.f18072j = -1;
        this.f18066d = 6;
        List list = Collections.EMPTY_LIST;
        this.f18067e = list;
        this.f18068f = list;
        this.f18069g = list;
        this.f18070h = list;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f18065c |= 1;
                            this.f18066d = c6534ez.m29264k();
                        } else if (m29267n == 18) {
                            if ((i & 2) != 2) {
                                this.f18067e = new ArrayList();
                                i |= 2;
                            }
                            this.f18067e.add(c6534ez.m29260g(C9235Ku1.f8262o, x40));
                        } else if (m29267n == 26) {
                            if ((i & 16) != 16) {
                                this.f18070h = new ArrayList();
                                i |= 16;
                            }
                            this.f18070h.add(c6534ez.m29260g(C9611Rt1.f13426h, x40));
                        } else if (m29267n == 248) {
                            if ((i & 4) != 4) {
                                this.f18068f = new ArrayList();
                                i |= 4;
                            }
                            this.f18068f.add(Integer.valueOf(c6534ez.m29264k()));
                        } else if (m29267n == 250) {
                            int m29257d = c6534ez.m29257d(c6534ez.m29264k());
                            if ((i & 4) != 4 && c6534ez.m29255b() > 0) {
                                this.f18068f = new ArrayList();
                                i |= 4;
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f18068f.add(Integer.valueOf(c6534ez.m29264k()));
                            }
                            c6534ez.m29256c(m29257d);
                        } else if (m29267n != 258) {
                            if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                            }
                        } else {
                            if ((i & 8) != 8) {
                                this.f18069g = new ArrayList();
                                i |= 8;
                            }
                            this.f18069g.add(c6534ez.m29260g(C9827Vt1.f16556h, x40));
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 2) == 2) {
                        this.f18067e = Collections.unmodifiableList(this.f18067e);
                    }
                    if ((i & 16) == 16) {
                        this.f18070h = Collections.unmodifiableList(this.f18070h);
                    }
                    if ((i & 4) == 4) {
                        this.f18068f = Collections.unmodifiableList(this.f18068f);
                    }
                    if ((i & 8) == 8) {
                        this.f18069g = Collections.unmodifiableList(this.f18069g);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f18064b = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f18064b = c8200ts.m34760g();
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
        if ((i & 2) == 2) {
            this.f18067e = Collections.unmodifiableList(this.f18067e);
        }
        if ((i & 16) == 16) {
            this.f18070h = Collections.unmodifiableList(this.f18070h);
        }
        if ((i & 4) == 4) {
            this.f18068f = Collections.unmodifiableList(this.f18068f);
        }
        if ((i & 8) == 8) {
            this.f18069g = Collections.unmodifiableList(this.f18069g);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f18064b = c8200ts.m34760g();
            throw th3;
        }
        this.f18064b = c8200ts.m34760g();
        m5310k();
    }
}
