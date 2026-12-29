package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Bu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8749Bu1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f1389d;

    /* renamed from: e */
    public List f1390e;

    /* renamed from: f */
    public boolean f1391f;

    /* renamed from: g */
    public int f1392g;

    /* renamed from: h */
    public C8803Cu1 f1393h;

    /* renamed from: i */
    public int f1394i;

    /* renamed from: j */
    public int f1395j;

    /* renamed from: k */
    public int f1396k;

    /* renamed from: l */
    public int f1397l;

    /* renamed from: m */
    public int f1398m;

    /* renamed from: n */
    public C8803Cu1 f1399n;

    /* renamed from: o */
    public int f1400o;

    /* renamed from: p */
    public C8803Cu1 f1401p;

    /* renamed from: q */
    public int f1402q;

    /* renamed from: r */
    public int f1403r;

    /* renamed from: f */
    public static C8749Bu1 m922f() {
        C8749Bu1 c8749Bu1 = new C8749Bu1();
        c8749Bu1.f1390e = Collections.EMPTY_LIST;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c8749Bu1.f1393h = c8803Cu1;
        c8749Bu1.f1399n = c8803Cu1;
        c8749Bu1.f1401p = c8803Cu1;
        return c8749Bu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C8803Cu1 m923e = m923e();
        if (m923e.isInitialized()) {
            return m923e;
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
            tD0 r1 = p000.C8803Cu1.f2270u     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Cu1 r1 = new Cu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m924g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Cu1 r4 = (p000.C8803Cu1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m924g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8749Bu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m924g((C8803Cu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C8749Bu1 m922f = m922f();
        m922f.m924g(m923e());
        return m922f;
    }

    /* renamed from: e */
    public final C8803Cu1 m923e() {
        C8803Cu1 c8803Cu1 = new C8803Cu1(this);
        int i = this.f1389d;
        if ((i & 1) == 1) {
            this.f1390e = Collections.unmodifiableList(this.f1390e);
            this.f1389d &= -2;
        }
        c8803Cu1.f2273d = this.f1390e;
        int i2 = (i & 2) != 2 ? 0 : 1;
        c8803Cu1.f2274e = this.f1391f;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        c8803Cu1.f2275f = this.f1392g;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        c8803Cu1.f2276g = this.f1393h;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        c8803Cu1.f2277h = this.f1394i;
        if ((i & 32) == 32) {
            i2 |= 16;
        }
        c8803Cu1.f2278i = this.f1395j;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        c8803Cu1.f2279j = this.f1396k;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        c8803Cu1.f2280k = this.f1397l;
        if ((i & 256) == 256) {
            i2 |= 128;
        }
        c8803Cu1.f2281l = this.f1398m;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        c8803Cu1.f2282m = this.f1399n;
        if ((i & 1024) == 1024) {
            i2 |= 512;
        }
        c8803Cu1.f2283n = this.f1400o;
        if ((i & 2048) == 2048) {
            i2 |= 1024;
        }
        c8803Cu1.f2284o = this.f1401p;
        if ((i & 4096) == 4096) {
            i2 |= 2048;
        }
        c8803Cu1.f2285p = this.f1402q;
        if ((i & 8192) == 8192) {
            i2 |= 4096;
        }
        c8803Cu1.f2286q = this.f1403r;
        c8803Cu1.f2272c = i2;
        return c8803Cu1;
    }

    /* renamed from: g */
    public final C8749Bu1 m924g(C8803Cu1 c8803Cu1) {
        C8803Cu1 c8803Cu12;
        C8803Cu1 c8803Cu13;
        C8803Cu1 c8803Cu14;
        C8803Cu1 c8803Cu15 = C8803Cu1.f2269t;
        if (c8803Cu1 == c8803Cu15) {
            return this;
        }
        if (!c8803Cu1.f2273d.isEmpty()) {
            if (this.f1390e.isEmpty()) {
                this.f1390e = c8803Cu1.f2273d;
                this.f1389d &= -2;
            } else {
                if ((this.f1389d & 1) != 1) {
                    this.f1390e = new ArrayList(this.f1390e);
                    this.f1389d |= 1;
                }
                this.f1390e.addAll(c8803Cu1.f2273d);
            }
        }
        int i = c8803Cu1.f2272c;
        if ((i & 1) == 1) {
            boolean z = c8803Cu1.f2274e;
            this.f1389d |= 2;
            this.f1391f = z;
        }
        if ((i & 2) == 2) {
            int i2 = c8803Cu1.f2275f;
            this.f1389d |= 4;
            this.f1392g = i2;
        }
        if ((i & 4) == 4) {
            C8803Cu1 c8803Cu16 = c8803Cu1.f2276g;
            if ((this.f1389d & 8) != 8 || (c8803Cu14 = this.f1393h) == c8803Cu15) {
                this.f1393h = c8803Cu16;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu14);
                m1414p.m924g(c8803Cu16);
                this.f1393h = m1414p.m923e();
            }
            this.f1389d |= 8;
        }
        if ((c8803Cu1.f2272c & 8) == 8) {
            int i3 = c8803Cu1.f2277h;
            this.f1389d |= 16;
            this.f1394i = i3;
        }
        if (c8803Cu1.m1415n()) {
            int i4 = c8803Cu1.f2278i;
            this.f1389d |= 32;
            this.f1395j = i4;
        }
        int i5 = c8803Cu1.f2272c;
        if ((i5 & 32) == 32) {
            int i6 = c8803Cu1.f2279j;
            this.f1389d |= 64;
            this.f1396k = i6;
        }
        if ((i5 & 64) == 64) {
            int i7 = c8803Cu1.f2280k;
            this.f1389d |= 128;
            this.f1397l = i7;
        }
        if ((i5 & 128) == 128) {
            int i8 = c8803Cu1.f2281l;
            this.f1389d |= 256;
            this.f1398m = i8;
        }
        if ((i5 & 256) == 256) {
            C8803Cu1 c8803Cu17 = c8803Cu1.f2282m;
            if ((this.f1389d & 512) != 512 || (c8803Cu13 = this.f1399n) == c8803Cu15) {
                this.f1399n = c8803Cu17;
            } else {
                C8749Bu1 m1414p2 = C8803Cu1.m1414p(c8803Cu13);
                m1414p2.m924g(c8803Cu17);
                this.f1399n = m1414p2.m923e();
            }
            this.f1389d |= 512;
        }
        int i9 = c8803Cu1.f2272c;
        if ((i9 & 512) == 512) {
            int i10 = c8803Cu1.f2283n;
            this.f1389d |= 1024;
            this.f1400o = i10;
        }
        if ((i9 & 1024) == 1024) {
            C8803Cu1 c8803Cu18 = c8803Cu1.f2284o;
            if ((this.f1389d & 2048) != 2048 || (c8803Cu12 = this.f1401p) == c8803Cu15) {
                this.f1401p = c8803Cu18;
            } else {
                C8749Bu1 m1414p3 = C8803Cu1.m1414p(c8803Cu12);
                m1414p3.m924g(c8803Cu18);
                this.f1401p = m1414p3.m923e();
            }
            this.f1389d |= 2048;
        }
        int i11 = c8803Cu1.f2272c;
        if ((i11 & 2048) == 2048) {
            int i12 = c8803Cu1.f2285p;
            this.f1389d |= 4096;
            this.f1402q = i12;
        }
        if ((i11 & 4096) == 4096) {
            int i13 = c8803Cu1.f2286q;
            this.f1389d |= 8192;
            this.f1403r = i13;
        }
        m5020d(c8803Cu1);
        this.f6518a = this.f6518a.m35228b(c8803Cu1.f2271b);
        return this;
    }
}
