package com.iab.omid.library.vungle.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.internal.C3242c;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.async.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AsyncTaskC3279f extends AbstractAsyncTaskC3274a {
    public AsyncTaskC3279f(AbstractAsyncTaskC3275b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    /* renamed from: b */
    private void m17471b(String str) {
        C3242c m17233c = C3242c.m17233c();
        if (m17233c != null) {
            for (C3220a c3220a : m17233c.m17236b()) {
                if (this.f27921c.contains(c3220a.m17162c())) {
                    c3220a.m17163d().m17330b(str, this.f27923e);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C3263c.m17389h(this.f27922d, this.f27925b.mo17464a())) {
            return null;
        }
        this.f27925b.mo17465a(this.f27922d);
        return this.f27922d.toString();
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m17471b(str);
        }
        super.onPostExecute(str);
    }
}
