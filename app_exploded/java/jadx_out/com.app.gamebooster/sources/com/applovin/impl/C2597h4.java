package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.h4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2597h4 {

    /* renamed from: a */
    private final C2782l f24363a;

    /* renamed from: b */
    private final String f24364b;

    /* renamed from: c */
    private final List f24365c;

    /* renamed from: d */
    private final int f24366d;

    /* renamed from: e */
    private Long f24367e;

    /* renamed from: f */
    private final Map f24368f = new HashMap();

    /* renamed from: g */
    private final Object f24369g = new Object();

    /* renamed from: h */
    private final Deque f24370h = new ArrayDeque();

    /* renamed from: i */
    private final Object f24371i = new Object();

    public C2597h4(C2782l c2782l) {
        this.f24363a = c2782l;
        this.f24364b = (String) c2782l.m14652a(C2548c5.f23451D4);
        this.f24365c = c2782l.m14674c(C2548c5.f23459E4);
        this.f24366d = ((Integer) c2782l.m14652a(C2548c5.f23467F4)).intValue();
        m12497d();
    }

    /* renamed from: c */
    private void m12496c() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = m12500b().iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject((Map) it.next()));
        }
        this.f24363a.m14704r0().m12283b(C2568e5.f24007U, jSONArray.toString());
    }

    /* renamed from: d */
    private void m12497d() {
        JSONArray jsonArray;
        Long l = (Long) this.f24363a.m14704r0().m12277a(C2568e5.f24006T, null);
        if (l != null) {
            this.f24367e = l;
        }
        if (this.f24366d <= 0) {
            return;
        }
        String str = (String) this.f24363a.m14704r0().m12277a(C2568e5.f24007U, null);
        if (TextUtils.isEmpty(str) || (jsonArray = JsonUtils.toJsonArray(str, null)) == null) {
            return;
        }
        synchronized (this.f24371i) {
            for (int i = 0; i < jsonArray.length() && this.f24370h.size() != this.f24366d; i++) {
                try {
                    JSONObject jSONObject = JsonUtils.getJSONObject(jsonArray, i, (JSONObject) null);
                    if (JsonUtils.isValid(jSONObject)) {
                        Map<String, Object> tryToStringObjectMap = JsonUtils.tryToStringObjectMap(jSONObject);
                        if (!CollectionUtils.isEmpty(tryToStringObjectMap)) {
                            this.f24370h.addLast(tryToStringObjectMap);
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public Long m12498a() {
        return this.f24367e;
    }

    /* renamed from: b */
    public void m12501b(long j, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (StringUtils.isValidString(str2) && !CollectionUtils.isEmpty(this.f24365c) && this.f24366d > 0) {
            Iterator it = this.f24365c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str3 = (String) it.next();
                if (StringUtils.isValidString(str3) && str.endsWith(str3)) {
                    m12495a(j, str3, str2);
                    break;
                }
            }
        }
        if (StringUtils.isValidString(this.f24364b) && str.endsWith(this.f24364b)) {
            this.f24367e = Long.valueOf(j);
            this.f24363a.m14704r0().m12283b(C2568e5.f24006T, Long.valueOf(j));
        }
    }

    /* renamed from: a */
    public void m12499a(String str) {
        Map map;
        if (TextUtils.isEmpty(str) || this.f24366d <= 0) {
            return;
        }
        synchronized (this.f24369g) {
            map = (Map) this.f24368f.remove(str);
        }
        if (CollectionUtils.isEmpty(map)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cc_ms", Long.valueOf(System.currentTimeMillis()));
        hashMap.put("network_type", AbstractC2747s0.m14047g(this.f24363a));
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            if (!CollectionUtils.isEmpty(list)) {
                Iterator it = list.iterator();
                long j = 0;
                while (it.hasNext()) {
                    j += ((Long) it.next()).longValue();
                }
                hashMap.put((String) entry.getKey(), Long.valueOf(j / list.size()));
            }
        }
        synchronized (this.f24371i) {
            try {
                if (this.f24370h.size() == this.f24366d) {
                    this.f24370h.pollLast();
                }
                this.f24370h.addFirst(hashMap);
            } catch (Throwable th) {
                throw th;
            }
        }
        m12496c();
    }

    /* renamed from: b */
    public List m12500b() {
        ArrayList arrayList;
        synchronized (this.f24371i) {
            arrayList = new ArrayList(this.f24370h);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m12495a(long j, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        synchronized (this.f24369g) {
            try {
                Map map = (Map) this.f24368f.get(str2);
                if (map == null) {
                    map = new HashMap();
                    this.f24368f.put(str2, map);
                }
                List list = (List) map.get(str);
                if (list == null) {
                    list = new ArrayList();
                    map.put(str, list);
                }
                list.add(Long.valueOf(j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
