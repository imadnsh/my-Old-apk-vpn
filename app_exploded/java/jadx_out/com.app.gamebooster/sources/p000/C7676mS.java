package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: mS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7676mS extends AbstractC6601g1 {

    /* renamed from: l */
    public final BL0 f52473l;

    /* renamed from: m */
    public final C9073Hu1 f52474m;

    /* renamed from: n */
    public final C0898NR f52475n;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7676mS(p000.BL0 r11, p000.C9073Hu1 r12, int r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r11.f987a
            MR r0 = (p000.C0834MR) r0
            java.lang.Object r0 = r0.f9334a
            r2 = r0
            yR0 r2 = (p000.C14038yR0) r2
            java.lang.Object r0 = r11.f989c
            r3 = r0
            lM r3 = (p000.InterfaceC7602lM) r3
            Td r4 = p000.W81.f16751c
            java.lang.Object r0 = r11.f988b
            q41 r0 = (p000.InterfaceC12681q41) r0
            int r1 = r12.f6072e
            o41 r5 = p000.AbstractC10369bv2.m10801w(r0, r1)
            Gu1 r0 = r12.f6074g
            java.lang.String r1 = "getVariance(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            int r0 = r0.ordinal()
            if (r0 == 0) goto L3a
            r1 = 1
            if (r0 == r1) goto L37
            r1 = 2
            if (r0 != r1) goto L31
            Rl2 r0 = p000.Rl2.f13333c
        L2f:
            r6 = r0
            goto L3d
        L31:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L37:
            Rl2 r0 = p000.Rl2.f13335e
            goto L2f
        L3a:
            Rl2 r0 = p000.Rl2.f13334d
            goto L2f
        L3d:
            boolean r7 = r12.f6073f
            V81 r9 = p000.V81.f16071l
            r1 = r10
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.f52473l = r11
            r1.f52474m = r12
            NR r11 = new NR
            i2 r12 = new i2
            r13 = 11
            r12.<init>(r10, r13)
            r11.<init>(r2, r12)
            r1.f52475n = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7676mS.<init>(BL0, Hu1, int):void");
    }

    @Override // p000.AbstractC7864p2
    /* renamed from: I0 */
    public final List mo2335I0() {
        BL0 bl0 = this.f52473l;
        List m33360e0 = AbstractC12602pe0.m33360e0(this.f52474m, (QU1) bl0.f990d);
        if (m33360e0.isEmpty()) {
            return Uv2.m7483R(AbstractC0557IR.m3544e(this).m30017n());
        }
        List list = m33360e0;
        C12936rg2 c12936rg2 = (C12936rg2) bl0.f994h;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c12936rg2.m33892g((C8803Cu1) it.next()));
        }
        return arrayList;
    }

    @Override // p000.AbstractC0000A, p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return this.f52475n;
    }
}
