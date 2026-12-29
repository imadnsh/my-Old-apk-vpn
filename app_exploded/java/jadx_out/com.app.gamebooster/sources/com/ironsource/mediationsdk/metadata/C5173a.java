package com.ironsource.mediationsdk.metadata;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.ironsource.mediationsdk.metadata.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5173a {

    /* renamed from: a */
    public static final String f36464a = "do_not_sell";

    /* renamed from: c */
    public static final String f36466c = "is_deviceid_optout";

    /* renamed from: d */
    public static final String f36467d = "google_family_self_certified_sdks";

    /* renamed from: e */
    public static final String f36468e = "iiqf";

    /* renamed from: f */
    public static final String f36469f = "is_test_suite";

    /* renamed from: h */
    public static final String f36471h = "true";

    /* renamed from: i */
    protected static final String f36472i = "false";

    /* renamed from: j */
    public static final String f36473j = "google_water_mark";

    /* renamed from: k */
    public static final String f36474k = "enable";

    /* renamed from: l */
    static final Set<String> f36475l;

    /* renamed from: m */
    static final Set<String> f36476m;

    /* renamed from: n */
    static final Set<String> f36477n;

    /* renamed from: o */
    public static final int f36478o = 2048;

    /* renamed from: b */
    public static final String f36465b = "is_child_directed";

    /* renamed from: g */
    public static final List<String> f36470g = Arrays.asList("admob_tfcd", "admob_tfua", "BidMachine_COPPA", "chartboost_coppa", "DT_COPPA", f36465b, "LevelPlay_ChildDirected", "meta_mixed_audience", "Mintegral_COPPA", "Moloco_COPPA", "Pangle_COPPA", "UnityAds_COPPA", "Vungle_COPPA", "Yandex_COPPA");

    static {
        HashSet hashSet = new HashSet(Arrays.asList(f36465b, f36466c, f36469f, f36467d, f36468e));
        f36475l = hashSet;
        f36476m = new HashSet(Arrays.asList(f36466c, f36467d, f36469f, f36468e));
        HashSet hashSet2 = new HashSet(hashSet);
        f36477n = hashSet2;
        hashSet2.add(f36464a);
    }
}
