package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Du1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8857Du1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f2989d;

    /* renamed from: e */
    public int f2990e;

    /* renamed from: f */
    public int f2991f;

    /* renamed from: g */
    public List f2992g;

    /* renamed from: h */
    public C8803Cu1 f2993h;

    /* renamed from: i */
    public int f2994i;

    /* renamed from: j */
    public C8803Cu1 f2995j;

    /* renamed from: k */
    public int f2996k;

    /* renamed from: l */
    public List f2997l;

    /* renamed from: m */
    public List f2998m;

    /* renamed from: n */
    public List f2999n;

    /* renamed from: f */
    public static C8857Du1 m1669f() {
        C8857Du1 c8857Du1 = new C8857Du1();
        c8857Du1.f2990e = 6;
        List list = Collections.EMPTY_LIST;
        c8857Du1.f2992g = list;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c8857Du1.f2993h = c8803Cu1;
        c8857Du1.f2995j = c8803Cu1;
        c8857Du1.f2997l = list;
        c8857Du1.f2998m = list;
        c8857Du1.f2999n = list;
        return c8857Du1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C8911Eu1 m1670e = m1670e();
        if (m1670e.isInitialized()) {
            return m1670e;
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
            tD0 r1 = p000.C8911Eu1.f3797q     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Eu1 r1 = new Eu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m1671g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Eu1 r4 = (p000.C8911Eu1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m1671g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8857Du1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m1671g((C8911Eu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C8857Du1 m1669f = m1669f();
        m1669f.m1671g(m1670e());
        return m1669f;
    }

    /* renamed from: e */
    public final C8911Eu1 m1670e() {
        C8911Eu1 c8911Eu1 = new C8911Eu1(this);
        int i = this.f2989d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c8911Eu1.f3800d = this.f2990e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c8911Eu1.f3801e = this.f2991f;
        if ((i & 4) == 4) {
            this.f2992g = Collections.unmodifiableList(this.f2992g);
            this.f2989d &= -5;
        }
        c8911Eu1.f3802f = this.f2992g;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        c8911Eu1.f3803g = this.f2993h;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        c8911Eu1.f3804h = this.f2994i;
        if ((i & 32) == 32) {
            i2 |= 16;
        }
        c8911Eu1.f3805i = this.f2995j;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        c8911Eu1.f3806j = this.f2996k;
        if ((this.f2989d & 128) == 128) {
            this.f2997l = Collections.unmodifiableList(this.f2997l);
            this.f2989d &= -129;
        }
        c8911Eu1.f3807k = this.f2997l;
        if ((this.f2989d & 256) == 256) {
            this.f2998m = Collections.unmodifiableList(this.f2998m);
            this.f2989d &= -257;
        }
        c8911Eu1.f3808l = this.f2998m;
        if ((this.f2989d & 512) == 512) {
            this.f2999n = Collections.unmodifiableList(this.f2999n);
            this.f2989d &= -513;
        }
        c8911Eu1.f3809m = this.f2999n;
        c8911Eu1.f3799c = i2;
        return c8911Eu1;
    }

    /* renamed from: g */
    public final void m1671g(C8911Eu1 c8911Eu1) {
        C8803Cu1 c8803Cu1;
        C8803Cu1 c8803Cu12;
        if (c8911Eu1 == C8911Eu1.f3796p) {
            return;
        }
        int i = c8911Eu1.f3799c;
        if ((i & 1) == 1) {
            int i2 = c8911Eu1.f3800d;
            this.f2989d = 1 | this.f2989d;
            this.f2990e = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c8911Eu1.f3801e;
            this.f2989d = 2 | this.f2989d;
            this.f2991f = i3;
        }
        if (!c8911Eu1.f3802f.isEmpty()) {
            if (this.f2992g.isEmpty()) {
                this.f2992g = c8911Eu1.f3802f;
                this.f2989d &= -5;
            } else {
                if ((this.f2989d & 4) != 4) {
                    this.f2992g = new ArrayList(this.f2992g);
                    this.f2989d |= 4;
                }
                this.f2992g.addAll(c8911Eu1.f3802f);
            }
        }
        if ((c8911Eu1.f3799c & 4) == 4) {
            C8803Cu1 c8803Cu13 = c8911Eu1.f3803g;
            if ((this.f2989d & 8) != 8 || (c8803Cu12 = this.f2993h) == C8803Cu1.f2269t) {
                this.f2993h = c8803Cu13;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu12);
                m1414p.m924g(c8803Cu13);
                this.f2993h = m1414p.m923e();
            }
            this.f2989d |= 8;
        }
        int i4 = c8911Eu1.f3799c;
        if ((i4 & 8) == 8) {
            int i5 = c8911Eu1.f3804h;
            this.f2989d |= 16;
            this.f2994i = i5;
        }
        if ((i4 & 16) == 16) {
            C8803Cu1 c8803Cu14 = c8911Eu1.f3805i;
            if ((this.f2989d & 32) != 32 || (c8803Cu1 = this.f2995j) == C8803Cu1.f2269t) {
                this.f2995j = c8803Cu14;
            } else {
                C8749Bu1 m1414p2 = C8803Cu1.m1414p(c8803Cu1);
                m1414p2.m924g(c8803Cu14);
                this.f2995j = m1414p2.m923e();
            }
            this.f2989d |= 32;
        }
        if ((c8911Eu1.f3799c & 32) == 32) {
            int i6 = c8911Eu1.f3806j;
            this.f2989d |= 64;
            this.f2996k = i6;
        }
        if (!c8911Eu1.f3807k.isEmpty()) {
            if (this.f2997l.isEmpty()) {
                this.f2997l = c8911Eu1.f3807k;
                this.f2989d &= -129;
            } else {
                if ((this.f2989d & 128) != 128) {
                    this.f2997l = new ArrayList(this.f2997l);
                    this.f2989d |= 128;
                }
                this.f2997l.addAll(c8911Eu1.f3807k);
            }
        }
        if (!c8911Eu1.f3808l.isEmpty()) {
            if (this.f2998m.isEmpty()) {
                this.f2998m = c8911Eu1.f3808l;
                this.f2989d &= -257;
            } else {
                if ((this.f2989d & 256) != 256) {
                    this.f2998m = new ArrayList(this.f2998m);
                    this.f2989d |= 256;
                }
                this.f2998m.addAll(c8911Eu1.f3808l);
            }
        }
        if (!c8911Eu1.f3809m.isEmpty()) {
            if (this.f2999n.isEmpty()) {
                this.f2999n = c8911Eu1.f3809m;
                this.f2989d &= -513;
            } else {
                if ((this.f2989d & 512) != 512) {
                    this.f2999n = new ArrayList(this.f2999n);
                    this.f2989d |= 512;
                }
                this.f2999n.addAll(c8911Eu1.f3809m);
            }
        }
        m5020d(c8911Eu1);
        this.f6518a = this.f6518a.m35228b(c8911Eu1.f3798b);
    }
}
