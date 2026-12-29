package com.ironsource;

import java.text.DecimalFormat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.C12400oN0;

/* renamed from: com.ironsource.o9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5216o9 {

    /* renamed from: c */
    public static final a f36904c = new a(null);

    /* renamed from: d */
    public static final String f36905d = "auctionId";

    /* renamed from: e */
    public static final String f36906e = "adUnit";

    /* renamed from: f */
    public static final String f36907f = "adFormat";

    /* renamed from: g */
    public static final String f36908g = "mediationAdUnitName";

    /* renamed from: h */
    public static final String f36909h = "mediationAdUnitId";

    /* renamed from: i */
    public static final String f36910i = "country";

    /* renamed from: j */
    public static final String f36911j = "ab";

    /* renamed from: k */
    public static final String f36912k = "segmentName";

    /* renamed from: l */
    public static final String f36913l = "placement";

    /* renamed from: m */
    public static final String f36914m = "adNetwork";

    /* renamed from: n */
    public static final String f36915n = "instanceName";

    /* renamed from: o */
    public static final String f36916o = "instanceId";

    /* renamed from: p */
    public static final String f36917p = "revenue";

    /* renamed from: q */
    public static final String f36918q = "precision";

    /* renamed from: r */
    public static final String f36919r = "encryptedCPM";

    /* renamed from: s */
    public static final String f36920s = "creativeId";

    /* renamed from: a */
    private final C12400oN0 f36921a;

    /* renamed from: b */
    private final DecimalFormat f36922b;

    /* renamed from: com.ironsource.o9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5216o9(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f36921a = c12400oN0;
        this.f36922b = new DecimalFormat("#.#####");
    }

    /* renamed from: a */
    public final String m23229a() {
        return this.f36921a.m32965a();
    }

    /* renamed from: b */
    public final String m23230b() {
        return this.f36921a.m32966b();
    }

    /* renamed from: c */
    public final String m23231c() {
        return this.f36921a.m32967c();
    }

    /* renamed from: d */
    public final JSONObject m23232d() {
        return this.f36921a.m32981q();
    }

    /* renamed from: e */
    public final String m23233e() {
        return this.f36921a.m32970f();
    }

    /* renamed from: f */
    public final String m23234f() {
        return this.f36921a.m32971g();
    }

    /* renamed from: g */
    public final String m23235g() {
        return this.f36921a.m32972h();
    }

    /* renamed from: h */
    public final String m23236h() {
        return this.f36921a.m32973i();
    }

    /* renamed from: i */
    public final String m23237i() {
        return this.f36921a.m32976l();
    }

    /* renamed from: j */
    public final String m23238j() {
        return this.f36921a.m32977m();
    }

    /* renamed from: k */
    public final String m23239k() {
        return this.f36921a.m32968d();
    }

    /* renamed from: l */
    public final String m23240l() {
        return this.f36921a.m32969e();
    }

    /* renamed from: m */
    public final String m23241m() {
        String str = this.f36921a.f53958f;
        return str == null ? "" : str;
    }

    /* renamed from: n */
    public final String m23242n() {
        return this.f36921a.m32974j();
    }

    /* renamed from: o */
    public final double m23243o() {
        return this.f36921a.m32975k();
    }

    /* renamed from: p */
    public final String m23244p() {
        return this.f36921a.m32980p();
    }

    public String toString() {
        String m23233e = m23233e();
        String m23240l = m23240l();
        String m23239k = m23239k();
        String m23230b = m23230b();
        String m23234f = m23234f();
        String m23229a = m23229a();
        String m23244p = m23244p();
        String m23241m = m23241m();
        String m23231c = m23231c();
        String m23238j = m23238j();
        String m23237i = m23237i();
        m23243o();
        String format = this.f36922b.format(m23243o());
        String m23242n = m23242n();
        String m23236h = m23236h();
        String m23235g = m23235g();
        StringBuilder m34593k = AbstractC13186t92.m34593k("auctionId: '", m23233e, "', mediationAdUnitName: '", m23240l, "', mediationAdUnitId: '");
        AbstractC8323vk.m35210u(m34593k, m23239k, "', adFormat: '", m23230b, "', country: '");
        AbstractC8323vk.m35210u(m34593k, m23234f, "', ab: '", m23229a, "', segmentName: '");
        AbstractC8323vk.m35210u(m34593k, m23244p, "', placement: '", m23241m, "', adNetwork: '");
        AbstractC8323vk.m35210u(m34593k, m23231c, "', instanceName: '", m23238j, "', instanceId: '");
        AbstractC8323vk.m35210u(m34593k, m23237i, "', revenue: ", format, ", precision: '");
        AbstractC8323vk.m35210u(m34593k, m23242n, "', encryptedCPM: '", m23236h, "', creativeId: '");
        return AbstractC0804Lz.m4595l(m23235g, "'", m34593k);
    }
}
