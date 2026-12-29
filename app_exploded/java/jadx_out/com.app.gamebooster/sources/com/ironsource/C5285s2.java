package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.s2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5285s2 {

    /* renamed from: c */
    public static final int f37230c = -1;

    /* renamed from: d */
    public static final int f37231d = 0;

    /* renamed from: a */
    private ConcurrentHashMap<String, ArrayList<a>> f37232a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private int f37233b;

    /* renamed from: com.ironsource.s2$a */
    public enum a {
        ISAuctionPerformanceDidntAttemptToLoad,
        ISAuctionPerformanceFailedToLoad,
        ISAuctionPerformanceLoadedSuccessfully,
        ISAuctionPerformanceFailedToShow,
        ISAuctionPerformanceShowedSuccessfully,
        ISAuctionPerformanceNotPartOfWaterfall
    }

    public C5285s2(List<NetworkSettings> list, int i) {
        this.f37233b = i;
        for (NetworkSettings networkSettings : list) {
            this.f37232a.put(networkSettings.getProviderName(), new ArrayList<>());
        }
    }

    /* renamed from: a */
    public void m23656a(ConcurrentHashMap<String, a> concurrentHashMap) {
        if (this.f37233b == 0) {
            return;
        }
        for (String str : this.f37232a.keySet()) {
            a aVar = a.ISAuctionPerformanceNotPartOfWaterfall;
            if (concurrentHashMap.containsKey(str)) {
                aVar = concurrentHashMap.get(str);
            }
            ArrayList<a> arrayList = this.f37232a.get(str);
            if (this.f37233b != -1 && arrayList.size() == this.f37233b) {
                arrayList.remove(0);
            }
            arrayList.add(aVar);
        }
    }

    /* renamed from: a */
    public String mo20224a(String str) {
        ArrayList<a> arrayList = this.f37232a.get(str);
        String str2 = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<a> it = arrayList.iterator();
            str2 = "" + it.next().ordinal();
            while (it.hasNext()) {
                StringBuilder m35205p = AbstractC8323vk.m35205p(AbstractC0804Lz.m4593j(str2, ","));
                m35205p.append(it.next().ordinal());
                str2 = m35205p.toString();
            }
        }
        return str2;
    }
}
