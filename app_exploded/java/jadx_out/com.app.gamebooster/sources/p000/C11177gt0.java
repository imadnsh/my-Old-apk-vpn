package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* renamed from: gt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11177gt0 {

    /* renamed from: a */
    public final String f45886a;

    /* renamed from: b */
    public final float f45887b;

    /* renamed from: c */
    public final boolean f45888c;

    /* renamed from: gt0$a */
    public static final class C6658a {
        public /* synthetic */ C6658a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C6658a() {
        }
    }

    static {
        new C6658a(null);
    }

    public C11177gt0(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "json");
        String string = jSONObject.getString("name");
        AbstractC10379bz0.m10864p(string, "getString(...)");
        this.f45886a = string;
        this.f45887b = jSONObject.has("weight") ? (float) jSONObject.getDouble("weight") : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f45888c = jSONObject.has("unique") && jSONObject.getBoolean("unique");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessageOutcome{name='");
        sb.append(this.f45886a);
        sb.append("', weight=");
        sb.append(this.f45887b);
        sb.append(", unique=");
        return GD0.m2532n(sb, this.f45888c, '}');
    }
}
