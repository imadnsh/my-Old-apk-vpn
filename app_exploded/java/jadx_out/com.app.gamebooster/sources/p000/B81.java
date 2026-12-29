package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B81 extends KU1 implements InterfaceC0386Fu {

    /* renamed from: b */
    public final EnumC8599zu f875b;

    /* renamed from: c */
    public final C81 f876c;

    /* renamed from: d */
    public final AbstractC11967lk2 f877d;

    /* renamed from: e */
    public final C10651dg2 f878e;

    /* renamed from: f */
    public final boolean f879f;

    /* renamed from: g */
    public final boolean f880g;

    public B81(EnumC8599zu enumC8599zu, C81 c81, AbstractC11967lk2 abstractC11967lk2, C10651dg2 c10651dg2, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(enumC8599zu, "captureStatus");
        AbstractC10379bz0.m10865q(c81, "constructor");
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        this.f875b = enumC8599zu;
        this.f876c = c81;
        this.f877d = abstractC11967lk2;
        this.f878e = c10651dg2;
        this.f879f = z;
        this.f880g = z2;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new B81(this.f875b, this.f876c, this.f877d, c10651dg2, this.f879f, this.f880g);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public final B81 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        C81 c81 = this.f876c;
        c81.getClass();
        Ig2 mo3233d = c81.f1651a.mo3233d(c14182zI0);
        C7713n2 c7713n2 = c81.f1652b != null ? new C7713n2(16, c81, c14182zI0) : null;
        C81 c812 = c81.f1653c;
        if (c812 == null) {
            c812 = c81;
        }
        C81 c813 = new C81(mo3233d, c7713n2, c812, c81.f1654d);
        AbstractC11967lk2 abstractC11967lk2 = this.f877d;
        return new B81(this.f875b, c813, abstractC11967lk2 != null ? abstractC11967lk2 : null, this.f878e, this.f879f, 32);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: l0 */
    public final List mo360l0() {
        return C12994s00.f56619a;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: o0 */
    public final C10651dg2 mo361o0() {
        return this.f878e;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: r0 */
    public final InterfaceC11466ig2 mo362r0() {
        return this.f876c;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return this.f879f;
    }

    @Override // p000.KU1, p000.AbstractC11967lk2
    /* renamed from: w0 */
    public final AbstractC11967lk2 mo365w0(boolean z) {
        return new B81(this.f875b, this.f876c, this.f877d, this.f878e, z, 32);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo367y() {
        return X10.m8099a(R10.f12853b, true, new String[0]);
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        return new B81(this.f875b, this.f876c, this.f877d, this.f878e, z, 32);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public B81(p000.EnumC8599zu r8, p000.C81 r9, p000.AbstractC11967lk2 r10, p000.C10651dg2 r11, boolean r12, int r13) {
        /*
            r7 = this;
            r0 = r13 & 8
            if (r0 == 0) goto Lb
            hJ1 r11 = p000.C10651dg2.f43522b
            r11.getClass()
            dg2 r11 = p000.C10651dg2.f43523c
        Lb:
            r4 = r11
            r11 = r13 & 16
            if (r11 == 0) goto L11
            r12 = 0
        L11:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.B81.<init>(zu, C81, lk2, dg2, boolean, int):void");
    }
}
