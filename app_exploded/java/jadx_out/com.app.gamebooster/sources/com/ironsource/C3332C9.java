package com.ironsource;

import android.content.Context;
import com.ironsource.C5115lf;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.C9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3332C9 {

    /* renamed from: a */
    public static final a f28219a = new a(null);

    /* renamed from: com.ironsource.C9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        private final JSONObject m17913a(Context context) {
            try {
                return IronSourceNetworkBridge.jsonObjectInit(IronSourceUtils.m23062e(context));
            } catch (JSONException unused) {
                return IronSourceNetworkBridge.jsonObjectInit();
            }
        }

        /* renamed from: b */
        public final boolean m17914b(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            C3524N3 m17916d = m17916d(context);
            return m17916d.m19097d().length() > 0 && m17916d.m19098e().length() > 0;
        }

        /* renamed from: c */
        public final C5115lf m17915c(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            C3524N3 m17916d = m17916d(context);
            if (m17916d.m19097d().length() <= 0 || m17916d.m19098e().length() <= 0) {
                m17916d = null;
            }
            if (m17916d == null) {
                return null;
            }
            C5115lf c5115lf = new C5115lf(context, m17916d.m19097d(), m17916d.m19099f(), m17916d.m19098e());
            c5115lf.m22333a(C5115lf.a.CACHE);
            return c5115lf;
        }

        /* renamed from: d */
        public final C3524N3 m17916d(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            JSONObject m17913a = m17913a(context);
            String optString = m17913a.optString("appKey");
            String optString2 = m17913a.optString("userId");
            String optString3 = m17913a.optString(C5115lf.f35640n);
            AbstractC10379bz0.m10862n(optString);
            AbstractC10379bz0.m10862n(optString2);
            AbstractC10379bz0.m10862n(optString3);
            return new C3524N3(optString, optString2, optString3);
        }

        private a() {
        }
    }

    /* renamed from: a */
    public static final boolean m17910a(Context context) {
        return f28219a.m17914b(context);
    }

    /* renamed from: b */
    public static final C5115lf m17911b(Context context) {
        return f28219a.m17915c(context);
    }

    /* renamed from: c */
    public static final C3524N3 m17912c(Context context) {
        return f28219a.m17916d(context);
    }
}
