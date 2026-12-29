package p000;

import com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.Vr2;

/* renamed from: ct0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C10525ct0 {

    /* renamed from: a */
    public String f42868a;

    /* renamed from: b */
    public final boolean f42869b;

    /* renamed from: c */
    public final boolean f42870c;

    /* renamed from: d */
    public final boolean f42871d;

    /* renamed from: e */
    public Vr2.EnumC1451c f42872e;

    /* renamed from: f */
    public final Double f42873f;

    /* renamed from: g */
    public int f42874g;

    /* renamed from: ct0$a */
    public static final class C6395a {
        public /* synthetic */ C6395a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C6395a() {
        }
    }

    static {
        new C6395a(null);
    }

    public C10525ct0(JSONObject jSONObject) {
        Boolean m4372a0;
        Boolean m4372a02;
        AbstractC10379bz0.m10865q(jSONObject, "jsonObject");
        this.f42869b = true;
        this.f42870c = true;
        this.f42868a = LV1.m4380f0(CreativeInfo.f40166al, jSONObject);
        this.f42873f = LV1.m4374b0("display_duration", jSONObject);
        JSONObject m4377d0 = LV1.m4377d0(ConfigNormalizerKt.STYLES, jSONObject);
        boolean z = false;
        boolean booleanValue = (m4377d0 == null || (m4372a02 = LV1.m4372a0("remove_height_margin", m4377d0)) == null) ? false : m4372a02.booleanValue();
        this.f42869b = !booleanValue;
        if (m4377d0 != null && (m4372a0 = LV1.m4372a0("remove_width_margin", m4377d0)) != null) {
            z = m4372a0.booleanValue();
        }
        this.f42870c = !z;
        this.f42871d = booleanValue;
    }
}
