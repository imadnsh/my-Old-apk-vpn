package p000;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewParent;
import com.adjust.sdk.Constants;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Xo2 {
    /* renamed from: a */
    public static final Tu2 m8272a(C12655pv2 c12655pv2) {
        AbstractC10379bz0.m10865q(c12655pv2, "<this>");
        return new Tu2(c12655pv2.f55187a, c12655pv2.f55206t);
    }

    /* renamed from: b */
    public static final ViewParent m8273b(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(2131362651);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    /* renamed from: c */
    public static Intent m8274c(String str, String str2, Map map) {
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter(Constants.REFERRER, str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals(Constants.REFERRER)) {
                    appendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", appendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    /* renamed from: d */
    public static Intent m8275d(String str, String str2, String str3, Map map) {
        Intent intent = new Intent("android.intent.action.VIEW", m8276e(str, str2, map));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    /* renamed from: e */
    public static Uri m8276e(String str, String str2, Map map) {
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("d").appendQueryParameter("id", str).appendQueryParameter(Constants.REFERRER, str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals(Constants.REFERRER)) {
                    appendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        return appendQueryParameter.build();
    }
}
