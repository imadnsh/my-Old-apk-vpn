package p000;

import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Lt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9287Lt1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public final /* synthetic */ int f8999b;

    /* renamed from: c */
    public int f9000c;

    /* renamed from: d */
    public int f9001d;

    /* renamed from: e */
    public Object f9002e;

    public /* synthetic */ C9287Lt1(int i) {
        this.f8999b = i;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        switch (this.f8999b) {
            case 0:
                C9503Pt1 m4566d = m4566d();
                if (m4566d.isInitialized()) {
                    return m4566d;
                }
                throw new UninitializedMessageException();
            default:
                C9827Vt1 m4567e = m4567e();
                if (m4567e.isInitialized()) {
                    return m4567e;
                }
                throw new UninitializedMessageException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r3, p000.X40 r4) {
        /*
            r2 = this;
            int r0 = r2.f8999b
            switch(r0) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            r4 = 0
            tD0 r0 = p000.C9827Vt1.f16556h     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            Vt1 r0 = new Vt1     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r2.m4569g(r0)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            D1 r0 = r3.f51159a     // Catch: java.lang.Throwable -> L14
            Vt1 r0 = (p000.C9827Vt1) r0     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r4 = r0
        L1e:
            if (r4 == 0) goto L23
            r2.m4569g(r4)
        L23:
            throw r3
        L24:
            r0 = 0
            tD0 r1 = p000.C9503Pt1.f11992h     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r1.getClass()     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            Pt1 r1 = new Pt1     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r2.m4568f(r1)
            return r2
        L33:
            r3 = move-exception
            goto L3d
        L35:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> L33
            Pt1 r4 = (p000.C9503Pt1) r4     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            r0 = r4
        L3d:
            if (r0 == 0) goto L42
            r2.m4568f(r0)
        L42:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9287Lt1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        switch (this.f8999b) {
            case 0:
                m4568f((C9503Pt1) abstractC9744Uf0);
                break;
            default:
                m4569g((C9827Vt1) abstractC9744Uf0);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f8999b) {
            case 0:
                C9287Lt1 c9287Lt1 = new C9287Lt1(0);
                c9287Lt1.f9002e = C9449Ot1.f11193p;
                c9287Lt1.m4568f(m4566d());
                return c9287Lt1;
            default:
                C9287Lt1 c9287Lt12 = new C9287Lt1(1);
                c9287Lt12.f9002e = AbstractC8331vs.f59375a;
                c9287Lt12.m4569g(m4567e());
                return c9287Lt12;
        }
    }

    /* renamed from: d */
    public C9503Pt1 m4566d() {
        C9503Pt1 c9503Pt1 = new C9503Pt1(this);
        int i = this.f9000c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9503Pt1.f11995c = this.f9001d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c9503Pt1.f11996d = (C9449Ot1) this.f9002e;
        c9503Pt1.f11994b = i2;
        return c9503Pt1;
    }

    /* renamed from: e */
    public C9827Vt1 m4567e() {
        C9827Vt1 c9827Vt1 = new C9827Vt1(this);
        int i = this.f9000c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9827Vt1.f16559c = this.f9001d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c9827Vt1.f16560d = (OP0) this.f9002e;
        c9827Vt1.f16558b = i2;
        return c9827Vt1;
    }

    /* renamed from: f */
    public void m4568f(C9503Pt1 c9503Pt1) {
        C9449Ot1 c9449Ot1;
        if (c9503Pt1 == C9503Pt1.f11991g) {
            return;
        }
        int i = c9503Pt1.f11994b;
        if ((i & 1) == 1) {
            int i2 = c9503Pt1.f11995c;
            this.f9000c = 1 | this.f9000c;
            this.f9001d = i2;
        }
        if ((i & 2) == 2) {
            C9449Ot1 c9449Ot12 = c9503Pt1.f11996d;
            if ((this.f9000c & 2) != 2 || (c9449Ot1 = (C9449Ot1) this.f9002e) == C9449Ot1.f11193p) {
                this.f9002e = c9449Ot12;
            } else {
                C9341Mt1 m5426h = C9449Ot1.m5426h(c9449Ot1);
                m5426h.m4837f(c9449Ot12);
                this.f9002e = m5426h.m4836d();
            }
            this.f9000c |= 2;
        }
        this.f6518a = this.f6518a.m35228b(c9503Pt1.f11993a);
    }

    /* renamed from: g */
    public void m4569g(C9827Vt1 c9827Vt1) {
        if (c9827Vt1 == C9827Vt1.f16555g) {
            return;
        }
        int i = c9827Vt1.f16558b;
        if ((i & 1) == 1) {
            int i2 = c9827Vt1.f16559c;
            this.f9000c = 1 | this.f9000c;
            this.f9001d = i2;
        }
        if ((i & 2) == 2) {
            OP0 op0 = c9827Vt1.f16560d;
            op0.getClass();
            this.f9000c = 2 | this.f9000c;
            this.f9002e = op0;
        }
        this.f6518a = this.f6518a.m35228b(c9827Vt1.f16557a);
    }
}
