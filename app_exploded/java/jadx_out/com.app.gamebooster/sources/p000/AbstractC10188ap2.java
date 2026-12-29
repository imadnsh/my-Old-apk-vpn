package p000;

import android.view.View;

/* renamed from: ap2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10188ap2 {
    /* renamed from: a */
    public static final InterfaceC13449uo2 m10472a(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(2131362655);
            InterfaceC13449uo2 interfaceC13449uo2 = tag instanceof InterfaceC13449uo2 ? (InterfaceC13449uo2) tag : null;
            if (interfaceC13449uo2 != null) {
                return interfaceC13449uo2;
            }
            Object m8273b = Xo2.m8273b(view);
            view = m8273b instanceof View ? (View) m8273b : null;
        }
        return null;
    }

    /* renamed from: b */
    public static final void m10473b(View view, InterfaceC13449uo2 interfaceC13449uo2) {
        AbstractC10379bz0.m10865q(view, "<this>");
        view.setTag(2131362655, interfaceC13449uo2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008c A[RETURN] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10474c(p000.AbstractC0017AF r7) {
        /*
            HG r0 = r7.get$context()
            p000.AbstractC13426uh0.m34977v(r0)
            yF r7 = p000.AbstractC10369bv2.m10803y(r7)
            boolean r1 = r7 instanceof p000.C0231DU
            if (r1 == 0) goto L12
            DU r7 = (p000.C0231DU) r7
            goto L13
        L12:
            r7 = 0
        L13:
            Ti2 r1 = p000.Ti2.f14964a
            if (r7 != 0) goto L1a
        L17:
            r7 = r1
            goto L88
        L1a:
            KG r2 = r7.f2698d
            boolean r3 = p000.AbstractC12602pe0.m33347V(r2, r0)
            r4 = 1
            if (r3 == 0) goto L2b
            r7.f2700f = r1
            r7.f4274c = r4
            r2.mo3537h0(r0, r7)
            goto L86
        L2b:
            Xv2 r3 = new Xv2
            e91 r5 = p000.Xv2.f18113b
            r3.<init>(r5)
            HG r0 = r0.plus(r3)
            r7.f2700f = r1
            r7.f4274c = r4
            r2.mo3537h0(r0, r7)
            boolean r0 = r3.f18114a
            if (r0 == 0) goto L86
            x20 r0 = p000.X92.m8152a()
            Rh r2 = r0.f60074d
            if (r2 == 0) goto L4e
            boolean r2 = r2.isEmpty()
            goto L4f
        L4e:
            r2 = r4
        L4f:
            if (r2 == 0) goto L52
            goto L17
        L52:
            long r2 = r0.f60072b
            r5 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L5f
            r2 = r4
            goto L60
        L5f:
            r2 = 0
        L60:
            if (r2 == 0) goto L6c
            r7.f2700f = r1
            r7.f4274c = r4
            r0.m35636l0(r7)
            TG r7 = p000.EnumC1281TG.f14601a
            goto L88
        L6c:
            r0.m35637n0(r4)
            r7.run()     // Catch: java.lang.Throwable -> L7c
        L72:
            boolean r2 = r0.m35638p0()     // Catch: java.lang.Throwable -> L7c
            if (r2 != 0) goto L72
        L78:
            r0.m35635k0(r4)
            goto L17
        L7c:
            r2 = move-exception
            r7.m2291h(r2)     // Catch: java.lang.Throwable -> L81
            goto L78
        L81:
            r7 = move-exception
            r0.m35635k0(r4)
            throw r7
        L86:
            TG r7 = p000.EnumC1281TG.f14601a
        L88:
            TG r0 = p000.EnumC1281TG.f14601a
            if (r7 != r0) goto L8d
            return r7
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10188ap2.m10474c(AF):java.lang.Object");
    }
}
