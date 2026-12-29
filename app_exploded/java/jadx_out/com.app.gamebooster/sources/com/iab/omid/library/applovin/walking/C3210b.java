package com.iab.omid.library.applovin.walking;

import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC3207d;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC3208e;
import com.iab.omid.library.applovin.walking.async.AsyncTaskC3209f;
import com.iab.omid.library.applovin.walking.async.C3206c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3210b implements AbstractAsyncTaskC3205b.b {

    /* renamed from: a */
    private JSONObject f27758a;

    /* renamed from: b */
    private final C3206c f27759b;

    public C3210b(C3206c c3206c) {
        this.f27759b = c3206c;
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b.b
    /* renamed from: a */
    public JSONObject mo17139a() {
        return this.f27758a;
    }

    /* renamed from: b */
    public void m17149b() {
        this.f27759b.m17142b(new AsyncTaskC3207d(this));
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b.b
    /* renamed from: a */
    public void mo17140a(JSONObject jSONObject) {
        this.f27758a = jSONObject;
    }

    /* renamed from: b */
    public void m17150b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f27759b.m17142b(new AsyncTaskC3209f(this, hashSet, jSONObject, j));
    }

    /* renamed from: a */
    public void m17148a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f27759b.m17142b(new AsyncTaskC3208e(this, hashSet, jSONObject, j));
    }
}
