package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.I0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3431I0 {
    /* renamed from: a */
    public static int m18557a(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_RV_ALL_SMASHES_SESSION_CAPPED;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return IronSourceError.ERROR_IS_ALL_SMASHES_SESSION_CAPPED;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: b */
    public static int m18558b(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return 1020;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return 1019;
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return 1018;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: c */
    public static int m18559c(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return IronSourceError.ERROR_IS_INSTANCE_INIT_EXCEPTION;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION;
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return IronSourceError.ERROR_NT_INSTANCE_INIT_EXCEPTION;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: d */
    public static int m18560d(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_RV_LOAD_DURING_SHOW;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return IronSourceError.ERROR_IS_LOAD_DURING_SHOW;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: e */
    public static int m18561e(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return 1024;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return IronSourceError.ERROR_BN_LOAD_FAILED_NO_CANDIDATES;
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return IronSourceError.ERROR_NT_LOAD_FAILED_NO_CANDIDATES;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: f */
    public static int m18562f(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL || enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_PLACEMENT_CAPPED;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED;
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: g */
    public static int m18563g(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }

    /* renamed from: h */
    public static int m18564h(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceError.ERROR_RV_SHOW_EXCEPTION;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return IronSourceError.ERROR_IS_SHOW_EXCEPTION;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 510;
    }
}
