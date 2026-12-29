package p000;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: ru1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12977ru1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f56524d;

    /* renamed from: e */
    public int f56525e;

    /* renamed from: f */
    public int f56526f;

    /* renamed from: g */
    public int f56527g;

    /* renamed from: h */
    public C8803Cu1 f56528h;

    /* renamed from: i */
    public int f56529i;

    /* renamed from: j */
    public List f56530j;

    /* renamed from: k */
    public C8803Cu1 f56531k;

    /* renamed from: l */
    public int f56532l;

    /* renamed from: m */
    public List f56533m;

    /* renamed from: n */
    public List f56534n;

    /* renamed from: o */
    public List f56535o;

    /* renamed from: p */
    public C9235Ku1 f56536p;

    /* renamed from: q */
    public int f56537q;

    /* renamed from: r */
    public int f56538r;

    /* renamed from: s */
    public List f56539s;

    /* renamed from: t */
    public List f56540t;

    /* renamed from: u */
    public List f56541u;

    /* renamed from: v */
    public List f56542v;

    /* renamed from: w */
    public List f56543w;

    /* renamed from: x */
    public List f56544x;

    /* renamed from: y */
    public List f56545y;

    /* renamed from: z */
    public List f56546z;

    /* renamed from: f */
    public static C12977ru1 m33991f() {
        C12977ru1 c12977ru1 = new C12977ru1();
        c12977ru1.f56525e = 518;
        c12977ru1.f56526f = 2054;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c12977ru1.f56528h = c8803Cu1;
        List list = Collections.EMPTY_LIST;
        c12977ru1.f56530j = list;
        c12977ru1.f56531k = c8803Cu1;
        c12977ru1.f56533m = list;
        c12977ru1.f56534n = list;
        c12977ru1.f56535o = list;
        c12977ru1.f56536p = C9235Ku1.f8261n;
        c12977ru1.f56539s = list;
        c12977ru1.f56540t = list;
        c12977ru1.f56541u = list;
        c12977ru1.f56542v = list;
        c12977ru1.f56543w = list;
        c12977ru1.f56544x = list;
        c12977ru1.f56545y = list;
        c12977ru1.f56546z = list;
        return c12977ru1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C13140su1 m33992e = m33992e();
        if (m33992e.isInitialized()) {
            return m33992e;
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
            tD0 r1 = p000.C13140su1.f57332D     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            su1 r1 = new su1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m33993g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            su1 r4 = (p000.C13140su1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m33993g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12977ru1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m33993g((C13140su1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C12977ru1 m33991f = m33991f();
        m33991f.m33993g(m33992e());
        return m33991f;
    }

    /* renamed from: e */
    public final C13140su1 m33992e() {
        C13140su1 c13140su1 = new C13140su1(this);
        int i = this.f56524d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c13140su1.f57337d = this.f56525e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c13140su1.f57338e = this.f56526f;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c13140su1.f57339f = this.f56527g;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c13140su1.f57340g = this.f56528h;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c13140su1.f57341h = this.f56529i;
        if ((i & 32) == 32) {
            this.f56530j = Collections.unmodifiableList(this.f56530j);
            this.f56524d &= -33;
        }
        c13140su1.f57342i = this.f56530j;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        c13140su1.f57343j = this.f56531k;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        c13140su1.f57344k = this.f56532l;
        if ((this.f56524d & 256) == 256) {
            this.f56533m = Collections.unmodifiableList(this.f56533m);
            this.f56524d &= -257;
        }
        c13140su1.f57345l = this.f56533m;
        if ((this.f56524d & 512) == 512) {
            this.f56534n = Collections.unmodifiableList(this.f56534n);
            this.f56524d &= -513;
        }
        c13140su1.f57346m = this.f56534n;
        if ((this.f56524d & 1024) == 1024) {
            this.f56535o = Collections.unmodifiableList(this.f56535o);
            this.f56524d &= -1025;
        }
        c13140su1.f57348o = this.f56535o;
        if ((i & 2048) == 2048) {
            i2 |= 128;
        }
        c13140su1.f57349p = this.f56536p;
        if ((i & 4096) == 4096) {
            i2 |= 256;
        }
        c13140su1.f57350q = this.f56537q;
        if ((i & 8192) == 8192) {
            i2 |= 512;
        }
        c13140su1.f57351r = this.f56538r;
        if ((this.f56524d & 16384) == 16384) {
            this.f56539s = Collections.unmodifiableList(this.f56539s);
            this.f56524d &= -16385;
        }
        c13140su1.f57352s = this.f56539s;
        if ((this.f56524d & 32768) == 32768) {
            this.f56540t = Collections.unmodifiableList(this.f56540t);
            this.f56524d &= -32769;
        }
        c13140su1.f57353t = this.f56540t;
        if ((this.f56524d & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) == 65536) {
            this.f56541u = Collections.unmodifiableList(this.f56541u);
            this.f56524d &= -65537;
        }
        c13140su1.f57354u = this.f56541u;
        if ((this.f56524d & 131072) == 131072) {
            this.f56542v = Collections.unmodifiableList(this.f56542v);
            this.f56524d &= -131073;
        }
        c13140su1.f57355v = this.f56542v;
        if ((this.f56524d & 262144) == 262144) {
            this.f56543w = Collections.unmodifiableList(this.f56543w);
            this.f56524d &= -262145;
        }
        c13140su1.f57356w = this.f56543w;
        if ((this.f56524d & 524288) == 524288) {
            this.f56544x = Collections.unmodifiableList(this.f56544x);
            this.f56524d &= -524289;
        }
        c13140su1.f57357x = this.f56544x;
        if ((this.f56524d & 1048576) == 1048576) {
            this.f56545y = Collections.unmodifiableList(this.f56545y);
            this.f56524d &= -1048577;
        }
        c13140su1.f57358y = this.f56545y;
        if ((this.f56524d & 2097152) == 2097152) {
            this.f56546z = Collections.unmodifiableList(this.f56546z);
            this.f56524d &= -2097153;
        }
        c13140su1.f57359z = this.f56546z;
        c13140su1.f57336c = i2;
        return c13140su1;
    }

    /* renamed from: g */
    public final void m33993g(C13140su1 c13140su1) {
        C9235Ku1 c9235Ku1;
        C8803Cu1 c8803Cu1;
        C8803Cu1 c8803Cu12;
        if (c13140su1 == C13140su1.f57331C) {
            return;
        }
        int i = c13140su1.f57336c;
        if ((i & 1) == 1) {
            int i2 = c13140su1.f57337d;
            this.f56524d = 1 | this.f56524d;
            this.f56525e = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c13140su1.f57338e;
            this.f56524d = 2 | this.f56524d;
            this.f56526f = i3;
        }
        if ((i & 4) == 4) {
            int i4 = c13140su1.f57339f;
            this.f56524d = 4 | this.f56524d;
            this.f56527g = i4;
        }
        if ((i & 8) == 8) {
            C8803Cu1 c8803Cu13 = c13140su1.f57340g;
            if ((this.f56524d & 8) != 8 || (c8803Cu12 = this.f56528h) == C8803Cu1.f2269t) {
                this.f56528h = c8803Cu13;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu12);
                m1414p.m924g(c8803Cu13);
                this.f56528h = m1414p.m923e();
            }
            this.f56524d |= 8;
        }
        if ((c13140su1.f57336c & 16) == 16) {
            int i5 = c13140su1.f57341h;
            this.f56524d = 16 | this.f56524d;
            this.f56529i = i5;
        }
        if (!c13140su1.f57342i.isEmpty()) {
            if (this.f56530j.isEmpty()) {
                this.f56530j = c13140su1.f57342i;
                this.f56524d &= -33;
            } else {
                if ((this.f56524d & 32) != 32) {
                    this.f56530j = new ArrayList(this.f56530j);
                    this.f56524d |= 32;
                }
                this.f56530j.addAll(c13140su1.f57342i);
            }
        }
        if ((c13140su1.f57336c & 32) == 32) {
            C8803Cu1 c8803Cu14 = c13140su1.f57343j;
            if ((this.f56524d & 64) != 64 || (c8803Cu1 = this.f56531k) == C8803Cu1.f2269t) {
                this.f56531k = c8803Cu14;
            } else {
                C8749Bu1 m1414p2 = C8803Cu1.m1414p(c8803Cu1);
                m1414p2.m924g(c8803Cu14);
                this.f56531k = m1414p2.m923e();
            }
            this.f56524d |= 64;
        }
        if ((c13140su1.f57336c & 64) == 64) {
            int i6 = c13140su1.f57344k;
            this.f56524d |= 128;
            this.f56532l = i6;
        }
        if (!c13140su1.f57345l.isEmpty()) {
            if (this.f56533m.isEmpty()) {
                this.f56533m = c13140su1.f57345l;
                this.f56524d &= -257;
            } else {
                if ((this.f56524d & 256) != 256) {
                    this.f56533m = new ArrayList(this.f56533m);
                    this.f56524d |= 256;
                }
                this.f56533m.addAll(c13140su1.f57345l);
            }
        }
        if (!c13140su1.f57346m.isEmpty()) {
            if (this.f56534n.isEmpty()) {
                this.f56534n = c13140su1.f57346m;
                this.f56524d &= -513;
            } else {
                if ((this.f56524d & 512) != 512) {
                    this.f56534n = new ArrayList(this.f56534n);
                    this.f56524d |= 512;
                }
                this.f56534n.addAll(c13140su1.f57346m);
            }
        }
        if (!c13140su1.f57348o.isEmpty()) {
            if (this.f56535o.isEmpty()) {
                this.f56535o = c13140su1.f57348o;
                this.f56524d &= -1025;
            } else {
                if ((this.f56524d & 1024) != 1024) {
                    this.f56535o = new ArrayList(this.f56535o);
                    this.f56524d |= 1024;
                }
                this.f56535o.addAll(c13140su1.f57348o);
            }
        }
        if ((c13140su1.f57336c & 128) == 128) {
            C9235Ku1 c9235Ku12 = c13140su1.f57349p;
            if ((this.f56524d & 2048) != 2048 || (c9235Ku1 = this.f56536p) == C9235Ku1.f8261n) {
                this.f56536p = c9235Ku12;
            } else {
                C9181Ju1 m3927f = C9181Ju1.m3927f();
                m3927f.m3929g(c9235Ku1);
                m3927f.m3929g(c9235Ku12);
                this.f56536p = m3927f.m3928e();
            }
            this.f56524d |= 2048;
        }
        int i7 = c13140su1.f57336c;
        if ((i7 & 256) == 256) {
            int i8 = c13140su1.f57350q;
            this.f56524d |= 4096;
            this.f56537q = i8;
        }
        if ((i7 & 512) == 512) {
            int i9 = c13140su1.f57351r;
            this.f56524d |= 8192;
            this.f56538r = i9;
        }
        if (!c13140su1.f57352s.isEmpty()) {
            if (this.f56539s.isEmpty()) {
                this.f56539s = c13140su1.f57352s;
                this.f56524d &= -16385;
            } else {
                if ((this.f56524d & 16384) != 16384) {
                    this.f56539s = new ArrayList(this.f56539s);
                    this.f56524d |= 16384;
                }
                this.f56539s.addAll(c13140su1.f57352s);
            }
        }
        if (!c13140su1.f57353t.isEmpty()) {
            if (this.f56540t.isEmpty()) {
                this.f56540t = c13140su1.f57353t;
                this.f56524d &= -32769;
            } else {
                if ((this.f56524d & 32768) != 32768) {
                    this.f56540t = new ArrayList(this.f56540t);
                    this.f56524d |= 32768;
                }
                this.f56540t.addAll(c13140su1.f57353t);
            }
        }
        if (!c13140su1.f57354u.isEmpty()) {
            if (this.f56541u.isEmpty()) {
                this.f56541u = c13140su1.f57354u;
                this.f56524d &= -65537;
            } else {
                if ((this.f56524d & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != 65536) {
                    this.f56541u = new ArrayList(this.f56541u);
                    this.f56524d |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                this.f56541u.addAll(c13140su1.f57354u);
            }
        }
        if (!c13140su1.f57355v.isEmpty()) {
            if (this.f56542v.isEmpty()) {
                this.f56542v = c13140su1.f57355v;
                this.f56524d &= -131073;
            } else {
                if ((this.f56524d & 131072) != 131072) {
                    this.f56542v = new ArrayList(this.f56542v);
                    this.f56524d |= 131072;
                }
                this.f56542v.addAll(c13140su1.f57355v);
            }
        }
        if (!c13140su1.f57356w.isEmpty()) {
            if (this.f56543w.isEmpty()) {
                this.f56543w = c13140su1.f57356w;
                this.f56524d &= -262145;
            } else {
                if ((this.f56524d & 262144) != 262144) {
                    this.f56543w = new ArrayList(this.f56543w);
                    this.f56524d |= 262144;
                }
                this.f56543w.addAll(c13140su1.f57356w);
            }
        }
        if (!c13140su1.f57357x.isEmpty()) {
            if (this.f56544x.isEmpty()) {
                this.f56544x = c13140su1.f57357x;
                this.f56524d &= -524289;
            } else {
                if ((this.f56524d & 524288) != 524288) {
                    this.f56544x = new ArrayList(this.f56544x);
                    this.f56524d |= 524288;
                }
                this.f56544x.addAll(c13140su1.f57357x);
            }
        }
        if (!c13140su1.f57358y.isEmpty()) {
            if (this.f56545y.isEmpty()) {
                this.f56545y = c13140su1.f57358y;
                this.f56524d &= -1048577;
            } else {
                if ((this.f56524d & 1048576) != 1048576) {
                    this.f56545y = new ArrayList(this.f56545y);
                    this.f56524d |= 1048576;
                }
                this.f56545y.addAll(c13140su1.f57358y);
            }
        }
        if (!c13140su1.f57359z.isEmpty()) {
            if (this.f56546z.isEmpty()) {
                this.f56546z = c13140su1.f57359z;
                this.f56524d &= -2097153;
            } else {
                if ((this.f56524d & 2097152) != 2097152) {
                    this.f56546z = new ArrayList(this.f56546z);
                    this.f56524d |= 2097152;
                }
                this.f56546z.addAll(c13140su1.f57359z);
            }
        }
        m5020d(c13140su1);
        this.f6518a = this.f6518a.m35228b(c13140su1.f57335b);
    }
}
