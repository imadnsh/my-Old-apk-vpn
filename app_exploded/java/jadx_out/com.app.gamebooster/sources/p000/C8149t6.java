package p000;

import android.content.Context;
import android.net.Uri;
import com.adjust.sdk.AdjustInstance;
import com.adjust.sdk.OnLastDeeplinkReadListener;
import com.adjust.sdk.scheduler.AsyncTaskExecutor;

/* renamed from: t6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8149t6 extends AsyncTaskExecutor {

    /* renamed from: a */
    public final /* synthetic */ Context f57539a;

    /* renamed from: b */
    public final /* synthetic */ OnLastDeeplinkReadListener f57540b;

    /* renamed from: c */
    public final /* synthetic */ AdjustInstance f57541c;

    public C8149t6(AdjustInstance adjustInstance, Context context, OnLastDeeplinkReadListener onLastDeeplinkReadListener) {
        this.f57541c = adjustInstance;
        this.f57539a = context;
        this.f57540b = onLastDeeplinkReadListener;
    }

    @Override // com.adjust.sdk.scheduler.AsyncTaskExecutor
    public final Object doInBackground(Object[] objArr) {
        String cachedDeeplink;
        cachedDeeplink = this.f57541c.getCachedDeeplink(this.f57539a);
        try {
            return Uri.parse(cachedDeeplink);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.adjust.sdk.scheduler.AsyncTaskExecutor
    public final void onPostExecute(Object obj) {
        this.f57540b.onLastDeeplinkRead((Uri) obj);
    }
}
