package com.ironsource;

import com.ironsource.C5126m4;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.Yt2;

/* renamed from: com.ironsource.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5336t {

    /* renamed from: d */
    public static final a f37819d = new a(null);

    /* renamed from: e */
    public static final String f37820e = "capping";

    /* renamed from: f */
    public static final String f37821f = "pacing";

    /* renamed from: g */
    public static final String f37822g = "delivery";

    /* renamed from: h */
    public static final String f37823h = "progressiveLoadingConfig";

    /* renamed from: i */
    public static final String f37824i = "expiredDurationInMinutes";

    /* renamed from: j */
    public static final String f37825j = "reward";

    /* renamed from: k */
    public static final String f37826k = "name";

    /* renamed from: l */
    public static final String f37827l = "amount";

    /* renamed from: m */
    public static final String f37828m = "virtualItemName";

    /* renamed from: n */
    public static final String f37829n = "virtualItemCount";

    /* renamed from: o */
    public static final long f37830o = 60;

    /* renamed from: a */
    private final Map<String, b> f37831a;

    /* renamed from: b */
    private final b f37832b;

    /* renamed from: c */
    private final Map<String, b> f37833c;

    /* renamed from: com.ironsource.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: com.ironsource.t$b */
    public static final class b {

        /* renamed from: a */
        private final C3595R3 f37834a;

        /* renamed from: b */
        private final C5407wd f37835b;

        /* renamed from: c */
        private final C4912b5 f37836c;

        /* renamed from: d */
        private final Long f37837d;

        /* renamed from: e */
        private final C5095ke f37838e;

        /* renamed from: f */
        private final C5095ke f37839f;

        /* renamed from: g */
        private final C3713Xd f37840g;

        public b(JSONObject jSONObject) {
            C3595R3 c3595r3;
            C5407wd c5407wd;
            AbstractC10379bz0.m10865q(jSONObject, C5126m4.a.f35781v);
            C3713Xd c3713Xd = null;
            if (jSONObject.has(C5336t.f37820e)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C5336t.f37820e);
                AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
                c3595r3 = new C3595R3(jSONObject2);
            } else {
                c3595r3 = null;
            }
            this.f37834a = c3595r3;
            if (jSONObject.has(C5336t.f37821f)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(C5336t.f37821f);
                AbstractC10379bz0.m10864p(jSONObject3, "getJSONObject(...)");
                c5407wd = new C5407wd(jSONObject3);
            } else {
                c5407wd = null;
            }
            this.f37835b = c5407wd;
            this.f37836c = jSONObject.has(C5336t.f37822g) ? new C4912b5(jSONObject.getBoolean(C5336t.f37822g)) : null;
            this.f37837d = jSONObject.has(C5336t.f37824i) ? Long.valueOf(jSONObject.getLong(C5336t.f37824i)) : null;
            JSONObject optJSONObject = jSONObject.optJSONObject(C5336t.f37825j);
            this.f37838e = optJSONObject != null ? new C5095ke(optJSONObject, "name", "amount") : null;
            C5095ke c5095ke = new C5095ke(jSONObject, C5336t.f37828m, C5336t.f37829n);
            String m22211b = c5095ke.m22211b();
            this.f37839f = (m22211b == null || m22211b.length() == 0 || c5095ke.m22210a() == null) ? null : c5095ke;
            if (jSONObject.has(C5336t.f37823h)) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C5336t.f37823h);
                AbstractC10379bz0.m10864p(jSONObject4, "getJSONObject(...)");
                c3713Xd = new C3713Xd(jSONObject4);
            }
            this.f37840g = c3713Xd;
        }

        /* renamed from: a */
        public final C5095ke m24203a() {
            return this.f37838e;
        }

        /* renamed from: b */
        public final C3595R3 m24204b() {
            return this.f37834a;
        }

        /* renamed from: c */
        public final C4912b5 m24205c() {
            return this.f37836c;
        }

        /* renamed from: d */
        public final Long m24206d() {
            return this.f37837d;
        }

        /* renamed from: e */
        public final C5407wd m24207e() {
            return this.f37835b;
        }

        /* renamed from: f */
        public final C5095ke m24208f() {
            return this.f37839f;
        }

        /* renamed from: g */
        public final C3713Xd m24209g() {
            return this.f37840g;
        }
    }

    public C5336t(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "configurations");
        this.f37831a = new C3480Kd(jSONObject).m18892a(new Yt2(5));
        this.f37832b = new b(jSONObject);
        this.f37833c = new C5006g1(jSONObject).m21765a(new Yt2(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final b m24196a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "it");
        return new b(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final b m24197b(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "it");
        return new b(jSONObject);
    }

    /* renamed from: a */
    public final Map<String, b> m24200a() {
        return this.f37833c;
    }

    /* renamed from: b */
    public final b m24201b() {
        return this.f37832b;
    }

    /* renamed from: c */
    public final Map<String, b> m24202c() {
        return this.f37831a;
    }
}
