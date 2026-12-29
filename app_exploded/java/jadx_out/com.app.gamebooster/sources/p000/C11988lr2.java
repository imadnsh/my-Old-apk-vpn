package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.safedk.android.utils.Logger;
import expo.modules.webbrowser.NoMatchingActivityException;
import expo.modules.webbrowser.NoUrlProvidedException;
import expo.modules.webbrowser.OpenBrowserOptions;
import expo.modules.webbrowser.PackageManagerNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: lr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11988lr2 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f51909a;

    /* renamed from: b */
    public final /* synthetic */ C12480or2 f51910b;

    public /* synthetic */ C11988lr2(C12480or2 c12480or2, int i) {
        this.f51909a = i;
        this.f51910b = c12480or2;
    }

    /* renamed from: safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91 */
    public static void m32332x5025ccdc(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        p0.launchUrl(p1, p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ActivityInfo activityInfo;
        switch (this.f51909a) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                C12480or2 c12480or2 = this.f51910b;
                ArrayList<String> m5463n = c12480or2.m33094f().m5463n();
                PackageManager packageManager = ((C6709hg) c12480or2.m33094f().f11278a).m30096c().getPackageManager();
                if (packageManager == null) {
                    throw new PackageManagerNotFoundException();
                }
                Intent intent = new Intent();
                intent.setAction("android.support.customtabs.action.CustomTabsService");
                List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                AbstractC10379bz0.m10864p(queryIntentServices, "queryIntentServices(...)");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<ResolveInfo> it = queryIntentServices.iterator();
                while (it.hasNext()) {
                    String str = it.next().serviceInfo.packageName;
                    AbstractC10379bz0.m10864p(str, "packageName");
                    linkedHashSet.add(str);
                }
                ArrayList<String> arrayList = new ArrayList<>(linkedHashSet);
                String m2545b = AbstractC0411GI.m2545b(((C6709hg) c12480or2.m33094f().f11278a).m30096c(), m5463n, false);
                PackageManager packageManager2 = ((C6709hg) c12480or2.m33094f().f11278a).m30096c().getPackageManager();
                if (packageManager2 == null) {
                    throw new PackageManagerNotFoundException();
                }
                CustomTabsIntent m5191a = new C0954OI().m5191a();
                m5191a.intent.setData(Uri.parse("https://expo.dev"));
                ResolveInfo resolveActivity = packageManager2.resolveActivity(m5191a.intent, 0);
                String str2 = (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
                String str3 = AbstractC8207tz.m34790L0(m5463n, str2) ? str2 : null;
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("browserPackages", m5463n);
                bundle.putStringArrayList("servicePackages", arrayList);
                bundle.putString("preferredBrowserPackage", m2545b);
                bundle.putString("defaultBrowserPackage", str3);
                return bundle;
            case 1:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                Object obj2 = objArr[0];
                OpenBrowserOptions openBrowserOptions = (OpenBrowserOptions) objArr[1];
                String str4 = (String) obj2;
                C0954OI c0954oi = new C0954OI();
                Integer toolbarColor = openBrowserOptions.getToolbarColor();
                if (toolbarColor != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR, toolbarColor.intValue());
                    c0954oi.f10805e = bundle2;
                }
                Integer secondaryToolbarColor = openBrowserOptions.getSecondaryToolbarColor();
                if (secondaryToolbarColor != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR, secondaryToolbarColor.intValue());
                    c0954oi.f10805e = bundle3;
                }
                c0954oi.f10801a.putExtra(CustomTabsIntent.EXTRA_TITLE_VISIBILITY_STATE, openBrowserOptions.getShowTitle() ? 1 : 0);
                if (openBrowserOptions.getEnableDefaultShareMenuItem()) {
                    c0954oi.m5192b(1);
                }
                CustomTabsIntent m5191a2 = c0954oi.m5191a();
                m5191a2.intent.putExtra(CustomTabsIntent.EXTRA_ENABLE_URLBAR_HIDING, openBrowserOptions.getEnableBarCollapsing());
                String browserPackage = openBrowserOptions.getBrowserPackage();
                if (!TextUtils.isEmpty(browserPackage)) {
                    m5191a2.intent.setPackage(browserPackage);
                }
                if (openBrowserOptions.getShouldCreateTask()) {
                    m5191a2.intent.addFlags(268435456);
                    if (!openBrowserOptions.getShowInRecents()) {
                        m5191a2.intent.addFlags(8388608);
                        m5191a2.intent.addFlags(1073741824);
                    }
                }
                m5191a2.intent.setData(Uri.parse(str4));
                C12480or2 c12480or22 = this.f51910b;
                PackageManager packageManager3 = ((C6709hg) c12480or22.m33094f().f11278a).m30096c().getPackageManager();
                if (packageManager3 == null) {
                    throw new PackageManagerNotFoundException();
                }
                List<ResolveInfo> queryIntentActivities = packageManager3.queryIntentActivities(m5191a2.intent, 0);
                AbstractC10379bz0.m10864p(queryIntentActivities, "queryIntentActivities(...)");
                if (queryIntentActivities.isEmpty()) {
                    throw new NoMatchingActivityException();
                }
                Ow2 m33094f = c12480or22.m33094f();
                Uri data = m5191a2.intent.getData();
                if (data == null) {
                    throw new NoUrlProvidedException();
                }
                m32332x5025ccdc(m5191a2, ((C6709hg) m33094f.f11278a).m30096c(), data);
                return C10987fk0.m29569i(new Pair("type", "opened"));
            case 2:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                String str5 = (String) objArr2[0];
                C12480or2 c12480or23 = this.f51910b;
                String m33092d = C12480or2.m33092d(c12480or23, str5);
                C0612JI m33093e = c12480or23.m33093e();
                m33093e.f7011d.m6140j(new C0483HI());
                m33093e.m3781b(m33092d);
                return C10987fk0.m29569i(new Pair("servicePackage", m33092d));
            case 3:
                Object[] objArr3 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr3, "<destruct>");
                String str6 = (String) objArr3[0];
                C12480or2 c12480or24 = this.f51910b;
                String m33092d2 = C12480or2.m33092d(c12480or24, str6);
                C0612JI m33093e2 = c12480or24.m33093e();
                if (!m33092d2.equals(m33093e2.f7010c)) {
                    return new Bundle();
                }
                m33093e2.m3780a();
                return C10987fk0.m29569i(new Pair("servicePackage", m33092d2));
            default:
                Object[] objArr4 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr4, "<destruct>");
                Object obj3 = objArr4[0];
                String str7 = (String) objArr4[1];
                C12480or2 c12480or25 = this.f51910b;
                String m33092d3 = C12480or2.m33092d(c12480or25, str7);
                final C0612JI m33093e3 = c12480or25.m33093e();
                final Uri parse = Uri.parse((String) obj3);
                AbstractC10379bz0.m10864p(parse, "parse(...)");
                C9568Qz0 c9568Qz0 = m33093e3.f7012e;
                final int i = 0;
                c9568Qz0.m6140j(new InterfaceC0016AE() { // from class: II
                    @Override // p000.InterfaceC0016AE
                    public final void apply(Object obj4) {
                        switch (i) {
                            case 0:
                                Uri uri = (Uri) parse;
                                C1155RI c1155ri = (C1155RI) obj4;
                                if (c1155ri != null) {
                                    c1155ri.m6323a(uri, null);
                                    break;
                                }
                                break;
                            default:
                                C0612JI c0612ji = (C0612JI) parse;
                                AbstractC0411GI abstractC0411GI = (AbstractC0411GI) obj4;
                                AbstractC10379bz0.m10865q(abstractC0411GI, "client");
                                c0612ji.f7012e.m6136F(abstractC0411GI.m2546c(null));
                                break;
                        }
                    }
                });
                m33093e3.m3781b(m33092d3);
                if (c9568Qz0.f12838b == null) {
                    final int i2 = 1;
                    m33093e3.f7011d.m6140j(new InterfaceC0016AE() { // from class: II
                        @Override // p000.InterfaceC0016AE
                        public final void apply(Object obj4) {
                            switch (i2) {
                                case 0:
                                    Uri uri = (Uri) m33093e3;
                                    C1155RI c1155ri = (C1155RI) obj4;
                                    if (c1155ri != null) {
                                        c1155ri.m6323a(uri, null);
                                        break;
                                    }
                                    break;
                                default:
                                    C0612JI c0612ji = (C0612JI) m33093e3;
                                    AbstractC0411GI abstractC0411GI = (AbstractC0411GI) obj4;
                                    AbstractC10379bz0.m10865q(abstractC0411GI, "client");
                                    c0612ji.f7012e.m6136F(abstractC0411GI.m2546c(null));
                                    break;
                            }
                        }
                    });
                }
                return C10987fk0.m29569i(new Pair("servicePackage", m33092d3));
        }
    }
}
