package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: au1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10202au1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f21567b;

    /* renamed from: c */
    public EnumC10365bu1 f21568c;

    /* renamed from: d */
    public List f21569d;

    /* renamed from: e */
    public C11507iu1 f21570e;

    /* renamed from: f */
    public EnumC10529cu1 f21571f;

    /* renamed from: e */
    public static C10202au1 m10480e() {
        C10202au1 c10202au1 = new C10202au1();
        c10202au1.f21568c = EnumC10365bu1.RETURNS_CONSTANT;
        c10202au1.f21569d = Collections.EMPTY_LIST;
        c10202au1.f21570e = C11507iu1.f49617l;
        c10202au1.f21571f = EnumC10529cu1.AT_MOST_ONCE;
        return c10202au1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C10692du1 m10481d = m10481d();
        if (m10481d.isInitialized()) {
            return m10481d;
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
            tD0 r1 = p000.C10692du1.f43695j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            du1 r1 = new du1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m10482f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            du1 r4 = (p000.C10692du1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m10482f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10202au1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m10482f((C10692du1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C10202au1 m10480e = m10480e();
        m10480e.m10482f(m10481d());
        return m10480e;
    }

    /* renamed from: d */
    public final C10692du1 m10481d() {
        C10692du1 c10692du1 = new C10692du1(this);
        int i = this.f21567b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c10692du1.f43698c = this.f21568c;
        if ((i & 2) == 2) {
            this.f21569d = Collections.unmodifiableList(this.f21569d);
            this.f21567b &= -3;
        }
        c10692du1.f43699d = this.f21569d;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        c10692du1.f43700e = this.f21570e;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        c10692du1.f43701f = this.f21571f;
        c10692du1.f43697b = i2;
        return c10692du1;
    }

    /* renamed from: f */
    public final void m10482f(C10692du1 c10692du1) {
        C11507iu1 c11507iu1;
        if (c10692du1 == C10692du1.f43694i) {
            return;
        }
        if ((c10692du1.f43697b & 1) == 1) {
            EnumC10365bu1 enumC10365bu1 = c10692du1.f43698c;
            enumC10365bu1.getClass();
            this.f21567b = 1 | this.f21567b;
            this.f21568c = enumC10365bu1;
        }
        if (!c10692du1.f43699d.isEmpty()) {
            if (this.f21569d.isEmpty()) {
                this.f21569d = c10692du1.f43699d;
                this.f21567b &= -3;
            } else {
                if ((this.f21567b & 2) != 2) {
                    this.f21569d = new ArrayList(this.f21569d);
                    this.f21567b |= 2;
                }
                this.f21569d.addAll(c10692du1.f43699d);
            }
        }
        if ((c10692du1.f43697b & 2) == 2) {
            C11507iu1 c11507iu12 = c10692du1.f43700e;
            if ((this.f21567b & 4) != 4 || (c11507iu1 = this.f21570e) == C11507iu1.f49617l) {
                this.f21570e = c11507iu12;
            } else {
                C11181gu1 m29859e = C11181gu1.m29859e();
                m29859e.m29861f(c11507iu1);
                m29859e.m29861f(c11507iu12);
                this.f21570e = m29859e.m29860d();
            }
            this.f21567b |= 4;
        }
        if ((c10692du1.f43697b & 4) == 4) {
            EnumC10529cu1 enumC10529cu1 = c10692du1.f43701f;
            enumC10529cu1.getClass();
            this.f21567b |= 8;
            this.f21571f = enumC10529cu1;
        }
        this.f6518a = this.f6518a.m35228b(c10692du1.f43696a);
    }
}
