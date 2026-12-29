package com.iab.omid.library.vungle.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.async.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractAsyncTaskC3275b extends AsyncTask<Object, Void, String> {

    /* renamed from: a */
    private a f27924a;

    /* renamed from: b */
    public final b f27925b;

    /* renamed from: com.iab.omid.library.vungle.walking.async.b$a */
    public interface a {
        /* renamed from: a */
        void mo17463a(AbstractAsyncTaskC3275b abstractAsyncTaskC3275b);
    }

    /* renamed from: com.iab.omid.library.vungle.walking.async.b$b */
    public interface b {
        /* renamed from: a */
        JSONObject mo17464a();

        /* renamed from: a */
        void mo17465a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC3275b(b bVar) {
        this.f27925b = bVar;
    }

    /* renamed from: a */
    public void m17460a(a aVar) {
        this.f27924a = aVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f27924a;
        if (aVar != null) {
            aVar.mo17463a(this);
        }
    }

    /* renamed from: a */
    public void m17462a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
