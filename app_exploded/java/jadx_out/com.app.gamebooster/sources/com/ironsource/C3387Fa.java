package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.Fa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3387Fa {

    /* renamed from: c */
    private static C3387Fa f28439c;

    /* renamed from: a */
    private final HashSet<ImpressionDataListener> f28440a = new HashSet<>();

    /* renamed from: b */
    private ConcurrentHashMap<String, List<String>> f28441b = new ConcurrentHashMap<>();

    /* renamed from: b */
    public static synchronized C3387Fa m18352b() {
        C3387Fa c3387Fa;
        synchronized (C3387Fa.class) {
            try {
                if (f28439c == null) {
                    f28439c = new C3387Fa();
                }
                c3387Fa = f28439c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3387Fa;
    }

    /* renamed from: a */
    public HashSet<ImpressionDataListener> m18353a() {
        return this.f28440a;
    }

    /* renamed from: c */
    public ConcurrentHashMap<String, List<String>> m18357c() {
        return this.f28441b;
    }

    /* renamed from: d */
    public void m18358d() {
        synchronized (this) {
            this.f28440a.clear();
        }
    }

    /* renamed from: a */
    public void m18354a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f28440a.add(impressionDataListener);
        }
    }

    /* renamed from: b */
    public void m18356b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f28440a.remove(impressionDataListener);
        }
    }

    /* renamed from: a */
    public void m18355a(String str, List<String> list) {
        this.f28441b.put(str, list);
    }
}
