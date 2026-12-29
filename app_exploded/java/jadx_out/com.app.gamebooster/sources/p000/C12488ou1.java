package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: ou1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12488ou1 extends AbstractC9420Of0 {

    /* renamed from: k */
    public static final C12488ou1 f54388k;

    /* renamed from: l */
    public static final C13196tD0 f54389l = new C13196tD0(16);

    /* renamed from: b */
    public final AbstractC8331vs f54390b;

    /* renamed from: c */
    public int f54391c;

    /* renamed from: d */
    public List f54392d;

    /* renamed from: e */
    public List f54393e;

    /* renamed from: f */
    public List f54394f;

    /* renamed from: g */
    public C9127Iu1 f54395g;

    /* renamed from: h */
    public C9505Pu1 f54396h;

    /* renamed from: i */
    public byte f54397i;

    /* renamed from: j */
    public int f54398j;

    static {
        C12488ou1 c12488ou1 = new C12488ou1();
        f54388k = c12488ou1;
        List list = Collections.EMPTY_LIST;
        c12488ou1.f54392d = list;
        c12488ou1.f54393e = list;
        c12488ou1.f54394f = list;
        c12488ou1.f54395g = C9127Iu1.f6678g;
        c12488ou1.f54396h = C9505Pu1.f12029e;
    }

    public C12488ou1(C12322nu1 c12322nu1) {
        super(c12322nu1);
        this.f54397i = (byte) -1;
        this.f54398j = -1;
        this.f54390b = c12322nu1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f54398j;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f54392d.size(); i3++) {
            i2 += C1774aj.m9317h(3, (AbstractC0200D1) this.f54392d.get(i3));
        }
        for (int i4 = 0; i4 < this.f54393e.size(); i4++) {
            i2 += C1774aj.m9317h(4, (AbstractC0200D1) this.f54393e.get(i4));
        }
        for (int i5 = 0; i5 < this.f54394f.size(); i5++) {
            i2 += C1774aj.m9317h(5, (AbstractC0200D1) this.f54394f.get(i5));
        }
        if ((this.f54391c & 1) == 1) {
            i2 += C1774aj.m9317h(30, this.f54395g);
        }
        if ((this.f54391c & 2) == 2) {
            i2 += C1774aj.m9317h(32, this.f54396h);
        }
        int size = this.f54390b.size() + m5307h() + i2;
        this.f54398j = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C12322nu1.m32868f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C12322nu1 m32868f = C12322nu1.m32868f();
        m32868f.m32870g(this);
        return m32868f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        for (int i = 0; i < this.f54392d.size(); i++) {
            c1774aj.m9325C(3, (AbstractC0200D1) this.f54392d.get(i));
        }
        for (int i2 = 0; i2 < this.f54393e.size(); i2++) {
            c1774aj.m9325C(4, (AbstractC0200D1) this.f54393e.get(i2));
        }
        for (int i3 = 0; i3 < this.f54394f.size(); i3++) {
            c1774aj.m9325C(5, (AbstractC0200D1) this.f54394f.get(i3));
        }
        if ((this.f54391c & 1) == 1) {
            c1774aj.m9325C(30, this.f54395g);
        }
        if ((this.f54391c & 2) == 2) {
            c1774aj.m9325C(32, this.f54396h);
        }
        c11197gz2.m29972w(200, c1774aj);
        c1774aj.m9328F(this.f54390b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f54388k;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f54397i;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f54392d.size(); i++) {
            if (!((C11833ku1) this.f54392d.get(i)).isInitialized()) {
                this.f54397i = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.f54393e.size(); i2++) {
            if (!((C13140su1) this.f54393e.get(i2)).isInitialized()) {
                this.f54397i = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.f54394f.size(); i3++) {
            if (!((C8911Eu1) this.f54394f.get(i3)).isInitialized()) {
                this.f54397i = (byte) 0;
                return false;
            }
        }
        if ((this.f54391c & 1) == 1 && !this.f54395g.isInitialized()) {
            this.f54397i = (byte) 0;
            return false;
        }
        if (m5306g()) {
            this.f54397i = (byte) 1;
            return true;
        }
        this.f54397i = (byte) 0;
        return false;
    }

    public C12488ou1() {
        this.f54397i = (byte) -1;
        this.f54398j = -1;
        this.f54390b = AbstractC8331vs.f59375a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public C12488ou1(C6534ez c6534ez, X40 x40) {
        this.f54397i = (byte) -1;
        this.f54398j = -1;
        List list = Collections.EMPTY_LIST;
        this.f54392d = list;
        this.f54393e = list;
        this.f54394f = list;
        this.f54395g = C9127Iu1.f6678g;
        this.f54396h = C9505Pu1.f12029e;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 26) {
                            int i = (c == true ? 1 : 0) & 1;
                            c = c;
                            if (i != 1) {
                                this.f54392d = new ArrayList();
                                c = (c == true ? 1 : 0) | 1;
                            }
                            this.f54392d.add(c6534ez.m29260g(C11833ku1.f51206z, x40));
                        } else if (m29267n == 34) {
                            int i2 = (c == true ? 1 : 0) & 2;
                            c = c;
                            if (i2 != 2) {
                                this.f54393e = new ArrayList();
                                c = (c == true ? 1 : 0) | 2;
                            }
                            this.f54393e.add(c6534ez.m29260g(C13140su1.f57332D, x40));
                        } else if (m29267n != 42) {
                            C9989Yt1 c9989Yt1 = null;
                            C9557Qt1 c9557Qt1 = null;
                            if (m29267n == 242) {
                                if ((this.f54391c & 1) == 1) {
                                    C9127Iu1 c9127Iu1 = this.f54395g;
                                    c9127Iu1.getClass();
                                    c9557Qt1 = C9127Iu1.m3695g(c9127Iu1);
                                }
                                C9127Iu1 c9127Iu12 = (C9127Iu1) c6534ez.m29260g(C9127Iu1.f6679h, x40);
                                this.f54395g = c9127Iu12;
                                if (c9557Qt1 != null) {
                                    c9557Qt1.m6111h(c9127Iu12);
                                    this.f54395g = c9557Qt1.m6109e();
                                }
                                this.f54391c |= 1;
                            } else if (m29267n != 258) {
                                if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                                }
                            } else {
                                if ((this.f54391c & 2) == 2) {
                                    C9505Pu1 c9505Pu1 = this.f54396h;
                                    c9505Pu1.getClass();
                                    c9989Yt1 = new C9989Yt1(2);
                                    c9989Yt1.f18885d = Collections.EMPTY_LIST;
                                    c9989Yt1.m8717k(c9505Pu1);
                                }
                                C9505Pu1 c9505Pu12 = (C9505Pu1) c6534ez.m29260g(C9505Pu1.f12030f, x40);
                                this.f54396h = c9505Pu12;
                                if (c9989Yt1 != null) {
                                    c9989Yt1.m8717k(c9505Pu12);
                                    this.f54396h = c9989Yt1.m8713g();
                                }
                                this.f54391c |= 2;
                            }
                        } else {
                            int i3 = (c == true ? 1 : 0) & 4;
                            c = c;
                            if (i3 != 4) {
                                this.f54394f = new ArrayList();
                                c = (c == true ? 1 : 0) | 4;
                            }
                            this.f54394f.add(c6534ez.m29260g(C8911Eu1.f3797q, x40));
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & 1) == 1) {
                        this.f54392d = Collections.unmodifiableList(this.f54392d);
                    }
                    if (((c == true ? 1 : 0) & 2) == 2) {
                        this.f54393e = Collections.unmodifiableList(this.f54393e);
                    }
                    if (((c == true ? 1 : 0) & 4) == 4) {
                        this.f54394f = Collections.unmodifiableList(this.f54394f);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f54390b = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f54390b = c8200ts.m34760g();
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
        if (((c == true ? 1 : 0) & 1) == 1) {
            this.f54392d = Collections.unmodifiableList(this.f54392d);
        }
        if (((c == true ? 1 : 0) & 2) == 2) {
            this.f54393e = Collections.unmodifiableList(this.f54393e);
        }
        if (((c == true ? 1 : 0) & 4) == 4) {
            this.f54394f = Collections.unmodifiableList(this.f54394f);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f54390b = c8200ts.m34760g();
            throw th3;
        }
        this.f54390b = c8200ts.m34760g();
        m5310k();
    }
}
