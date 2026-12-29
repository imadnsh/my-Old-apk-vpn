package p000;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CD0 extends AbstractC9744Uf0 {

    /* renamed from: m */
    public static final CD0 f1734m;

    /* renamed from: n */
    public static final C13196tD0 f1735n = new C13196tD0(4);

    /* renamed from: a */
    public final AbstractC8331vs f1736a;

    /* renamed from: b */
    public int f1737b;

    /* renamed from: c */
    public int f1738c;

    /* renamed from: d */
    public int f1739d;

    /* renamed from: e */
    public Object f1740e;

    /* renamed from: f */
    public BD0 f1741f;

    /* renamed from: g */
    public List f1742g;

    /* renamed from: h */
    public int f1743h;

    /* renamed from: i */
    public List f1744i;

    /* renamed from: j */
    public int f1745j;

    /* renamed from: k */
    public byte f1746k;

    /* renamed from: l */
    public int f1747l;

    static {
        CD0 cd0 = new CD0();
        f1734m = cd0;
        cd0.f1738c = 1;
        cd0.f1739d = 0;
        cd0.f1740e = "";
        cd0.f1741f = BD0.NONE;
        List list = Collections.EMPTY_LIST;
        cd0.f1742g = list;
        cd0.f1744i = list;
    }

    public CD0() {
        this.f1743h = -1;
        this.f1745j = -1;
        this.f1746k = (byte) -1;
        this.f1747l = -1;
        this.f1736a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        AbstractC8331vs abstractC8331vs;
        int i = this.f1747l;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f1737b & 1) == 1 ? C1774aj.m9315f(1, this.f1738c) : 0;
        if ((this.f1737b & 2) == 2) {
            m9315f += C1774aj.m9315f(2, this.f1739d);
        }
        if ((this.f1737b & 8) == 8) {
            m9315f += C1774aj.m9314e(3, this.f1741f.f923a);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f1742g.size(); i3++) {
            i2 += C1774aj.m9316g(((Integer) this.f1742g.get(i3)).intValue());
        }
        int i4 = m9315f + i2;
        if (!this.f1742g.isEmpty()) {
            i4 = i4 + 1 + C1774aj.m9316g(i2);
        }
        this.f1743h = i2;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f1744i.size(); i6++) {
            i5 += C1774aj.m9316g(((Integer) this.f1744i.get(i6)).intValue());
        }
        int i7 = i4 + i5;
        if (!this.f1744i.isEmpty()) {
            i7 = i7 + 1 + C1774aj.m9316g(i5);
        }
        this.f1745j = i5;
        if ((this.f1737b & 4) == 4) {
            Object obj = this.f1740e;
            if (obj instanceof String) {
                try {
                    abstractC8331vs = new OP0(((String) obj).getBytes(Constants.ENCODING));
                    this.f1740e = abstractC8331vs;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException("UTF-8 not supported?", e);
                }
            } else {
                abstractC8331vs = (AbstractC8331vs) obj;
            }
            i7 += abstractC8331vs.size() + C1774aj.m9319j(abstractC8331vs.size()) + C1774aj.m9321l(6);
        }
        int size = this.f1736a.size() + i7;
        this.f1747l = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return AD0.m122e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        AD0 m122e = AD0.m122e();
        m122e.m127f(this);
        return m122e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        AbstractC8331vs abstractC8331vs;
        mo369a();
        if ((this.f1737b & 1) == 1) {
            c1774aj.m9323A(1, this.f1738c);
        }
        if ((this.f1737b & 2) == 2) {
            c1774aj.m9323A(2, this.f1739d);
        }
        if ((this.f1737b & 8) == 8) {
            c1774aj.m9348z(3, this.f1741f.f923a);
        }
        if (this.f1742g.size() > 0) {
            c1774aj.m9332J(34);
            c1774aj.m9332J(this.f1743h);
        }
        for (int i = 0; i < this.f1742g.size(); i++) {
            c1774aj.m9324B(((Integer) this.f1742g.get(i)).intValue());
        }
        if (this.f1744i.size() > 0) {
            c1774aj.m9332J(42);
            c1774aj.m9332J(this.f1745j);
        }
        for (int i2 = 0; i2 < this.f1744i.size(); i2++) {
            c1774aj.m9324B(((Integer) this.f1744i.get(i2)).intValue());
        }
        if ((this.f1737b & 4) == 4) {
            Object obj = this.f1740e;
            if (obj instanceof String) {
                try {
                    abstractC8331vs = new OP0(((String) obj).getBytes(Constants.ENCODING));
                    this.f1740e = abstractC8331vs;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException("UTF-8 not supported?", e);
                }
            } else {
                abstractC8331vs = (AbstractC8331vs) obj;
            }
            c1774aj.m9334L(6, 2);
            c1774aj.m9332J(abstractC8331vs.size());
            c1774aj.m9328F(abstractC8331vs);
        }
        c1774aj.m9328F(this.f1736a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        if (this.f1746k == 1) {
            return true;
        }
        this.f1746k = (byte) 1;
        return true;
    }

    public CD0(C6534ez c6534ez) {
        BD0 bd0;
        this.f1743h = -1;
        this.f1745j = -1;
        this.f1746k = (byte) -1;
        this.f1747l = -1;
        this.f1738c = 1;
        boolean z = false;
        this.f1739d = 0;
        this.f1740e = "";
        BD0 bd02 = BD0.NONE;
        this.f1741f = bd02;
        List list = Collections.EMPTY_LIST;
        this.f1742g = list;
        this.f1744i = list;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        if (m29267n == 8) {
                            this.f1737b |= 1;
                            this.f1738c = c6534ez.m29264k();
                        } else if (m29267n == 16) {
                            this.f1737b |= 2;
                            this.f1739d = c6534ez.m29264k();
                        } else if (m29267n == 24) {
                            int m29264k = c6534ez.m29264k();
                            if (m29264k == 0) {
                                bd0 = bd02;
                            } else if (m29264k != 1) {
                                bd0 = m29264k != 2 ? null : BD0.DESC_TO_CLASS_ID;
                            } else {
                                bd0 = BD0.INTERNAL_TO_CLASS_ID;
                            }
                            if (bd0 == null) {
                                m9322u.m9332J(m29267n);
                                m9322u.m9332J(m29264k);
                            } else {
                                this.f1737b |= 8;
                                this.f1741f = bd0;
                            }
                        } else if (m29267n == 32) {
                            if ((i & 16) != 16) {
                                this.f1742g = new ArrayList();
                                i |= 16;
                            }
                            this.f1742g.add(Integer.valueOf(c6534ez.m29264k()));
                        } else if (m29267n == 34) {
                            int m29257d = c6534ez.m29257d(c6534ez.m29264k());
                            if ((i & 16) != 16 && c6534ez.m29255b() > 0) {
                                this.f1742g = new ArrayList();
                                i |= 16;
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f1742g.add(Integer.valueOf(c6534ez.m29264k()));
                            }
                            c6534ez.m29256c(m29257d);
                        } else if (m29267n == 40) {
                            if ((i & 32) != 32) {
                                this.f1744i = new ArrayList();
                                i |= 32;
                            }
                            this.f1744i.add(Integer.valueOf(c6534ez.m29264k()));
                        } else if (m29267n == 42) {
                            int m29257d2 = c6534ez.m29257d(c6534ez.m29264k());
                            if ((i & 32) != 32 && c6534ez.m29255b() > 0) {
                                this.f1744i = new ArrayList();
                                i |= 32;
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f1744i.add(Integer.valueOf(c6534ez.m29264k()));
                            }
                            c6534ez.m29256c(m29257d2);
                        } else if (m29267n != 50) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            OP0 m29258e = c6534ez.m29258e();
                            this.f1737b |= 4;
                            this.f1740e = m29258e;
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.f1742g = Collections.unmodifiableList(this.f1742g);
                    }
                    if ((i & 32) == 32) {
                        this.f1744i = Collections.unmodifiableList(this.f1744i);
                    }
                    try {
                        m9322u.m9336m();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.f1736a = c8200ts.m34760g();
                        throw th2;
                    }
                    this.f1736a = c8200ts.m34760g();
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
            this.f1742g = Collections.unmodifiableList(this.f1742g);
        }
        if ((i & 32) == 32) {
            this.f1744i = Collections.unmodifiableList(this.f1744i);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f1736a = c8200ts.m34760g();
            throw th3;
        }
        this.f1736a = c8200ts.m34760g();
    }

    public CD0(AD0 ad0) {
        this.f1743h = -1;
        this.f1745j = -1;
        this.f1746k = (byte) -1;
        this.f1747l = -1;
        this.f1736a = ad0.f6518a;
    }
}
