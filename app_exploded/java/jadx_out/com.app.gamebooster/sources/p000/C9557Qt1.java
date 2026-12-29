package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Qt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9557Qt1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public final /* synthetic */ int f12759b;

    /* renamed from: c */
    public int f12760c;

    /* renamed from: d */
    public List f12761d;

    /* renamed from: e */
    public int f12762e;

    public /* synthetic */ C9557Qt1(int i) {
        this.f12759b = i;
    }

    /* renamed from: f */
    public static C9557Qt1 m6107f() {
        C9557Qt1 c9557Qt1 = new C9557Qt1(1);
        c9557Qt1.f12761d = Collections.EMPTY_LIST;
        c9557Qt1.f12762e = -1;
        return c9557Qt1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        switch (this.f12759b) {
            case 0:
                C9611Rt1 m6108d = m6108d();
                if (m6108d.isInitialized()) {
                    return m6108d;
                }
                throw new UninitializedMessageException();
            default:
                C9127Iu1 m6109e = m6109e();
                if (m6109e.isInitialized()) {
                    return m6109e;
                }
                throw new UninitializedMessageException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003d  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r3, p000.X40 r4) {
        /*
            r2 = this;
            int r0 = r2.f12759b
            switch(r0) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            r0 = 0
            tD0 r1 = p000.C9127Iu1.f6679h     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r1.getClass()     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            Iu1 r1 = new Iu1     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r2.m6111h(r1)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> L14
            Iu1 r4 = (p000.C9127Iu1) r4     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r0 = r4
        L1e:
            if (r0 == 0) goto L23
            r2.m6111h(r0)
        L23:
            throw r3
        L24:
            r0 = 0
            tD0 r1 = p000.C9611Rt1.f13426h     // Catch: java.lang.Throwable -> L31 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L33
            java.lang.Object r3 = r1.mo8265a(r3, r4)     // Catch: java.lang.Throwable -> L31 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L33
            Rt1 r3 = (p000.C9611Rt1) r3     // Catch: java.lang.Throwable -> L31 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L33
            r2.m6110g(r3)
            return r2
        L31:
            r3 = move-exception
            goto L3b
        L33:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> L31
            Rt1 r4 = (p000.C9611Rt1) r4     // Catch: java.lang.Throwable -> L31
            throw r3     // Catch: java.lang.Throwable -> L39
        L39:
            r3 = move-exception
            r0 = r4
        L3b:
            if (r0 == 0) goto L40
            r2.m6110g(r0)
        L40:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9557Qt1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        switch (this.f12759b) {
            case 0:
                m6110g((C9611Rt1) abstractC9744Uf0);
                break;
            default:
                m6111h((C9127Iu1) abstractC9744Uf0);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f12759b) {
            case 0:
                C9557Qt1 c9557Qt1 = new C9557Qt1(0);
                c9557Qt1.f12761d = Collections.EMPTY_LIST;
                c9557Qt1.m6110g(m6108d());
                return c9557Qt1;
            default:
                C9557Qt1 m6107f = m6107f();
                m6107f.m6111h(m6109e());
                return m6107f;
        }
    }

    /* renamed from: d */
    public C9611Rt1 m6108d() {
        C9611Rt1 c9611Rt1 = new C9611Rt1(this);
        int i = this.f12760c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9611Rt1.f13429c = this.f12762e;
        if ((i & 2) == 2) {
            this.f12761d = Collections.unmodifiableList(this.f12761d);
            this.f12760c &= -3;
        }
        c9611Rt1.f13430d = this.f12761d;
        c9611Rt1.f13428b = i2;
        return c9611Rt1;
    }

    /* renamed from: e */
    public C9127Iu1 m6109e() {
        C9127Iu1 c9127Iu1 = new C9127Iu1(this);
        int i = this.f12760c;
        if ((i & 1) == 1) {
            this.f12761d = Collections.unmodifiableList(this.f12761d);
            this.f12760c &= -2;
        }
        c9127Iu1.f6682c = this.f12761d;
        int i2 = (i & 2) != 2 ? 0 : 1;
        c9127Iu1.f6683d = this.f12762e;
        c9127Iu1.f6681b = i2;
        return c9127Iu1;
    }

    /* renamed from: g */
    public void m6110g(C9611Rt1 c9611Rt1) {
        if (c9611Rt1 == C9611Rt1.f13425g) {
            return;
        }
        if ((c9611Rt1.f13428b & 1) == 1) {
            int i = c9611Rt1.f13429c;
            this.f12760c = 1 | this.f12760c;
            this.f12762e = i;
        }
        if (!c9611Rt1.f13430d.isEmpty()) {
            if (this.f12761d.isEmpty()) {
                this.f12761d = c9611Rt1.f13430d;
                this.f12760c &= -3;
            } else {
                if ((this.f12760c & 2) != 2) {
                    this.f12761d = new ArrayList(this.f12761d);
                    this.f12760c |= 2;
                }
                this.f12761d.addAll(c9611Rt1.f13430d);
            }
        }
        this.f6518a = this.f6518a.m35228b(c9611Rt1.f13427a);
    }

    /* renamed from: h */
    public void m6111h(C9127Iu1 c9127Iu1) {
        if (c9127Iu1 == C9127Iu1.f6678g) {
            return;
        }
        if (!c9127Iu1.f6682c.isEmpty()) {
            if (this.f12761d.isEmpty()) {
                this.f12761d = c9127Iu1.f6682c;
                this.f12760c &= -2;
            } else {
                if ((this.f12760c & 1) != 1) {
                    this.f12761d = new ArrayList(this.f12761d);
                    this.f12760c |= 1;
                }
                this.f12761d.addAll(c9127Iu1.f6682c);
            }
        }
        if ((c9127Iu1.f6681b & 1) == 1) {
            int i = c9127Iu1.f6683d;
            this.f12760c |= 2;
            this.f12762e = i;
        }
        this.f6518a = this.f6518a.m35228b(c9127Iu1.f6680a);
    }
}
