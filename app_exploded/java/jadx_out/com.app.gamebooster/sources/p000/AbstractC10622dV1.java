package p000;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* renamed from: dV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10622dV1 extends AbstractC7457jE {
    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m28823xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: f */
    public void mo28824f(ReadableMap readableMap) {
        String mo29434d;
        System.out.println(mo29433c());
        if (mo29433c() != null || mo29432b() != null || mo29434d() != null) {
            try {
                ((ReactApplicationContext) this.f49882a).getPackageManager().getPackageInfo(mo29433c(), 1);
                System.out.println("INSTALLED");
                if (mo29431a() != null) {
                    ((Intent) this.f49883b).setComponent(new ComponentName(mo29433c(), mo29431a()));
                } else {
                    ((Intent) this.f49883b).setPackage(mo29433c());
                }
                super.mo28824f(readableMap);
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                System.out.println("NOT INSTALLED");
                if (mo29432b() != null) {
                    String mo29432b = mo29432b();
                    String string = readableMap.getString("url");
                    try {
                        String replace = mo29432b.replace("{url}", URLEncoder.encode(string, Constants.ENCODING));
                        String string2 = readableMap.getString("message");
                        try {
                            mo29434d = replace.replace("{message}", URLEncoder.encode(string2, Constants.ENCODING));
                        } catch (UnsupportedEncodingException unused2) {
                            throw new RuntimeException(AbstractC8323vk.m35202m("URLEncoder.encode() failed for ", string2));
                        }
                    } catch (UnsupportedEncodingException unused3) {
                        throw new RuntimeException(AbstractC8323vk.m35202m("URLEncoder.encode() failed for ", string));
                    }
                } else {
                    mo29434d = mo29434d() != null ? mo29434d() : "";
                }
                this.f49883b = new Intent(new Intent("android.intent.action.VIEW", Uri.parse(mo29434d)));
            }
        }
        super.mo28824f(readableMap);
    }

    /* renamed from: k */
    public final void m28825k(ReadableMap readableMap) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f49882a;
        if (!((ReadableMap) this.f49886e).hasKey("forceDialog") || !((ReadableMap) this.f49886e).getBoolean("forceDialog")) {
            ((Intent) this.f49883b).addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(reactApplicationContext, (Intent) this.f49883b);
            WritableMap createMap = Arguments.createMap();
            createMap.putBoolean("success", true);
            createMap.putString("message", ((Intent) this.f49883b).getPackage());
            C11707k62.m31844b(createMap);
            return;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            C11707k62.m31843a("Something went wrong");
            return;
        }
        if (readableMap != null && !AbstractC7457jE.m31452e(readableMap, "social")) {
            throw new IllegalArgumentException("social is empty");
        }
        Intent createChooser = Intent.createChooser((Intent) this.f49883b, (String) this.f49884c, C11707k62.m31845c(reactApplicationContext));
        createChooser.addFlags(1073741824);
        m28823xcc933c3a(currentActivity, createChooser, 16845);
    }
}
