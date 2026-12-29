package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: Rt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9611Rt1 extends AbstractC9744Uf0 {

    /* renamed from: g */
    public static final C9611Rt1 f13425g;

    /* renamed from: h */
    public static final C13196tD0 f13426h = new C13196tD0(5);

    /* renamed from: a */
    public final AbstractC8331vs f13427a;

    /* renamed from: b */
    public int f13428b;

    /* renamed from: c */
    public int f13429c;

    /* renamed from: d */
    public List f13430d;

    /* renamed from: e */
    public byte f13431e;

    /* renamed from: f */
    public int f13432f;

    static {
        C9611Rt1 c9611Rt1 = new C9611Rt1();
        f13425g = c9611Rt1;
        c9611Rt1.f13429c = 0;
        c9611Rt1.f13430d = Collections.EMPTY_LIST;
    }

    public C9611Rt1() {
        this.f13431e = (byte) -1;
        this.f13432f = -1;
        this.f13427a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f13432f;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f13428b & 1) == 1 ? C1774aj.m9315f(1, this.f13429c) : 0;
        for (int i2 = 0; i2 < this.f13430d.size(); i2++) {
            m9315f += C1774aj.m9317h(2, (AbstractC0200D1) this.f13430d.get(i2));
        }
        int size = this.f13427a.size() + m9315f;
        this.f13432f = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C9557Qt1 c9557Qt1 = new C9557Qt1(0);
        c9557Qt1.f12761d = Collections.EMPTY_LIST;
        return c9557Qt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9557Qt1 c9557Qt1 = new C9557Qt1(0);
        c9557Qt1.f12761d = Collections.EMPTY_LIST;
        c9557Qt1.m6110g(this);
        return c9557Qt1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f13428b & 1) == 1) {
            c1774aj.m9323A(1, this.f13429c);
        }
        for (int i = 0; i < this.f13430d.size(); i++) {
            c1774aj.m9325C(2, (AbstractC0200D1) this.f13430d.get(i));
        }
        c1774aj.m9328F(this.f13427a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f13431e;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f13428b & 1) != 1) {
            this.f13431e = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.f13430d.size(); i++) {
            if (!((C9503Pt1) this.f13430d.get(i)).isInitialized()) {
                this.f13431e = (byte) 0;
                return false;
            }
        }
        this.f13431e = (byte) 1;
        return true;
    }

    public C9611Rt1(C6534ez c6534ez, X40 x40) {
        this.f13431e = (byte) -1;
        this.f13432f = -1;
        boolean z = false;
        this.f13429c = 0;
        this.f13430d = Collections.EMPTY_LIST;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f13428b |= 1;
                            this.f13429c = c6534ez.m29264k();
                        } else if (m29267n != 18) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            if ((c & 2) != 2) {
                                this.f13430d = new ArrayList();
                                c = 2;
                            }
                            this.f13430d.add(c6534ez.m29260g(C9503Pt1.f11992h, x40));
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
                if ((c & 2) == 2) {
                    this.f13430d = Collections.unmodifiableList(this.f13430d);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f13427a = c8200ts.m34760g();
                    throw th2;
                }
                this.f13427a = c8200ts.m34760g();
                throw th;
            }
        }
        if ((c & 2) == 2) {
            this.f13430d = Collections.unmodifiableList(this.f13430d);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f13427a = c8200ts.m34760g();
            throw th3;
        }
        this.f13427a = c8200ts.m34760g();
    }

    public C9611Rt1(C9557Qt1 c9557Qt1) {
        this.f13431e = (byte) -1;
        this.f13432f = -1;
        this.f13427a = c9557Qt1.f6518a;
    }
}
