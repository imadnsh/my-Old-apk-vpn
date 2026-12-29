package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.adapty.internal.utils.HashingHelper;
import io.sentry.android.core.AbstractC6925S;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: rC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12869rC2 {

    /* renamed from: e */
    public static final C13154sz0 f56003e = new C13154sz0("AppUpdateService", 1);

    /* renamed from: f */
    public static final Intent f56004f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* renamed from: a */
    public final C13847xC2 f56005a;

    /* renamed from: b */
    public final String f56006b;

    /* renamed from: c */
    public final Context f56007c;

    /* renamed from: d */
    public final C13521vC2 f56008d;

    public C12869rC2(Context context, C13521vC2 c13521vC2) {
        String str;
        this.f56006b = context.getPackageName();
        this.f56007c = context;
        this.f56008d = c13521vC2;
        C13154sz0 c13154sz0 = AbstractC12374oB2.f53828a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                if (signatureArr == null || (signatureArr.length) == 0) {
                    C13154sz0 c13154sz02 = AbstractC12374oB2.f53828a;
                    Object[] objArr = new Object[0];
                    c13154sz02.getClass();
                    if (Log.isLoggable("PlayCore", 5)) {
                        AbstractC6925S.m30769z("PlayCore", C13154sz0.m34517c(c13154sz02.f57455a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
                        return;
                    }
                    return;
                }
                for (Signature signature : signatureArr) {
                    byte[] byteArray = signature.toByteArray();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.SHA_256);
                        messageDigest.update(byteArray);
                        str = Base64.encodeToString(messageDigest.digest(), 11);
                    } catch (NoSuchAlgorithmException unused) {
                        str = "";
                    }
                    if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(str)) {
                        String str2 = Build.TAGS;
                        if ((!str2.contains("dev-keys") && !str2.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(str)) {
                        }
                    }
                    Context applicationContext = context.getApplicationContext();
                    this.f56005a = new C13847xC2(applicationContext != null ? applicationContext : context, f56003e, f56004f);
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    /* renamed from: a */
    public static Bundle m33780a(C12869rC2 c12869rC2, String str) {
        Map map;
        Integer num;
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        HashMap hashMap = AbstractC10584dC2.f43240a;
        synchronized (AbstractC10584dC2.class) {
            try {
                HashMap hashMap2 = AbstractC10584dC2.f43240a;
                if (!hashMap2.containsKey("app_update")) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("java", 11004);
                    hashMap2.put("app_update", hashMap3);
                }
                map = (Map) hashMap2.get("app_update");
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle3.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
        if (map.containsKey("native")) {
            bundle3.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
        }
        if (map.containsKey("unity")) {
            bundle3.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
        }
        bundle2.putAll(bundle3);
        bundle2.putInt("playcore.version.code", 11004);
        bundle.putAll(bundle2);
        bundle.putString("package.name", str);
        try {
            num = Integer.valueOf(c12869rC2.f56007c.getPackageManager().getPackageInfo(c12869rC2.f56007c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            C13154sz0 c13154sz0 = f56003e;
            Object[] objArr = new Object[0];
            c13154sz0.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                AbstractC6925S.m30751h("PlayCore", C13154sz0.m34517c(c13154sz0.f57455a, "The current version of the app could not be retrieved", objArr));
            }
            num = null;
        }
        if (num != null) {
            bundle.putInt("app.version.code", num.intValue());
        }
        return bundle;
    }
}
