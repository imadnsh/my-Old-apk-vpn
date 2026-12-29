package com.google.protobuf;

import java.util.List;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.Au2;
import p000.C12366o90;
import p000.C12659px0;
import p000.C13717wT0;
import p000.C7915pp;
import p000.C8105sV;
import p000.C9991Yu1;
import p000.InterfaceC12399oM1;
import p000.KM0;
import p000.W40;

/* renamed from: com.google.protobuf.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3085d {

    /* renamed from: a */
    public final AbstractC6466dz f27423a;

    /* renamed from: b */
    public int f27424b;

    /* renamed from: c */
    public int f27425c;

    /* renamed from: d */
    public int f27426d = 0;

    public C3085d(AbstractC6466dz abstractC6466dz) {
        AbstractC12333ny0.m32878a(abstractC6466dz, "input");
        this.f27423a = abstractC6466dz;
        abstractC6466dz.f43721b = this;
    }

    /* renamed from: y */
    public static void m16699y(int i) {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.m16647f();
        }
    }

    /* renamed from: z */
    public static void m16700z(int i) {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.m16647f();
        }
    }

    /* renamed from: a */
    public final int m16701a() {
        int i = this.f27426d;
        if (i != 0) {
            this.f27424b = i;
            this.f27426d = 0;
        } else {
            this.f27424b = this.f27423a.mo16679z();
        }
        int i2 = this.f27424b;
        if (i2 == 0 || i2 == this.f27425c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* renamed from: b */
    public final void m16702b(Object obj, InterfaceC12399oM1 interfaceC12399oM1, W40 w40) {
        int i = this.f27425c;
        this.f27425c = ((this.f27424b >>> 3) << 3) | 4;
        try {
            interfaceC12399oM1.mo16763f(obj, this, w40);
            if (this.f27424b == this.f27425c) {
            } else {
                throw InvalidProtocolBufferException.m16647f();
            }
        } finally {
            this.f27425c = i;
        }
    }

    /* renamed from: c */
    public final void m16703c(Object obj, InterfaceC12399oM1 interfaceC12399oM1, W40 w40) {
        AbstractC6466dz abstractC6466dz = this.f27423a;
        int mo16649A = abstractC6466dz.mo16649A();
        if (abstractC6466dz.f43720a >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int mo16663i = abstractC6466dz.mo16663i(mo16649A);
        abstractC6466dz.f43720a++;
        interfaceC12399oM1.mo16763f(obj, this, w40);
        abstractC6466dz.mo16659a(0);
        abstractC6466dz.f43720a--;
        abstractC6466dz.mo16662h(mo16663i);
    }

    /* renamed from: d */
    public final void m16704d(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C7915pp;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC6466dz.mo16664j()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Boolean.valueOf(abstractC6466dz.mo16664j()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C7915pp c7915pp = (C7915pp) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c7915pp.m33433b(abstractC6466dz.mo16664j());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c7915pp.m33433b(abstractC6466dz.mo16664j());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: e */
    public final AbstractC8264us m16705e() {
        m16723w(2);
        return this.f27423a.mo16665k();
    }

    /* renamed from: f */
    public final void m16706f(List list) {
        int mo16679z;
        if ((this.f27424b & 7) != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        do {
            list.add(m16705e());
            AbstractC6466dz abstractC6466dz = this.f27423a;
            if (abstractC6466dz.mo16661e()) {
                return;
            } else {
                mo16679z = abstractC6466dz.mo16679z();
            }
        } while (mo16679z == this.f27424b);
        this.f27426d = mo16679z;
    }

    /* renamed from: g */
    public final void m16707g(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C8105sV;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(abstractC6466dz.mo16666l()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16649A = abstractC6466dz.mo16649A();
            m16700z(mo16649A);
            int mo16660d = abstractC6466dz.mo16660d() + mo16649A;
            do {
                list.add(Double.valueOf(abstractC6466dz.mo16666l()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            return;
        }
        C8105sV c8105sV = (C8105sV) list;
        int i2 = this.f27424b & 7;
        if (i2 == 1) {
            do {
                c8105sV.m34257b(abstractC6466dz.mo16666l());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16649A2 = abstractC6466dz.mo16649A();
        m16700z(mo16649A2);
        int mo16660d2 = abstractC6466dz.mo16660d() + mo16649A2;
        do {
            c8105sV.m34257b(abstractC6466dz.mo16666l());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
    }

    /* renamed from: h */
    public final void m16708h(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12659px0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC6466dz.mo16667m()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Integer.valueOf(abstractC6466dz.mo16667m()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c12659px0.m33453b(abstractC6466dz.mo16667m());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c12659px0.m33453b(abstractC6466dz.mo16667m());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: i */
    public final Object m16709i(Au2 au2, Class cls, W40 w40) {
        int ordinal = au2.ordinal();
        AbstractC6466dz abstractC6466dz = this.f27423a;
        switch (ordinal) {
            case 0:
                m16723w(1);
                return Double.valueOf(abstractC6466dz.mo16666l());
            case 1:
                m16723w(5);
                return Float.valueOf(abstractC6466dz.mo16670p());
            case 2:
                m16723w(0);
                return Long.valueOf(abstractC6466dz.mo16672r());
            case 3:
                m16723w(0);
                return Long.valueOf(abstractC6466dz.mo16650B());
            case 4:
                m16723w(0);
                return Integer.valueOf(abstractC6466dz.mo16671q());
            case 5:
                m16723w(1);
                return Long.valueOf(abstractC6466dz.mo16669o());
            case 6:
                m16723w(5);
                return Integer.valueOf(abstractC6466dz.mo16668n());
            case 7:
                m16723w(0);
                return Boolean.valueOf(abstractC6466dz.mo16664j());
            case 8:
                m16723w(2);
                return abstractC6466dz.mo16678y();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m16723w(2);
                InterfaceC12399oM1 m8727a = C9991Yu1.f18909c.m8727a(cls);
                Object mo16758a = m8727a.mo16758a();
                m16703c(mo16758a, m8727a, w40);
                m8727a.mo16760c(mo16758a);
                return mo16758a;
            case 11:
                return m16705e();
            case 12:
                m16723w(0);
                return Integer.valueOf(abstractC6466dz.mo16649A());
            case 13:
                m16723w(0);
                return Integer.valueOf(abstractC6466dz.mo16667m());
            case 14:
                m16723w(5);
                return Integer.valueOf(abstractC6466dz.mo16673t());
            case 15:
                m16723w(1);
                return Long.valueOf(abstractC6466dz.mo16674u());
            case 16:
                m16723w(0);
                return Integer.valueOf(abstractC6466dz.mo16675v());
            case 17:
                m16723w(0);
                return Long.valueOf(abstractC6466dz.mo16676w());
        }
    }

    /* renamed from: j */
    public final void m16710j(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12659px0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 2) {
                int mo16649A = abstractC6466dz.mo16649A();
                m16699y(mo16649A);
                int mo16660d = abstractC6466dz.mo16660d() + mo16649A;
                do {
                    list.add(Integer.valueOf(abstractC6466dz.mo16668n()));
                } while (abstractC6466dz.mo16660d() < mo16660d);
                return;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.m16644c();
            }
            do {
                list.add(Integer.valueOf(abstractC6466dz.mo16668n()));
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z = abstractC6466dz.mo16679z();
                }
            } while (mo16679z == this.f27424b);
            this.f27426d = mo16679z;
            return;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 2) {
            int mo16649A2 = abstractC6466dz.mo16649A();
            m16699y(mo16649A2);
            int mo16660d2 = abstractC6466dz.mo16660d() + mo16649A2;
            do {
                c12659px0.m33453b(abstractC6466dz.mo16668n());
            } while (abstractC6466dz.mo16660d() < mo16660d2);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.m16644c();
        }
        do {
            c12659px0.m33453b(abstractC6466dz.mo16668n());
            if (abstractC6466dz.mo16661e()) {
                return;
            } else {
                mo16679z2 = abstractC6466dz.mo16679z();
            }
        } while (mo16679z2 == this.f27424b);
        this.f27426d = mo16679z2;
    }

    /* renamed from: k */
    public final void m16711k(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C13717wT0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(abstractC6466dz.mo16669o()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16649A = abstractC6466dz.mo16649A();
            m16700z(mo16649A);
            int mo16660d = abstractC6466dz.mo16660d() + mo16649A;
            do {
                list.add(Long.valueOf(abstractC6466dz.mo16669o()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            return;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 1) {
            do {
                c13717wT0.m35397b(abstractC6466dz.mo16669o());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16649A2 = abstractC6466dz.mo16649A();
        m16700z(mo16649A2);
        int mo16660d2 = abstractC6466dz.mo16660d() + mo16649A2;
        do {
            c13717wT0.m35397b(abstractC6466dz.mo16669o());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
    }

    /* renamed from: l */
    public final void m16712l(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12366o90;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 2) {
                int mo16649A = abstractC6466dz.mo16649A();
                m16699y(mo16649A);
                int mo16660d = abstractC6466dz.mo16660d() + mo16649A;
                do {
                    list.add(Float.valueOf(abstractC6466dz.mo16670p()));
                } while (abstractC6466dz.mo16660d() < mo16660d);
                return;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.m16644c();
            }
            do {
                list.add(Float.valueOf(abstractC6466dz.mo16670p()));
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z = abstractC6466dz.mo16679z();
                }
            } while (mo16679z == this.f27424b);
            this.f27426d = mo16679z;
            return;
        }
        C12366o90 c12366o90 = (C12366o90) list;
        int i2 = this.f27424b & 7;
        if (i2 == 2) {
            int mo16649A2 = abstractC6466dz.mo16649A();
            m16699y(mo16649A2);
            int mo16660d2 = abstractC6466dz.mo16660d() + mo16649A2;
            do {
                c12366o90.m32946b(abstractC6466dz.mo16670p());
            } while (abstractC6466dz.mo16660d() < mo16660d2);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.m16644c();
        }
        do {
            c12366o90.m32946b(abstractC6466dz.mo16670p());
            if (abstractC6466dz.mo16661e()) {
                return;
            } else {
                mo16679z2 = abstractC6466dz.mo16679z();
            }
        } while (mo16679z2 == this.f27424b);
        this.f27426d = mo16679z2;
    }

    /* renamed from: m */
    public final void m16713m(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12659px0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC6466dz.mo16671q()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Integer.valueOf(abstractC6466dz.mo16671q()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c12659px0.m33453b(abstractC6466dz.mo16671q());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c12659px0.m33453b(abstractC6466dz.mo16671q());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: n */
    public final void m16714n(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C13717wT0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(abstractC6466dz.mo16672r()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Long.valueOf(abstractC6466dz.mo16672r()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c13717wT0.m35397b(abstractC6466dz.mo16672r());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c13717wT0.m35397b(abstractC6466dz.mo16672r());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: o */
    public final void m16715o(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12659px0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 2) {
                int mo16649A = abstractC6466dz.mo16649A();
                m16699y(mo16649A);
                int mo16660d = abstractC6466dz.mo16660d() + mo16649A;
                do {
                    list.add(Integer.valueOf(abstractC6466dz.mo16673t()));
                } while (abstractC6466dz.mo16660d() < mo16660d);
                return;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.m16644c();
            }
            do {
                list.add(Integer.valueOf(abstractC6466dz.mo16673t()));
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z = abstractC6466dz.mo16679z();
                }
            } while (mo16679z == this.f27424b);
            this.f27426d = mo16679z;
            return;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 2) {
            int mo16649A2 = abstractC6466dz.mo16649A();
            m16699y(mo16649A2);
            int mo16660d2 = abstractC6466dz.mo16660d() + mo16649A2;
            do {
                c12659px0.m33453b(abstractC6466dz.mo16673t());
            } while (abstractC6466dz.mo16660d() < mo16660d2);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.m16644c();
        }
        do {
            c12659px0.m33453b(abstractC6466dz.mo16673t());
            if (abstractC6466dz.mo16661e()) {
                return;
            } else {
                mo16679z2 = abstractC6466dz.mo16679z();
            }
        } while (mo16679z2 == this.f27424b);
        this.f27426d = mo16679z2;
    }

    /* renamed from: p */
    public final void m16716p(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C13717wT0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(abstractC6466dz.mo16674u()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16649A = abstractC6466dz.mo16649A();
            m16700z(mo16649A);
            int mo16660d = abstractC6466dz.mo16660d() + mo16649A;
            do {
                list.add(Long.valueOf(abstractC6466dz.mo16674u()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            return;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 1) {
            do {
                c13717wT0.m35397b(abstractC6466dz.mo16674u());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16649A2 = abstractC6466dz.mo16649A();
        m16700z(mo16649A2);
        int mo16660d2 = abstractC6466dz.mo16660d() + mo16649A2;
        do {
            c13717wT0.m35397b(abstractC6466dz.mo16674u());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
    }

    /* renamed from: q */
    public final void m16717q(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12659px0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC6466dz.mo16675v()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Integer.valueOf(abstractC6466dz.mo16675v()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c12659px0.m33453b(abstractC6466dz.mo16675v());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c12659px0.m33453b(abstractC6466dz.mo16675v());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: r */
    public final void m16718r(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C13717wT0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(abstractC6466dz.mo16676w()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Long.valueOf(abstractC6466dz.mo16676w()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c13717wT0.m35397b(abstractC6466dz.mo16676w());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c13717wT0.m35397b(abstractC6466dz.mo16676w());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: s */
    public final void m16719s(List list, boolean z) {
        String mo16677x;
        int mo16679z;
        int mo16679z2;
        if ((this.f27424b & 7) != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        boolean z2 = list instanceof KM0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (z2 && !z) {
            KM0 km0 = (KM0) list;
            do {
                km0.mo2566g0(m16705e());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        do {
            if (z) {
                m16723w(2);
                mo16677x = abstractC6466dz.mo16678y();
            } else {
                m16723w(2);
                mo16677x = abstractC6466dz.mo16677x();
            }
            list.add(mo16677x);
            if (abstractC6466dz.mo16661e()) {
                return;
            } else {
                mo16679z = abstractC6466dz.mo16679z();
            }
        } while (mo16679z == this.f27424b);
        this.f27426d = mo16679z;
    }

    /* renamed from: t */
    public final void m16720t(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C12659px0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(abstractC6466dz.mo16649A()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Integer.valueOf(abstractC6466dz.mo16649A()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c12659px0.m33453b(abstractC6466dz.mo16649A());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c12659px0.m33453b(abstractC6466dz.mo16649A());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: u */
    public final void m16721u(List list) {
        int mo16679z;
        int mo16679z2;
        boolean z = list instanceof C13717wT0;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (!z) {
            int i = this.f27424b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(abstractC6466dz.mo16650B()));
                    if (abstractC6466dz.mo16661e()) {
                        return;
                    } else {
                        mo16679z = abstractC6466dz.mo16679z();
                    }
                } while (mo16679z == this.f27424b);
                this.f27426d = mo16679z;
                return;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m16644c();
            }
            int mo16660d = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
            do {
                list.add(Long.valueOf(abstractC6466dz.mo16650B()));
            } while (abstractC6466dz.mo16660d() < mo16660d);
            m16722v(mo16660d);
            return;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i2 = this.f27424b & 7;
        if (i2 == 0) {
            do {
                c13717wT0.m35397b(abstractC6466dz.mo16650B());
                if (abstractC6466dz.mo16661e()) {
                    return;
                } else {
                    mo16679z2 = abstractC6466dz.mo16679z();
                }
            } while (mo16679z2 == this.f27424b);
            this.f27426d = mo16679z2;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        int mo16660d2 = abstractC6466dz.mo16660d() + abstractC6466dz.mo16649A();
        do {
            c13717wT0.m35397b(abstractC6466dz.mo16650B());
        } while (abstractC6466dz.mo16660d() < mo16660d2);
        m16722v(mo16660d2);
    }

    /* renamed from: v */
    public final void m16722v(int i) {
        if (this.f27423a.mo16660d() != i) {
            throw InvalidProtocolBufferException.m16648g();
        }
    }

    /* renamed from: w */
    public final void m16723w(int i) {
        if ((this.f27424b & 7) != i) {
            throw InvalidProtocolBufferException.m16644c();
        }
    }

    /* renamed from: x */
    public final boolean m16724x() {
        int i;
        AbstractC6466dz abstractC6466dz = this.f27423a;
        if (abstractC6466dz.mo16661e() || (i = this.f27424b) == this.f27425c) {
            return false;
        }
        return abstractC6466dz.mo16651C(i);
    }
}
