package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: fu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11018fu1 extends AbstractC9420Of0 {

    /* renamed from: h */
    public static final C11018fu1 f45269h;

    /* renamed from: i */
    public static final C13196tD0 f45270i = new C13196tD0(13);

    /* renamed from: b */
    public final AbstractC8331vs f45271b;

    /* renamed from: c */
    public int f45272c;

    /* renamed from: d */
    public int f45273d;

    /* renamed from: e */
    public List f45274e;

    /* renamed from: f */
    public byte f45275f;

    /* renamed from: g */
    public int f45276g;

    static {
        C11018fu1 c11018fu1 = new C11018fu1();
        f45269h = c11018fu1;
        c11018fu1.f45273d = 0;
        c11018fu1.f45274e = Collections.EMPTY_LIST;
    }

    public C11018fu1(C10855eu1 c10855eu1) {
        super(c10855eu1);
        this.f45275f = (byte) -1;
        this.f45276g = -1;
        this.f45271b = c10855eu1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f45276g;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f45272c & 1) == 1 ? C1774aj.m9315f(1, this.f45273d) : 0;
        for (int i2 = 0; i2 < this.f45274e.size(); i2++) {
            m9315f += C1774aj.m9317h(2, (AbstractC0200D1) this.f45274e.get(i2));
        }
        int size = this.f45271b.size() + m5307h() + m9315f;
        this.f45276g = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        C10855eu1 c10855eu1 = new C10855eu1();
        c10855eu1.f44468f = Collections.EMPTY_LIST;
        return c10855eu1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C10855eu1 c10855eu1 = new C10855eu1();
        c10855eu1.f44468f = Collections.EMPTY_LIST;
        c10855eu1.m29218f(this);
        return c10855eu1;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f45272c & 1) == 1) {
            c1774aj.m9323A(1, this.f45273d);
        }
        for (int i = 0; i < this.f45274e.size(); i++) {
            c1774aj.m9325C(2, (AbstractC0200D1) this.f45274e.get(i));
        }
        c11197gz2.m29972w(200, c1774aj);
        c1774aj.m9328F(this.f45271b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f45269h;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f45275f;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f45274e.size(); i++) {
            if (!((C9611Rt1) this.f45274e.get(i)).isInitialized()) {
                this.f45275f = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f45275f = (byte) 1;
            return true;
        }
        this.f45275f = (byte) 0;
        return false;
    }

    public C11018fu1() {
        this.f45275f = (byte) -1;
        this.f45276g = -1;
        this.f45271b = AbstractC8331vs.f59375a;
    }

    public C11018fu1(C6534ez c6534ez, X40 x40) {
        this.f45275f = (byte) -1;
        this.f45276g = -1;
        boolean z = false;
        this.f45273d = 0;
        this.f45274e = Collections.EMPTY_LIST;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f45272c |= 1;
                            this.f45273d = c6534ez.m29264k();
                        } else if (m29267n != 18) {
                            if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                            }
                        } else {
                            if ((c & 2) != 2) {
                                this.f45274e = new ArrayList();
                                c = 2;
                            }
                            this.f45274e.add(c6534ez.m29260g(C9611Rt1.f13426h, x40));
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
                    this.f45274e = Collections.unmodifiableList(this.f45274e);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f45271b = c8200ts.m34760g();
                    throw th2;
                }
                this.f45271b = c8200ts.m34760g();
                m5310k();
                throw th;
            }
        }
        if ((c & 2) == 2) {
            this.f45274e = Collections.unmodifiableList(this.f45274e);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f45271b = c8200ts.m34760g();
            throw th3;
        }
        this.f45271b = c8200ts.m34760g();
        m5310k();
    }
}
