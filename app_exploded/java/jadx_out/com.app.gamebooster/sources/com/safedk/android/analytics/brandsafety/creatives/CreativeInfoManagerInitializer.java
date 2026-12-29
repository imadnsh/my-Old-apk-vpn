package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5604a;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5610r;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t;
import com.safedk.android.utils.C5666h;
import java.util.TreeMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class CreativeInfoManagerInitializer {
    public static void init(TreeMap<String, AdNetworkDiscovery> treeMap) {
        treeMap.put(C5666h.f41169h, new C5604a());
        treeMap.put(C5666h.f41162a, new C5605c());
        treeMap.put(C5666h.f41167f, new C5607h());
        C5610r c5610r = new C5610r();
        treeMap.put(C5666h.f41174m, c5610r);
        treeMap.put("com.unity3d.ads", c5610r);
        treeMap.put(C5666h.f41165d, new C5611t());
    }
}
