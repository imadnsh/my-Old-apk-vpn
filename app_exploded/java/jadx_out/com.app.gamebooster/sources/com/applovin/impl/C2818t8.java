package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.t8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2818t8 {

    /* renamed from: f */
    public static final C2818t8 f26009f = new C2818t8();

    /* renamed from: a */
    private final C2818t8 f26010a;

    /* renamed from: b */
    private final String f26011b;

    /* renamed from: c */
    private final Map f26012c;

    /* renamed from: d */
    protected String f26013d;

    /* renamed from: e */
    protected final List f26014e;

    public C2818t8(String str, Map map, C2818t8 c2818t8) {
        this.f26010a = c2818t8;
        this.f26011b = str;
        this.f26012c = Collections.unmodifiableMap(map);
        this.f26014e = new ArrayList();
    }

    /* renamed from: a */
    public Map m15245a() {
        return this.f26012c;
    }

    /* renamed from: b */
    public List m15247b() {
        return Collections.unmodifiableList(this.f26014e);
    }

    /* renamed from: c */
    public String m15249c() {
        return this.f26011b;
    }

    /* renamed from: d */
    public String m15250d() {
        return this.f26013d;
    }

    public String toString() {
        return "XmlNode{elementName='" + this.f26011b + "', text='" + this.f26013d + "', attributes=" + this.f26012c + '}';
    }

    /* renamed from: a */
    public List m15244a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        ArrayList arrayList = new ArrayList(this.f26014e.size());
        for (C2818t8 c2818t8 : this.f26014e) {
            if (str.equalsIgnoreCase(c2818t8.m15249c())) {
                arrayList.add(c2818t8);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public C2818t8 m15246b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        if (this.f26014e.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        while (!arrayList.isEmpty()) {
            C2818t8 c2818t8 = (C2818t8) arrayList.get(0);
            arrayList.remove(0);
            if (str.equalsIgnoreCase(c2818t8.m15249c())) {
                return c2818t8;
            }
            arrayList.addAll(c2818t8.m15247b());
        }
        return null;
    }

    /* renamed from: c */
    public C2818t8 m15248c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified.");
        }
        for (C2818t8 c2818t8 : this.f26014e) {
            if (str.equalsIgnoreCase(c2818t8.m15249c())) {
                return c2818t8;
            }
        }
        return null;
    }

    private C2818t8() {
        this.f26010a = null;
        this.f26011b = "";
        this.f26012c = Collections.EMPTY_MAP;
        this.f26013d = "";
        this.f26014e = Collections.EMPTY_LIST;
    }
}
