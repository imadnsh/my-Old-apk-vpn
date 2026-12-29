package p000;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: dg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10649dg0 extends AbstractC7457jE {
    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m28856xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: f */
    public final void mo28824f(ReadableMap readableMap) {
        ComponentName[] componentNameArr;
        super.mo28824f(readableMap);
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f49882a;
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            C11707k62.m31843a("Something went wrong");
            return;
        }
        IntentSender m31845c = C11707k62.m31845c(reactApplicationContext);
        Intent createChooser = Intent.createChooser((Intent) this.f49883b, (String) this.f49884c, m31845c);
        createChooser.addFlags(1073741824);
        if (AbstractC7457jE.m31452e((ReadableMap) this.f49886e, "showAppsToView") && AbstractC7457jE.m31452e((ReadableMap) this.f49886e, "url")) {
            Intent intent = new Intent("android.intent.action.VIEW");
            String str = (String) ((Xx2) this.f49885d).f18151d;
            if (str == null) {
                str = "*/*";
            }
            intent.setType(str);
            Uri m8334O = ((Xx2) this.f49885d).m8334O();
            List<ResolveInfo> queryIntentActivities = reactApplicationContext.getPackageManager().queryIntentActivities(intent, 0);
            Intent[] intentArr = new Intent[queryIntentActivities.size()];
            for (int i = 0; i < queryIntentActivities.size(); i++) {
                ResolveInfo resolveInfo = queryIntentActivities.get(i);
                String str2 = resolveInfo.activityInfo.packageName;
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str2, resolveInfo.activityInfo.name));
                intent2.setAction("android.intent.action.VIEW");
                intent2.setDataAndType(m8334O, intent.getType());
                intent2.addFlags(1);
                intentArr[i] = new Intent(intent2);
            }
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        }
        if (AbstractC7457jE.m31452e((ReadableMap) this.f49886e, "excludedActivityTypes")) {
            ReadableArray array = ((ReadableMap) this.f49886e).getArray("excludedActivityTypes");
            if (array == null) {
                componentNameArr = null;
            } else {
                Intent intent3 = new Intent(((Intent) this.f49883b).getAction());
                intent3.setType(((Intent) this.f49883b).getType());
                ArrayList arrayList = new ArrayList();
                List<ResolveInfo> queryIntentActivities2 = reactApplicationContext.getPackageManager().queryIntentActivities(intent3, 0);
                for (int i2 = 0; i2 < array.size(); i2++) {
                    String string = array.getString(i2);
                    for (ResolveInfo resolveInfo2 : queryIntentActivities2) {
                        if (resolveInfo2.activityInfo.packageName.equals(string)) {
                            ActivityInfo activityInfo = resolveInfo2.activityInfo;
                            arrayList.add(new ComponentName(activityInfo.packageName, activityInfo.name));
                        }
                    }
                }
                componentNameArr = (ComponentName[]) arrayList.toArray(new ComponentName[0]);
            }
            createChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", componentNameArr);
            m28856xcc933c3a(currentActivity, createChooser, 16845);
        } else {
            m28856xcc933c3a(currentActivity, createChooser, 16845);
        }
        if (m31845c == null) {
            WritableMap createMap = Arguments.createMap();
            createMap.putBoolean("success", true);
            createMap.putString("message", "OK");
            C11707k62.m31844b(createMap);
        }
    }
}
