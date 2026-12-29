package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DD0 extends AbstractC9744Uf0 {

    /* renamed from: g */
    public static final DD0 f2525g;

    /* renamed from: h */
    public static final C13196tD0 f2526h = new C13196tD0(3);

    /* renamed from: a */
    public final AbstractC8331vs f2527a;

    /* renamed from: b */
    public List f2528b;

    /* renamed from: c */
    public List f2529c;

    /* renamed from: d */
    public int f2530d;

    /* renamed from: e */
    public byte f2531e;

    /* renamed from: f */
    public int f2532f;

    static {
        DD0 dd0 = new DD0();
        f2525g = dd0;
        List list = Collections.EMPTY_LIST;
        dd0.f2528b = list;
        dd0.f2529c = list;
    }

    public DD0() {
        this.f2530d = -1;
        this.f2531e = (byte) -1;
        this.f2532f = -1;
        this.f2527a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f2532f;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f2528b.size(); i3++) {
            i2 += C1774aj.m9317h(1, (AbstractC0200D1) this.f2528b.get(i3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f2529c.size(); i5++) {
            i4 += C1774aj.m9316g(((Integer) this.f2529c.get(i5)).intValue());
        }
        int i6 = i2 + i4;
        if (!this.f2529c.isEmpty()) {
            i6 = i6 + 1 + C1774aj.m9316g(i4);
        }
        this.f2530d = i4;
        int size = this.f2527a.size() + i6;
        this.f2532f = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C14172zD0 c14172zD0 = new C14172zD0();
        List list = Collections.EMPTY_LIST;
        c14172zD0.f61717c = list;
        c14172zD0.f61718d = list;
        return c14172zD0;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C14172zD0 c14172zD0 = new C14172zD0();
        List list = Collections.EMPTY_LIST;
        c14172zD0.f61717c = list;
        c14172zD0.f61718d = list;
        c14172zD0.m36299e(this);
        return c14172zD0;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        for (int i = 0; i < this.f2528b.size(); i++) {
            c1774aj.m9325C(1, (AbstractC0200D1) this.f2528b.get(i));
        }
        if (this.f2529c.size() > 0) {
            c1774aj.m9332J(42);
            c1774aj.m9332J(this.f2530d);
        }
        for (int i2 = 0; i2 < this.f2529c.size(); i2++) {
            c1774aj.m9324B(((Integer) this.f2529c.get(i2)).intValue());
        }
        c1774aj.m9328F(this.f2527a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        if (this.f2531e == 1) {
            return true;
        }
        this.f2531e = (byte) 1;
        return true;
    }

    public DD0(C6534ez c6534ez, X40 x40) {
        this.f2530d = -1;
        this.f2531e = (byte) -1;
        this.f2532f = -1;
        List list = Collections.EMPTY_LIST;
        this.f2528b = list;
        this.f2529c = list;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        if (m29267n != 0) {
                            if (m29267n == 10) {
                                if ((i & 1) != 1) {
                                    this.f2528b = new ArrayList();
                                    i |= 1;
                                }
                                this.f2528b.add(c6534ez.m29260g(CD0.f1735n, x40));
                            } else if (m29267n == 40) {
                                if ((i & 2) != 2) {
                                    this.f2529c = new ArrayList();
                                    i |= 2;
                                }
                                this.f2529c.add(Integer.valueOf(c6534ez.m29264k()));
                            } else if (m29267n != 42) {
                                if (!c6534ez.m29270q(m29267n, m9322u)) {
                                }
                            } else {
                                int m29257d = c6534ez.m29257d(c6534ez.m29264k());
                                if ((i & 2) != 2 && c6534ez.m29255b() > 0) {
                                    this.f2529c = new ArrayList();
                                    i |= 2;
                                }
                                while (c6534ez.m29255b() > 0) {
                                    this.f2529c.add(Integer.valueOf(c6534ez.m29264k()));
                                }
                                c6534ez.m29256c(m29257d);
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
                if ((i & 1) == 1) {
                    this.f2528b = Collections.unmodifiableList(this.f2528b);
                }
                if ((i & 2) == 2) {
                    this.f2529c = Collections.unmodifiableList(this.f2529c);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f2527a = c8200ts.m34760g();
                    throw th2;
                }
                this.f2527a = c8200ts.m34760g();
                throw th;
            }
        }
        if ((i & 1) == 1) {
            this.f2528b = Collections.unmodifiableList(this.f2528b);
        }
        if ((i & 2) == 2) {
            this.f2529c = Collections.unmodifiableList(this.f2529c);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f2527a = c8200ts.m34760g();
            throw th3;
        }
        this.f2527a = c8200ts.m34760g();
    }

    public DD0(C14172zD0 c14172zD0) {
        this.f2530d = -1;
        this.f2531e = (byte) -1;
        this.f2532f = -1;
        this.f2527a = c14172zD0.f6518a;
    }
}
