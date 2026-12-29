package com.applovin.impl;

import com.applovin.impl.C2853x5;
import com.applovin.impl.C2871z5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.applovin.impl.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2533b0 implements C2871z5.b, C2853x5.b {

    /* renamed from: a */
    private final C2782l f23334a;

    /* renamed from: b */
    private final a f23335b;

    /* renamed from: c */
    private C2865z f23336c;

    /* renamed from: d */
    private String f23337d;

    /* renamed from: com.applovin.impl.b0$a */
    public interface a {
        /* renamed from: a */
        void mo11803a(b bVar, String str);

        /* renamed from: a */
        void mo11804a(C2865z c2865z, String str);
    }

    /* renamed from: com.applovin.impl.b0$b */
    public enum b {
        APP_DETAILS_NOT_FOUND,
        INVALID_DEVELOPER_URI,
        APPADSTXT_NOT_FOUND,
        MISSING_APPLOVIN_ENTRIES,
        MISSING_NON_APPLOVIN_ENTRIES
    }

    public C2533b0(C2782l c2782l, a aVar) {
        this.f23334a = c2782l;
        this.f23335b = aVar;
    }

    /* renamed from: a */
    public void m11798a() {
        C2865z c2865z = this.f23336c;
        if (c2865z != null) {
            this.f23335b.mo11804a(c2865z, this.f23337d);
        } else {
            this.f23334a.m14706s0().m12641a(new C2871z5(this.f23334a, this));
        }
    }

    /* renamed from: a */
    public static List m11797a(C2865z c2865z, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2497a0 c2497a0 = (C2497a0) it.next();
            List list2 = (List) c2865z.m15821a().get(c2497a0.m11468b());
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((C2497a0) it2.next()).m11466a(c2497a0)) {
                        break;
                    }
                }
            }
            arrayList.add(c2497a0);
        }
        return arrayList;
    }

    @Override // com.applovin.impl.C2871z5.b
    /* renamed from: a */
    public void mo11801a(String str) {
        this.f23334a.m14706s0().m12641a(new C2853x5(this.f23334a, str, this));
    }

    @Override // com.applovin.impl.C2871z5.b
    /* renamed from: a */
    public void mo11799a(b bVar) {
        this.f23335b.mo11803a(bVar, (String) null);
    }

    @Override // com.applovin.impl.C2853x5.b
    /* renamed from: a */
    public void mo11802a(String str, String str2) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i = 1;
        for (String str3 : str.split(IOUtils.LINE_SEPARATOR_UNIX)) {
            String trim = str3.split("#", 2)[0].trim();
            if (StringUtils.isValidString(trim)) {
                C2497a0 c2497a0 = new C2497a0(trim, i);
                if (c2497a0.m11474h()) {
                    String m11468b = c2497a0.m11468b();
                    List arrayList2 = hashMap.containsKey(m11468b) ? (List) hashMap.get(m11468b) : new ArrayList();
                    if (arrayList2 != null) {
                        arrayList2.add(c2497a0);
                        hashMap.put(m11468b, arrayList2);
                    }
                } else {
                    arrayList.add(c2497a0);
                }
            }
            i++;
        }
        this.f23336c = new C2865z(hashMap, arrayList);
        this.f23337d = str2;
        this.f23334a.m14635Q();
        if (C2803p.m15039a()) {
            this.f23334a.m14635Q().m15050a("AppAdsTxtService", "app-ads.txt fetched: " + this.f23336c);
        }
        this.f23335b.mo11804a(this.f23336c, str2);
    }

    @Override // com.applovin.impl.C2853x5.b
    /* renamed from: a */
    public void mo11800a(b bVar, String str) {
        this.f23335b.mo11803a(bVar, str);
    }
}
