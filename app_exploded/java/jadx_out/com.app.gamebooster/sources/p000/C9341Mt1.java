package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Mt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9341Mt1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f9721b;

    /* renamed from: c */
    public EnumC9395Nt1 f9722c;

    /* renamed from: d */
    public long f9723d;

    /* renamed from: e */
    public float f9724e;

    /* renamed from: f */
    public double f9725f;

    /* renamed from: g */
    public int f9726g;

    /* renamed from: h */
    public int f9727h;

    /* renamed from: i */
    public int f9728i;

    /* renamed from: j */
    public C9611Rt1 f9729j;

    /* renamed from: k */
    public List f9730k;

    /* renamed from: l */
    public int f9731l;

    /* renamed from: m */
    public int f9732m;

    /* renamed from: e */
    public static C9341Mt1 m4835e() {
        C9341Mt1 c9341Mt1 = new C9341Mt1();
        c9341Mt1.f9722c = EnumC9395Nt1.BYTE;
        c9341Mt1.f9729j = C9611Rt1.f13425g;
        c9341Mt1.f9730k = Collections.EMPTY_LIST;
        return c9341Mt1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C9449Ot1 m4836d = m4836d();
        if (m4836d.isInitialized()) {
            return m4836d;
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
            tD0 r1 = p000.C9449Ot1.f11194q     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Ot1 r1 = new Ot1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m4837f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Ot1 r4 = (p000.C9449Ot1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m4837f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9341Mt1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m4837f((C9449Ot1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C9341Mt1 m4835e = m4835e();
        m4835e.m4837f(m4836d());
        return m4835e;
    }

    /* renamed from: d */
    public final C9449Ot1 m4836d() {
        C9449Ot1 c9449Ot1 = new C9449Ot1(this);
        int i = this.f9721b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9449Ot1.f11197c = this.f9722c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c9449Ot1.f11198d = this.f9723d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c9449Ot1.f11199e = this.f9724e;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c9449Ot1.f11200f = this.f9725f;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c9449Ot1.f11201g = this.f9726g;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        c9449Ot1.f11202h = this.f9727h;
        if ((i & 64) == 64) {
            i2 |= 64;
        }
        c9449Ot1.f11203i = this.f9728i;
        if ((i & 128) == 128) {
            i2 |= 128;
        }
        c9449Ot1.f11204j = this.f9729j;
        if ((i & 256) == 256) {
            this.f9730k = Collections.unmodifiableList(this.f9730k);
            this.f9721b &= -257;
        }
        c9449Ot1.f11205k = this.f9730k;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        c9449Ot1.f11206l = this.f9731l;
        if ((i & 1024) == 1024) {
            i2 |= 512;
        }
        c9449Ot1.f11207m = this.f9732m;
        c9449Ot1.f11196b = i2;
        return c9449Ot1;
    }

    /* renamed from: f */
    public final void m4837f(C9449Ot1 c9449Ot1) {
        C9611Rt1 c9611Rt1;
        if (c9449Ot1 == C9449Ot1.f11193p) {
            return;
        }
        if ((c9449Ot1.f11196b & 1) == 1) {
            EnumC9395Nt1 enumC9395Nt1 = c9449Ot1.f11197c;
            enumC9395Nt1.getClass();
            this.f9721b = 1 | this.f9721b;
            this.f9722c = enumC9395Nt1;
        }
        int i = c9449Ot1.f11196b;
        if ((i & 2) == 2) {
            long j = c9449Ot1.f11198d;
            this.f9721b |= 2;
            this.f9723d = j;
        }
        if ((i & 4) == 4) {
            float f = c9449Ot1.f11199e;
            this.f9721b = 4 | this.f9721b;
            this.f9724e = f;
        }
        if ((i & 8) == 8) {
            double d = c9449Ot1.f11200f;
            this.f9721b |= 8;
            this.f9725f = d;
        }
        if ((i & 16) == 16) {
            int i2 = c9449Ot1.f11201g;
            this.f9721b = 16 | this.f9721b;
            this.f9726g = i2;
        }
        if ((i & 32) == 32) {
            int i3 = c9449Ot1.f11202h;
            this.f9721b = 32 | this.f9721b;
            this.f9727h = i3;
        }
        if ((i & 64) == 64) {
            int i4 = c9449Ot1.f11203i;
            this.f9721b = 64 | this.f9721b;
            this.f9728i = i4;
        }
        if ((i & 128) == 128) {
            C9611Rt1 c9611Rt12 = c9449Ot1.f11204j;
            if ((this.f9721b & 128) != 128 || (c9611Rt1 = this.f9729j) == C9611Rt1.f13425g) {
                this.f9729j = c9611Rt12;
            } else {
                C9557Qt1 c9557Qt1 = new C9557Qt1(0);
                c9557Qt1.f12761d = Collections.EMPTY_LIST;
                c9557Qt1.m6110g(c9611Rt1);
                c9557Qt1.m6110g(c9611Rt12);
                this.f9729j = c9557Qt1.m6108d();
            }
            this.f9721b |= 128;
        }
        if (!c9449Ot1.f11205k.isEmpty()) {
            if (this.f9730k.isEmpty()) {
                this.f9730k = c9449Ot1.f11205k;
                this.f9721b &= -257;
            } else {
                if ((this.f9721b & 256) != 256) {
                    this.f9730k = new ArrayList(this.f9730k);
                    this.f9721b |= 256;
                }
                this.f9730k.addAll(c9449Ot1.f11205k);
            }
        }
        int i5 = c9449Ot1.f11196b;
        if ((i5 & 256) == 256) {
            int i6 = c9449Ot1.f11206l;
            this.f9721b |= 512;
            this.f9731l = i6;
        }
        if ((i5 & 512) == 512) {
            int i7 = c9449Ot1.f11207m;
            this.f9721b |= 1024;
            this.f9732m = i7;
        }
        this.f6518a = this.f6518a.m35228b(c9449Ot1.f11195a);
    }
}
