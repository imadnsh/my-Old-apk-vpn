package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import androidx.media3.common.C1848C;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.ShortcutBadgeException;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.AdwHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.ApexHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.AsusHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.DefaultBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.EverythingMeHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.HuaweiHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.NewHtcHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.NovaHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.OPPOHomeBader;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.SamsungHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.SonyHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.VivoHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.ZukHomeBadger;
import io.sentry.android.core.AbstractC6925S;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TT1 {

    /* renamed from: a */
    public static final LinkedList f14727a;

    /* renamed from: b */
    public static InterfaceC1186Rl f14728b;

    /* renamed from: c */
    public static ComponentName f14729c;

    static {
        LinkedList linkedList = new LinkedList();
        f14727a = linkedList;
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(AsusHomeBadger.class);
        linkedList.add(HuaweiHomeBadger.class);
        linkedList.add(OPPOHomeBader.class);
        linkedList.add(SamsungHomeBadger.class);
        linkedList.add(ZukHomeBadger.class);
        linkedList.add(VivoHomeBadger.class);
        linkedList.add(EverythingMeHomeBadger.class);
    }

    private TT1() {
    }

    /* renamed from: a */
    public static void m7004a(int i, Context context) {
        InterfaceC1186Rl interfaceC1186Rl;
        if (f14728b == null) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                f14729c = launchIntentForPackage.getComponent();
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
                if (resolveActivity != null && !resolveActivity.activityInfo.name.toLowerCase().contains("resolver")) {
                    String str = resolveActivity.activityInfo.packageName;
                    Iterator it = f14727a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        try {
                            interfaceC1186Rl = (InterfaceC1186Rl) ((Class) it.next()).newInstance();
                        } catch (Exception unused) {
                            interfaceC1186Rl = null;
                        }
                        if (interfaceC1186Rl != null && interfaceC1186Rl.mo6474a().contains(str)) {
                            f14728b = interfaceC1186Rl;
                            break;
                        }
                    }
                    if (f14728b == null) {
                        String str2 = Build.MANUFACTURER;
                        if (str2.equalsIgnoreCase("ZUK")) {
                            f14728b = new ZukHomeBadger();
                        } else if (str2.equalsIgnoreCase("OPPO")) {
                            f14728b = new OPPOHomeBader();
                        } else if (str2.equalsIgnoreCase("VIVO")) {
                            f14728b = new VivoHomeBadger();
                        } else {
                            f14728b = new DefaultBadger();
                        }
                    }
                }
            } else {
                AbstractC6925S.m30751h("ShortcutBadger", "Unable to find launch intent for package " + context.getPackageName());
            }
            throw new ShortcutBadgeException("No default launcher available");
        }
        try {
            f14728b.mo6475b(context, f14729c, i);
        } catch (Exception e) {
            throw new ShortcutBadgeException("Unable to execute badge", e);
        }
    }
}
