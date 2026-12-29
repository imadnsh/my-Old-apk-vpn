package com.ironsource;

import android.text.TextUtils;
import com.ironsource.AbstractC3308B3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.Zf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3751Zf {

    /* renamed from: a */
    private static final Map<IronSource.EnumC5137a, C5449z0> f30348a = new HashMap();

    /* renamed from: com.ironsource.Zf$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f30349a;

        /* renamed from: b */
        static final /* synthetic */ int[] f30350b;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            f30350b = iArr;
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = f30350b;
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = f30350b;
                EnumC12072mN0 enumC12072mN03 = EnumC12072mN0.f52440b;
                iArr3[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = f30350b;
                EnumC12072mN0 enumC12072mN04 = EnumC12072mN0.f52440b;
                iArr4[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr5 = new int[IronSource.EnumC5137a.values().length];
            f30349a = iArr5;
            try {
                iArr5[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30349a[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30349a[IronSource.EnumC5137a.NATIVE_AD.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30349a[IronSource.EnumC5137a.BANNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: a */
    public static C3718Y0 m20362a(AbstractC3377F0 abstractC3377F0, int i) {
        return m20364a(abstractC3377F0).m24861a(abstractC3377F0.mo17624b().m21759c(), abstractC3377F0.m18265n(), i);
    }

    /* renamed from: b */
    public static b m20371b(IronSource.EnumC5137a enumC5137a) {
        return new b(enumC5137a);
    }

    /* renamed from: c */
    public static int m20373c(IronSource.EnumC5137a enumC5137a) {
        int i = a.f30349a[enumC5137a.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? AbstractC3308B3.e.NOT_SUPPORTED.m17794b() : AbstractC3308B3.e.BANNER.m17794b() : AbstractC3308B3.e.NATIVE_AD.m17794b() : AbstractC3308B3.e.INTERSTITIAL.m17794b() : AbstractC3308B3.e.REWARDED_VIDEO.m17794b();
    }

    /* renamed from: b */
    public static IronSource.EnumC5137a m20372b(EnumC12072mN0 enumC12072mN0) {
        if (enumC12072mN0 == null) {
            return null;
        }
        int i = a.f30350b[enumC12072mN0.ordinal()];
        if (i == 1) {
            return IronSource.EnumC5137a.REWARDED_VIDEO;
        }
        if (i == 2) {
            return IronSource.EnumC5137a.INTERSTITIAL;
        }
        if (i == 3) {
            return IronSource.EnumC5137a.BANNER;
        }
        if (i != 4) {
            return null;
        }
        return IronSource.EnumC5137a.NATIVE_AD;
    }

    /* renamed from: a */
    private static C5449z0 m20364a(AbstractC3377F0 abstractC3377F0) {
        Map<IronSource.EnumC5137a, C5449z0> map = f30348a;
        if (map.containsKey(abstractC3377F0.mo17624b().m21756a())) {
            return map.get(abstractC3377F0.mo17624b().m21756a());
        }
        C5449z0 c5449z0 = new C5449z0();
        map.put(abstractC3377F0.mo17624b().m21756a(), c5449z0);
        return c5449z0;
    }

    /* renamed from: a */
    public static C5366ua m20363a() {
        return C5176p.m22887g().m22934m();
    }

    /* renamed from: a */
    public static void m20369a(Throwable th) {
        IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "SafeRunnable", th);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("reason", th.getMessage());
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        m20367a(EnumC3544O5.f29215R3, jsonObjectInit);
    }

    /* renamed from: com.ironsource.Zf$b */
    public static class b {

        /* renamed from: a */
        private final IronSource.EnumC5137a f30351a;

        public b(IronSource.EnumC5137a enumC5137a) {
            this.f30351a = enumC5137a;
        }

        /* renamed from: b */
        private String m20374b() {
            IronSource.EnumC5137a enumC5137a = this.f30351a;
            return enumC5137a != null ? enumC5137a.name() : "";
        }

        /* renamed from: a */
        public String m20377a(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append(m20374b());
            sb.append(TextUtils.isEmpty(str2) ? "" : AbstractC8323vk.m35202m(" - ", str2));
            String sb2 = sb.toString();
            return TextUtils.isEmpty(str) ? sb2 : AbstractC8323vk.m35212w(sb2, " - ", str);
        }

        /* renamed from: a */
        public String m20376a(String str) {
            return m20377a(str, null);
        }

        /* renamed from: a */
        public String m20375a() {
            return m20376a(null);
        }
    }

    /* renamed from: a */
    public static void m20368a(Exception exc) {
        IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "Exception", exc);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("reason", exc.getMessage());
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        m20367a(EnumC3544O5.f29223S3, jsonObjectInit);
    }

    /* renamed from: a */
    public static void m20367a(EnumC3544O5 enumC3544O5, JSONObject jSONObject) {
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(enumC3544O5, C3315Ba.m17842a(IronSourceUtils.m23043b(false), jSONObject)));
    }

    /* renamed from: a */
    public static boolean m20370a(AdapterBaseInterface adapterBaseInterface, IronSource.EnumC5137a enumC5137a, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(m20366a(enumC5137a))) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }

    /* renamed from: a */
    public static String m20365a(EnumC12072mN0 enumC12072mN0) {
        int i = a.f30350b[enumC12072mN0.ordinal()];
        if (i == 1) {
            return "rewarded";
        }
        if (i == 2) {
            return "interstitial";
        }
        if (i == 3) {
            return "banner";
        }
        if (i != 4) {
            return "";
        }
        return "nativeAd";
    }

    /* renamed from: a */
    public static EnumC12072mN0 m20366a(IronSource.EnumC5137a enumC5137a) {
        int i = a.f30349a[enumC5137a.ordinal()];
        if (i == 1) {
            return EnumC12072mN0.f52442d;
        }
        if (i == 2) {
            return EnumC12072mN0.f52441c;
        }
        if (i == 3) {
            return EnumC12072mN0.f52443e;
        }
        if (i != 4) {
            return null;
        }
        return EnumC12072mN0.f52440b;
    }
}
