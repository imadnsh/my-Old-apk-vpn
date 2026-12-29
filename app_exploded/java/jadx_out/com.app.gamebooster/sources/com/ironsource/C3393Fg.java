package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.ironsource.Fg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3393Fg {

    /* renamed from: b */
    private NetworkSettings f28450b;

    /* renamed from: a */
    private ArrayList<String> f28449a = new ArrayList<>();

    /* renamed from: c */
    private JSONObject f28451c = null;

    /* renamed from: d */
    private boolean f28452d = true;

    /* renamed from: a */
    public void m18378a(NetworkSettings networkSettings) {
        this.f28450b = networkSettings;
    }

    /* renamed from: b */
    public JSONObject m18382b() {
        return this.f28451c;
    }

    /* renamed from: c */
    public NetworkSettings m18383c() {
        return this.f28450b;
    }

    /* renamed from: d */
    public ArrayList<String> m18384d() {
        return this.f28449a;
    }

    /* renamed from: e */
    public boolean m18385e() {
        return this.f28452d;
    }

    /* renamed from: a */
    public void m18379a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f28449a.add(str);
    }

    /* renamed from: a */
    public void m18380a(JSONObject jSONObject) {
        this.f28451c = jSONObject;
    }

    /* renamed from: a */
    public void m18381a(boolean z) {
        this.f28452d = z;
    }

    /* renamed from: a */
    public static C3393Fg m18377a() {
        return new C3393Fg();
    }
}
