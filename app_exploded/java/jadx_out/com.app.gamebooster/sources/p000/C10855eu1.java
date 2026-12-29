package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: eu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10855eu1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f44466d;

    /* renamed from: e */
    public int f44467e;

    /* renamed from: f */
    public List f44468f;

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C11018fu1 m29217e = m29217e();
        if (m29217e.isInitialized()) {
            return m29217e;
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
            tD0 r1 = p000.C11018fu1.f45270i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            fu1 r1 = new fu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m29218f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            fu1 r4 = (p000.C11018fu1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m29218f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10855eu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m29218f((C11018fu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C10855eu1 c10855eu1 = new C10855eu1();
        c10855eu1.f44468f = Collections.EMPTY_LIST;
        c10855eu1.m29218f(m29217e());
        return c10855eu1;
    }

    /* renamed from: e */
    public final C11018fu1 m29217e() {
        C11018fu1 c11018fu1 = new C11018fu1(this);
        int i = this.f44466d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c11018fu1.f45273d = this.f44467e;
        if ((i & 2) == 2) {
            this.f44468f = Collections.unmodifiableList(this.f44468f);
            this.f44466d &= -3;
        }
        c11018fu1.f45274e = this.f44468f;
        c11018fu1.f45272c = i2;
        return c11018fu1;
    }

    /* renamed from: f */
    public final void m29218f(C11018fu1 c11018fu1) {
        if (c11018fu1 == C11018fu1.f45269h) {
            return;
        }
        if ((c11018fu1.f45272c & 1) == 1) {
            int i = c11018fu1.f45273d;
            this.f44466d = 1 | this.f44466d;
            this.f44467e = i;
        }
        if (!c11018fu1.f45274e.isEmpty()) {
            if (this.f44468f.isEmpty()) {
                this.f44468f = c11018fu1.f45274e;
                this.f44466d &= -3;
            } else {
                if ((this.f44466d & 2) != 2) {
                    this.f44468f = new ArrayList(this.f44468f);
                    this.f44466d |= 2;
                }
                this.f44468f.addAll(c11018fu1.f45274e);
            }
        }
        m5020d(c11018fu1);
        this.f6518a = this.f6518a.m35228b(c11018fu1.f45271b);
    }
}
