package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5122m0 {

    /* renamed from: b */
    private static final a f35720b = new a(null);

    /* renamed from: c */
    @Deprecated
    public static final String f35721c = "impression start while ad showing";

    /* renamed from: d */
    @Deprecated
    public static final String f35722d = "impression end while no ad showing";

    /* renamed from: a */
    private final C3540O1 f35723a;

    /* renamed from: com.ironsource.m0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5122m0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final void m22386a() {
        m22385a(f35722d);
    }

    /* renamed from: b */
    public final void m22387b() {
        m22385a(f35721c);
    }

    public C5122m0(C3540O1 c3540o1) {
        AbstractC10379bz0.m10865q(c3540o1, "appEventsManager");
        this.f35723a = c3540o1;
    }

    /* renamed from: a */
    private final void m22385a(String str) {
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        m23043b.put("reason", str);
        this.f35723a.mo17760a(new C3526N5(EnumC3544O5.f29207Q3, m23043b));
    }

    public /* synthetic */ C5122m0(C3540O1 c3540o1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4957dc.f34873x.m21537d().mo20263q() : c3540o1);
    }
}
