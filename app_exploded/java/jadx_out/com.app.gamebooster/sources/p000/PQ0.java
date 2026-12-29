package p000;

import android.icu.util.LocaleData;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"LPQ0;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-localization_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PQ0 extends AbstractC12180n11 {

    /* renamed from: c */
    public InterfaceC13254te0 f11559c = new C12125mj0(27);

    /* renamed from: d */
    public static Map m5620d(Locale locale) {
        try {
            return AbstractC10949fW0.m29437j0(new Pair("currencyCode", Currency.getInstance(locale).getCurrencyCode()), new Pair("currencySymbol", Currency.getInstance(locale).getSymbol(locale)), new Pair("languageCurrencyCode", Currency.getInstance(locale).getCurrencyCode()), new Pair("languageCurrencySymbol", Currency.getInstance(locale).getSymbol(locale)));
        } catch (Exception unused) {
            return AbstractC10949fW0.m29437j0(new Pair("currencyCode", null), new Pair("currencySymbol", null), new Pair("languageCurrencyCode", null), new Pair("languageCurrencySymbol", null));
        }
    }

    /* renamed from: e */
    public static String m5621e(Locale locale) {
        LocaleData.MeasurementSystem measurementSystem;
        LocaleData.MeasurementSystem measurementSystem2;
        LocaleData.MeasurementSystem measurementSystem3;
        LocaleData.MeasurementSystem measurementSystem4;
        if (Build.VERSION.SDK_INT >= 28) {
            measurementSystem = LocaleData.getMeasurementSystem(ULocale.forLocale(locale));
            measurementSystem2 = LocaleData.MeasurementSystem.SI;
            if (AbstractC10379bz0.m10859k(measurementSystem, measurementSystem2)) {
                return "metric";
            }
            measurementSystem3 = LocaleData.MeasurementSystem.UK;
            if (!AbstractC10379bz0.m10859k(measurementSystem, measurementSystem3)) {
                measurementSystem4 = LocaleData.MeasurementSystem.US;
                return AbstractC10379bz0.m10859k(measurementSystem, measurementSystem4) ? "us" : "metric";
            }
        } else if (!E12.m1726m0(RQ0.m6381b(locale), "uk", false)) {
            return AbstractC8207tz.m34790L0(RQ0.f13106a, RQ0.m6381b(locale)) ? "us" : "metric";
        }
        return "uk";
    }

    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (PQ0.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw = new C1585Xw(this, false);
            LinkedHashMap linkedHashMap = (LinkedHashMap) c1585Xw.f18129o;
            c1585Xw.f18125k = "ExpoLocalization";
            C7483je[] c7483jeArr = new C7483je[0];
            LinkedHashMap linkedHashMap2 = AbstractC13533vI1.f58957a;
            JF1 jf1 = IF1.f6249a;
            C13370uI1 c13370uI1 = (C13370uI1) linkedHashMap2.get(jf1.mo3768b(Object.class));
            if (c13370uI1 == null) {
                c13370uI1 = new C13370uI1(jf1.mo3768b(Object.class));
                linkedHashMap2.put(jf1.mo3768b(Object.class), c13370uI1);
            }
            c1585Xw.f18118d.put("getLocales", new C12845r42("getLocales", c7483jeArr, c13370uI1, new C0824MH(this, 17)));
            C7483je[] c7483jeArr2 = new C7483je[0];
            C13370uI1 c13370uI12 = (C13370uI1) linkedHashMap2.get(jf1.mo3768b(Object.class));
            if (c13370uI12 == null) {
                c13370uI12 = new C13370uI1(jf1.mo3768b(Object.class));
                linkedHashMap2.put(jf1.mo3768b(Object.class), c13370uI12);
            }
            c1585Xw.f18118d.put("getCalendars", new C12845r42("getCalendars", c7483jeArr2, c13370uI12, new C0463H(this, 21)));
            c1585Xw.m8306b("onLocaleSettingsChanged", "onCalendarSettingsChanged");
            A20 a20 = A20.f14a;
            linkedHashMap.put(a20, new C1510Wm(a20, new OQ0(this, 1)));
            A20 a202 = A20.f15b;
            linkedHashMap.put(a202, new C1510Wm(a202, new OQ0(this, 2)));
            C12672q11 m8308d = c1585Xw.m8308d();
            Trace.endSection();
            return m8308d;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
