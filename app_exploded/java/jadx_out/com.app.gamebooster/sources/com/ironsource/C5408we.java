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

/* renamed from: com.ironsource.we */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5408we extends AbstractC3377F0 {

    /* renamed from: A */
    public static final a f38174A = new a(null);

    /* renamed from: u */
    private final C5005g0 f38175u;

    /* renamed from: v */
    private final boolean f38176v;

    /* renamed from: w */
    private final C3359E0 f38177w;

    /* renamed from: x */
    private final C5445ye f38178x;

    /* renamed from: y */
    private final String f38179y;

    /* renamed from: z */
    private final String f38180z;

    /* renamed from: com.ironsource.we$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C5408we m24616a(C5005g0 c5005g0, C5133mb c5133mb, boolean z) {
            List<C3640Tc> list;
            C5115lf m18539d;
            AbstractC10379bz0.m10865q(c5005g0, "adProperties");
            AbstractC3377F0.a aVar = AbstractC3377F0.f28352s;
            C4949d4 m22334c = (c5133mb == null || (m18539d = c5133mb.m18539d()) == null) ? null : m18539d.m22334c();
            C5445ye m21366f = m22334c != null ? m22334c.m21366f() : null;
            if (m21366f == null) {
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
            return new C5408we(c5005g0, z, new C3359E0(m23066f, arrayList, m18352b), m21366f);
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C5408we(com.ironsource.C5005g0 r22, boolean r23, com.ironsource.C3359E0 r24, com.ironsource.C5445ye r25) {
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
            com.ironsource.J2 r6 = r2.m24855k()
            java.lang.String r7 = "getRewardedVideoAuctionSettings(...)"
            p000.AbstractC10379bz0.m10864p(r6, r7)
            int r7 = r2.m24851g()
            int r8 = r2.m24852h()
            boolean r9 = r2.m24854j()
            int r10 = r2.m24846b()
            int r11 = r2.m24847c()
            com.ironsource.U0 r12 = new com.ironsource.U0
            com.ironsource.U0$a r13 = com.ironsource.C3646U0.a.MANUAL
            com.ironsource.J2 r14 = r2.m24855k()
            long r14 = r14.m18676j()
            com.ironsource.J2 r16 = r2.m24855k()
            long r16 = r16.m18668b()
            r18 = -1
            r12.<init>(r13, r14, r16, r18)
            long r13 = r2.m24856l()
            boolean r15 = r2.m24850f()
            boolean r16 = r2.m24859o()
            boolean r17 = r2.m24858n()
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r18 = 0
            r0 = r21
            r2 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.f38175u = r1
            r0.f38176v = r2
            r1 = r24
            r0.f38177w = r1
            r2 = r25
            r0.f38178x = r2
            java.lang.String r1 = "RV"
            r0.f38179y = r1
            java.lang.String r1 = "MADU_RV"
            r0.f38180z = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C5408we.<init>(com.ironsource.g0, boolean, com.ironsource.E0, com.ironsource.ye):void");
    }

    /* renamed from: A */
    public final C5445ye m24609A() {
        return this.f38178x;
    }

    /* renamed from: B */
    public final C3359E0 m24610B() {
        return this.f38177w;
    }

    /* renamed from: C */
    public final C5445ye m24611C() {
        return this.f38178x;
    }

    /* renamed from: a */
    public final C5408we m24612a(C5005g0 c5005g0, boolean z, C3359E0 c3359e0, C5445ye c5445ye) {
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        AbstractC10379bz0.m10865q(c3359e0, "adUnitCommonData");
        AbstractC10379bz0.m10865q(c5445ye, C5383v8.f38082p);
        return new C5408we(c5005g0, z, c3359e0, c5445ye);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public C5005g0 mo17624b() {
        return this.f38175u;
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: c */
    public String mo17626c() {
        return this.f38179y;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5408we)) {
            return false;
        }
        C5408we c5408we = (C5408we) obj;
        return AbstractC10379bz0.m10859k(this.f38175u, c5408we.f38175u) && this.f38176v == c5408we.f38176v && AbstractC10379bz0.m10859k(this.f38177w, c5408we.f38177w) && AbstractC10379bz0.m10859k(this.f38178x, c5408we.f38178x);
    }

    public int hashCode() {
        return this.f38178x.hashCode() + ((this.f38177w.hashCode() + AbstractC13186t92.m34587e(this.f38175u.hashCode() * 31, 31, this.f38176v)) * 31);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: k */
    public String mo17627k() {
        return this.f38180z;
    }

    public String toString() {
        return "RewardedAdUnitData(adProperties=" + this.f38175u + ", isPublisherLoad=" + this.f38176v + ", adUnitCommonData=" + this.f38177w + ", configs=" + this.f38178x + ")";
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: v */
    public boolean mo18273v() {
        return this.f38176v;
    }

    /* renamed from: x */
    public final C5005g0 m24613x() {
        return this.f38175u;
    }

    /* renamed from: y */
    public final boolean m24614y() {
        return this.f38176v;
    }

    /* renamed from: z */
    public final C3359E0 m24615z() {
        return this.f38177w;
    }

    /* renamed from: a */
    public static /* synthetic */ C5408we m24608a(C5408we c5408we, C5005g0 c5005g0, boolean z, C3359E0 c3359e0, C5445ye c5445ye, int i, Object obj) {
        if ((i & 1) != 0) {
            c5005g0 = c5408we.f38175u;
        }
        if ((i & 2) != 0) {
            z = c5408we.f38176v;
        }
        if ((i & 4) != 0) {
            c3359e0 = c5408we.f38177w;
        }
        if ((i & 8) != 0) {
            c5445ye = c5408we.f38178x;
        }
        return c5408we.m24612a(c5005g0, z, c3359e0, c5445ye);
    }

    @Override // com.ironsource.AbstractC3377F0
    /* renamed from: b */
    public JSONObject mo17625b(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        JSONObject rewardedVideoSettings = networkSettings.getRewardedVideoSettings();
        AbstractC10379bz0.m10864p(rewardedVideoSettings, "getRewardedVideoSettings(...)");
        return rewardedVideoSettings;
    }
}
