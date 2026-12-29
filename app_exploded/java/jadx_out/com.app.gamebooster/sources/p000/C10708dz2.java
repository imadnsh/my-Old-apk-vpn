package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: dz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10708dz2 {

    /* renamed from: o */
    public static boolean f43725o;

    /* renamed from: a */
    public String f43726a = "";

    /* renamed from: b */
    public String f43727b = null;

    /* renamed from: c */
    public final HashSet f43728c = new HashSet();

    /* renamed from: d */
    public final ArrayList f43729d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f43730e = new ArrayList();

    /* renamed from: f */
    public final ArrayList f43731f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f43732g = new ArrayList();

    /* renamed from: h */
    public long f43733h = 0;

    /* renamed from: i */
    public boolean f43734i = false;

    /* renamed from: j */
    public boolean f43735j = false;

    /* renamed from: k */
    public boolean f43736k = false;

    /* renamed from: l */
    public Intent f43737l;

    /* renamed from: m */
    public WebView f43738m;

    /* renamed from: n */
    public final Xx2 f43739n;

    public C10708dz2(Xx2 xx2) {
        this.f43739n = xx2;
    }

    /* renamed from: a */
    public final void m28987a(int i) {
        f43725o = true;
        new Thread(new RunnableC8598zt(this, i, 6)).start();
    }

    /* renamed from: b */
    public final void m28988b(Context context, Intent intent) {
        this.f43737l = intent;
        this.f43727b = intent.getStringExtra("url");
        String stringExtra = this.f43737l.getStringExtra("userAgent");
        boolean booleanExtra = this.f43737l.getBooleanExtra("cache", false);
        boolean booleanExtra2 = this.f43737l.getBooleanExtra("ignoreCertificateErrors", true);
        this.f43734i = this.f43737l.getBooleanExtra("browserErrors", true);
        this.f43735j = this.f43737l.getBooleanExtra("getDomains", false);
        this.f43736k = this.f43737l.getBooleanExtra("getURLs", false);
        int intExtra = this.f43737l.getIntExtra("width", 720);
        int intExtra2 = this.f43737l.getIntExtra("height", 1280);
        this.f43737l.getIntExtra("afterFrameLoadTimeout", 0);
        this.f43728c.clear();
        this.f43729d.clear();
        this.f43730e.clear();
        EDebug.m27038l("Start web test: " + this.f43727b);
        new Handler(Looper.getMainLooper()).post(new Uy2(this, context, booleanExtra, intExtra, intExtra2, stringExtra, booleanExtra2));
    }

    /* renamed from: c */
    public final void m28989c(String str) {
        if (str.isEmpty() || this.f43738m == null) {
            EDebug.m27038l("@ ProbeWebView::executeScript: script == null || script.isEmpty() || webView == null");
        } else {
            new Handler(Looper.getMainLooper()).post(new RunnableC11357hy2(this, false, str, 3));
        }
    }

    /* renamed from: d */
    public final Float m28990d(int i) {
        ArrayList arrayList = this.f43731f;
        try {
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l = (Long) arrayList.get(i2);
                Long l2 = (Long) this.f43732g.get(i2);
                if (l.longValue() != 0 && l2.longValue() != 0) {
                    arrayList2.add(Float.valueOf(((l.longValue() * 8.0f) / l2.longValue()) / 1000.0f));
                }
            }
            Collections.sort(arrayList2, Collections.reverseOrder());
            float f = 0.0f;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size() && i4 < i; i4++) {
                f += ((Float) arrayList2.get(i4)).floatValue();
                i3++;
                EDebug.m27038l(i3 + " - " + arrayList2.get(i4));
            }
            StringBuilder sb = new StringBuilder();
            sb.append("SpeedAvg:");
            float f2 = f / i3;
            sb.append(f2);
            EDebug.m27038l(sb.toString());
            if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && i3 != 0) {
                return Float.valueOf(f2);
            }
            return null;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return null;
        }
    }

    /* renamed from: e */
    public final void m28991e() {
        new Handler(Looper.getMainLooper()).post(new K82(this, 10));
    }
}
