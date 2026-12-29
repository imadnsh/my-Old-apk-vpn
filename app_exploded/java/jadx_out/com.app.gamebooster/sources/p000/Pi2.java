package p000;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.ironsource.C3629T1;
import com.speedchecker.android.sdk.Models.Config.Debug;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Pi2 {

    /* renamed from: a */
    public static final Oi2 f11805a;

    /* renamed from: b */
    public static final Oi2 f11806b;

    /* renamed from: c */
    public static final Oi2 f11807c;

    /* renamed from: d */
    public static final Oi2 f11808d;

    /* renamed from: e */
    public static final Oi2 f11809e;

    static {
        Oi2 oi2 = new Oi2();
        oi2.put("ca", "calendar");
        oi2.put("nu", "numbers");
        oi2.put("hc", "hours");
        oi2.put("co", "collation");
        oi2.put("kn", "colnumeric");
        oi2.put("kf", "colcasefirst");
        f11805a = oi2;
        Oi2 oi22 = new Oi2();
        oi22.put("calendar", "ca");
        oi22.put("numbers", "nu");
        oi22.put("hours", "hc");
        oi22.put("collation", "co");
        oi22.put("colnumeric", "kn");
        oi22.put("colcasefirst", "kf");
        f11806b = oi22;
        Oi2 oi23 = new Oi2();
        oi23.put("dictionary", "dict");
        oi23.put("phonebook", "phonebk");
        oi23.put("traditional", "trad");
        oi23.put("gb2312han", "gb2312");
        f11807c = oi23;
        Oi2 oi24 = new Oi2();
        oi24.put("gregorian", "gregory");
        f11808d = oi24;
        Oi2 oi25 = new Oi2();
        oi25.put("traditional", "traditio");
        f11809e = oi25;
        Oi2 oi26 = new Oi2();
        oi26.put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", C3629T1.f29871i, "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
        oi26.put("co", new String[]{"big5han", "compat", "dict", DevicePublicKeyStringDef.DIRECT, "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
        oi26.put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
    }

    /* renamed from: a */
    public static boolean m5677a(String str, String str2, NQ0 nq0) {
        ULocale uLocale = (ULocale) nq0.m4977c();
        String[] strArr = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            strArr = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            strArr = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            strArr = NumberingSystem.getAvailableNames();
        }
        if (strArr.length == 0) {
            return true;
        }
        return Arrays.asList(strArr).contains(str2);
    }

    /* renamed from: b */
    public static String m5678b(String str) {
        Oi2 oi2 = f11807c;
        return !oi2.containsKey(str) ? str : (String) oi2.get(str);
    }

    /* renamed from: c */
    public static Object m5679c(Object obj, String str) {
        if (str.equals("ca") && (obj instanceof String)) {
            String str2 = (String) obj;
            Oi2 oi2 = f11808d;
            return !oi2.containsKey(str2) ? str2 : (String) oi2.get(str2);
        }
        if (!str.equals("nu") || !(obj instanceof String)) {
            return (str.equals("co") && (obj instanceof String)) ? m5678b((String) obj) : (str.equals("kn") && (obj instanceof String) && obj.equals(Debug.UNIQUE_ID_YES_MODE)) ? "true" : ((str.equals("kn") || str.equals("kf")) && (obj instanceof String) && obj.equals(Debug.UNIQUE_ID_NO_MODE)) ? "false" : obj;
        }
        String str3 = (String) obj;
        Oi2 oi22 = f11809e;
        return !oi22.containsKey(str3) ? str3 : (String) oi22.get(str3);
    }
}
