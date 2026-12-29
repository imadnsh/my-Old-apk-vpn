package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: iu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11507iu1 extends AbstractC9744Uf0 {

    /* renamed from: l */
    public static final C11507iu1 f49617l;

    /* renamed from: m */
    public static final C13196tD0 f49618m = new C13196tD0(14);

    /* renamed from: a */
    public final AbstractC8331vs f49619a;

    /* renamed from: b */
    public int f49620b;

    /* renamed from: c */
    public int f49621c;

    /* renamed from: d */
    public int f49622d;

    /* renamed from: e */
    public EnumC11344hu1 f49623e;

    /* renamed from: f */
    public C8803Cu1 f49624f;

    /* renamed from: g */
    public int f49625g;

    /* renamed from: h */
    public List f49626h;

    /* renamed from: i */
    public List f49627i;

    /* renamed from: j */
    public byte f49628j;

    /* renamed from: k */
    public int f49629k;

    static {
        C11507iu1 c11507iu1 = new C11507iu1();
        f49617l = c11507iu1;
        c11507iu1.f49621c = 0;
        c11507iu1.f49622d = 0;
        c11507iu1.f49623e = EnumC11344hu1.TRUE;
        c11507iu1.f49624f = C8803Cu1.f2269t;
        c11507iu1.f49625g = 0;
        List list = Collections.EMPTY_LIST;
        c11507iu1.f49626h = list;
        c11507iu1.f49627i = list;
    }

    public C11507iu1() {
        this.f49628j = (byte) -1;
        this.f49629k = -1;
        this.f49619a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f49629k;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f49620b & 1) == 1 ? C1774aj.m9315f(1, this.f49621c) : 0;
        if ((this.f49620b & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f49622d);
        }
        if ((this.f49620b & 4) == 4) {
            m9315f += C1774aj.m9314e(3, this.f49623e.f46691a);
        }
        if ((this.f49620b & 8) == 8) {
            m9315f += C1774aj.m9317h(4, this.f49624f);
        }
        if ((this.f49620b & 16) == 16) {
            m9315f += C1774aj.m9315f(5, this.f49625g);
        }
        for (int i2 = 0; i2 < this.f49626h.size(); i2++) {
            m9315f += C1774aj.m9317h(6, (AbstractC0200D1) this.f49626h.get(i2));
        }
        for (int i3 = 0; i3 < this.f49627i.size(); i3++) {
            m9315f += C1774aj.m9317h(7, (AbstractC0200D1) this.f49627i.get(i3));
        }
        int size = this.f49619a.size() + m9315f;
        this.f49629k = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C11181gu1.m29859e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C11181gu1 m29859e = C11181gu1.m29859e();
        m29859e.m29861f(this);
        return m29859e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f49620b & 1) == 1) {
            c1774aj.m9323A(1, this.f49621c);
        }
        if ((this.f49620b & 2) == 2) {
            c1774aj.m9323A(2, this.f49622d);
        }
        if ((this.f49620b & 4) == 4) {
            c1774aj.m9348z(3, this.f49623e.f46691a);
        }
        if ((this.f49620b & 8) == 8) {
            c1774aj.m9325C(4, this.f49624f);
        }
        if ((this.f49620b & 16) == 16) {
            c1774aj.m9323A(5, this.f49625g);
        }
        for (int i = 0; i < this.f49626h.size(); i++) {
            c1774aj.m9325C(6, (AbstractC0200D1) this.f49626h.get(i));
        }
        for (int i2 = 0; i2 < this.f49627i.size(); i2++) {
            c1774aj.m9325C(7, (AbstractC0200D1) this.f49627i.get(i2));
        }
        c1774aj.m9328F(this.f49619a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f49628j;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f49620b & 8) == 8 && !this.f49624f.isInitialized()) {
            this.f49628j = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.f49626h.size(); i++) {
            if (!((C11507iu1) this.f49626h.get(i)).isInitialized()) {
                this.f49628j = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.f49627i.size(); i2++) {
            if (!((C11507iu1) this.f49627i.get(i2)).isInitialized()) {
                this.f49628j = (byte) 0;
                return false;
            }
        }
        this.f49628j = (byte) 1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public C11507iu1(C6534ez c6534ez, X40 x40) {
        EnumC11344hu1 enumC11344hu1;
        this.f49628j = (byte) -1;
        this.f49629k = -1;
        boolean z = false;
        this.f49621c = 0;
        this.f49622d = 0;
        EnumC11344hu1 enumC11344hu12 = EnumC11344hu1.TRUE;
        this.f49623e = enumC11344hu12;
        this.f49624f = C8803Cu1.f2269t;
        this.f49625g = 0;
        List list = Collections.EMPTY_LIST;
        this.f49626h = list;
        this.f49627i = list;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    try {
                        int m29267n = c6534ez.m29267n();
                        if (m29267n != 0) {
                            if (m29267n == 8) {
                                this.f49620b |= 1;
                                this.f49621c = c6534ez.m29264k();
                            } else if (m29267n != 16) {
                                C8749Bu1 c8749Bu1 = null;
                                EnumC11344hu1 enumC11344hu13 = null;
                                if (m29267n == 24) {
                                    int m29264k = c6534ez.m29264k();
                                    if (m29264k != 0) {
                                        if (m29264k == 1) {
                                            enumC11344hu13 = EnumC11344hu1.FALSE;
                                        } else if (m29264k == 2) {
                                            enumC11344hu13 = EnumC11344hu1.NULL;
                                        }
                                        enumC11344hu1 = enumC11344hu13;
                                    } else {
                                        enumC11344hu1 = enumC11344hu12;
                                    }
                                    if (enumC11344hu1 == null) {
                                        m9322u.m9332J(m29267n);
                                        m9322u.m9332J(m29264k);
                                    } else {
                                        this.f49620b |= 4;
                                        this.f49623e = enumC11344hu1;
                                    }
                                } else if (m29267n == 34) {
                                    if ((this.f49620b & 8) == 8) {
                                        C8803Cu1 c8803Cu1 = this.f49624f;
                                        c8803Cu1.getClass();
                                        c8749Bu1 = C8803Cu1.m1414p(c8803Cu1);
                                    }
                                    C8749Bu1 c8749Bu12 = c8749Bu1;
                                    C8803Cu1 c8803Cu12 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                                    this.f49624f = c8803Cu12;
                                    if (c8749Bu12 != null) {
                                        c8749Bu12.m924g(c8803Cu12);
                                        this.f49624f = c8749Bu12.m923e();
                                    }
                                    this.f49620b |= 8;
                                } else if (m29267n != 40) {
                                    C13196tD0 c13196tD0 = f49618m;
                                    if (m29267n == 50) {
                                        int i = (c == true ? 1 : 0) & 32;
                                        c = c;
                                        if (i != 32) {
                                            this.f49626h = new ArrayList();
                                            c = (c == true ? 1 : 0) | ' ';
                                        }
                                        this.f49626h.add(c6534ez.m29260g(c13196tD0, x40));
                                    } else if (m29267n != 58) {
                                        if (!c6534ez.m29270q(m29267n, m9322u)) {
                                        }
                                    } else {
                                        int i2 = (c == true ? 1 : 0) & 64;
                                        c = c;
                                        if (i2 != 64) {
                                            this.f49627i = new ArrayList();
                                            c = (c == true ? 1 : 0) | '@';
                                        }
                                        this.f49627i.add(c6534ez.m29260g(c13196tD0, x40));
                                    }
                                } else {
                                    this.f49620b |= 16;
                                    this.f49625g = c6534ez.m29264k();
                                }
                            } else {
                                this.f49620b |= 2;
                                this.f49622d = c6534ez.m29264k();
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e.getMessage());
                        invalidProtocolBufferException.f51159a = this;
                        throw invalidProtocolBufferException;
                    }
                } catch (InvalidProtocolBufferException e2) {
                    e2.f51159a = this;
                    throw e2;
                }
            } catch (Throwable th) {
                if (((c == true ? 1 : 0) & 32) == 32) {
                    this.f49626h = Collections.unmodifiableList(this.f49626h);
                }
                if (((c == true ? 1 : 0) & 64) == 64) {
                    this.f49627i = Collections.unmodifiableList(this.f49627i);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f49619a = c8200ts.m34760g();
                    throw th2;
                }
                this.f49619a = c8200ts.m34760g();
                throw th;
            }
        }
        if (((c == true ? 1 : 0) & 32) == 32) {
            this.f49626h = Collections.unmodifiableList(this.f49626h);
        }
        if (((c == true ? 1 : 0) & 64) == 64) {
            this.f49627i = Collections.unmodifiableList(this.f49627i);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f49619a = c8200ts.m34760g();
            throw th3;
        }
        this.f49619a = c8200ts.m34760g();
    }

    public C11507iu1(C11181gu1 c11181gu1) {
        this.f49628j = (byte) -1;
        this.f49629k = -1;
        this.f49619a = c11181gu1.f6518a;
    }
}
