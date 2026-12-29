package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.IronSource;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Date;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.O */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3538O {

    /* renamed from: f */
    public static final a f29045f = new a(null);

    /* renamed from: g */
    public static final String f29046g = "0";

    /* renamed from: h */
    public static final String f29047h = "0";

    /* renamed from: i */
    public static final String f29048i = "0";

    /* renamed from: j */
    public static final String f29049j = "0";

    /* renamed from: a */
    private final C4955da f29050a;

    /* renamed from: b */
    private EnumC5051i8 f29051b;

    /* renamed from: c */
    private String f29052c;

    /* renamed from: d */
    private EnumC5394w0 f29053d;

    /* renamed from: e */
    private double f29054e;

    /* renamed from: com.ironsource.O$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3538O(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        this.f29050a = c4955da;
        this.f29051b = EnumC5051i8.f35246c;
        this.f29052c = "0";
        this.f29053d = EnumC5394w0.f38111a;
        this.f29054e = new Date().getTime() / 1000.0d;
    }

    /* renamed from: a */
    public final C4955da m19207a() {
        return this.f29050a;
    }

    /* renamed from: b */
    public final IronSource.EnumC5137a m19212b() {
        return this.f29050a.m21453i() ? IronSource.EnumC5137a.BANNER : this.f29050a.m21458n() ? IronSource.EnumC5137a.REWARDED_VIDEO : IronSource.EnumC5137a.INTERSTITIAL;
    }

    /* renamed from: c */
    public final String m19213c() {
        String m21449e = this.f29050a.m21449e();
        AbstractC10379bz0.m10864p(m21449e, "getId(...)");
        return m21449e;
    }

    /* renamed from: d */
    public final C4955da m19214d() {
        return this.f29050a;
    }

    /* renamed from: e */
    public final EnumC5051i8 m19215e() {
        return this.f29051b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3538O)) {
            return false;
        }
        C3538O c3538o = (C3538O) obj;
        return AbstractC10379bz0.m10859k(m19213c(), c3538o.m19213c()) && AbstractC10379bz0.m10859k(m19217g(), c3538o.m19217g()) && m19212b() == c3538o.m19212b() && AbstractC10379bz0.m10859k(m19219i(), c3538o.m19219i()) && this.f29051b == c3538o.f29051b && AbstractC10379bz0.m10859k(this.f29052c, c3538o.f29052c) && this.f29053d == c3538o.f29053d;
    }

    /* renamed from: f */
    public final EnumC5394w0 m19216f() {
        return this.f29053d;
    }

    /* renamed from: g */
    public final String m19217g() {
        String m21447c = this.f29050a.m21447c();
        return m21447c == null ? "0" : m21447c;
    }

    /* renamed from: h */
    public final String m19218h() {
        return this.f29052c;
    }

    public int hashCode() {
        return Objects.hash(m19213c(), m19217g(), m19212b(), m19219i(), this.f29051b, this.f29052c, this.f29053d, Double.valueOf(this.f29054e));
    }

    /* renamed from: i */
    public final String m19219i() {
        String m21451g = this.f29050a.m21451g();
        AbstractC10379bz0.m10864p(m21451g, "getName(...)");
        return m21451g;
    }

    /* renamed from: j */
    public final double m19220j() {
        return this.f29054e;
    }

    public String toString() {
        String jSONObject = IronSourceNetworkBridge.jsonObjectInit().put("adId", m19213c()).put("advertiserBundleId", this.f29052c).put("adProvider", this.f29051b.ordinal()).put("adStatus", this.f29053d.ordinal()).put("lastStatusUpdateTimeStamp", (long) this.f29054e).put("adUnitId", m19217g()).put(C5216o9.f36907f, m19212b().toString()).put("instanceId", m19219i()).toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }

    /* renamed from: a */
    public final C3538O m19206a(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        return new C3538O(c4955da);
    }

    /* renamed from: a */
    public static /* synthetic */ C3538O m19205a(C3538O c3538o, C4955da c4955da, int i, Object obj) {
        if ((i & 1) != 0) {
            c4955da = c3538o.f29050a;
        }
        return c3538o.m19206a(c4955da);
    }

    /* renamed from: a */
    public final void m19209a(EnumC5051i8 enumC5051i8) {
        AbstractC10379bz0.m10865q(enumC5051i8, "<set-?>");
        this.f29051b = enumC5051i8;
    }

    /* renamed from: a */
    public final void m19211a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f29052c = str;
    }

    /* renamed from: a */
    public final void m19210a(EnumC5394w0 enumC5394w0) {
        AbstractC10379bz0.m10865q(enumC5394w0, "<set-?>");
        this.f29053d = enumC5394w0;
    }

    /* renamed from: a */
    public final void m19208a(double d) {
        this.f29054e = d;
    }
}
