package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.List;

/* renamed from: GI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0411GI {

    /* renamed from: a */
    public final InterfaceC11482im0 f4870a;

    /* renamed from: b */
    public final ComponentName f4871b;

    public AbstractC0411GI(InterfaceC11482im0 interfaceC11482im0, ComponentName componentName) {
        this.f4870a = interfaceC11482im0;
        this.f4871b = componentName;
    }

    /* renamed from: a */
    public static boolean m2544a(Context context, String str, AbstractServiceConnectionC1087QI abstractServiceConnectionC1087QI) {
        abstractServiceConnectionC1087QI.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, abstractServiceConnectionC1087QI, 33);
    }

    /* renamed from: b */
    public static String m2545b(Context context, List list, boolean z) {
        ResolveInfo resolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(AbstractC5606d.f39679v));
        if (!z && (resolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        AbstractC6925S.m30769z("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    /* renamed from: c */
    public final C1155RI m2546c(AbstractC8560zI abstractC8560zI) {
        InterfaceC11482im0 interfaceC11482im0 = this.f4870a;
        BinderC0347FI binderC0347FI = new BinderC0347FI(abstractC8560zI);
        try {
            if (((C11156gm0) interfaceC11482im0).m29832g(binderC0347FI)) {
                return new C1155RI(interfaceC11482im0, binderC0347FI, this.f4871b);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public final void m2547d() {
        try {
            ((C11156gm0) this.f4870a).m29837l();
        } catch (RemoteException unused) {
        }
    }
}
