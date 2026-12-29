package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Ju1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9181Ju1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f7501d;

    /* renamed from: e */
    public int f7502e;

    /* renamed from: f */
    public int f7503f;

    /* renamed from: g */
    public C8803Cu1 f7504g;

    /* renamed from: h */
    public int f7505h;

    /* renamed from: i */
    public C8803Cu1 f7506i;

    /* renamed from: j */
    public int f7507j;

    /* renamed from: k */
    public List f7508k;

    /* renamed from: l */
    public C9449Ot1 f7509l;

    /* renamed from: f */
    public static C9181Ju1 m3927f() {
        C9181Ju1 c9181Ju1 = new C9181Ju1();
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        c9181Ju1.f7504g = c8803Cu1;
        c9181Ju1.f7506i = c8803Cu1;
        c9181Ju1.f7508k = Collections.EMPTY_LIST;
        c9181Ju1.f7509l = C9449Ot1.f11193p;
        return c9181Ju1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C9235Ku1 m3928e = m3928e();
        if (m3928e.isInitialized()) {
            return m3928e;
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
            tD0 r1 = p000.C9235Ku1.f8262o     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Ku1 r1 = new Ku1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m3929g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Ku1 r4 = (p000.C9235Ku1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m3929g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9181Ju1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m3929g((C9235Ku1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C9181Ju1 m3927f = m3927f();
        m3927f.m3929g(m3928e());
        return m3927f;
    }

    /* renamed from: e */
    public final C9235Ku1 m3928e() {
        C9235Ku1 c9235Ku1 = new C9235Ku1(this);
        int i = this.f7501d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9235Ku1.f8265d = this.f7502e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c9235Ku1.f8266e = this.f7503f;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c9235Ku1.f8267f = this.f7504g;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c9235Ku1.f8268g = this.f7505h;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c9235Ku1.f8269h = this.f7506i;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        c9235Ku1.f8270i = this.f7507j;
        if ((i & 64) == 64) {
            this.f7508k = Collections.unmodifiableList(this.f7508k);
            this.f7501d &= -65;
        }
        c9235Ku1.f8271j = this.f7508k;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        c9235Ku1.f8272k = this.f7509l;
        c9235Ku1.f8264c = i2;
        return c9235Ku1;
    }

    /* renamed from: g */
    public final void m3929g(C9235Ku1 c9235Ku1) {
        C9449Ot1 c9449Ot1;
        C8803Cu1 c8803Cu1;
        C8803Cu1 c8803Cu12;
        if (c9235Ku1 == C9235Ku1.f8261n) {
            return;
        }
        int i = c9235Ku1.f8264c;
        if ((i & 1) == 1) {
            int i2 = c9235Ku1.f8265d;
            this.f7501d = 1 | this.f7501d;
            this.f7502e = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c9235Ku1.f8266e;
            this.f7501d = 2 | this.f7501d;
            this.f7503f = i3;
        }
        if ((i & 4) == 4) {
            C8803Cu1 c8803Cu13 = c9235Ku1.f8267f;
            if ((this.f7501d & 4) != 4 || (c8803Cu12 = this.f7504g) == C8803Cu1.f2269t) {
                this.f7504g = c8803Cu13;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu12);
                m1414p.m924g(c8803Cu13);
                this.f7504g = m1414p.m923e();
            }
            this.f7501d |= 4;
        }
        int i4 = c9235Ku1.f8264c;
        if ((i4 & 8) == 8) {
            int i5 = c9235Ku1.f8268g;
            this.f7501d = 8 | this.f7501d;
            this.f7505h = i5;
        }
        if ((i4 & 16) == 16) {
            C8803Cu1 c8803Cu14 = c9235Ku1.f8269h;
            if ((this.f7501d & 16) != 16 || (c8803Cu1 = this.f7506i) == C8803Cu1.f2269t) {
                this.f7506i = c8803Cu14;
            } else {
                C8749Bu1 m1414p2 = C8803Cu1.m1414p(c8803Cu1);
                m1414p2.m924g(c8803Cu14);
                this.f7506i = m1414p2.m923e();
            }
            this.f7501d |= 16;
        }
        if ((c9235Ku1.f8264c & 32) == 32) {
            int i6 = c9235Ku1.f8270i;
            this.f7501d = 32 | this.f7501d;
            this.f7507j = i6;
        }
        if (!c9235Ku1.f8271j.isEmpty()) {
            if (this.f7508k.isEmpty()) {
                this.f7508k = c9235Ku1.f8271j;
                this.f7501d &= -65;
            } else {
                if ((this.f7501d & 64) != 64) {
                    this.f7508k = new ArrayList(this.f7508k);
                    this.f7501d |= 64;
                }
                this.f7508k.addAll(c9235Ku1.f8271j);
            }
        }
        if ((c9235Ku1.f8264c & 64) == 64) {
            C9449Ot1 c9449Ot12 = c9235Ku1.f8272k;
            if ((this.f7501d & 128) != 128 || (c9449Ot1 = this.f7509l) == C9449Ot1.f11193p) {
                this.f7509l = c9449Ot12;
            } else {
                C9341Mt1 m5426h = C9449Ot1.m5426h(c9449Ot1);
                m5426h.m4837f(c9449Ot12);
                this.f7509l = m5426h.m4836d();
            }
            this.f7501d |= 128;
        }
        m5020d(c9235Ku1);
        this.f6518a = this.f6518a.m35228b(c9235Ku1.f8263b);
    }
}
