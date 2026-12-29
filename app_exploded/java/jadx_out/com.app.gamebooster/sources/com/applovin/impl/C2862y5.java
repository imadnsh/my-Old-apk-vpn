package com.applovin.impl;

import android.net.Uri;
import android.os.SystemClock;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.security.ProviderInstaller;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.y5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2862y5 extends AbstractRunnableC2695n5 {

    /* renamed from: j */
    private static final AtomicBoolean f26385j = new AtomicBoolean();

    /* renamed from: g */
    private final int f26386g;

    /* renamed from: h */
    private final Object f26387h;

    /* renamed from: i */
    private b f26388i;

    /* renamed from: com.applovin.impl.y5$b */
    public interface b {
        /* renamed from: a */
        void mo14721a(JSONObject jSONObject);
    }

    /* renamed from: com.applovin.impl.y5$c */
    public class c extends AbstractRunnableC2695n5 {
        public c(C2782l c2782l) {
            super("TaskTimeoutFetchBasicSettings", c2782l, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2862y5.this.f26388i != null) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Timing out fetch basic settings...");
                }
                C2862y5.this.m15801a(new JSONObject());
            }
        }
    }

    public C2862y5(int i, C2782l c2782l, b bVar) {
        super("TaskFetchBasicSettings", c2782l, true);
        this.f26387h = new Object();
        this.f26386g = i;
        this.f26388i = bVar;
    }

    /* renamed from: b */
    private HashMap m15802b(String str) {
        return m15799a(str, 0L, 0, null, null);
    }

    /* renamed from: f */
    private String m15803f() {
        return AbstractC2747s0.m14030a((String) this.f25138a.m14652a(C2548c5.f23719k0), "5.0/i", m13518b());
    }

    /* renamed from: g */
    private String m15804g() {
        return AbstractC2747s0.m14030a((String) this.f25138a.m14652a(C2548c5.f23710j0), "5.0/i", m13518b());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:0|1|(2:2|3)|(37:5|(1:7)|8|(1:10)|11|(1:13)|14|(1:16)|17|(1:19)|20|(1:22)(1:75)|(1:26)|27|(1:29)|30|(1:32)|33|34|(1:36)|38|(1:44)|45|(1:50)|51|(1:53)|54|(1:56)|57|(1:59)|60|(1:62)|63|(1:67)|68|(1:70)|72)|76|8|(0)|11|(0)|14|(0)|17|(0)|20|(0)(0)|(2:24|26)|27|(0)|30|(0)|33|34|(0)|38|(3:40|42|44)|45|(2:48|50)|51|(0)|54|(0)|57|(0)|60|(0)|63|(2:65|67)|68|(0)|72) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00a1 A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ae A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x013d A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0151 A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0161 A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x019c A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x022f A[Catch: JSONException -> 0x0062, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0251 A[Catch: all -> 0x0270, TRY_LEAVE, TryCatch #0 {all -> 0x0270, blocks: (B:34:0x023e, B:36:0x0251), top: B:33:0x023e }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0309 A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0324 A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x033f A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0361 A[Catch: JSONException -> 0x0062, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x039e A[Catch: JSONException -> 0x0062, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0062, blocks: (B:3:0x0041, B:5:0x0053, B:8:0x0072, B:10:0x00a1, B:11:0x00a6, B:13:0x00ae, B:14:0x00b3, B:16:0x013d, B:17:0x0145, B:19:0x0151, B:20:0x0159, B:22:0x0161, B:24:0x016f, B:26:0x0175, B:27:0x0186, B:29:0x019c, B:30:0x01a1, B:32:0x022f, B:38:0x0270, B:40:0x02ac, B:42:0x02b6, B:44:0x02be, B:45:0x02c7, B:48:0x02e3, B:50:0x02eb, B:51:0x02f9, B:53:0x0309, B:54:0x0314, B:56:0x0324, B:57:0x032f, B:59:0x033f, B:60:0x034a, B:62:0x0361, B:63:0x0367, B:65:0x0373, B:67:0x0379, B:68:0x037e, B:70:0x039e, B:76:0x0065), top: B:2:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject m15805e() {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2862y5.m15805e():org.json.JSONObject");
    }

    /* renamed from: h */
    public Map m15806h() {
        HashMap hashMap = new HashMap();
        if (!((Boolean) this.f25138a.m14652a(C2548c5.f23508K5)).booleanValue() && !((Boolean) this.f25138a.m14652a(C2548c5.f23500J5)).booleanValue()) {
            hashMap.put(C5626m.f40488x, UUID.randomUUID().toString());
        }
        if (!((Boolean) this.f25138a.m14652a(C2548c5.f23814u5)).booleanValue()) {
            hashMap.put("sdk_key", this.f25138a.m14692k0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.f25138a.m14703r(), hashMap);
        Boolean m13775b = AbstractC2727q0.m13769b().m13775b(m13514a());
        if (m13775b != null) {
            hashMap.put("huc", m13775b.toString());
        }
        Boolean m13775b2 = AbstractC2727q0.m13771c().m13775b(m13514a());
        if (m13775b2 != null) {
            hashMap.put("aru", m13775b2.toString());
        }
        Boolean m13775b3 = AbstractC2727q0.m13764a().m13775b(m13514a());
        if (m13775b3 != null) {
            hashMap.put("dns", m13775b3.toString());
        }
        return hashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!AbstractC2710p0.m13664f() && f26385j.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(C2782l.m14609p());
            } catch (Throwable th) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15051a(this.f25139b, "Cannot update security provider", th);
                }
            }
        }
        this.f25138a.m14716x0().m12568d(C2595h2.f24308i, m15802b(m15804g()));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C2797a mo14918a = C2797a.m14888a(this.f25138a).mo14920b(m15804g()).mo14914a(m15803f()).mo14921b(m15806h()).mo14916a(m15805e()).mo14922b(((Boolean) this.f25138a.m14652a(C2548c5.f23604W5)).booleanValue()).mo14924c("POST").mo14913a((Object) new JSONObject()).mo14911a(((Integer) this.f25138a.m14652a(C2548c5.f23722k3)).intValue()).mo14919b(((Integer) this.f25138a.m14652a(C2548c5.f23749n3)).intValue()).mo14923c(((Integer) this.f25138a.m14652a(C2548c5.f23713j3)).intValue()).m14927e(((Boolean) this.f25138a.m14652a(C2548c5.f23830w3)).booleanValue()).mo14912a(AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23858z5)).intValue())).m14928f(true).mo14918a();
        this.f25138a.m14706s0().m12643a(new c(this.f25138a), C2609i6.b.TIMEOUT, ((Integer) this.f25138a.m14652a(r3)).intValue() + 250);
        a aVar = new a(mo14918a, this.f25138a, m13521d(), elapsedRealtime);
        aVar.m14006c(C2548c5.f23710j0);
        aVar.m14005b(C2548c5.f23719k0);
        this.f25138a.m14706s0().m12641a(aVar);
    }

    /* renamed from: com.applovin.impl.y5$a */
    public class a extends AbstractC2743r6 {

        /* renamed from: n */
        final /* synthetic */ long f26389n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2797a c2797a, C2782l c2782l, boolean z, long j) {
            super(c2797a, c2782l, z);
            this.f26389n = j;
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f26389n;
            C2862y5.this.m15801a(jSONObject);
            this.f25138a.m14716x0().m12568d(C2595h2.f24311j, C2862y5.this.m15799a(str, elapsedRealtime, i, jSONObject, null));
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to fetch basic SDK settings: server returned " + i);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f26389n;
            C2862y5.this.m15801a(jSONObject != null ? jSONObject : new JSONObject());
            this.f25138a.m14716x0().m12568d(C2595h2.f24314k, C2862y5.this.m15799a(str, elapsedRealtime, i, jSONObject, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HashMap m15799a(String str, long j, int i, JSONObject jSONObject, String str2) {
        Uri build = Uri.parse(str).buildUpon().clearQuery().build();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, C5126m4.j.f36009D, build.getHost());
        if (jSONObject != null) {
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "auto_init_adapters", null);
            if (jSONArray != null) {
                JsonUtils.putInt(jSONObject2, "signal_provider_count", jSONArray.length());
            }
            if (jSONArray2 != null) {
                JsonUtils.putInt(jSONObject2, "auto_init_adapter_count", jSONArray2.length());
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("attempt_number", Integer.toString(this.f26386g));
        hashMap.put("error_message", str2);
        hashMap.put("url", build.toString());
        hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, jSONObject2.toString());
        hashMap.put("duration_ms", Long.toString(j));
        hashMap.put(BackendInternalErrorDeserializer.CODE, Integer.toString(i));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15801a(JSONObject jSONObject) {
        b bVar;
        synchronized (this.f26387h) {
            bVar = this.f26388i;
            this.f26388i = null;
        }
        if (bVar != null) {
            bVar.mo14721a(jSONObject);
        }
    }
}
