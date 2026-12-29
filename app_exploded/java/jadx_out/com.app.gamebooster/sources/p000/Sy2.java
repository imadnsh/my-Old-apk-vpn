package p000;

import android.content.Context;
import android.location.Location;
import android.preference.PreferenceManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Sy2 {

    /* renamed from: a */
    public static Boolean f14279a;

    /* renamed from: b */
    public static final HashSet f14280b;

    static {
        HashSet hashSet = new HashSet();
        f14280b = hashSet;
        hashSet.add("KR");
        hashSet.add("JP");
        hashSet.add("BR");
        hashSet.add("AT");
        hashSet.add("BE");
        hashSet.add("BG");
        hashSet.add("HR");
        hashSet.add("CY");
        hashSet.add("CZ");
        hashSet.add("DK");
        hashSet.add("EE");
        hashSet.add("FI");
        hashSet.add("FR");
        hashSet.add("DE");
        hashSet.add("GR");
        hashSet.add("HU");
        hashSet.add("IE");
        hashSet.add("IT");
        hashSet.add("LV");
        hashSet.add("LT");
        hashSet.add("LU");
        hashSet.add("MT");
        hashSet.add("NL");
        hashSet.add("PL");
        hashSet.add("PT");
        hashSet.add("RO");
        hashSet.add("SK");
        hashSet.add("SI");
        hashSet.add("ES");
        hashSet.add("SE");
        hashSet.add("GB");
        hashSet.add(IronSourceConstants.INTERSTITIAL_EVENT_TYPE);
        hashSet.add("NO");
        hashSet.add("GP");
        hashSet.add("GF");
        hashSet.add("MQ");
        hashSet.add("YT");
        hashSet.add("RE");
        hashSet.add("MF");
        hashSet.add("LI");
    }

    /* renamed from: a */
    public static boolean m6884a(Context context, Location location) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (!applicationContext.getPackageName().contentEquals("uk.co.broadbandspeedchecker") && !applicationContext.getPackageName().contentEquals("medux.demo")) {
            try {
                List<String> list = Dz2.m1692h(applicationContext).m1696B().disabledGDPRApps;
                if (list != null && !list.isEmpty()) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        if (packageName.contentEquals(it.next())) {
                            f14279a = Boolean.FALSE;
                            return false;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            boolean z = PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(applicationContext).f3088b).getBoolean("SPROBE_IS_GDPR", true);
            EDebug.m27039l("PREF:getGDPR: %b", Boolean.valueOf(z));
            if (!z) {
                f14279a = Boolean.FALSE;
                EDebug.m27038l("** isGDPR -> " + f14279a);
                return f14279a.booleanValue();
            }
            if (f14279a != null) {
                EDebug.m27038l("** isGDPR -> " + f14279a);
                return f14279a.booleanValue();
            }
            try {
                String m7437f = Ur2.m7437f(applicationContext, location);
                if (m7437f != null && !m7437f.isEmpty()) {
                    f14279a = Boolean.valueOf(f14280b.contains(m7437f.toUpperCase()));
                    EDebug.m27038l("** isGDPR -> " + f14279a);
                    return f14279a.booleanValue();
                }
                return true;
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m6885b(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (packageName.contentEquals("uk.co.broadbandspeedchecker") || applicationContext.getPackageName().contentEquals("medux.demo")) {
            return false;
        }
        try {
            List<String> list = Dz2.m1692h(applicationContext).m1696B().disabledGDPRApps;
            if (list != null && !list.isEmpty()) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (packageName.contentEquals(it.next())) {
                        f14279a = Boolean.FALSE;
                        return false;
                    }
                }
            }
        } catch (Exception unused) {
        }
        boolean z = PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(applicationContext).f3088b).getBoolean("SPROBE_IS_GDPR", true);
        EDebug.m27039l("PREF:getGDPR: %b", Boolean.valueOf(z));
        if (!z) {
            f14279a = Boolean.FALSE;
            EDebug.m27038l("** isGDPR -> " + f14279a);
            return f14279a.booleanValue();
        }
        if (f14279a != null) {
            EDebug.m27038l("** isGDPR -> " + f14279a);
            return f14279a.booleanValue();
        }
        f14279a = Boolean.valueOf(f14280b.contains(str.toUpperCase()));
        EDebug.m27038l("** isGDPR -> " + f14279a);
        return f14279a.booleanValue();
    }
}
