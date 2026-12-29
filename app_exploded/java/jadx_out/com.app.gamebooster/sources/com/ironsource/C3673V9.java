package com.ironsource;

import com.ironsource.AbstractC3377F0;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8272uz;
import p000.C12994s00;

/* renamed from: com.ironsource.V9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3673V9 extends AbstractC3377F0 {

    /* renamed from: A */
    public static final a f30043A = new a(null);

    /* renamed from: u */
    private final C5005g0 f30044u;

    /* renamed from: v */
    private final boolean f30045v;

    /* renamed from: w */
    private final C3359E0 f30046w;

    /* renamed from: x */
    private final C3709X9 f30047x;

    /* renamed from: y */
    private final String f30048y;

    /* renamed from: z */
    private final String f30049z;

    /* renamed from: com.ironsource.V9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3673V9 m19926a(C5005g0 c5005g0, C5133mb c5133mb, boolean z) {
            List<C3640Tc> list;
            C5115lf m18539d;
            AbstractC10379bz0.m10865q(c5005g0, "adProperties");
            AbstractC3377F0.a aVar = AbstractC3377F0.f28352s;
            C4949d4 m22334c = (c5133mb == null || (m18539d = c5133mb.m18539d()) == null) ? null : m18539d.m22334c();
            C3709X9 m21364d = m22334c != null ? m22334c.m21364d() : null;
            if (m21364d == null) {
                throw new IllegalStateException("Error getting " + c5005g0.m21756a() + " configurations");
            }
            if (c5133mb == null || (list = c5133mb.m22431d(c5005g0.m21761e(), c5005g0.m21759c())) == null) {
                list = C12994s00.f56619a;
            }
            String m23066f = IronSourceUtils.m23066f();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C3640Tc) it.next()).m19800f());
            }
            C3387Fa m18352b = C3387Fa.m18352b();
            AbstractC10379bz0.m10864p(m18352b, "getInstance(...)");
            return new C3673V9(c5005g0, z, new C3359E0(m23066f, arrayList, m18352b), m21364d);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3673V9(com.ironsource.C5005g0 r22, boolean r23, com.ironsource.C3359E0 r24, com.ironsource.C3709X9 r25) {
        /*
            r21 = this;
            r1 = r22
            r0 = r24
            r2 = r25
            java.lang.String r3 = "adProperties"
            p000.AbstractC10379bz0.m10865q(r1, r3)
            java.lang.String r3 = "adUnitCommonData"
            p000.AbstractC10379bz0.m10865q(r0, r3)
            java.lang.String r3 = "configs"
            p000.AbstractC10379bz0.m10865q(r2, r3)
            java.lang.String r3 = r0.m18177f()
            java.util.List r4 = r0.m18175d()
            com.ironsource.Fa r5 = r0.m18176e()
            com.ironsource.J2 r6 = r2.m20182g()
            java.lang.String r7 = "getInterstitialAuctionSettings(...)"
            p000.AbstractC10379bz0.m10864p(r6, r7)
            int r7 = r2.m20178c()
            int r8 = r2.m20179d()
            boolean r9 = r2.m20181f()
            int r10 = r2.m20177b()
            com.ironsource.U0 r11 = new com.ironsource.U0
            com.ironsource.U0$a r12 = com.ironsource.C3646U0.a.MANUAL
            com.ironsource.J2 r13 = r2.m20182g()
            long r13 = r13.m18676j()
            com.ironsource.J2 r15 = r2.m20182g()
            long r15 = r15.m18668b()
            r17 = -1
            r11.<init>(r12, r13, r15, r17)
            long r13 = r2.m20183h()
            boolean r15 = r2.m20186k()
            boolean r16 = r2.m20188m()
            boolean r17 = r2.m20187l()
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r12 = r11
            r11 = -1
            r18 = 0
            r0 = r21
            r2 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.f30044u = r1
            r0.f30045v = r2
            r1 = r24
            r0.f30046w = r1
            r2 = r25
            r0.f30047x = r2
            java.lang.String r1 = "IS"
            r0.f30048y = r1
            java.lang.String r1 = "MADU_IS"
            r0.f30049z = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3673V9.<init>(com.ironsource.g0, boolean, com.ironsource.E0, com.ironsource.X9):void");
    }

    /* renamed from: A */
    public final C3709X9 m19919A() {
        return this.f30047x;
    }

    /* renamed from: B */
    public final C3359E0 m19920B() {
        return this.f30046w;
    }

    /* renamed from: C */
    public final C3709X9 m19921C() {
        return this.f30047x;
    }

    /* renamed from: a */
    public final C3673V9 m19922a(C5005g0 c5005g0, boolean z, C3359E0 c3359e0, C3709X9 c3709x9) {
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        AbstractC10379bz0.m10865q(c3359e0, "adUnitCommonData");
        AbstractC10379bz0.m10865q(c3709x9, C5383v8.f38082p);
        return new C3673V9(c5005g0, z, c3359e0, c3709x9);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public C5005g0 mo17624b() {
        return this.f30044u;
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: c */
    public String mo17626c() {
        return this.f30048y;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3673V9)) {
            return false;
        }
        C3673V9 c3673v9 = (C3673V9) obj;
        return AbstractC10379bz0.m10859k(this.f30044u, c3673v9.f30044u) && this.f30045v == c3673v9.f30045v && AbstractC10379bz0.m10859k(this.f30046w, c3673v9.f30046w) && AbstractC10379bz0.m10859k(this.f30047x, c3673v9.f30047x);
    }

    public int hashCode() {
        return this.f30047x.hashCode() + ((this.f30046w.hashCode() + AbstractC13186t92.m34587e(this.f30044u.hashCode() * 31, 31, this.f30045v)) * 31);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: k */
    public String mo17627k() {
        return this.f30049z;
    }

    public String toString() {
        return "InterstitialAdUnitData(adProperties=" + this.f30044u + ", isPublisherLoad=" + this.f30045v + ", adUnitCommonData=" + this.f30046w + ", configs=" + this.f30047x + ")";
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: v */
    public boolean mo18273v() {
        return this.f30045v;
    }

    /* renamed from: x */
    public final C5005g0 m19923x() {
        return this.f30044u;
    }

    /* renamed from: y */
    public final boolean m19924y() {
        return this.f30045v;
    }

    /* renamed from: z */
    public final C3359E0 m19925z() {
        return this.f30046w;
    }

    /* renamed from: a */
    public static /* synthetic */ C3673V9 m19918a(C3673V9 c3673v9, C5005g0 c5005g0, boolean z, C3359E0 c3359e0, C3709X9 c3709x9, int i, Object obj) {
        if ((i & 1) != 0) {
            c5005g0 = c3673v9.f30044u;
        }
        if ((i & 2) != 0) {
            z = c3673v9.f30045v;
        }
        if ((i & 4) != 0) {
            c3359e0 = c3673v9.f30046w;
        }
        if ((i & 8) != 0) {
            c3709x9 = c3673v9.f30047x;
        }
        return c3673v9.m19922a(c5005g0, z, c3359e0, c3709x9);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public JSONObject mo17625b(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        JSONObject interstitialSettings = networkSettings.getInterstitialSettings();
        AbstractC10379bz0.m10864p(interstitialSettings, "getInterstitialSettings(...)");
        return interstitialSettings;
    }
}
