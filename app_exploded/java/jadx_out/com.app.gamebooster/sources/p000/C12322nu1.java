package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: nu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12322nu1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f53606d;

    /* renamed from: e */
    public List f53607e;

    /* renamed from: f */
    public List f53608f;

    /* renamed from: g */
    public List f53609g;

    /* renamed from: h */
    public C9127Iu1 f53610h;

    /* renamed from: i */
    public C9505Pu1 f53611i;

    /* renamed from: f */
    public static C12322nu1 m32868f() {
        C12322nu1 c12322nu1 = new C12322nu1();
        List list = Collections.EMPTY_LIST;
        c12322nu1.f53607e = list;
        c12322nu1.f53608f = list;
        c12322nu1.f53609g = list;
        c12322nu1.f53610h = C9127Iu1.f6678g;
        c12322nu1.f53611i = C9505Pu1.f12029e;
        return c12322nu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C12488ou1 m32869e = m32869e();
        if (m32869e.isInitialized()) {
            return m32869e;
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
            tD0 r1 = p000.C12488ou1.f54389l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            ou1 r1 = new ou1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m32870g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            ou1 r4 = (p000.C12488ou1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m32870g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12322nu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m32870g((C12488ou1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C12322nu1 m32868f = m32868f();
        m32868f.m32870g(m32869e());
        return m32868f;
    }

    /* renamed from: e */
    public final C12488ou1 m32869e() {
        C12488ou1 c12488ou1 = new C12488ou1(this);
        int i = this.f53606d;
        if ((i & 1) == 1) {
            this.f53607e = Collections.unmodifiableList(this.f53607e);
            this.f53606d &= -2;
        }
        c12488ou1.f54392d = this.f53607e;
        if ((this.f53606d & 2) == 2) {
            this.f53608f = Collections.unmodifiableList(this.f53608f);
            this.f53606d &= -3;
        }
        c12488ou1.f54393e = this.f53608f;
        if ((this.f53606d & 4) == 4) {
            this.f53609g = Collections.unmodifiableList(this.f53609g);
            this.f53606d &= -5;
        }
        c12488ou1.f54394f = this.f53609g;
        int i2 = (i & 8) != 8 ? 0 : 1;
        c12488ou1.f54395g = this.f53610h;
        if ((i & 16) == 16) {
            i2 |= 2;
        }
        c12488ou1.f54396h = this.f53611i;
        c12488ou1.f54391c = i2;
        return c12488ou1;
    }

    /* renamed from: g */
    public final void m32870g(C12488ou1 c12488ou1) {
        C9505Pu1 c9505Pu1;
        C9127Iu1 c9127Iu1;
        if (c12488ou1 == C12488ou1.f54388k) {
            return;
        }
        if (!c12488ou1.f54392d.isEmpty()) {
            if (this.f53607e.isEmpty()) {
                this.f53607e = c12488ou1.f54392d;
                this.f53606d &= -2;
            } else {
                if ((this.f53606d & 1) != 1) {
                    this.f53607e = new ArrayList(this.f53607e);
                    this.f53606d |= 1;
                }
                this.f53607e.addAll(c12488ou1.f54392d);
            }
        }
        if (!c12488ou1.f54393e.isEmpty()) {
            if (this.f53608f.isEmpty()) {
                this.f53608f = c12488ou1.f54393e;
                this.f53606d &= -3;
            } else {
                if ((this.f53606d & 2) != 2) {
                    this.f53608f = new ArrayList(this.f53608f);
                    this.f53606d |= 2;
                }
                this.f53608f.addAll(c12488ou1.f54393e);
            }
        }
        if (!c12488ou1.f54394f.isEmpty()) {
            if (this.f53609g.isEmpty()) {
                this.f53609g = c12488ou1.f54394f;
                this.f53606d &= -5;
            } else {
                if ((this.f53606d & 4) != 4) {
                    this.f53609g = new ArrayList(this.f53609g);
                    this.f53606d |= 4;
                }
                this.f53609g.addAll(c12488ou1.f54394f);
            }
        }
        if ((c12488ou1.f54391c & 1) == 1) {
            C9127Iu1 c9127Iu12 = c12488ou1.f54395g;
            if ((this.f53606d & 8) != 8 || (c9127Iu1 = this.f53610h) == C9127Iu1.f6678g) {
                this.f53610h = c9127Iu12;
            } else {
                C9557Qt1 m3695g = C9127Iu1.m3695g(c9127Iu1);
                m3695g.m6111h(c9127Iu12);
                this.f53610h = m3695g.m6109e();
            }
            this.f53606d |= 8;
        }
        if ((c12488ou1.f54391c & 2) == 2) {
            C9505Pu1 c9505Pu12 = c12488ou1.f54396h;
            if ((this.f53606d & 16) != 16 || (c9505Pu1 = this.f53611i) == C9505Pu1.f12029e) {
                this.f53611i = c9505Pu12;
            } else {
                C9989Yt1 c9989Yt1 = new C9989Yt1(2);
                c9989Yt1.f18885d = Collections.EMPTY_LIST;
                c9989Yt1.m8717k(c9505Pu1);
                c9989Yt1.m8717k(c9505Pu12);
                this.f53611i = c9989Yt1.m8713g();
            }
            this.f53606d |= 16;
        }
        m5020d(c12488ou1);
        this.f6518a = this.f6518a.m35228b(c12488ou1.f54390b);
    }
}
