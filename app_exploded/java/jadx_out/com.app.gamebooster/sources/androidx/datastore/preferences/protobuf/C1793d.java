package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import p000.AbstractC12662py0;
import p000.AbstractC6401cz;
import p000.C10045Zu1;
import p000.C8129ss;
import p000.Cu2;
import p000.InterfaceC12007ly0;
import p000.InterfaceC12563pM1;
import p000.Y40;

/* renamed from: androidx.datastore.preferences.protobuf.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1793d {

    /* renamed from: a */
    public final AbstractC6401cz f20899a;

    /* renamed from: b */
    public int f20900b;

    /* renamed from: c */
    public int f20901c;

    /* renamed from: d */
    public int f20902d = 0;

    public C1793d(AbstractC6401cz abstractC6401cz) {
        Charset charset = AbstractC12662py0.f55237a;
        this.f20899a = abstractC6401cz;
        abstractC6401cz.f42959b = this;
    }

    /* renamed from: y */
    public static void m9658y(int i) {
        if ((i & 3) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    /* renamed from: z */
    public static void m9659z(int i) {
        if ((i & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    /* renamed from: a */
    public final int m9660a() {
        int i = this.f20902d;
        if (i != 0) {
            this.f20900b = i;
            this.f20902d = 0;
        } else {
            this.f20900b = this.f20899a.mo9642v();
        }
        int i2 = this.f20900b;
        if (i2 == 0 || i2 == this.f20901c) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    /* renamed from: b */
    public final void m9661b(Object obj, InterfaceC12563pM1 interfaceC12563pM1, Y40 y40) {
        int i = this.f20901c;
        this.f20901c = ((this.f20900b >>> 3) << 3) | 4;
        try {
            interfaceC12563pM1.mo9718e(obj, this, y40);
            if (this.f20900b == this.f20901c) {
            } else {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
        } finally {
            this.f20901c = i;
        }
    }

    /* renamed from: c */
    public final void m9662c(Object obj, InterfaceC12563pM1 interfaceC12563pM1, Y40 y40) {
        AbstractC6401cz abstractC6401cz = this.f20899a;
        int mo9643w = abstractC6401cz.mo9643w();
        if (abstractC6401cz.f42958a >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int mo9626e = abstractC6401cz.mo9626e(mo9643w);
        abstractC6401cz.f42958a++;
        interfaceC12563pM1.mo9718e(obj, this, y40);
        abstractC6401cz.mo9622a(0);
        abstractC6401cz.f42958a--;
        abstractC6401cz.mo9625d(mo9626e);
    }

    /* renamed from: d */
    public final void m9663d(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Boolean.valueOf(abstractC6401cz.mo9627f()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Boolean.valueOf(abstractC6401cz.mo9627f()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: e */
    public final C8129ss m9664e() {
        m9682w(2);
        return this.f20899a.mo9628h();
    }

    /* renamed from: f */
    public final void m9665f(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        if ((this.f20900b & 7) != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            interfaceC12007ly0.add(m9664e());
            AbstractC6401cz abstractC6401cz = this.f20899a;
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f20900b);
        this.f20902d = mo9642v;
    }

    /* renamed from: g */
    public final void m9666g(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 1) {
            do {
                interfaceC12007ly0.add(Double.valueOf(abstractC6401cz.mo9629i()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9643w = abstractC6401cz.mo9643w();
        m9659z(mo9643w);
        int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
        do {
            interfaceC12007ly0.add(Double.valueOf(abstractC6401cz.mo9629i()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
    }

    /* renamed from: h */
    public final void m9667h(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9630j()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9630j()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: i */
    public final Object m9668i(Cu2 cu2, Class cls, Y40 y40) {
        int ordinal = cu2.ordinal();
        AbstractC6401cz abstractC6401cz = this.f20899a;
        switch (ordinal) {
            case 0:
                m9682w(1);
                return Double.valueOf(abstractC6401cz.mo9629i());
            case 1:
                m9682w(5);
                return Float.valueOf(abstractC6401cz.mo9633m());
            case 2:
                m9682w(0);
                return Long.valueOf(abstractC6401cz.mo9635o());
            case 3:
                m9682w(0);
                return Long.valueOf(abstractC6401cz.mo9644x());
            case 4:
                m9682w(0);
                return Integer.valueOf(abstractC6401cz.mo9634n());
            case 5:
                m9682w(1);
                return Long.valueOf(abstractC6401cz.mo9632l());
            case 6:
                m9682w(5);
                return Integer.valueOf(abstractC6401cz.mo9631k());
            case 7:
                m9682w(0);
                return Boolean.valueOf(abstractC6401cz.mo9627f());
            case 8:
                m9682w(2);
                return abstractC6401cz.mo9641u();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m9682w(2);
                InterfaceC12563pM1 m9091a = C10045Zu1.f19683c.m9091a(cls);
                AbstractC1794e mo9714a = m9091a.mo9714a();
                m9662c(mo9714a, m9091a, y40);
                m9091a.mo9716c(mo9714a);
                return mo9714a;
            case 11:
                return m9664e();
            case 12:
                m9682w(0);
                return Integer.valueOf(abstractC6401cz.mo9643w());
            case 13:
                m9682w(0);
                return Integer.valueOf(abstractC6401cz.mo9630j());
            case 14:
                m9682w(5);
                return Integer.valueOf(abstractC6401cz.mo9636p());
            case 15:
                m9682w(1);
                return Long.valueOf(abstractC6401cz.mo9637q());
            case 16:
                m9682w(0);
                return Integer.valueOf(abstractC6401cz.mo9638r());
            case 17:
                m9682w(0);
                return Long.valueOf(abstractC6401cz.mo9639s());
        }
    }

    /* renamed from: j */
    public final void m9669j(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 2) {
            int mo9643w = abstractC6401cz.mo9643w();
            m9658y(mo9643w);
            int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
            do {
                interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9631k()));
            } while (abstractC6401cz.mo9623b() < mo9623b);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9631k()));
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f20900b);
        this.f20902d = mo9642v;
    }

    /* renamed from: k */
    public final void m9670k(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 1) {
            do {
                interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9632l()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9643w = abstractC6401cz.mo9643w();
        m9659z(mo9643w);
        int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
        do {
            interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9632l()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
    }

    /* renamed from: l */
    public final void m9671l(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 2) {
            int mo9643w = abstractC6401cz.mo9643w();
            m9658y(mo9643w);
            int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
            do {
                interfaceC12007ly0.add(Float.valueOf(abstractC6401cz.mo9633m()));
            } while (abstractC6401cz.mo9623b() < mo9623b);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            interfaceC12007ly0.add(Float.valueOf(abstractC6401cz.mo9633m()));
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f20900b);
        this.f20902d = mo9642v;
    }

    /* renamed from: m */
    public final void m9672m(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9634n()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9634n()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: n */
    public final void m9673n(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9635o()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9635o()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: o */
    public final void m9674o(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 2) {
            int mo9643w = abstractC6401cz.mo9643w();
            m9658y(mo9643w);
            int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
            do {
                interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9636p()));
            } while (abstractC6401cz.mo9623b() < mo9623b);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9636p()));
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f20900b);
        this.f20902d = mo9642v;
    }

    /* renamed from: p */
    public final void m9675p(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 1) {
            do {
                interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9637q()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9643w = abstractC6401cz.mo9643w();
        m9659z(mo9643w);
        int mo9623b = abstractC6401cz.mo9623b() + mo9643w;
        do {
            interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9637q()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
    }

    /* renamed from: q */
    public final void m9676q(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9638r()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9638r()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: r */
    public final void m9677r(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9639s()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9639s()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: s */
    public final void m9678s(InterfaceC12007ly0 interfaceC12007ly0, boolean z) {
        String mo9640t;
        int mo9642v;
        if ((this.f20900b & 7) != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            AbstractC6401cz abstractC6401cz = this.f20899a;
            if (z) {
                m9682w(2);
                mo9640t = abstractC6401cz.mo9641u();
            } else {
                m9682w(2);
                mo9640t = abstractC6401cz.mo9640t();
            }
            interfaceC12007ly0.add(mo9640t);
            if (abstractC6401cz.mo9624c()) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == this.f20900b);
        this.f20902d = mo9642v;
    }

    /* renamed from: t */
    public final void m9679t(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9643w()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Integer.valueOf(abstractC6401cz.mo9643w()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: u */
    public final void m9680u(InterfaceC12007ly0 interfaceC12007ly0) {
        int mo9642v;
        int i = this.f20900b & 7;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (i == 0) {
            do {
                interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9644x()));
                if (abstractC6401cz.mo9624c()) {
                    return;
                } else {
                    mo9642v = abstractC6401cz.mo9642v();
                }
            } while (mo9642v == this.f20900b);
            this.f20902d = mo9642v;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        int mo9623b = abstractC6401cz.mo9623b() + abstractC6401cz.mo9643w();
        do {
            interfaceC12007ly0.add(Long.valueOf(abstractC6401cz.mo9644x()));
        } while (abstractC6401cz.mo9623b() < mo9623b);
        m9681v(mo9623b);
    }

    /* renamed from: v */
    public final void m9681v(int i) {
        if (this.f20899a.mo9623b() != i) {
            throw InvalidProtocolBufferException.m9612e();
        }
    }

    /* renamed from: w */
    public final void m9682w(int i) {
        if ((this.f20900b & 7) != i) {
            throw InvalidProtocolBufferException.m9609b();
        }
    }

    /* renamed from: x */
    public final boolean m9683x() {
        int i;
        AbstractC6401cz abstractC6401cz = this.f20899a;
        if (abstractC6401cz.mo9624c() || (i = this.f20900b) == this.f20901c) {
            return false;
        }
        return abstractC6401cz.mo9645y(i);
    }
}
