package p000;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: ju1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11670ju1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f50463d;

    /* renamed from: e */
    public int f50464e;

    /* renamed from: f */
    public int f50465f;

    /* renamed from: g */
    public int f50466g;

    /* renamed from: h */
    public C8803Cu1 f50467h;

    /* renamed from: i */
    public int f50468i;

    /* renamed from: j */
    public List f50469j;

    /* renamed from: k */
    public C8803Cu1 f50470k;

    /* renamed from: l */
    public int f50471l;

    /* renamed from: m */
    public List f50472m;

    /* renamed from: n */
    public List f50473n;

    /* renamed from: o */
    public List f50474o;

    /* renamed from: p */
    public List f50475p;

    /* renamed from: q */
    public C9127Iu1 f50476q;

    /* renamed from: r */
    public List f50477r;

    /* renamed from: s */
    public C10043Zt1 f50478s;

    /* renamed from: t */
    public List f50479t;

    /* renamed from: u */
    public List f50480u;

    /* renamed from: v */
    public List f50481v;

    /* renamed from: f */
    public static C11670ju1 m31815f() {
        C11670ju1 c11670ju1 = new C11670ju1();
        c11670ju1.f50464e = 6;
        c11670ju1.f50465f = 6;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c11670ju1.f50467h = c8803Cu1;
        List list = Collections.EMPTY_LIST;
        c11670ju1.f50469j = list;
        c11670ju1.f50470k = c8803Cu1;
        c11670ju1.f50472m = list;
        c11670ju1.f50473n = list;
        c11670ju1.f50474o = list;
        c11670ju1.f50475p = list;
        c11670ju1.f50476q = C9127Iu1.f6678g;
        c11670ju1.f50477r = list;
        c11670ju1.f50478s = C10043Zt1.f19664e;
        c11670ju1.f50479t = list;
        c11670ju1.f50480u = list;
        c11670ju1.f50481v = list;
        return c11670ju1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C11833ku1 m31816e = m31816e();
        if (m31816e.isInitialized()) {
            return m31816e;
        }
        throw new UninitializedMessageException();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r3, p000.X40 r4) {
        /*
            r2 = this;
            r0 = 0
            tD0 r1 = p000.C11833ku1.f51206z     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            ku1 r1 = new ku1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m31817g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            ku1 r4 = (p000.C11833ku1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m31817g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11670ju1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m31817g((C11833ku1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C11670ju1 m31815f = m31815f();
        m31815f.m31817g(m31816e());
        return m31815f;
    }

    /* renamed from: e */
    public final C11833ku1 m31816e() {
        C11833ku1 c11833ku1 = new C11833ku1(this);
        int i = this.f50463d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c11833ku1.f51209d = this.f50464e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c11833ku1.f51210e = this.f50465f;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c11833ku1.f51211f = this.f50466g;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c11833ku1.f51212g = this.f50467h;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c11833ku1.f51213h = this.f50468i;
        if ((i & 32) == 32) {
            this.f50469j = Collections.unmodifiableList(this.f50469j);
            this.f50463d &= -33;
        }
        c11833ku1.f51214i = this.f50469j;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        c11833ku1.f51215j = this.f50470k;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        c11833ku1.f51216k = this.f50471l;
        if ((this.f50463d & 256) == 256) {
            this.f50472m = Collections.unmodifiableList(this.f50472m);
            this.f50463d &= -257;
        }
        c11833ku1.f51217l = this.f50472m;
        if ((this.f50463d & 512) == 512) {
            this.f50473n = Collections.unmodifiableList(this.f50473n);
            this.f50463d &= -513;
        }
        c11833ku1.f51218m = this.f50473n;
        if ((this.f50463d & 1024) == 1024) {
            this.f50474o = Collections.unmodifiableList(this.f50474o);
            this.f50463d &= -1025;
        }
        c11833ku1.f51220o = this.f50474o;
        if ((this.f50463d & 2048) == 2048) {
            this.f50475p = Collections.unmodifiableList(this.f50475p);
            this.f50463d &= -2049;
        }
        c11833ku1.f51221p = this.f50475p;
        if ((i & 4096) == 4096) {
            i2 |= 128;
        }
        c11833ku1.f51222q = this.f50476q;
        if ((this.f50463d & 8192) == 8192) {
            this.f50477r = Collections.unmodifiableList(this.f50477r);
            this.f50463d &= -8193;
        }
        c11833ku1.f51223r = this.f50477r;
        if ((i & 16384) == 16384) {
            i2 |= 256;
        }
        c11833ku1.f51224s = this.f50478s;
        if ((this.f50463d & 32768) == 32768) {
            this.f50479t = Collections.unmodifiableList(this.f50479t);
            this.f50463d &= -32769;
        }
        c11833ku1.f51225t = this.f50479t;
        if ((this.f50463d & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) == 65536) {
            this.f50480u = Collections.unmodifiableList(this.f50480u);
            this.f50463d &= -65537;
        }
        c11833ku1.f51226u = this.f50480u;
        if ((this.f50463d & 131072) == 131072) {
            this.f50481v = Collections.unmodifiableList(this.f50481v);
            this.f50463d &= -131073;
        }
        c11833ku1.f51227v = this.f50481v;
        c11833ku1.f51208c = i2;
        return c11833ku1;
    }

    /* renamed from: g */
    public final void m31817g(C11833ku1 c11833ku1) {
        C10043Zt1 c10043Zt1;
        C9127Iu1 c9127Iu1;
        C8803Cu1 c8803Cu1;
        C8803Cu1 c8803Cu12;
        if (c11833ku1 == C11833ku1.f51205y) {
            return;
        }
        int i = c11833ku1.f51208c;
        if ((i & 1) == 1) {
            int i2 = c11833ku1.f51209d;
            this.f50463d = 1 | this.f50463d;
            this.f50464e = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c11833ku1.f51210e;
            this.f50463d = 2 | this.f50463d;
            this.f50465f = i3;
        }
        if ((i & 4) == 4) {
            int i4 = c11833ku1.f51211f;
            this.f50463d = 4 | this.f50463d;
            this.f50466g = i4;
        }
        if ((i & 8) == 8) {
            C8803Cu1 c8803Cu13 = c11833ku1.f51212g;
            if ((this.f50463d & 8) != 8 || (c8803Cu12 = this.f50467h) == C8803Cu1.f2269t) {
                this.f50467h = c8803Cu13;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu12);
                m1414p.m924g(c8803Cu13);
                this.f50467h = m1414p.m923e();
            }
            this.f50463d |= 8;
        }
        if ((c11833ku1.f51208c & 16) == 16) {
            int i5 = c11833ku1.f51213h;
            this.f50463d = 16 | this.f50463d;
            this.f50468i = i5;
        }
        if (!c11833ku1.f51214i.isEmpty()) {
            if (this.f50469j.isEmpty()) {
                this.f50469j = c11833ku1.f51214i;
                this.f50463d &= -33;
            } else {
                if ((this.f50463d & 32) != 32) {
                    this.f50469j = new ArrayList(this.f50469j);
                    this.f50463d |= 32;
                }
                this.f50469j.addAll(c11833ku1.f51214i);
            }
        }
        if ((c11833ku1.f51208c & 32) == 32) {
            C8803Cu1 c8803Cu14 = c11833ku1.f51215j;
            if ((this.f50463d & 64) != 64 || (c8803Cu1 = this.f50470k) == C8803Cu1.f2269t) {
                this.f50470k = c8803Cu14;
            } else {
                C8749Bu1 m1414p2 = C8803Cu1.m1414p(c8803Cu1);
                m1414p2.m924g(c8803Cu14);
                this.f50470k = m1414p2.m923e();
            }
            this.f50463d |= 64;
        }
        if ((c11833ku1.f51208c & 64) == 64) {
            int i6 = c11833ku1.f51216k;
            this.f50463d |= 128;
            this.f50471l = i6;
        }
        if (!c11833ku1.f51217l.isEmpty()) {
            if (this.f50472m.isEmpty()) {
                this.f50472m = c11833ku1.f51217l;
                this.f50463d &= -257;
            } else {
                if ((this.f50463d & 256) != 256) {
                    this.f50472m = new ArrayList(this.f50472m);
                    this.f50463d |= 256;
                }
                this.f50472m.addAll(c11833ku1.f51217l);
            }
        }
        if (!c11833ku1.f51218m.isEmpty()) {
            if (this.f50473n.isEmpty()) {
                this.f50473n = c11833ku1.f51218m;
                this.f50463d &= -513;
            } else {
                if ((this.f50463d & 512) != 512) {
                    this.f50473n = new ArrayList(this.f50473n);
                    this.f50463d |= 512;
                }
                this.f50473n.addAll(c11833ku1.f51218m);
            }
        }
        if (!c11833ku1.f51220o.isEmpty()) {
            if (this.f50474o.isEmpty()) {
                this.f50474o = c11833ku1.f51220o;
                this.f50463d &= -1025;
            } else {
                if ((this.f50463d & 1024) != 1024) {
                    this.f50474o = new ArrayList(this.f50474o);
                    this.f50463d |= 1024;
                }
                this.f50474o.addAll(c11833ku1.f51220o);
            }
        }
        if (!c11833ku1.f51221p.isEmpty()) {
            if (this.f50475p.isEmpty()) {
                this.f50475p = c11833ku1.f51221p;
                this.f50463d &= -2049;
            } else {
                if ((this.f50463d & 2048) != 2048) {
                    this.f50475p = new ArrayList(this.f50475p);
                    this.f50463d |= 2048;
                }
                this.f50475p.addAll(c11833ku1.f51221p);
            }
        }
        if ((c11833ku1.f51208c & 128) == 128) {
            C9127Iu1 c9127Iu12 = c11833ku1.f51222q;
            if ((this.f50463d & 4096) != 4096 || (c9127Iu1 = this.f50476q) == C9127Iu1.f6678g) {
                this.f50476q = c9127Iu12;
            } else {
                C9557Qt1 m3695g = C9127Iu1.m3695g(c9127Iu1);
                m3695g.m6111h(c9127Iu12);
                this.f50476q = m3695g.m6109e();
            }
            this.f50463d |= 4096;
        }
        if (!c11833ku1.f51223r.isEmpty()) {
            if (this.f50477r.isEmpty()) {
                this.f50477r = c11833ku1.f51223r;
                this.f50463d &= -8193;
            } else {
                if ((this.f50463d & 8192) != 8192) {
                    this.f50477r = new ArrayList(this.f50477r);
                    this.f50463d |= 8192;
                }
                this.f50477r.addAll(c11833ku1.f51223r);
            }
        }
        if ((c11833ku1.f51208c & 256) == 256) {
            C10043Zt1 c10043Zt12 = c11833ku1.f51224s;
            if ((this.f50463d & 16384) != 16384 || (c10043Zt1 = this.f50478s) == C10043Zt1.f19664e) {
                this.f50478s = c10043Zt12;
            } else {
                C9989Yt1 c9989Yt1 = new C9989Yt1(0);
                c9989Yt1.f18885d = Collections.EMPTY_LIST;
                c9989Yt1.m8714h(c10043Zt1);
                c9989Yt1.m8714h(c10043Zt12);
                this.f50478s = c9989Yt1.m8710d();
            }
            this.f50463d |= 16384;
        }
        if (!c11833ku1.f51225t.isEmpty()) {
            if (this.f50479t.isEmpty()) {
                this.f50479t = c11833ku1.f51225t;
                this.f50463d &= -32769;
            } else {
                if ((this.f50463d & 32768) != 32768) {
                    this.f50479t = new ArrayList(this.f50479t);
                    this.f50463d |= 32768;
                }
                this.f50479t.addAll(c11833ku1.f51225t);
            }
        }
        if (!c11833ku1.f51226u.isEmpty()) {
            if (this.f50480u.isEmpty()) {
                this.f50480u = c11833ku1.f51226u;
                this.f50463d &= -65537;
            } else {
                if ((this.f50463d & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != 65536) {
                    this.f50480u = new ArrayList(this.f50480u);
                    this.f50463d |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                this.f50480u.addAll(c11833ku1.f51226u);
            }
        }
        if (!c11833ku1.f51227v.isEmpty()) {
            if (this.f50481v.isEmpty()) {
                this.f50481v = c11833ku1.f51227v;
                this.f50463d &= -131073;
            } else {
                if ((this.f50463d & 131072) != 131072) {
                    this.f50481v = new ArrayList(this.f50481v);
                    this.f50463d |= 131072;
                }
                this.f50481v.addAll(c11833ku1.f51227v);
            }
        }
        m5020d(c11833ku1);
        this.f6518a = this.f6518a.m35228b(c11833ku1.f51207b);
    }
}
