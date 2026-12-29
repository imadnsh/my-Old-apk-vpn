package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: du1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10692du1 extends AbstractC9744Uf0 {

    /* renamed from: i */
    public static final C10692du1 f43694i;

    /* renamed from: j */
    public static final C13196tD0 f43695j = new C13196tD0(12);

    /* renamed from: a */
    public final AbstractC8331vs f43696a;

    /* renamed from: b */
    public int f43697b;

    /* renamed from: c */
    public EnumC10365bu1 f43698c;

    /* renamed from: d */
    public List f43699d;

    /* renamed from: e */
    public C11507iu1 f43700e;

    /* renamed from: f */
    public EnumC10529cu1 f43701f;

    /* renamed from: g */
    public byte f43702g;

    /* renamed from: h */
    public int f43703h;

    static {
        C10692du1 c10692du1 = new C10692du1();
        f43694i = c10692du1;
        c10692du1.f43698c = EnumC10365bu1.RETURNS_CONSTANT;
        c10692du1.f43699d = Collections.EMPTY_LIST;
        c10692du1.f43700e = C11507iu1.f49617l;
        c10692du1.f43701f = EnumC10529cu1.AT_MOST_ONCE;
    }

    public C10692du1() {
        this.f43702g = (byte) -1;
        this.f43703h = -1;
        this.f43696a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f43703h;
        if (i != -1) {
            return i;
        }
        int m9314e = (this.f43697b & 1) == 1 ? C1774aj.m9314e(1, this.f43698c.f22135a) : 0;
        for (int i2 = 0; i2 < this.f43699d.size(); i2++) {
            m9314e += C1774aj.m9317h(2, (AbstractC0200D1) this.f43699d.get(i2));
        }
        if ((this.f43697b & 2) == 2) {
            m9314e += C1774aj.m9317h(3, this.f43700e);
        }
        if ((this.f43697b & 4) == 4) {
            m9314e += C1774aj.m9314e(4, this.f43701f.f42882a);
        }
        int size = this.f43696a.size() + m9314e;
        this.f43703h = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C10202au1.m10480e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C10202au1 m10480e = C10202au1.m10480e();
        m10480e.m10482f(this);
        return m10480e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f43697b & 1) == 1) {
            c1774aj.m9348z(1, this.f43698c.f22135a);
        }
        for (int i = 0; i < this.f43699d.size(); i++) {
            c1774aj.m9325C(2, (AbstractC0200D1) this.f43699d.get(i));
        }
        if ((this.f43697b & 2) == 2) {
            c1774aj.m9325C(3, this.f43700e);
        }
        if ((this.f43697b & 4) == 4) {
            c1774aj.m9348z(4, this.f43701f.f42882a);
        }
        c1774aj.m9328F(this.f43696a);
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f43702g;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f43699d.size(); i++) {
            if (!((C11507iu1) this.f43699d.get(i)).isInitialized()) {
                this.f43702g = (byte) 0;
                return false;
            }
        }
        if ((this.f43697b & 2) != 2 || this.f43700e.isInitialized()) {
            this.f43702g = (byte) 1;
            return true;
        }
        this.f43702g = (byte) 0;
        return false;
    }

    public C10692du1(C6534ez c6534ez, X40 x40) {
        this.f43702g = (byte) -1;
        this.f43703h = -1;
        EnumC10365bu1 enumC10365bu1 = EnumC10365bu1.RETURNS_CONSTANT;
        this.f43698c = enumC10365bu1;
        this.f43699d = Collections.EMPTY_LIST;
        this.f43700e = C11507iu1.f49617l;
        EnumC10529cu1 enumC10529cu1 = EnumC10529cu1.AT_MOST_ONCE;
        this.f43701f = enumC10529cu1;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        EnumC10529cu1 enumC10529cu12 = null;
                        EnumC10365bu1 enumC10365bu12 = null;
                        C11181gu1 c11181gu1 = null;
                        if (m29267n == 8) {
                            int m29264k = c6534ez.m29264k();
                            if (m29264k == 0) {
                                enumC10365bu12 = enumC10365bu1;
                            } else if (m29264k == 1) {
                                enumC10365bu12 = EnumC10365bu1.CALLS;
                            } else if (m29264k == 2) {
                                enumC10365bu12 = EnumC10365bu1.RETURNS_NOT_NULL;
                            }
                            if (enumC10365bu12 == null) {
                                m9322u.m9332J(m29267n);
                                m9322u.m9332J(m29264k);
                            } else {
                                this.f43697b |= 1;
                                this.f43698c = enumC10365bu12;
                            }
                        } else if (m29267n == 18) {
                            int i = (c == true ? 1 : 0) & 2;
                            c = c;
                            if (i != 2) {
                                this.f43699d = new ArrayList();
                                c = 2;
                            }
                            this.f43699d.add(c6534ez.m29260g(C11507iu1.f49618m, x40));
                        } else if (m29267n == 26) {
                            if ((this.f43697b & 2) == 2) {
                                C11507iu1 c11507iu1 = this.f43700e;
                                c11507iu1.getClass();
                                c11181gu1 = C11181gu1.m29859e();
                                c11181gu1.m29861f(c11507iu1);
                            }
                            C11507iu1 c11507iu12 = (C11507iu1) c6534ez.m29260g(C11507iu1.f49618m, x40);
                            this.f43700e = c11507iu12;
                            if (c11181gu1 != null) {
                                c11181gu1.m29861f(c11507iu12);
                                this.f43700e = c11181gu1.m29860d();
                            }
                            this.f43697b |= 2;
                        } else if (m29267n != 32) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            int m29264k2 = c6534ez.m29264k();
                            if (m29264k2 == 0) {
                                enumC10529cu12 = enumC10529cu1;
                            } else if (m29264k2 == 1) {
                                enumC10529cu12 = EnumC10529cu1.EXACTLY_ONCE;
                            } else if (m29264k2 == 2) {
                                enumC10529cu12 = EnumC10529cu1.AT_LEAST_ONCE;
                            }
                            if (enumC10529cu12 == null) {
                                m9322u.m9332J(m29267n);
                                m9322u.m9332J(m29264k2);
                            } else {
                                this.f43697b |= 4;
                                this.f43701f = enumC10529cu12;
                            }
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
                if (((c == true ? 1 : 0) & 2) == 2) {
                    this.f43699d = Collections.unmodifiableList(this.f43699d);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f43696a = c8200ts.m34760g();
                    throw th2;
                }
                this.f43696a = c8200ts.m34760g();
                throw th;
            }
        }
        if (((c == true ? 1 : 0) & 2) == 2) {
            this.f43699d = Collections.unmodifiableList(this.f43699d);
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f43696a = c8200ts.m34760g();
            throw th3;
        }
        this.f43696a = c8200ts.m34760g();
    }

    public C10692du1(C10202au1 c10202au1) {
        this.f43702g = (byte) -1;
        this.f43703h = -1;
        this.f43696a = c10202au1.f6518a;
    }
}
