package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: gu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11181gu1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f45907b;

    /* renamed from: c */
    public int f45908c;

    /* renamed from: d */
    public int f45909d;

    /* renamed from: e */
    public EnumC11344hu1 f45910e;

    /* renamed from: f */
    public C8803Cu1 f45911f;

    /* renamed from: g */
    public int f45912g;

    /* renamed from: h */
    public List f45913h;

    /* renamed from: i */
    public List f45914i;

    /* renamed from: e */
    public static C11181gu1 m29859e() {
        C11181gu1 c11181gu1 = new C11181gu1();
        c11181gu1.f45910e = EnumC11344hu1.TRUE;
        c11181gu1.f45911f = C8803Cu1.f2269t;
        List list = Collections.EMPTY_LIST;
        c11181gu1.f45913h = list;
        c11181gu1.f45914i = list;
        return c11181gu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C11507iu1 m29860d = m29860d();
        if (m29860d.isInitialized()) {
            return m29860d;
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
            tD0 r1 = p000.C11507iu1.f49618m     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            iu1 r1 = new iu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m29861f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            iu1 r4 = (p000.C11507iu1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m29861f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11181gu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m29861f((C11507iu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C11181gu1 m29859e = m29859e();
        m29859e.m29861f(m29860d());
        return m29859e;
    }

    /* renamed from: d */
    public final C11507iu1 m29860d() {
        C11507iu1 c11507iu1 = new C11507iu1(this);
        int i = this.f45907b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c11507iu1.f49621c = this.f45908c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c11507iu1.f49622d = this.f45909d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c11507iu1.f49623e = this.f45910e;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c11507iu1.f49624f = this.f45911f;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c11507iu1.f49625g = this.f45912g;
        if ((i & 32) == 32) {
            this.f45913h = Collections.unmodifiableList(this.f45913h);
            this.f45907b &= -33;
        }
        c11507iu1.f49626h = this.f45913h;
        if ((this.f45907b & 64) == 64) {
            this.f45914i = Collections.unmodifiableList(this.f45914i);
            this.f45907b &= -65;
        }
        c11507iu1.f49627i = this.f45914i;
        c11507iu1.f49620b = i2;
        return c11507iu1;
    }

    /* renamed from: f */
    public final void m29861f(C11507iu1 c11507iu1) {
        C8803Cu1 c8803Cu1;
        if (c11507iu1 == C11507iu1.f49617l) {
            return;
        }
        int i = c11507iu1.f49620b;
        if ((i & 1) == 1) {
            int i2 = c11507iu1.f49621c;
            this.f45907b = 1 | this.f45907b;
            this.f45908c = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c11507iu1.f49622d;
            this.f45907b = 2 | this.f45907b;
            this.f45909d = i3;
        }
        if ((i & 4) == 4) {
            EnumC11344hu1 enumC11344hu1 = c11507iu1.f49623e;
            enumC11344hu1.getClass();
            this.f45907b = 4 | this.f45907b;
            this.f45910e = enumC11344hu1;
        }
        if ((c11507iu1.f49620b & 8) == 8) {
            C8803Cu1 c8803Cu12 = c11507iu1.f49624f;
            if ((this.f45907b & 8) != 8 || (c8803Cu1 = this.f45911f) == C8803Cu1.f2269t) {
                this.f45911f = c8803Cu12;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu1);
                m1414p.m924g(c8803Cu12);
                this.f45911f = m1414p.m923e();
            }
            this.f45907b |= 8;
        }
        if ((c11507iu1.f49620b & 16) == 16) {
            int i4 = c11507iu1.f49625g;
            this.f45907b = 16 | this.f45907b;
            this.f45912g = i4;
        }
        if (!c11507iu1.f49626h.isEmpty()) {
            if (this.f45913h.isEmpty()) {
                this.f45913h = c11507iu1.f49626h;
                this.f45907b &= -33;
            } else {
                if ((this.f45907b & 32) != 32) {
                    this.f45913h = new ArrayList(this.f45913h);
                    this.f45907b |= 32;
                }
                this.f45913h.addAll(c11507iu1.f49626h);
            }
        }
        if (!c11507iu1.f49627i.isEmpty()) {
            if (this.f45914i.isEmpty()) {
                this.f45914i = c11507iu1.f49627i;
                this.f45907b &= -65;
            } else {
                if ((this.f45907b & 64) != 64) {
                    this.f45914i = new ArrayList(this.f45914i);
                    this.f45907b |= 64;
                }
                this.f45914i.addAll(c11507iu1.f49627i);
            }
        }
        this.f6518a = this.f6518a.m35228b(c11507iu1.f49619a);
    }
}
