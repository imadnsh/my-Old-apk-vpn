package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.g6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2589g6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final String f24209g;

    /* renamed from: h */
    private final List f24210h;

    /* renamed from: i */
    private final C2703o3 f24211i;

    /* renamed from: j */
    private final Map f24212j;

    /* renamed from: k */
    private final Map f24213k;

    /* renamed from: l */
    private final Map f24214l;

    /* renamed from: m */
    private final MaxError f24215m;

    public C2589g6(String str, List list, Map map, Map map2, MaxError maxError, C2703o3 c2703o3, C2782l c2782l, boolean z) {
        super("TaskFireMediationPostbacks", c2782l);
        this.f24209g = AbstractC0804Lz.m4593j(str, "_urls");
        this.f24210h = list;
        this.f24212j = AbstractC2817t7.m15164a(map, c2782l);
        this.f24213k = map2 == null ? new HashMap() : map2;
        this.f24215m = maxError != null ? maxError : new MaxErrorImpl(-1);
        this.f24211i = c2703o3;
        HashMap hashMap = new HashMap(7);
        hashMap.put("AppLovin-Event-Type", str);
        if (z && c2703o3 != null) {
            hashMap.put("AppLovin-Ad-Network-Name", c2703o3.m13572c());
        }
        if (c2703o3 instanceof AbstractC2546c3) {
            AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) c2703o3;
            hashMap.put("AppLovin-Ad-Unit-Id", abstractC2546c3.getAdUnitId());
            hashMap.put("AppLovin-Ad-Format", abstractC2546c3.getFormat().getLabel());
            if (z) {
                hashMap.put("AppLovin-Third-Party-Ad-Placement-Id", abstractC2546c3.m11935U());
            }
        }
        if (maxError != null) {
            hashMap.put("AppLovin-Error-Code", String.valueOf(maxError.getCode()));
            hashMap.put("AppLovin-Error-Message", maxError.getMessage());
        }
        this.f24214l = hashMap;
    }

    /* renamed from: a */
    private void m12424a(String str, Map map) {
        m13518b().m14686h0().m14950e(C2800d.m14953b().m14993d(str).m14990c("POST").m14984a(this.f24214l).m14985a(false).m14991c(map).m14992c(((Boolean) this.f25138a.m14652a(AbstractC2833v3.f26168L8)).booleanValue()).m14986a());
    }

    /* renamed from: b */
    private String m12425b(String str, Map map) {
        for (String str2 : map.keySet()) {
            str = str.replace(str2, StringUtils.emptyIfNull((String) map.get(str2)));
        }
        return str;
    }

    /* renamed from: e */
    private Map m12426e() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) this.f25138a.m14652a(AbstractC2833v3.f26159H7)));
        } catch (JSONException unused) {
            return Collections.EMPTY_MAP;
        }
    }

    /* renamed from: f */
    private List m12427f() {
        List list = this.f24210h;
        if (list != null) {
            return list;
        }
        C2703o3 c2703o3 = this.f24211i;
        if (c2703o3 != null) {
            return c2703o3.m13570b(this.f24209g);
        }
        return null;
    }

    /* renamed from: g */
    private C2592h m12428g() {
        C2703o3 c2703o3 = this.f24211i;
        if (c2703o3 instanceof AbstractC2546c3) {
            return ((AbstractC2546c3) c2703o3).m11931Q().m12142f();
        }
        if (c2703o3 instanceof C2608i5) {
            return ((C2608i5) c2703o3).m12621u().m12142f();
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        List m12427f = m12427f();
        if (CollectionUtils.isEmpty(m12427f)) {
            return;
        }
        Map m12426e = m12426e();
        Iterator it = m12427f.iterator();
        while (it.hasNext()) {
            Uri parse = Uri.parse(m12423a(m12425b((String) it.next(), this.f24212j), this.f24215m));
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            HashMap hashMap = new HashMap(this.f24213k);
            for (String str : parse.getQueryParameterNames()) {
                String queryParameter = parse.getQueryParameter(str);
                if (m12426e.containsKey(queryParameter)) {
                    C2703o3 c2703o3 = this.f24211i;
                    if (c2703o3 != null) {
                        hashMap.put(str, c2703o3.m13558a((String) m12426e.get(queryParameter)));
                    }
                } else {
                    clearQuery.appendQueryParameter(str, queryParameter);
                }
            }
            Map m14805e = this.f25138a.m14612B().m14805e();
            for (String str2 : m14805e.keySet()) {
                if (hashMap.containsKey(str2)) {
                    hashMap.put(str2, m14805e.get(str2));
                }
            }
            C2592h m12428g = m12428g();
            if (m12428g != null) {
                hashMap.put("arn_info", m12428g.m12463e());
            }
            m12424a(clearQuery.build().toString(), hashMap);
        }
    }

    /* renamed from: a */
    private String m12423a(String str, MaxError maxError) {
        int i;
        String str2;
        if (maxError instanceof MaxAdapterError) {
            MaxAdapterError maxAdapterError = (MaxAdapterError) maxError;
            i = maxAdapterError.getMediatedNetworkErrorCode();
            str2 = maxAdapterError.getMediatedNetworkErrorMessage();
        } else {
            i = 0;
            str2 = "";
        }
        return str.replace("{ERROR_CODE}", String.valueOf(maxError.getCode())).replace("{ERROR_MESSAGE}", StringUtils.encodeUriString(maxError.getMessage())).replace("{THIRD_PARTY_SDK_ERROR_CODE}", String.valueOf(i)).replace("{THIRD_PARTY_SDK_ERROR_MESSAGE}", StringUtils.encodeUriString(str2));
    }
}
