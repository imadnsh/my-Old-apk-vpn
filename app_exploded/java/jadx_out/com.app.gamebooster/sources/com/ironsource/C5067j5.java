package com.ironsource;

import android.text.TextUtils;
import com.ironsource.C3385F8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.ironsource.j5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5067j5 {

    /* renamed from: a */
    private final Map<String, C5048i5> f35326a = new LinkedHashMap();

    /* renamed from: b */
    private final Map<String, C5048i5> f35327b = new LinkedHashMap();

    /* renamed from: c */
    private final Map<String, C5048i5> f35328c = new LinkedHashMap();

    /* renamed from: b */
    private Map<String, C5048i5> m22090b(C3385F8.e eVar) {
        if (eVar.name().equalsIgnoreCase(C3385F8.e.RewardedVideo.name())) {
            return this.f35326a;
        }
        if (eVar.name().equalsIgnoreCase(C3385F8.e.Interstitial.name())) {
            return this.f35327b;
        }
        if (eVar.name().equalsIgnoreCase(C3385F8.e.Banner.name())) {
            return this.f35328c;
        }
        return null;
    }

    /* renamed from: a */
    public Collection<C5048i5> m22094a(C3385F8.e eVar) {
        Map<String, C5048i5> m22090b = m22090b(eVar);
        return m22090b != null ? m22090b.values() : new ArrayList();
    }

    /* renamed from: a */
    public C5048i5 m22092a(C3385F8.e eVar, String str) {
        Map<String, C5048i5> m22090b;
        if (TextUtils.isEmpty(str) || (m22090b = m22090b(eVar)) == null) {
            return null;
        }
        return m22090b.get(str);
    }

    /* renamed from: a */
    private void m22089a(C3385F8.e eVar, String str, C5048i5 c5048i5) {
        Map<String, C5048i5> m22090b;
        if (TextUtils.isEmpty(str) || c5048i5 == null || (m22090b = m22090b(eVar)) == null) {
            return;
        }
        m22090b.put(str, c5048i5);
    }

    /* renamed from: b */
    public void m22095b(C3385F8.e eVar, String str) {
        Map<String, C5048i5> m22090b;
        C5048i5 remove;
        if (TextUtils.isEmpty(str) || (m22090b = m22090b(eVar)) == null || (remove = m22090b.remove(str)) == null) {
            return;
        }
        remove.m22002a();
    }

    /* renamed from: a */
    public C5048i5 m22091a(C3385F8.e eVar, C4955da c4955da) {
        C5048i5 c5048i5 = new C5048i5(c4955da);
        m22089a(eVar, c4955da.m21449e(), c5048i5);
        return c5048i5;
    }

    /* renamed from: a */
    public C5048i5 m22093a(C3385F8.e eVar, String str, Map<String, String> map, InterfaceC4958dd interfaceC4958dd) {
        C5048i5 c5048i5 = new C5048i5(str, str, map, interfaceC4958dd);
        m22089a(eVar, str, c5048i5);
        return c5048i5;
    }
}
