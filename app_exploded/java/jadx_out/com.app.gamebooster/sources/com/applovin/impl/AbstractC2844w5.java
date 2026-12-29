package com.applovin.impl;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.ironsource.C3335Cc;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.w5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2844w5 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    protected final C2819u f26266g;

    /* renamed from: h */
    private final String f26267h;

    public AbstractC2844w5(C2819u c2819u, String str, C2782l c2782l) {
        super(str, c2782l);
        this.f26266g = c2819u;
        this.f26267h = c2782l.m14669b();
    }

    /* renamed from: g */
    private Map m15502g() {
        HashMap hashMap = new HashMap(3);
        hashMap.put("AppLovin-Zone-Id", this.f26266g.m15266e());
        if (this.f26266g.m15267f() != null) {
            hashMap.put("AppLovin-Ad-Size", this.f26266g.m15267f().getLabel());
        }
        if (this.f26266g.m15268g() != null) {
            hashMap.put("AppLovin-Ad-Type", this.f26266g.m15268g().getLabel());
        }
        return hashMap;
    }

    /* renamed from: a */
    public abstract AbstractRunnableC2695n5 mo12113a(JSONObject jSONObject);

    /* renamed from: a */
    public void mo12114a(int i, String str) {
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Unable to fetch " + this.f26266g + " ad: server returned " + i);
        }
        this.f25138a.m14683g().m12184a(C2595h2.f24238C, this.f26266g, new AppLovinError(i, str));
    }

    /* renamed from: b */
    public void m15503b(JSONObject jSONObject) {
        AbstractC2747s0.m14043c(jSONObject, this.f25138a);
        AbstractC2747s0.m14041b(jSONObject, this.f25138a);
        AbstractC2747s0.m14032a(jSONObject, this.f25138a);
        C2819u.m15256a(jSONObject);
        this.f25138a.m14706s0().m12641a(mo12113a(jSONObject));
    }

    /* renamed from: e */
    public abstract String mo12115e();

    /* renamed from: f */
    public abstract String mo12116f();

    /* renamed from: h */
    public Map mo11999h() {
        HashMap hashMap = new HashMap(4);
        hashMap.put(BrandSafetyEvent.f40638f, this.f26266g.m15266e());
        if (this.f26266g.m15267f() != null) {
            hashMap.put("size", this.f26266g.m15267f().getLabel());
        }
        if (this.f26266g.m15268g() != null) {
            hashMap.put("require", this.f26266g.m15268g().getLabel());
        }
        return hashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC2870z4.a aVar;
        Map map;
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Fetching next ad of zone: " + this.f26266g);
        }
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23642b4)).booleanValue() && AbstractC2817t7.m15238k() && C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "User is connected to a VPN");
        }
        AbstractC2817t7.m15169a(this.f25138a, this.f25139b);
        this.f25138a.m14683g().m12184a(C2595h2.f24234A, this.f26266g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.f25138a.m14693l().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.f25138a.m14652a(C2548c5.f23767p3)).booleanValue()) {
                aVar = AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23444C5)).intValue());
                JSONObject jSONObject = new JSONObject(this.f25138a.m14612B().m14801a(mo11999h(), false, true));
                HashMap hashMap = new HashMap();
                if (!((Boolean) this.f25138a.m14652a(C2548c5.f23532N5)).booleanValue() && !((Boolean) this.f25138a.m14652a(C2548c5.f23500J5)).booleanValue()) {
                    hashMap.put(C5626m.f40488x, UUID.randomUUID().toString());
                }
                if (!((Boolean) this.f25138a.m14652a(C2548c5.f23814u5)).booleanValue()) {
                    hashMap.put("sdk_key", this.f25138a.m14692k0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
                map = hashMap;
            } else {
                AbstractC2870z4.a m15871a = AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23452D5)).intValue());
                Map m15163a = AbstractC2817t7.m15163a(this.f25138a.m14612B().m14801a(mo11999h(), false, false));
                if (!((Boolean) this.f25138a.m14652a(C2548c5.f23581T6)).booleanValue()) {
                    m15163a.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = C3335Cc.f28222a;
                    andResetCustomPostBody = null;
                }
                aVar = m15871a;
                map = m15163a;
            }
            if (AbstractC2817t7.m15233h(m13514a()) || AbstractC2817t7.m15237j(m13514a())) {
                map.putAll(this.f25138a.m14693l().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.f26267h)) {
                map.put("sts", this.f26267h);
            }
            C2797a.a m14928f = C2797a.m14888a(this.f25138a).mo14920b(mo12116f()).mo14914a(mo12115e()).mo14921b(map).mo14924c(str).mo14915a(m15502g()).mo14913a((Object) new JSONObject()).mo14911a(((Integer) this.f25138a.m14652a(C2548c5.f23668e3)).intValue()).m14925c(((Boolean) this.f25138a.m14652a(C2548c5.f23677f3)).booleanValue()).m14926d(((Boolean) this.f25138a.m14652a(C2548c5.f23686g3)).booleanValue()).mo14923c(((Integer) this.f25138a.m14652a(C2548c5.f23659d3)).intValue()).mo14912a(aVar).m14928f(true);
            if (andResetCustomPostBody != null) {
                m14928f.mo14916a(andResetCustomPostBody);
                m14928f.mo14922b(((Boolean) this.f25138a.m14652a(C2548c5.f23620Y5)).booleanValue());
            }
            a aVar2 = new a(m14928f.mo14918a(), this.f25138a);
            aVar2.m14006c(C2548c5.f23728l0);
            aVar2.m14005b(C2548c5.f23737m0);
            this.f25138a.m14706s0().m12641a(aVar2);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Unable to fetch ad for zone id: " + this.f26266g, th);
            }
            mo12114a(0, th.getMessage());
        }
    }

    /* renamed from: com.applovin.impl.w5$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            if (i == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.f25395m.m13923a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.f25395m.m13924b());
                HashMap hashMap = new HashMap(5);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), hashMap);
                CollectionUtils.putStringIfValid(BackendInternalErrorDeserializer.CODE, String.valueOf(i), hashMap);
                CollectionUtils.putStringIfValid("ad_zone_id", AbstractC2844w5.this.f26266g.m15266e(), hashMap);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f25395m.m13923a()), hashMap);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f25395m.m13924b()), hashMap);
                this.f25138a.m14683g().m12568d(C2595h2.f24236B, hashMap);
                AbstractC2844w5.this.m15503b(jSONObject);
                return;
            }
            AbstractC2844w5.this.mo12114a(i, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            AbstractC2844w5.this.mo12114a(i, str2);
            this.f25138a.m14617E().m14051a("fetchAd", str, i, str2);
        }
    }
}
