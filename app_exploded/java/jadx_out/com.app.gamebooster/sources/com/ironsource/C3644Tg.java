package com.ironsource;

import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.Tg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3644Tg {

    /* renamed from: b */
    private int f29956b = 4;

    /* renamed from: c */
    private int f29957c = 4;

    /* renamed from: a */
    private HashMap<String, Boolean> f29955a = new a();

    /* renamed from: com.ironsource.Tg$a */
    public class a extends HashMap<String, Boolean> {
        public a() {
            put(C5383v8.f38077k, Boolean.valueOf(C3644Tg.this.f29956b == 0));
            put(C5383v8.f38078l, Boolean.valueOf(C3644Tg.this.f29957c == 0));
            Boolean bool = Boolean.FALSE;
            put(C5383v8.f38079m, bool);
            put(C5383v8.f38080n, bool);
        }
    }

    /* renamed from: a */
    public void m19818a(String str, int i, boolean z) {
        boolean z2 = false;
        if (this.f29955a.containsKey(str)) {
            this.f29955a.put(str, Boolean.valueOf(i == 0));
        }
        this.f29955a.put(C5383v8.f38079m, Boolean.valueOf(z));
        if ((this.f29955a.get(C5383v8.f38078l).booleanValue() || this.f29955a.get(C5383v8.f38077k).booleanValue()) && this.f29955a.get(C5383v8.f38079m).booleanValue()) {
            z2 = true;
        }
        this.f29955a.put(C5383v8.f38080n, Boolean.valueOf(z2));
    }

    /* renamed from: a */
    public JSONObject m19817a() {
        return new JSONObject(this.f29955a);
    }
}
