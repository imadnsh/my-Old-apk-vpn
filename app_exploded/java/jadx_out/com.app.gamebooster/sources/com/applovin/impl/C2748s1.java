package com.applovin.impl;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.Yz2;

/* renamed from: com.applovin.impl.s1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2748s1 extends AbstractC2605i2 {

    /* renamed from: i */
    private JSONObject f25409i;

    public C2748s1(C2782l c2782l) {
        super(c2782l, C2595h2.b.ERROR);
    }

    /* renamed from: a */
    public void m14054a(String str, Throwable th) {
        m14055a(str, th, new HashMap());
    }

    /* renamed from: b */
    public void m14056b() {
        this.f25409i = JsonUtils.deserialize((String) this.f24405a.m14652a(C2548c5.f23502K));
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void m14049a(String str, String str2, Throwable th) {
        m14053a(str, str2, th, new HashMap());
    }

    /* renamed from: a */
    public void m14053a(String str, String str2, Throwable th, Map map) {
        m14055a(AbstractC8323vk.m35212w(str, ":", str2), th, map);
    }

    /* renamed from: b */
    public void m14057b(String str, String str2, Throwable th) {
        this.f24405a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f24405a, "reportCaughtException", new Yz2(this, str, str2, th)), C2609i6.b.OTHER);
    }

    /* renamed from: a */
    public void m14055a(String str, Throwable th, Map map) {
        map.put("source", str);
        map.put("top_main_method", th.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        for (Throwable th2 : th.getSuppressed()) {
            HashMap hashMap = new HashMap();
            CollectionUtils.putStringIfValid("source", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            CollectionUtils.putStringIfValid("suppressed_throwable", th2.toString(), hashMap);
            arrayList.add(hashMap);
        }
        m12566a(C2595h2.f24285Z0, arrayList, 0L);
    }

    /* renamed from: a */
    public void m14052a(String str, String str2, AbstractC2770b abstractC2770b) {
        HashMap hashMap = new HashMap();
        hashMap.put("source", str);
        hashMap.put("error_message", str2);
        if (abstractC2770b != null) {
            hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
            hashMap.putAll(AbstractC2615j2.m12720a(abstractC2770b));
            boolean mo14235D0 = abstractC2770b.mo14235D0();
            hashMap.put("is_video_stream", String.valueOf(mo14235D0));
            if (mo14235D0 && (abstractC2770b instanceof C2769a)) {
                CollectionUtils.putStringIfValid(CreativeInfo.f40176e, ((C2769a) abstractC2770b).m14249l1(), hashMap);
            } else {
                CollectionUtils.putStringIfValid(CreativeInfo.f40176e, abstractC2770b.mo14237K(), hashMap);
            }
        }
        m12568d(C2595h2.f24301f1, hashMap);
    }

    /* renamed from: a */
    public void m14051a(String str, String str2, int i, String str3) {
        List m14048a = m14048a(str2);
        boolean z = m14048a != null;
        if (z && m14048a.contains(Integer.valueOf(i))) {
            return;
        }
        if (z || i >= 400) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("source", str);
            hashMap.put("url", StringUtils.emptyIfNull(str2));
            hashMap.put(BackendInternalErrorDeserializer.CODE, String.valueOf(i));
            hashMap.put("error_message", AbstractC2615j2.m12716a(str3));
            m12568d(C2595h2.f24310i1, hashMap);
        }
    }

    /* renamed from: a */
    private List m14048a(String str) {
        List<Integer> integerList = JsonUtils.getIntegerList(this.f25409i, StringUtils.getHost(str), null);
        return integerList == null ? JsonUtils.getIntegerList(this.f25409i, BuildConfig.FLAVOR, null) : integerList;
    }
}
