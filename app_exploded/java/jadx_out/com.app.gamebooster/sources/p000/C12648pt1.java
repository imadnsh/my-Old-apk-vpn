package p000;

import com.ironsource.C5216o9;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: pt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12648pt1 extends Q01 {

    /* renamed from: pt1$a */
    public static final class C7921a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7921a f55166i = new C7921a();

        public C7921a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return "US";
        }
    }

    /* renamed from: pt1$b */
    public static final class C7922b extends EI0 implements InterfaceC13254te0 {
        public C7922b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return new YV0(C12648pt1.this, "tags");
        }
    }

    public C12648pt1() {
        super(null, null, 3, null);
    }

    @Override // p000.Q01
    /* renamed from: b */
    public final Q01 mo5831b(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "jsonObject");
        if (!str.equals("tags")) {
            return null;
        }
        YV0 yv0 = new YV0(this, "tags");
        Iterator<String> keys = jSONObject.keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            AbstractC10379bz0.m10862n(next);
            String string = jSONObject.getString(next);
            AbstractC10379bz0.m10864p(string, "getString(...)");
            Q01.m5820J(yv0, next, string, 12);
        }
        return yv0;
    }

    public final String getCountry() {
        return m5839s(C5216o9.f36910i, C7921a.f55166i);
    }

    public final String getLanguage() {
        return Q01.m5824r(this, "language");
    }

    public final Float getLocationAccuracy() {
        Object m5836m = m5836m("locationAccuracy", null);
        if (m5836m == null) {
            return null;
        }
        return m5836m instanceof Float ? (Float) m5836m : m5836m instanceof Double ? Float.valueOf((float) ((Number) m5836m).doubleValue()) : m5836m instanceof Integer ? Float.valueOf(((Number) m5836m).intValue()) : m5836m instanceof Long ? Float.valueOf(((Number) m5836m).longValue()) : (Float) m5836m;
    }

    public final Boolean getLocationBackground() {
        return Q01.m5822n(this, "locationBackground");
    }

    public final Double getLocationLatitude() {
        return Q01.m5823o(this, "locationLatitude");
    }

    public final Double getLocationLongitude() {
        return Q01.m5823o(this, "locationLongitude");
    }

    public final Long getLocationTimestamp() {
        return m5838q("locationTimestamp", null);
    }

    public final Integer getLocationType() {
        return m5837p("locationType", null);
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    public final YV0 getTags() {
        YV0 yv0 = (YV0) m5836m("tags", new C7922b());
        AbstractC10379bz0.m10863o(yv0, "null cannot be cast to non-null type com.onesignal.common.modeling.MapModel<T of com.onesignal.common.modeling.Model.getMapModelProperty>");
        return yv0;
    }

    public final String getTimezone() {
        return Q01.m5824r(this, "timezone");
    }
}
