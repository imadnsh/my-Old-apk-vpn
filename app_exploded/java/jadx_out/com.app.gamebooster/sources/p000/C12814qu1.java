package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: qu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12814qu1 extends AbstractC9420Of0 {

    /* renamed from: j */
    public static final C12814qu1 f55843j;

    /* renamed from: k */
    public static final C13196tD0 f55844k = new C13196tD0(17);

    /* renamed from: b */
    public final AbstractC8331vs f55845b;

    /* renamed from: c */
    public int f55846c;

    /* renamed from: d */
    public C13955xu1 f55847d;

    /* renamed from: e */
    public C13792wu1 f55848e;

    /* renamed from: f */
    public C12488ou1 f55849f;

    /* renamed from: g */
    public List f55850g;

    /* renamed from: h */
    public byte f55851h;

    /* renamed from: i */
    public int f55852i;

    static {
        C12814qu1 c12814qu1 = new C12814qu1();
        f55843j = c12814qu1;
        c12814qu1.f55847d = C13955xu1.f60734e;
        c12814qu1.f55848e = C13792wu1.f60009e;
        c12814qu1.f55849f = C12488ou1.f54388k;
        c12814qu1.f55850g = Collections.EMPTY_LIST;
    }

    public C12814qu1(C12651pu1 c12651pu1) {
        super(c12651pu1);
        this.f55851h = (byte) -1;
        this.f55852i = -1;
        this.f55845b = c12651pu1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f55852i;
        if (i != -1) {
            return i;
        }
        int m9317h = (this.f55846c & 1) == 1 ? C1774aj.m9317h(1, this.f55847d) : 0;
        if ((this.f55846c & 2) == 2) {
            m9317h += C1774aj.m9317h(2, this.f55848e);
        }
        if ((this.f55846c & 4) == 4) {
            m9317h += C1774aj.m9317h(3, this.f55849f);
        }
        for (int i2 = 0; i2 < this.f55850g.size(); i2++) {
            m9317h += C1774aj.m9317h(4, (AbstractC0200D1) this.f55850g.get(i2));
        }
        int size = this.f55845b.size() + m5307h() + m9317h;
        this.f55852i = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C12651pu1.m33442f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C12651pu1 m33442f = C12651pu1.m33442f();
        m33442f.m33444g(this);
        return m33442f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f55846c & 1) == 1) {
            c1774aj.m9325C(1, this.f55847d);
        }
        if ((this.f55846c & 2) == 2) {
            c1774aj.m9325C(2, this.f55848e);
        }
        if ((this.f55846c & 4) == 4) {
            c1774aj.m9325C(3, this.f55849f);
        }
        for (int i = 0; i < this.f55850g.size(); i++) {
            c1774aj.m9325C(4, (AbstractC0200D1) this.f55850g.get(i));
        }
        c11197gz2.m29972w(200, c1774aj);
        c1774aj.m9328F(this.f55845b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f55843j;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f55851h;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f55846c & 2) == 2 && !this.f55848e.isInitialized()) {
            this.f55851h = (byte) 0;
            return false;
        }
        if ((this.f55846c & 4) == 4 && !this.f55849f.isInitialized()) {
            this.f55851h = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.f55850g.size(); i++) {
            if (!((C9773Ut1) this.f55850g.get(i)).isInitialized()) {
                this.f55851h = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f55851h = (byte) 1;
            return true;
        }
        this.f55851h = (byte) 0;
        return false;
    }

    public C12814qu1() {
        this.f55851h = (byte) -1;
        this.f55852i = -1;
        this.f55845b = AbstractC8331vs.f59375a;
    }

    public C12814qu1(C6534ez c6534ez, X40 x40) {
        this.f55851h = (byte) -1;
        this.f55852i = -1;
        this.f55847d = C13955xu1.f60734e;
        this.f55848e = C13792wu1.f60009e;
        this.f55849f = C12488ou1.f54388k;
        this.f55850g = Collections.EMPTY_LIST;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        C12322nu1 c12322nu1 = null;
                        C9989Yt1 c9989Yt1 = null;
                        C9989Yt1 c9989Yt12 = null;
                        if (m29267n == 10) {
                            if ((this.f55846c & 1) == 1) {
                                C13955xu1 c13955xu1 = this.f55847d;
                                c13955xu1.getClass();
                                c9989Yt1 = new C9989Yt1(3);
                                c9989Yt1.f18885d = HM0.f5668b;
                                c9989Yt1.m8716j(c13955xu1);
                            }
                            C13955xu1 c13955xu12 = (C13955xu1) c6534ez.m29260g(C13955xu1.f60735f, x40);
                            this.f55847d = c13955xu12;
                            if (c9989Yt1 != null) {
                                c9989Yt1.m8716j(c13955xu12);
                                this.f55847d = c9989Yt1.m8712f();
                            }
                            this.f55846c |= 1;
                        } else if (m29267n == 18) {
                            if ((this.f55846c & 2) == 2) {
                                C13792wu1 c13792wu1 = this.f55848e;
                                c13792wu1.getClass();
                                c9989Yt12 = new C9989Yt1(1);
                                c9989Yt12.f18885d = Collections.EMPTY_LIST;
                                c9989Yt12.m8715i(c13792wu1);
                            }
                            C13792wu1 c13792wu12 = (C13792wu1) c6534ez.m29260g(C13792wu1.f60010f, x40);
                            this.f55848e = c13792wu12;
                            if (c9989Yt12 != null) {
                                c9989Yt12.m8715i(c13792wu12);
                                this.f55848e = c9989Yt12.m8711e();
                            }
                            this.f55846c |= 2;
                        } else if (m29267n == 26) {
                            if ((this.f55846c & 4) == 4) {
                                C12488ou1 c12488ou1 = this.f55849f;
                                c12488ou1.getClass();
                                c12322nu1 = C12322nu1.m32868f();
                                c12322nu1.m32870g(c12488ou1);
                            }
                            C12488ou1 c12488ou12 = (C12488ou1) c6534ez.m29260g(C12488ou1.f54389l, x40);
                            this.f55849f = c12488ou12;
                            if (c12322nu1 != null) {
                                c12322nu1.m32870g(c12488ou12);
                                this.f55849f = c12322nu1.m32869e();
                            }
                            this.f55846c |= 4;
                        } else if (m29267n != 34) {
                            if (!m5311l(c6534ez, m9322u, x40, m29267n)) {
                            }
                        } else {
                            int i = (c == true ? 1 : 0) & '\b';
                            c = c;
                            if (i != 8) {
                                this.f55850g = new ArrayList();
                                c = '\b';
                            }
                            this.f55850g.add(c6534ez.m29260g(C9773Ut1.f15789M, x40));
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & '\b') == 8) {
                        this.f55850g = Collections.unmodifiableList(this.f55850g);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f55845b = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f55845b = c8200ts.m34760g();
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
        if (((c == true ? 1 : 0) & '\b') == 8) {
            this.f55850g = Collections.unmodifiableList(this.f55850g);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f55845b = c8200ts.m34760g();
            throw th3;
        }
        this.f55845b = c8200ts.m34760g();
        m5310k();
    }
}
