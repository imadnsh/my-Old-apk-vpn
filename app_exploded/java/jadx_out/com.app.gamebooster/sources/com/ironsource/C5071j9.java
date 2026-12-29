package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.j9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5071j9 {

    /* renamed from: b */
    private static final a f35331b = new a(null);

    /* renamed from: c */
    @Deprecated
    public static final String f35332c = "mismatch";

    /* renamed from: a */
    private final C3540O1 f35333a;

    /* renamed from: com.ironsource.j9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5071j9() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final void m22101a(String str, Class<?> cls) {
        AbstractC10379bz0.m10865q(str, "subscriberId");
        AbstractC10379bz0.m10865q(cls, "listenerClass");
        m22099a(this, EnumC3544O5.f29167L3, str, cls, null, 8, null);
    }

    public C5071j9(C3540O1 c3540o1) {
        AbstractC10379bz0.m10865q(c3540o1, "appEventsManager");
        this.f35333a = c3540o1;
    }

    /* renamed from: a */
    public final void m22102a(String str, Class<?> cls, boolean z) {
        AbstractC10379bz0.m10865q(str, "subscriberId");
        AbstractC10379bz0.m10865q(cls, "listenerClass");
        m22098a(EnumC3544O5.f29175M3, str, cls, z ? f35332c : null);
    }

    public /* synthetic */ C5071j9(C3540O1 c3540o1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4957dc.f34873x.m21537d().mo20263q() : c3540o1);
    }

    /* renamed from: a */
    public final void m22100a(Class<?> cls) {
        AbstractC10379bz0.m10865q(cls, "listenerClass");
        m22099a(this, EnumC3544O5.f29183N3, null, cls, null, 8, null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m22099a(C5071j9 c5071j9, EnumC3544O5 enumC3544O5, String str, Class cls, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        c5071j9.m22098a(enumC3544O5, str, cls, str2);
    }

    /* renamed from: a */
    private final void m22098a(EnumC3544O5 enumC3544O5, String str, Class<?> cls, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append("subId=" + str + ",");
        }
        sb.append("name=".concat(cls.getName()));
        String sb2 = sb.toString();
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        m23043b.put(IronSourceConstants.EVENTS_EXT1, sb2);
        if (str2 != null) {
            m23043b.put("reason", str2);
        }
        this.f35333a.mo17760a(new C3526N5(enumC3544O5, m23043b));
    }
}
