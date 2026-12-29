package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: Fu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8965Fu1 extends AbstractC9366Nf0 {

    /* renamed from: d */
    public int f4620d;

    /* renamed from: e */
    public int f4621e;

    /* renamed from: f */
    public int f4622f;

    /* renamed from: g */
    public boolean f4623g;

    /* renamed from: h */
    public EnumC9019Gu1 f4624h;

    /* renamed from: i */
    public List f4625i;

    /* renamed from: j */
    public List f4626j;

    /* renamed from: f */
    public static C8965Fu1 m2456f() {
        C8965Fu1 c8965Fu1 = new C8965Fu1();
        c8965Fu1.f4624h = EnumC9019Gu1.INV;
        List list = Collections.EMPTY_LIST;
        c8965Fu1.f4625i = list;
        c8965Fu1.f4626j = list;
        return c8965Fu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C9073Hu1 m2457e = m2457e();
        if (m2457e.isInitialized()) {
            return m2457e;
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
            tD0 r1 = p000.C9073Hu1.f6068n     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Hu1 r1 = new Hu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m2458g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Hu1 r4 = (p000.C9073Hu1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m2458g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8965Fu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m2458g((C9073Hu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C8965Fu1 m2456f = m2456f();
        m2456f.m2458g(m2457e());
        return m2456f;
    }

    /* renamed from: e */
    public final C9073Hu1 m2457e() {
        C9073Hu1 c9073Hu1 = new C9073Hu1(this);
        int i = this.f4620d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9073Hu1.f6071d = this.f4621e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c9073Hu1.f6072e = this.f4622f;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c9073Hu1.f6073f = this.f4623g;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c9073Hu1.f6074g = this.f4624h;
        if ((i & 16) == 16) {
            this.f4625i = Collections.unmodifiableList(this.f4625i);
            this.f4620d &= -17;
        }
        c9073Hu1.f6075h = this.f4625i;
        if ((this.f4620d & 32) == 32) {
            this.f4626j = Collections.unmodifiableList(this.f4626j);
            this.f4620d &= -33;
        }
        c9073Hu1.f6076i = this.f4626j;
        c9073Hu1.f6070c = i2;
        return c9073Hu1;
    }

    /* renamed from: g */
    public final void m2458g(C9073Hu1 c9073Hu1) {
        if (c9073Hu1 == C9073Hu1.f6067m) {
            return;
        }
        int i = c9073Hu1.f6070c;
        if ((i & 1) == 1) {
            int i2 = c9073Hu1.f6071d;
            this.f4620d = 1 | this.f4620d;
            this.f4621e = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c9073Hu1.f6072e;
            this.f4620d = 2 | this.f4620d;
            this.f4622f = i3;
        }
        if ((i & 4) == 4) {
            boolean z = c9073Hu1.f6073f;
            this.f4620d = 4 | this.f4620d;
            this.f4623g = z;
        }
        if ((i & 8) == 8) {
            EnumC9019Gu1 enumC9019Gu1 = c9073Hu1.f6074g;
            enumC9019Gu1.getClass();
            this.f4620d = 8 | this.f4620d;
            this.f4624h = enumC9019Gu1;
        }
        if (!c9073Hu1.f6075h.isEmpty()) {
            if (this.f4625i.isEmpty()) {
                this.f4625i = c9073Hu1.f6075h;
                this.f4620d &= -17;
            } else {
                if ((this.f4620d & 16) != 16) {
                    this.f4625i = new ArrayList(this.f4625i);
                    this.f4620d |= 16;
                }
                this.f4625i.addAll(c9073Hu1.f6075h);
            }
        }
        if (!c9073Hu1.f6076i.isEmpty()) {
            if (this.f4626j.isEmpty()) {
                this.f4626j = c9073Hu1.f6076i;
                this.f4620d &= -33;
            } else {
                if ((this.f4620d & 32) != 32) {
                    this.f4626j = new ArrayList(this.f4626j);
                    this.f4620d |= 32;
                }
                this.f4626j.addAll(c9073Hu1.f6076i);
            }
        }
        m5020d(c9073Hu1);
        this.f6518a = this.f6518a.m35228b(c9073Hu1.f6069b);
    }
}
