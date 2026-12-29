package p000;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.speedchecker.android.sdk.Models.Netflix.NetflixServer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Dr2 {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01cd A[Catch: Exception -> 0x01ef, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ef, blocks: (B:38:0x0120, B:41:0x013e, B:43:0x01cd, B:47:0x01f4, B:68:0x013b, B:72:0x010d), top: B:71:0x010d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f4 A[Catch: Exception -> 0x01ef, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ef, blocks: (B:38:0x0120, B:41:0x013e, B:43:0x01cd, B:47:0x01f4, B:68:0x013b, B:72:0x010d), top: B:71:0x010d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b A[Catch: Exception -> 0x01ef, TryCatch #0 {Exception -> 0x01ef, blocks: (B:38:0x0120, B:41:0x013e, B:43:0x01cd, B:47:0x01f4, B:68:0x013b, B:72:0x010d), top: B:71:0x010d }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m1663a(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Dr2.m1663a(java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    public static Double[] m1664b(int i, int i2, ArrayList arrayList, List list) {
        Kw2[] kw2Arr;
        double max;
        if (list.isEmpty()) {
            return null;
        }
        int size = list.size();
        Kw2[] kw2Arr2 = new Kw2[size];
        for (int i3 = 0; i3 < size; i3++) {
            kw2Arr2[i3] = new Kw2(i3, ((NetflixServer) list.get(i3)).getUrl());
        }
        for (int i4 = 0; i4 < size; i4++) {
            kw2Arr2[i4].start();
        }
        long currentTimeMillis = System.currentTimeMillis() + 10000;
        boolean z = false;
        while (true) {
            long j = 0;
            if (z) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j2 = currentTimeMillis2;
                long j3 = 0;
                while (true) {
                    try {
                        Sw2.m6848m(i2);
                        long currentTimeMillis3 = System.currentTimeMillis();
                        long j4 = j;
                        boolean z2 = true;
                        for (int i5 = 0; i5 < size; i5++) {
                            z2 = z2 && kw2Arr2[i5].f8286c;
                            j4 += kw2Arr2[i5].f8287d;
                        }
                        long j5 = currentTimeMillis3 - currentTimeMillis2;
                        long j6 = (j4 * 8) / j5;
                        arrayList.add(Long.valueOf(((j4 - j3) * 8) / (currentTimeMillis3 - j2)));
                        long j7 = 0;
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            j7 += ((Long) arrayList.get(i6)).longValue();
                        }
                        kw2Arr = kw2Arr2;
                        max = Math.max(j6, j7 / arrayList.size()) / 1000.0d;
                        if (j5 >= i || z2) {
                            break;
                        }
                        kw2Arr2 = kw2Arr;
                        j2 = currentTimeMillis3;
                        j3 = j4;
                        j = 0;
                    } catch (Exception unused) {
                        return null;
                    }
                }
                long j8 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    Kw2 kw2 = kw2Arr[i7];
                    j8 += kw2.f8287d;
                    kw2.f8288e = Boolean.TRUE;
                }
                return new Double[]{Double.valueOf(max), Double.valueOf(System.currentTimeMillis() - (currentTimeMillis2 * 1.0d)), Double.valueOf(j8 / 1024.0d)};
            }
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    break;
                }
                if (kw2Arr2[i8].f8287d != 0) {
                    z = true;
                    break;
                }
                if (System.currentTimeMillis() > currentTimeMillis) {
                    for (int i9 = 0; i9 < size; i9++) {
                        kw2Arr2[i9].f8288e = Boolean.TRUE;
                    }
                    return null;
                }
                i8++;
            }
        }
    }

    /* renamed from: c */
    public static Intent m1665c(Activity activity, C11665js2 c11665js2) {
        Intent intent = new Intent(activity, (Class<?>) WebViewActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("instanceId", c11665js2.f50424a);
        bundle.putString("url", c11665js2.f50425b);
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : c11665js2.f50426c.entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        bundle.putBundle("headers", bundle2);
        bundle.putString("backgroundColor", c11665js2.f50427d);
        bundle.putBoolean("showCloseButton", c11665js2.f50428e);
        bundle.putString("closeButtonPosition", c11665js2.f50429f);
        bundle.putBoolean("showLoadingIndicator", c11665js2.f50430g);
        bundle.putString("loadingIndicatorColor", c11665js2.f50431h);
        bundle.putBoolean("javaScriptEnabled", c11665js2.f50432i);
        bundle.putBoolean("domStorageEnabled", c11665js2.f50433j);
        bundle.putBoolean("cacheEnabled", c11665js2.f50434k);
        bundle.putBoolean("incognito", c11665js2.f50435l);
        bundle.putBoolean("sharedCookiesEnabled", c11665js2.f50436m);
        bundle.putBoolean("androidBackGoesBack", c11665js2.f50437n);
        bundle.putStringArrayList("closeOnUrlPatterns", new ArrayList<>((Collection) c11665js2.f50438o));
        bundle.putStringArrayList("blockedUrlPatterns", new ArrayList<>((Collection) c11665js2.f50439p));
        bundle.putStringArrayList("externalUrlPatterns", new ArrayList<>((Collection) c11665js2.f50440q));
        bundle.putStringArrayList("singleLoadUrlPatterns", new ArrayList<>((Collection) c11665js2.f50441r));
        bundle.putBoolean("clearHistoryAfterFirstNonSingleLoad", c11665js2.f50442s);
        bundle.putString("messageHandlerName", c11665js2.f50443t);
        bundle.putStringArrayList("messageAllowedOrigins", new ArrayList<>((Collection) c11665js2.f50444u));
        bundle.putLong("initialLoadTimeoutMs", c11665js2.f50445v);
        intent.putExtra("com.app.gamebooster.webview.OPTIONS", bundle);
        return intent;
    }
}
