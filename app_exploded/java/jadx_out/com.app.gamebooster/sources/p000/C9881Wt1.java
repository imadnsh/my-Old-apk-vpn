package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Wt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9881Wt1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f17233d;

    /* renamed from: e */
    public int f17234e;

    /* renamed from: f */
    public List f17235f;

    /* renamed from: g */
    public List f17236g;

    /* renamed from: h */
    public List f17237h;

    /* renamed from: i */
    public List f17238i;

    /* renamed from: f */
    public static C9881Wt1 m8030f() {
        C9881Wt1 c9881Wt1 = new C9881Wt1();
        c9881Wt1.f17234e = 6;
        List list = Collections.EMPTY_LIST;
        c9881Wt1.f17235f = list;
        c9881Wt1.f17236g = list;
        c9881Wt1.f17237h = list;
        c9881Wt1.f17238i = list;
        return c9881Wt1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C9935Xt1 m8031e = m8031e();
        if (m8031e.isInitialized()) {
            return m8031e;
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
            tD0 r1 = p000.C9935Xt1.f18063l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Xt1 r1 = new Xt1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m8032g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Xt1 r4 = (p000.C9935Xt1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m8032g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9881Wt1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m8032g((C9935Xt1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C9881Wt1 m8030f = m8030f();
        m8030f.m8032g(m8031e());
        return m8030f;
    }

    /* renamed from: e */
    public final C9935Xt1 m8031e() {
        C9935Xt1 c9935Xt1 = new C9935Xt1(this);
        int i = this.f17233d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9935Xt1.f18066d = this.f17234e;
        if ((i & 2) == 2) {
            this.f17235f = Collections.unmodifiableList(this.f17235f);
            this.f17233d &= -3;
        }
        c9935Xt1.f18067e = this.f17235f;
        if ((this.f17233d & 4) == 4) {
            this.f17236g = Collections.unmodifiableList(this.f17236g);
            this.f17233d &= -5;
        }
        c9935Xt1.f18068f = this.f17236g;
        if ((this.f17233d & 8) == 8) {
            this.f17237h = Collections.unmodifiableList(this.f17237h);
            this.f17233d &= -9;
        }
        c9935Xt1.f18069g = this.f17237h;
        if ((this.f17233d & 16) == 16) {
            this.f17238i = Collections.unmodifiableList(this.f17238i);
            this.f17233d &= -17;
        }
        c9935Xt1.f18070h = this.f17238i;
        c9935Xt1.f18065c = i2;
        return c9935Xt1;
    }

    /* renamed from: g */
    public final void m8032g(C9935Xt1 c9935Xt1) {
        if (c9935Xt1 == C9935Xt1.f18062k) {
            return;
        }
        if ((c9935Xt1.f18065c & 1) == 1) {
            int i = c9935Xt1.f18066d;
            this.f17233d = 1 | this.f17233d;
            this.f17234e = i;
        }
        if (!c9935Xt1.f18067e.isEmpty()) {
            if (this.f17235f.isEmpty()) {
                this.f17235f = c9935Xt1.f18067e;
                this.f17233d &= -3;
            } else {
                if ((this.f17233d & 2) != 2) {
                    this.f17235f = new ArrayList(this.f17235f);
                    this.f17233d |= 2;
                }
                this.f17235f.addAll(c9935Xt1.f18067e);
            }
        }
        if (!c9935Xt1.f18068f.isEmpty()) {
            if (this.f17236g.isEmpty()) {
                this.f17236g = c9935Xt1.f18068f;
                this.f17233d &= -5;
            } else {
                if ((this.f17233d & 4) != 4) {
                    this.f17236g = new ArrayList(this.f17236g);
                    this.f17233d |= 4;
                }
                this.f17236g.addAll(c9935Xt1.f18068f);
            }
        }
        if (!c9935Xt1.f18069g.isEmpty()) {
            if (this.f17237h.isEmpty()) {
                this.f17237h = c9935Xt1.f18069g;
                this.f17233d &= -9;
            } else {
                if ((this.f17233d & 8) != 8) {
                    this.f17237h = new ArrayList(this.f17237h);
                    this.f17233d |= 8;
                }
                this.f17237h.addAll(c9935Xt1.f18069g);
            }
        }
        if (!c9935Xt1.f18070h.isEmpty()) {
            if (this.f17238i.isEmpty()) {
                this.f17238i = c9935Xt1.f18070h;
                this.f17233d &= -17;
            } else {
                if ((this.f17233d & 16) != 16) {
                    this.f17238i = new ArrayList(this.f17238i);
                    this.f17233d |= 16;
                }
                this.f17238i.addAll(c9935Xt1.f18070h);
            }
        }
        m5020d(c9935Xt1);
        this.f6518a = this.f6518a.m35228b(c9935Xt1.f18064b);
    }
}
