package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.analytics.events.CrashEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;

/* renamed from: com.ironsource.G1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3396G1 {

    /* renamed from: c */
    @Deprecated
    public static final int f28464c = 80;

    /* renamed from: a */
    private final C3540O1 f28466a;

    /* renamed from: b */
    private static final a f28463b = new a(null);

    /* renamed from: d */
    private static final char[] f28465d = {FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX, C3597R5.f29677U, '{'};

    /* renamed from: com.ironsource.G1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final char[] m18412a() {
            return C3396G1.f28465d;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3396G1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C3396G1(C3540O1 c3540o1) {
        AbstractC10379bz0.m10865q(c3540o1, "appEventsManager");
        this.f28466a = c3540o1;
    }

    /* renamed from: a */
    public final void m18410a(C3468K1 c3468k1) {
        AbstractC10379bz0.m10865q(c3468k1, CrashEvent.f40716e);
        StringBuilder sb = new StringBuilder();
        sb.append("sig=" + c3468k1.m18758u() + ";");
        sb.append("nf=" + c3468k1.m18759v() + ";");
        sb.append("sdkAt=" + c3468k1.m18761x() + ";");
        sb.append("imp=" + c3468k1.m18754q() + ";");
        sb.append("exit=" + c3468k1.m18753p() + ";");
        sb.append("at=" + c3468k1.m18750m() + ";");
        sb.append("lag=" + c3468k1.m18756s() + ";");
        sb.append("seq=" + c3468k1.m18757t() + ";");
        sb.append("gh=e91a995;");
        sb.append("proc=" + c3468k1.m18755r() + ";");
        sb.append("desc=" + m18408a(c3468k1.m18752o()) + ";");
        sb.append("top=" + c3468k1.m18760w());
        String sb2 = sb.toString();
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        m23043b.put("reason", c3468k1.m18751n());
        m23043b.put(IronSourceConstants.EVENTS_EXT1, sb2);
        this.f28466a.mo17760a(new C3526N5(EnumC3544O5.f29191O3, m23043b));
    }

    public /* synthetic */ C3396G1(C3540O1 c3540o1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4957dc.f34873x.m21537d().mo20263q() : c3540o1);
    }

    /* renamed from: a */
    public final void m18411a(C3486L1 c3486l1) {
        AbstractC10379bz0.m10865q(c3486l1, "summary");
        StringBuilder sb = new StringBuilder();
        sb.append("total=" + c3486l1.m18910j() + ";");
        sb.append("noTrace=" + c3486l1.m18912l() + ";");
        sb.append("notOurs=" + c3486l1.m18911k() + ";");
        sb.append("stale=" + c3486l1.m18908h() + ";");
        sb.append("staleUnk=" + c3486l1.m18909i() + ";");
        sb.append("reported=" + c3486l1.m18907g() + ";");
        sb.append("gh=e91a995");
        String sb2 = sb.toString();
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        m23043b.put(IronSourceConstants.EVENTS_EXT1, sb2);
        this.f28466a.mo17760a(new C3526N5(EnumC3544O5.f29199P3, m23043b));
    }

    /* renamed from: a */
    private final String m18408a(String str) {
        List m35613Y0 = AbstractC13814x12.m35613Y0(AbstractC13814x12.m35620f1(str, '('), new char[]{' '});
        ArrayList arrayList = new ArrayList();
        loop0: for (Object obj : m35613Y0) {
            String str2 = (String) obj;
            for (char c : f28465d) {
                if (AbstractC13814x12.m35632z0(str2, c)) {
                    break loop0;
                }
            }
            arrayList.add(obj);
        }
        return AbstractC13814x12.m35625k1(80, AbstractC13814x12.m35628n1(AbstractC8207tz.m34802X0(arrayList, " ", null, null, null, 62)).toString());
    }
}
