package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.internal.C3173c;
import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.async.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AsyncTaskC3208e extends AbstractAsyncTaskC3204a {
    public AsyncTaskC3208e(AbstractAsyncTaskC3205b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    /* renamed from: b */
    private void m17144b(String str) {
        C3173c m16920c = C3173c.m16920c();
        if (m16920c != null) {
            for (C3152a c3152a : m16920c.m16923b()) {
                if (this.f27749c.contains(c3152a.m16850c())) {
                    c3152a.m16851d().m17009a(str, this.f27751e);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f27750d.toString();
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        m17144b(str);
        super.onPostExecute(str);
    }
}
