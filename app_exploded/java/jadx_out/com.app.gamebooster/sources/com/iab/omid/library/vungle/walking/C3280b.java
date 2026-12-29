package com.iab.omid.library.vungle.walking;

import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b;
import com.iab.omid.library.vungle.walking.async.AsyncTaskC3277d;
import com.iab.omid.library.vungle.walking.async.AsyncTaskC3278e;
import com.iab.omid.library.vungle.walking.async.AsyncTaskC3279f;
import com.iab.omid.library.vungle.walking.async.C3276c;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3280b implements AbstractAsyncTaskC3275b.b {

    /* renamed from: a */
    private JSONObject f27930a;

    /* renamed from: b */
    private final C3276c f27931b;

    public C3280b(C3276c c3276c) {
        this.f27931b = c3276c;
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b.b
    /* renamed from: a */
    public JSONObject mo17464a() {
        return this.f27930a;
    }

    /* renamed from: b */
    public void m17474b() {
        this.f27931b.m17467b(new AsyncTaskC3277d(this));
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b.b
    /* renamed from: a */
    public void mo17465a(JSONObject jSONObject) {
        this.f27930a = jSONObject;
    }

    /* renamed from: b */
    public void m17475b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f27931b.m17467b(new AsyncTaskC3279f(this, hashSet, jSONObject, j));
    }

    /* renamed from: a */
    public void m17473a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f27931b.m17467b(new AsyncTaskC3278e(this, hashSet, jSONObject, j));
    }
}
