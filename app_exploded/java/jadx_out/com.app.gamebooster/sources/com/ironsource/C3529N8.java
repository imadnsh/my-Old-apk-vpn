package com.ironsource;

import android.content.Context;
import android.util.Pair;
import com.ironsource.C3385F8;
import com.ironsource.C3475K8;
import com.ironsource.C3633T5;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.N8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3529N8 {
    /* renamed from: a */
    public static C3475K8 m19177a(Context context, String str, String str2, String str3, Map<String, String> map) throws Exception {
        C3475K8.a aVar = new C3475K8.a();
        if (map != null && map.containsKey("sessionid")) {
            aVar.m18851d(map.get("sessionid"));
        }
        aVar.m18846a(context);
        aVar.m18849b(str3);
        return aVar.m18852e(str).m18847a(str2).m18848a();
    }

    /* renamed from: a */
    public static C3633T5 m19178a(JSONObject jSONObject) {
        return new C3633T5.a(jSONObject.optString(C3597R5.f29696r)).m19678b().m19679b(jSONObject.optBoolean("enabled")).m19674a(new C3493L8()).m19675a(m19179a()).m19676a(false).m19677a();
    }

    /* renamed from: a */
    private static ArrayList<Pair<String, String>> m19179a() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair<>("Content-Type", C3597R5.f29669M));
        arrayList.add(new Pair<>(C3597R5.f29670N, C3597R5.f29671O));
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m19180a(C5048i5 c5048i5) {
        if (c5048i5 == null || c5048i5.m22012g().get("inAppBidding") == null) {
            return false;
        }
        return Boolean.parseBoolean(c5048i5.m22012g().get("inAppBidding"));
    }

    /* renamed from: a */
    public static C3385F8.e m19176a(C5048i5 c5048i5, C3385F8.e eVar) {
        if (c5048i5 == null || c5048i5.m22012g() == null || c5048i5.m22012g().get("rewarded") == null) {
            return eVar;
        }
        if (Boolean.parseBoolean(c5048i5.m22012g().get("rewarded"))) {
            return C3385F8.e.RewardedVideo;
        }
        return C3385F8.e.Interstitial;
    }
}
