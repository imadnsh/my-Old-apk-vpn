package com.iab.omid.library.applovin.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.async.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractAsyncTaskC3205b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f27752a;

    /* renamed from: b */
    protected final b f27753b;

    /* renamed from: com.iab.omid.library.applovin.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo17138a(AbstractAsyncTaskC3205b abstractAsyncTaskC3205b);
    }

    /* renamed from: com.iab.omid.library.applovin.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo17139a();

        /* renamed from: a */
        void mo17140a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC3205b(b bVar) {
        this.f27753b = bVar;
    }

    /* renamed from: a */
    public void m17135a(a aVar) {
        this.f27752a = aVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f27752a;
        if (aVar != null) {
            aVar.mo17138a(this);
        }
    }

    /* renamed from: a */
    public void m17137a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
