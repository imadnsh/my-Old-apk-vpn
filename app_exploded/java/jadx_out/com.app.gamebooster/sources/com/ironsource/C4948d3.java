package com.ironsource;

import com.ironsource.AbstractC3377F0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C5175o;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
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

/* renamed from: com.ironsource.d3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4948d3 extends AbstractC3377F0 {

    /* renamed from: A */
    public static final a f34824A = new a(null);

    /* renamed from: u */
    private final C3757a3 f34825u;

    /* renamed from: v */
    private final boolean f34826v;

    /* renamed from: w */
    private final C3359E0 f34827w;

    /* renamed from: x */
    private final C5103l3 f34828x;

    /* renamed from: y */
    private final String f34829y;

    /* renamed from: z */
    private final String f34830z;

    /* renamed from: com.ironsource.d3$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C4948d3 m21360a(C3757a3 c3757a3, C5133mb c5133mb, boolean z) {
            List<C3640Tc> list;
            C5115lf m18539d;
            AbstractC10379bz0.m10865q(c3757a3, "adProperties");
            AbstractC3377F0.a aVar = AbstractC3377F0.f28352s;
            C4949d4 m22334c = (c5133mb == null || (m18539d = c5133mb.m18539d()) == null) ? null : m18539d.m22334c();
            C5103l3 m21363c = m22334c != null ? m22334c.m21363c() : null;
            if (m21363c == null) {
                throw new IllegalStateException("Error getting " + c3757a3.m21756a() + " configurations");
            }
            if (c5133mb == null || (list = c5133mb.m22431d(c3757a3.m21761e(), c3757a3.m21759c())) == null) {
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
            return new C4948d3(c3757a3, z, new C3359E0(m23066f, arrayList, m18352b), m21363c);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C4948d3(com.ironsource.C3757a3 r22, boolean r23, com.ironsource.C3359E0 r24, com.ironsource.C5103l3 r25) {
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
            com.ironsource.J2 r6 = r2.m22229d()
            java.lang.String r7 = "getBannerAuctionSettings(...)"
            p000.AbstractC10379bz0.m10864p(r6, r7)
            int r7 = r2.m22224a()
            long r8 = r2.m22227b()
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10
            long r8 = r8 / r10
            int r8 = (int) r8
            boolean r9 = r2.m22228c()
            int r10 = r2.m22231f()
            com.ironsource.U0 r11 = new com.ironsource.U0
            com.ironsource.U0$a r12 = com.ironsource.C3646U0.a.MANUAL_WITH_AUTOMATIC_RELOAD
            com.ironsource.J2 r13 = r2.m22229d()
            long r13 = r13.m18676j()
            com.ironsource.J2 r15 = r2.m22229d()
            long r15 = r15.m18668b()
            int r0 = r2.m22233h()
            long r0 = (long) r0
            r17 = 1000(0x3e8, double:4.94E-321)
            long r17 = r17 * r0
            r11.<init>(r12, r13, r15, r17)
            long r13 = r2.m22230e()
            boolean r15 = r2.m22237l()
            boolean r16 = r2.m22239n()
            boolean r17 = r2.m22238m()
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r12 = r11
            r11 = -1
            r18 = 0
            r0 = r21
            r1 = r22
            r2 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.f34825u = r1
            r0.f34826v = r2
            r1 = r24
            r0.f34827w = r1
            r2 = r25
            r0.f34828x = r2
            java.lang.String r1 = "BN"
            r0.f34829y = r1
            java.lang.String r1 = "MADU_BN"
            r0.f34830z = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C4948d3.<init>(com.ironsource.a3, boolean, com.ironsource.E0, com.ironsource.l3):void");
    }

    /* renamed from: A */
    public final C5103l3 m21352A() {
        return this.f34828x;
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C3757a3 mo17624b() {
        return this.f34825u;
    }

    /* renamed from: C */
    public final C3359E0 m21354C() {
        return this.f34827w;
    }

    /* renamed from: D */
    public final C5103l3 m21355D() {
        return this.f34828x;
    }

    /* renamed from: a */
    public final C4948d3 m21356a(C3757a3 c3757a3, boolean z, C3359E0 c3359e0, C5103l3 c5103l3) {
        AbstractC10379bz0.m10865q(c3757a3, "adProperties");
        AbstractC10379bz0.m10865q(c3359e0, "adUnitCommonData");
        AbstractC10379bz0.m10865q(c5103l3, C5383v8.f38082p);
        return new C4948d3(c3757a3, z, c3359e0, c5103l3);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: c */
    public String mo17626c() {
        return this.f34829y;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4948d3)) {
            return false;
        }
        C4948d3 c4948d3 = (C4948d3) obj;
        return AbstractC10379bz0.m10859k(this.f34825u, c4948d3.f34825u) && this.f34826v == c4948d3.f34826v && AbstractC10379bz0.m10859k(this.f34827w, c4948d3.f34827w) && AbstractC10379bz0.m10859k(this.f34828x, c4948d3.f34828x);
    }

    public int hashCode() {
        return this.f34828x.hashCode() + ((this.f34827w.hashCode() + AbstractC13186t92.m34587e(this.f34825u.hashCode() * 31, 31, this.f34826v)) * 31);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: k */
    public String mo17627k() {
        return this.f34830z;
    }

    public String toString() {
        return "BannerAdUnitData(adProperties=" + this.f34825u + ", isPublisherLoad=" + this.f34826v + ", adUnitCommonData=" + this.f34827w + ", configs=" + this.f34828x + ")";
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: v */
    public boolean mo18273v() {
        return this.f34826v;
    }

    /* renamed from: x */
    public final C3757a3 m21357x() {
        return this.f34825u;
    }

    /* renamed from: y */
    public final boolean m21358y() {
        return this.f34826v;
    }

    /* renamed from: z */
    public final C3359E0 m21359z() {
        return this.f34827w;
    }

    /* renamed from: a */
    public static /* synthetic */ C4948d3 m21351a(C4948d3 c4948d3, C3757a3 c3757a3, boolean z, C3359E0 c3359e0, C5103l3 c5103l3, int i, Object obj) {
        if ((i & 1) != 0) {
            c3757a3 = c4948d3.f34825u;
        }
        if ((i & 2) != 0) {
            z = c4948d3.f34826v;
        }
        if ((i & 4) != 0) {
            c3359e0 = c4948d3.f34827w;
        }
        if ((i & 8) != 0) {
            c5103l3 = c4948d3.f34828x;
        }
        return c4948d3.m21356a(c3757a3, z, c3359e0, c5103l3);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public JSONObject mo17625b(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        JSONObject bannerSettings = networkSettings.getBannerSettings();
        AbstractC10379bz0.m10864p(bannerSettings, "getBannerSettings(...)");
        return bannerSettings;
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: a */
    public AdData mo18250a(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(mo17625b(networkSettings), mo17624b().m21756a(), m18270s(), new C5175o(ContextProvider.getInstance().getApplicationContext(), new C5356u0().m24335b(mo17624b().m20407i())));
        AbstractC10379bz0.m10864p(createAdDataForNetworkAdapter, "createAdDataForNetworkAdapter(...)");
        return createAdDataForNetworkAdapter;
    }
}
