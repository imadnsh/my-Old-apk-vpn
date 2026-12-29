package androidx.glance.appwidget.protobuf;

import java.nio.charset.Charset;
import java.util.List;
import p000.AbstractC12170my0;
import p000.AbstractC12203n90;
import p000.AbstractC12496ox0;
import p000.AbstractC13554vT0;
import p000.AbstractC6401cz;
import p000.AbstractC7839op;
import p000.AbstractC8028rV;
import p000.C7985qs;
import p000.InterfaceC12234nM1;
import p000.JM0;
import p000.V40;

/* renamed from: androidx.glance.appwidget.protobuf.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1837d {

    /* renamed from: a */
    public final AbstractC6401cz f21111a;

    /* renamed from: b */
    public int f21112b;

    /* renamed from: c */
    public int f21113c;

    /* renamed from: d */
    public int f21114d = 0;

    public C1837d(AbstractC6401cz abstractC6401cz) {
        Charset charset = AbstractC12170my0.f52843a;
        this.f21111a = abstractC6401cz;
        abstractC6401cz.f42959b = this;
    }

    /* renamed from: w */
    public static void m9929w(int i) {
        if ((i & 3) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    /* renamed from: x */
    public static void m9930x(int i) {
        if ((i & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    /* renamed from: a */
    public final int m9931a() {
        int i = this.f21114d;
        if (i != 0) {
            this.f21112b = i;
            this.f21114d = 0;
        } else {
            this.f21112b = this.f21111a.mo9642v();
        }
        int i2 = this.f21112b;
        if (i2 == 0 || i2 == this.f21113c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* renamed from: b */
    public final void m9932b(Object obj, InterfaceC12234nM1 interfaceC12234nM1, V40 v40) {
        int i = this.f21113c;
        this.f21113c = ((this.f21112b >>> 3) << 3) | 4;
        try {
            interfaceC12234nM1.mo9990g(obj, this, v40);
            if (this.f21112b == this.f21113c) {
            } else {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
        } finally {
            this.f21113c = i;
        }
    }

    /* renamed from: c */
    public final void m9933c(Object obj, InterfaceC12234nM1 interfaceC12234nM1, V40 v40) {
        AbstractC6401cz abstractC6401cz = this.f21111a;
        int mo9643w = abstractC6401cz.mo9643w();
        if (abstractC6401cz.f42958a >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int mo9626e = abstractC6401cz.mo9626e(mo9643w);
        abstractC6401cz.f42958a++;
        interfaceC12234nM1.mo9990g(obj, this, v40);
        abstractC6401cz.mo9622a(0);
        abstractC6401cz.f42958a--;
        abstractC6401cz.mo9625d(mo9626e);
    }

    /* renamed from: d */
    public final void m9934d(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC7839op;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9627f();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9627f();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Boolean.valueOf(abstractC6401cz.mo9627f()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Boolean.valueOf(abstractC6401cz.mo9627f()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: e */
    public final C7985qs m9935e() {
        m9952v(2);
        return this.f21111a.mo9916g();
    }

    /* renamed from: f */
    public final void m9936f(List list) {
        int mo9642v;
        if ((this.f21112b & 7) != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        do {
            list.add(m9935e());
            AbstractC6401cz abstractC6401cz = this.f21111a;
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f21112b);
        this.f21114d = mo9642v;
    }

    /* renamed from: g */
    public final void m9937g(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC8028rV;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 1) {
                abstractC6401cz.mo9629i();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            m9930x(abstractC6401cz.mo9643w());
            abstractC6401cz.mo9629i();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 1) {
            do {
                list.add(Double.valueOf(abstractC6401cz.mo9629i()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9643w = abstractC6401cz.mo9643w();
        m9930x(mo9643w);
        int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
        do {
            list.add(Double.valueOf(abstractC6401cz.mo9629i()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
    }

    /* renamed from: h */
    public final void m9938h(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12496ox0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9630j();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9630j();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(abstractC6401cz.mo9630j()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Integer.valueOf(abstractC6401cz.mo9630j()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: i */
    public final void m9939i(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12496ox0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 2) {
                m9929w(abstractC6401cz.mo9643w());
                abstractC6401cz.mo9631k();
                throw null;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9631k();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 2) {
            int mo9643w = abstractC6401cz.mo9643w();
            m9929w(mo9643w);
            int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
            do {
                list.add(Integer.valueOf(abstractC6401cz.mo9631k()));
            } while (abstractC6401cz.mo9623b() < mo9623b);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.m9905b();
        }
        do {
            list.add(Integer.valueOf(abstractC6401cz.mo9631k()));
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f21112b);
        this.f21114d = mo9642v;
    }

    /* renamed from: j */
    public final void m9940j(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC13554vT0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 1) {
                abstractC6401cz.mo9632l();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            m9930x(abstractC6401cz.mo9643w());
            abstractC6401cz.mo9632l();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 1) {
            do {
                list.add(Long.valueOf(abstractC6401cz.mo9632l()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9643w = abstractC6401cz.mo9643w();
        m9930x(mo9643w);
        int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
        do {
            list.add(Long.valueOf(abstractC6401cz.mo9632l()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
    }

    /* renamed from: k */
    public final void m9941k(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12203n90;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 2) {
                m9929w(abstractC6401cz.mo9643w());
                abstractC6401cz.mo9633m();
                throw null;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9633m();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 2) {
            int mo9643w = abstractC6401cz.mo9643w();
            m9929w(mo9643w);
            int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
            do {
                list.add(Float.valueOf(abstractC6401cz.mo9633m()));
            } while (abstractC6401cz.mo9623b() < mo9623b);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.m9905b();
        }
        do {
            list.add(Float.valueOf(abstractC6401cz.mo9633m()));
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f21112b);
        this.f21114d = mo9642v;
    }

    /* renamed from: l */
    public final void m9942l(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12496ox0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9634n();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9634n();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(abstractC6401cz.mo9634n()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Integer.valueOf(abstractC6401cz.mo9634n()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: m */
    public final void m9943m(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC13554vT0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9635o();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9635o();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Long.valueOf(abstractC6401cz.mo9635o()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Long.valueOf(abstractC6401cz.mo9635o()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: n */
    public final void m9944n(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12496ox0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 2) {
                m9929w(abstractC6401cz.mo9643w());
                abstractC6401cz.mo9636p();
                throw null;
            }
            if (i != 5) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9636p();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 2) {
            int mo9643w = abstractC6401cz.mo9643w();
            m9929w(mo9643w);
            int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
            do {
                list.add(Integer.valueOf(abstractC6401cz.mo9636p()));
            } while (abstractC6401cz.mo9623b() < mo9623b);
            return;
        }
        if (i2 != 5) {
            throw InvalidProtocolBufferException.m9905b();
        }
        do {
            list.add(Integer.valueOf(abstractC6401cz.mo9636p()));
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f21112b);
        this.f21114d = mo9642v;
    }

    /* renamed from: o */
    public final void m9945o(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC13554vT0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 1) {
                abstractC6401cz.mo9637q();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            m9930x(abstractC6401cz.mo9643w());
            abstractC6401cz.mo9637q();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 1) {
            do {
                list.add(Long.valueOf(abstractC6401cz.mo9637q()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9643w = abstractC6401cz.mo9643w();
        m9930x(mo9643w);
        int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
        do {
            list.add(Long.valueOf(abstractC6401cz.mo9637q()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
    }

    /* renamed from: p */
    public final void m9946p(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12496ox0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9638r();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9638r();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(abstractC6401cz.mo9638r()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Integer.valueOf(abstractC6401cz.mo9638r()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: q */
    public final void m9947q(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC13554vT0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9639s();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9639s();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Long.valueOf(abstractC6401cz.mo9639s()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Long.valueOf(abstractC6401cz.mo9639s()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: r */
    public final void m9948r(List list, boolean z) {
        String mo9640t;
        int mo9642v;
        int mo9642v2;
        if ((this.f21112b & 7) != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        boolean z2 = list instanceof JM0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z2 && !z) {
            JM0 jm0 = (JM0) list;
            do {
                jm0.mo3530I(m9935e());
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v2 = abstractC6401cz.mo9642v();
                }
            } while (mo9642v2 == this.f21112b);
            this.f21114d = mo9642v2;
            return;
        }
        do {
            if (z) {
                m9952v(2);
                mo9640t = abstractC6401cz.mo9641u();
            } else {
                m9952v(2);
                mo9640t = abstractC6401cz.mo9640t();
            }
            list.add(mo9640t);
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f21112b);
        this.f21114d = mo9642v;
    }

    /* renamed from: s */
    public final void m9949s(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC12496ox0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9643w();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9643w();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(abstractC6401cz.mo9643w()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Integer.valueOf(abstractC6401cz.mo9643w()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: t */
    public final void m9950t(List list) {
        int mo9642v;
        boolean z = list instanceof AbstractC13554vT0;
        AbstractC6401cz abstractC6401cz = this.f21111a;
        if (z) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i = this.f21112b & 7;
            if (i == 0) {
                abstractC6401cz.mo9644x();
                throw null;
            }
            if (i != 2) {
                throw InvalidProtocolBufferException.m9905b();
            }
            abstractC6401cz.mo9643w();
            abstractC6401cz.mo9644x();
            throw null;
        }
        int i2 = this.f21112b & 7;
        if (i2 == 0) {
            do {
                list.add(Long.valueOf(abstractC6401cz.mo9644x()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f21112b);
            this.f21114d = mo9642v;
            return;
        }
        if (i2 != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            list.add(Long.valueOf(abstractC6401cz.mo9644x()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9951u(mo9623b);
    }

    /* renamed from: u */
    public final void m9951u(int i) {
        if (this.f21111a.mo9623b() != i) {
            throw InvalidProtocolBufferException.m9908e();
        }
    }

    /* renamed from: v */
    public final void m9952v(int i) {
        if ((this.f21112b & 7) != i) {
            throw InvalidProtocolBufferException.m9905b();
        }
    }
}
