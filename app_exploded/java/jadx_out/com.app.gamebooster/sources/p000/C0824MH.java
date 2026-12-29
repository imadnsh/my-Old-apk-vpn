package p000;

import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: MH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0824MH implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f9260a;

    public /* synthetic */ C0824MH(int i) {
        this.f9260a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        boolean z;
        Pair pair;
        String str3;
        int i = this.f9260a;
        Ti2 ti2 = Ti2.f14964a;
        int i2 = 1;
        int i3 = 0;
        switch (i) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return UUID.randomUUID().toString();
            case 1:
                InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10862n(interfaceC7703mt);
                return AbstractC0557IR.m3551l(interfaceC7703mt);
            case 2:
                AbstractC10379bz0.m10865q((C7576kx) obj, "it");
                return IX1.f6443j9;
            case 3:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return Double.valueOf(SystemClock.uptimeMillis());
            case 4:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                long maxMemory = Runtime.getRuntime().maxMemory();
                return Double.valueOf(maxMemory != Long.MAX_VALUE ? maxMemory : -1.0d);
            case 5:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                boolean m8818t = Z81.m8818t();
                String str4 = Build.TAGS;
                return Boolean.valueOf(!(m8818t || str4 == null || !AbstractC13814x12.m35631y0(str4, "test-keys", false)) || new File("/system/app/Superuser.apk").exists() || (!m8818t && new File("/system/xbin/su").exists()));
            case 6:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                return ((NativeResponse) objArr[0]).m29231g();
            case 7:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                Object obj2 = objArr2[0];
                NativeResponse nativeResponse = (NativeResponse) obj2;
                nativeResponse.getClass();
                if (!nativeResponse.m29229e(EnumC10922fI1.f44876f)) {
                    nativeResponse.m29230f(EnumC10922fI1.f44877g);
                }
                return ti2;
            case 8:
                Object[] objArr3 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr3, "it");
                return Boolean.valueOf(((NativeResponse) objArr3[0]).f44505d.f11155b);
            case 9:
                Object[] objArr4 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr4, "it");
                D61 d61 = ((NativeResponse) objArr4[0]).f44508g;
                return d61 != null ? d61.f2430a : C12994s00.f56619a;
            case 10:
                Object[] objArr5 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr5, "it");
                D61 d612 = ((NativeResponse) objArr5[0]).f44508g;
                return Integer.valueOf(d612 != null ? d612.f2431b : -1);
            case 11:
                Object[] objArr6 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr6, "it");
                D61 d613 = ((NativeResponse) objArr6[0]).f44508g;
                return (d613 == null || (str = d613.f2432c) == null) ? "" : str;
            case 12:
                Object[] objArr7 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr7, "it");
                D61 d614 = ((NativeResponse) objArr7[0]).f44508g;
                return (d614 == null || (str2 = d614.f2433d) == null) ? "" : str2;
            case 13:
                Object[] objArr8 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr8, "it");
                D61 d615 = ((NativeResponse) objArr8[0]).f44508g;
                return Boolean.valueOf(d615 != null ? d615.f2434e : false);
            case 14:
                Object[] objArr9 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr9, "<destruct>");
                ((NativeRequest) objArr9[0]).m29225c();
                return ti2;
            case 15:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                Uri uri = B40.f803d;
                if (uri != null) {
                    return uri.toString();
                }
                return null;
            case 16:
                InterfaceC7703mt interfaceC7703mt2 = (InterfaceC7703mt) obj;
                if (interfaceC7703mt2.mo908b() == 1) {
                    InterfaceC7602lM mo521f = interfaceC7703mt2.mo521f();
                    AbstractC10379bz0.m10863o(mo521f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String str5 = JA0.f6870a;
                    if (JA0.f6879j.containsKey(AbstractC0420GR.m2605g((InterfaceC6464dx) mo521f))) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 17:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                ArrayList arrayList = new ArrayList();
                LQ0 lq0 = LQ0.f8683b;
                LocaleList localeList = LocaleList.getDefault();
                LQ0 lq02 = new LQ0(new MQ0(localeList));
                int size = localeList.size();
                while (i3 < size) {
                    try {
                        Locale locale = lq02.f8684a.f9321a.get(i3);
                        if (locale != null) {
                            DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale);
                            Pair pair2 = new Pair("languageTag", locale.toLanguageTag());
                            Pair pair3 = new Pair("regionCode", RQ0.m6381b(locale));
                            Pair pair4 = new Pair("languageRegionCode", RQ0.m6380a(locale));
                            Pair pair5 = new Pair("textDirection", TextUtils.getLayoutDirectionFromLocale(locale) == i2 ? "rtl" : "ltr");
                            Pair pair6 = new Pair(RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, locale.getLanguage());
                            String script = locale.getScript();
                            if (script.length() == 0) {
                                script = null;
                            }
                            Pair pair7 = new Pair("languageScriptCode", script);
                            Pair pair8 = new Pair("decimalSeparator", String.valueOf(decimalFormatSymbols.getDecimalSeparator()));
                            Pair pair9 = new Pair("digitGroupingSeparator", String.valueOf(decimalFormatSymbols.getGroupingSeparator()));
                            Pair pair10 = new Pair("measurementSystem", PQ0.m5621e(locale));
                            String m6381b = RQ0.m6381b(locale);
                            if (m6381b == null) {
                                pair = pair10;
                                str3 = null;
                            } else {
                                pair = pair10;
                                str3 = RQ0.f13107b.contains(m6381b) ? "fahrenheit" : "celsius";
                            }
                            arrayList.add(AbstractC10949fW0.m29441n0(AbstractC10949fW0.m29437j0(pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair, new Pair("temperatureUnit", str3)), PQ0.m5620d(locale)));
                        }
                    } catch (Exception e) {
                        AbstractC6925S.m30742A("expo-localization", "Failed to get locale for index " + i3, e);
                    }
                    i3++;
                    i2 = 1;
                }
                return arrayList;
            case 18:
                return ((C13224tR0) obj).f57695b.invoke();
            case 19:
                return (InterfaceC7703mt) obj;
            case 20:
                return (InterfaceC7703mt) obj;
            case 21:
                YT1 yt1 = (YT1) obj;
                AbstractC10379bz0.m10865q(yt1, "$this$function");
                String concat = "java/util/".concat("Spliterator");
                RA0 ra0 = AbstractC9443Oq1.f11168b;
                yt1.m8625c(concat, ra0, ra0);
                return ti2;
            case 22:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                AbstractC12587pY1.f54876b = true;
                return ti2;
            case 23:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                AbstractC12587pY1.f54875a = false;
                return ti2;
            case 24:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                AbstractC12587pY1.f54875a = false;
                return ti2;
            default:
                if (((C9576Rc0) obj) != null) {
                    return Boolean.valueOf(!r0.equals(FZ1.f4370y));
                }
                throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
        }
    }

    public /* synthetic */ C0824MH(Object obj, int i) {
        this.f9260a = i;
    }
}
