package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: pu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12651pu1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f55176d;

    /* renamed from: e */
    public C13955xu1 f55177e;

    /* renamed from: f */
    public C13792wu1 f55178f;

    /* renamed from: g */
    public C12488ou1 f55179g;

    /* renamed from: h */
    public List f55180h;

    /* renamed from: f */
    public static C12651pu1 m33442f() {
        C12651pu1 c12651pu1 = new C12651pu1();
        c12651pu1.f55177e = C13955xu1.f60734e;
        c12651pu1.f55178f = C13792wu1.f60009e;
        c12651pu1.f55179g = C12488ou1.f54388k;
        c12651pu1.f55180h = Collections.EMPTY_LIST;
        return c12651pu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C12814qu1 m33443e = m33443e();
        if (m33443e.isInitialized()) {
            return m33443e;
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
            tD0 r1 = p000.C12814qu1.f55844k     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            qu1 r1 = new qu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m33444g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            qu1 r4 = (p000.C12814qu1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m33444g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12651pu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m33444g((C12814qu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C12651pu1 m33442f = m33442f();
        m33442f.m33444g(m33443e());
        return m33442f;
    }

    /* renamed from: e */
    public final C12814qu1 m33443e() {
        C12814qu1 c12814qu1 = new C12814qu1(this);
        int i = this.f55176d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c12814qu1.f55847d = this.f55177e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c12814qu1.f55848e = this.f55178f;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c12814qu1.f55849f = this.f55179g;
        if ((i & 8) == 8) {
            this.f55180h = Collections.unmodifiableList(this.f55180h);
            this.f55176d &= -9;
        }
        c12814qu1.f55850g = this.f55180h;
        c12814qu1.f55846c = i2;
        return c12814qu1;
    }

    /* renamed from: g */
    public final void m33444g(C12814qu1 c12814qu1) {
        C12488ou1 c12488ou1;
        C13792wu1 c13792wu1;
        C13955xu1 c13955xu1;
        if (c12814qu1 == C12814qu1.f55843j) {
            return;
        }
        if ((c12814qu1.f55846c & 1) == 1) {
            C13955xu1 c13955xu12 = c12814qu1.f55847d;
            if ((this.f55176d & 1) != 1 || (c13955xu1 = this.f55177e) == C13955xu1.f60734e) {
                this.f55177e = c13955xu12;
            } else {
                C9989Yt1 c9989Yt1 = new C9989Yt1(3);
                c9989Yt1.f18885d = HM0.f5668b;
                c9989Yt1.m8716j(c13955xu1);
                c9989Yt1.m8716j(c13955xu12);
                this.f55177e = c9989Yt1.m8712f();
            }
            this.f55176d |= 1;
        }
        if ((c12814qu1.f55846c & 2) == 2) {
            C13792wu1 c13792wu12 = c12814qu1.f55848e;
            if ((this.f55176d & 2) != 2 || (c13792wu1 = this.f55178f) == C13792wu1.f60009e) {
                this.f55178f = c13792wu12;
            } else {
                C9989Yt1 c9989Yt12 = new C9989Yt1(1);
                c9989Yt12.f18885d = Collections.EMPTY_LIST;
                c9989Yt12.m8715i(c13792wu1);
                c9989Yt12.m8715i(c13792wu12);
                this.f55178f = c9989Yt12.m8711e();
            }
            this.f55176d |= 2;
        }
        if ((c12814qu1.f55846c & 4) == 4) {
            C12488ou1 c12488ou12 = c12814qu1.f55849f;
            if ((this.f55176d & 4) != 4 || (c12488ou1 = this.f55179g) == C12488ou1.f54388k) {
                this.f55179g = c12488ou12;
            } else {
                C12322nu1 m32868f = C12322nu1.m32868f();
                m32868f.m32870g(c12488ou1);
                m32868f.m32870g(c12488ou12);
                this.f55179g = m32868f.m32869e();
            }
            this.f55176d |= 4;
        }
        if (!c12814qu1.f55850g.isEmpty()) {
            if (this.f55180h.isEmpty()) {
                this.f55180h = c12814qu1.f55850g;
                this.f55176d &= -9;
            } else {
                if ((this.f55176d & 8) != 8) {
                    this.f55180h = new ArrayList(this.f55180h);
                    this.f55176d |= 8;
                }
                this.f55180h.addAll(c12814qu1.f55850g);
            }
        }
        m5020d(c12814qu1);
        this.f6518a = this.f6518a.m35228b(c12814qu1.f55845b);
    }
}
