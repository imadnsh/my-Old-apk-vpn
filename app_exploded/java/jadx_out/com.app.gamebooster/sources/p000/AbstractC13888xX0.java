package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: xX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13888xX0 {
    /* renamed from: a */
    public static final C13725wX0 m35773a(Context context) {
        AX0 ax0;
        Object obj;
        AbstractC10379bz0.m10865q(context, "context");
        StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
        int i = Build.VERSION.SDK_INT;
        C0073B5 c0073b5 = C0073B5.f818a;
        sb.append(i >= 33 ? c0073b5.m444a() : 0);
        Log.d("MeasurementManager", sb.toString());
        if ((i >= 33 ? c0073b5.m444a() : 0) >= 5) {
            Object systemService = context.getSystemService((Class<Object>) AbstractC13106sj0.m34402r());
            AbstractC10379bz0.m10864p(systemService, "context.getSystemService…ementManager::class.java)");
            ax0 = new C13073sX0(AbstractC13106sj0.m34388d(systemService));
        } else {
            C0007A5 c0007a5 = C0007A5.f49a;
            if (((i == 31 || i == 32) ? c0007a5.m80a() : 0) >= 9) {
                try {
                    obj = new C12910rX0(context, 0).invoke(context);
                } catch (NoClassDefFoundError unused) {
                    StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                    int i2 = Build.VERSION.SDK_INT;
                    sb2.append((i2 == 31 || i2 == 32) ? c0007a5.m80a() : 0);
                    Log.d("MeasurementManager", sb2.toString());
                    obj = null;
                }
                ax0 = (AX0) obj;
            } else {
                ax0 = null;
            }
        }
        if (ax0 != null) {
            return new C13725wX0(ax0);
        }
        return null;
    }

    /* renamed from: b */
    public abstract ListenableFuture mo35401b();

    /* renamed from: c */
    public abstract ListenableFuture mo35402c(Uri uri, InputEvent inputEvent);

    /* renamed from: d */
    public abstract ListenableFuture mo35403d(Uri uri);
}
