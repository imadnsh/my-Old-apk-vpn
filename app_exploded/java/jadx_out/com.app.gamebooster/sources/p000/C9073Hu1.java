package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Hu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9073Hu1 extends AbstractC9420Of0 {

    /* renamed from: m */
    public static final C9073Hu1 f6067m;

    /* renamed from: n */
    public static final C13196tD0 f6068n = new C13196tD0(25);

    /* renamed from: b */
    public final AbstractC8331vs f6069b;

    /* renamed from: c */
    public int f6070c;

    /* renamed from: d */
    public int f6071d;

    /* renamed from: e */
    public int f6072e;

    /* renamed from: f */
    public boolean f6073f;

    /* renamed from: g */
    public EnumC9019Gu1 f6074g;

    /* renamed from: h */
    public List f6075h;

    /* renamed from: i */
    public List f6076i;

    /* renamed from: j */
    public int f6077j;

    /* renamed from: k */
    public byte f6078k;

    /* renamed from: l */
    public int f6079l;

    static {
        C9073Hu1 c9073Hu1 = new C9073Hu1();
        f6067m = c9073Hu1;
        c9073Hu1.f6071d = 0;
        c9073Hu1.f6072e = 0;
        c9073Hu1.f6073f = false;
        c9073Hu1.f6074g = EnumC9019Gu1.INV;
        List list = Collections.EMPTY_LIST;
        c9073Hu1.f6075h = list;
        c9073Hu1.f6076i = list;
    }

    public C9073Hu1(C8965Fu1 c8965Fu1) {
        super(c8965Fu1);
        this.f6077j = -1;
        this.f6078k = (byte) -1;
        this.f6079l = -1;
        this.f6069b = c8965Fu1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f6079l;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f6070c & 1) == 1 ? C1774aj.m9315f(1, this.f6071d) : 0;
        if ((this.f6070c & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f6072e);
        }
        if ((this.f6070c & 4) == 4) {
            m9315f += C1774aj.m9321l(3) + 1;
        }
        if ((this.f6070c & 8) == 8) {
            m9315f += C1774aj.m9314e(4, this.f6074g.f5349a);
        }
        for (int i2 = 0; i2 < this.f6075h.size(); i2++) {
            m9315f += C1774aj.m9317h(5, (AbstractC0200D1) this.f6075h.get(i2));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f6076i.size(); i4++) {
            i3 += C1774aj.m9316g(((Integer) this.f6076i.get(i4)).intValue());
        }
        int i5 = m9315f + i3;
        if (!this.f6076i.isEmpty()) {
            i5 = i5 + 1 + C1774aj.m9316g(i3);
        }
        this.f6077j = i3;
        int size = this.f6069b.size() + m5307h() + i5;
        this.f6079l = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C8965Fu1.m2456f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C8965Fu1 m2456f = C8965Fu1.m2456f();
        m2456f.m2458g(this);
        return m2456f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f6070c & 1) == 1) {
            c1774aj.m9323A(1, this.f6071d);
        }
        if ((this.f6070c & 2) == 2) {
            c1774aj.m9323A(2, this.f6072e);
        }
        if ((this.f6070c & 4) == 4) {
            boolean z = this.f6073f;
            c1774aj.m9334L(3, 0);
            c1774aj.m9327E(z ? 1 : 0);
        }
        if ((this.f6070c & 8) == 8) {
            c1774aj.m9348z(4, this.f6074g.f5349a);
        }
        for (int i = 0; i < this.f6075h.size(); i++) {
            c1774aj.m9325C(5, (AbstractC0200D1) this.f6075h.get(i));
        }
        if (this.f6076i.size() > 0) {
            c1774aj.m9332J(50);
            c1774aj.m9332J(this.f6077j);
        }
        for (int i2 = 0; i2 < this.f6076i.size(); i2++) {
            c1774aj.m9324B(((Integer) this.f6076i.get(i2)).intValue());
        }
        c11197gz2.m29972w(1000, c1774aj);
        c1774aj.m9328F(this.f6069b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f6067m;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f6078k;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.f6070c;
        if ((i & 1) != 1) {
            this.f6078k = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.f6078k = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.f6075h.size(); i2++) {
            if (!((C8803Cu1) this.f6075h.get(i2)).isInitialized()) {
                this.f6078k = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f6078k = (byte) 1;
            return true;
        }
        this.f6078k = (byte) 0;
        return false;
    }

    public C9073Hu1() {
        this.f6077j = -1;
        this.f6078k = (byte) -1;
        this.f6079l = -1;
        this.f6069b = AbstractC8331vs.f59375a;
    }

    public C9073Hu1(C6534ez c6534ez, X40 x40) {
        EnumC9019Gu1 enumC9019Gu1;
        this.f6077j = -1;
        this.f6078k = (byte) -1;
        this.f6079l = -1;
        this.f6071d = 0;
        this.f6072e = 0;
        this.f6073f = false;
        EnumC9019Gu1 enumC9019Gu12 = EnumC9019Gu1.INV;
        this.f6074g = enumC9019Gu12;
        List list = Collections.EMPTY_LIST;
        this.f6075h = list;
        this.f6076i = list;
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
                            this.f6070c |= 1;
                            this.f6071d = c6534ez.m29264k();
                        } else if (m29267n == 16) {
                            this.f6070c |= 2;
                            this.f6072e = c6534ez.m29264k();
                        } else if (m29267n == 24) {
                            this.f6070c |= 4;
                            this.f6073f = c6534ez.m29265l() != 0;
                        } else if (m29267n == 32) {
                            int m29264k = c6534ez.m29264k();
                            if (m29264k == 0) {
                                enumC9019Gu1 = EnumC9019Gu1.IN;
                            } else if (m29264k != 1) {
                                enumC9019Gu1 = m29264k != 2 ? null : enumC9019Gu12;
                            } else {
                                enumC9019Gu1 = EnumC9019Gu1.OUT;
                            }
                            if (enumC9019Gu1 == null) {
                                m9322u.m9332J(m29267n);
                                m9322u.m9332J(m29264k);
                            } else {
                                this.f6070c |= 8;
                                this.f6074g = enumC9019Gu1;
                            }
                        } else if (m29267n == 42) {
                            if ((i & 16) != 16) {
                                this.f6075h = new ArrayList();
                                i |= 16;
                            }
                            this.f6075h.add(c6534ez.m29260g(C8803Cu1.f2270u, x40));
                        } else if (m29267n == 48) {
                            if ((i & 32) != 32) {
                                this.f6076i = new ArrayList();
                                i |= 32;
                            }
                            this.f6076i.add(Integer.valueOf(c6534ez.m29264k()));
                        } else if (m29267n != 50) {
                            if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                            }
                        } else {
                            int m29257d = c6534ez.m29257d(c6534ez.m29264k());
                            if ((i & 32) != 32 && c6534ez.m29255b() > 0) {
                                this.f6076i = new ArrayList();
                                i |= 32;
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f6076i.add(Integer.valueOf(c6534ez.m29264k()));
                            }
                            c6534ez.m29256c(m29257d);
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.f6075h = Collections.unmodifiableList(this.f6075h);
                    }
                    if ((i & 32) == 32) {
                        this.f6076i = Collections.unmodifiableList(this.f6076i);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f6069b = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f6069b = c8200ts.m34760g();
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
        if ((i & 16) == 16) {
            this.f6075h = Collections.unmodifiableList(this.f6075h);
        }
        if ((i & 32) == 32) {
            this.f6076i = Collections.unmodifiableList(this.f6076i);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f6069b = c8200ts.m34760g();
            throw th3;
        }
        this.f6069b = c8200ts.m34760g();
        m5310k();
    }
}
