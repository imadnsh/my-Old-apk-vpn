package com.adapty.p007ui.internal.utils;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.E12;

@Metadata(m32049d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0014\u0010\u0015\u001a\u00020\u0016*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m32050d2 = {"BUILDER_VERSION", "", "CONFIGURATION_FORMAT_VERSION", "CUSTOM_ASSET_SUFFIX", "DARK_THEME_ASSET_SUFFIX", "DEFAULT_PRODUCT_GROUP", "DISABLED_ALPHA", "", "FORMAT_VERSION_5_0_0", "HOUR_MILLIS", "", "LOADING_BG_COLOR", "LOADING_PRODUCTS_RETRY_DELAY", "LOADING_SIZE", "", "LOG_PREFIX", "LOG_PREFIX_ERROR", "NAVIGATION_TRANSITION_KEY_PREFIX", "NO_SHRINK", "RTL_VARIANT_SUFFIX", C5611t.f40057f, "isSameOrNewerVersionThan", "", "older", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ConstsKt {
    public static final String BUILDER_VERSION = "5_0";
    public static final String CONFIGURATION_FORMAT_VERSION = "5.0.0";
    public static final String CUSTOM_ASSET_SUFFIX = "$$custom";
    public static final String DARK_THEME_ASSET_SUFFIX = "@dark";
    public static final String DEFAULT_PRODUCT_GROUP = "group_A";
    public static final float DISABLED_ALPHA = 0.4f;
    public static final String FORMAT_VERSION_5_0_0 = "5.0.0";
    public static final long HOUR_MILLIS = 3600000;
    public static final long LOADING_BG_COLOR = 2147483648L;
    public static final long LOADING_PRODUCTS_RETRY_DELAY = 2000;
    public static final int LOADING_SIZE = 64;
    public static final String LOG_PREFIX = "UI v4.0.2:";
    public static final String LOG_PREFIX_ERROR = "UI v4.0.2 error:";
    public static final String NAVIGATION_TRANSITION_KEY_PREFIX = "navigation_transition_";
    public static final int NO_SHRINK = 0;
    public static final String RTL_VARIANT_SUFFIX = "@rtl";
    public static final String VERSION_NAME = "4.0.2";

    public static final boolean isSameOrNewerVersionThan(String str, String str2) {
        int intValue;
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "older");
        ArrayList m34826v1 = AbstractC8207tz.m34826v1(isSameOrNewerVersionThan$stringVersionToList(str));
        List<Integer> isSameOrNewerVersionThan$stringVersionToList = isSameOrNewerVersionThan$stringVersionToList(str2);
        int size = isSameOrNewerVersionThan$stringVersionToList.size() - m34826v1.size();
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                m34826v1.add(0);
            }
        }
        Iterator it = m34826v1.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            int intValue2 = ((Number) it.next()).intValue();
            Integer num = (Integer) AbstractC8207tz.m34798T0(i2, isSameOrNewerVersionThan$stringVersionToList);
            if (num == null || intValue2 > (intValue = num.intValue())) {
                return true;
            }
            if (intValue2 < intValue) {
                return false;
            }
            i2 = i3;
        }
        return true;
    }

    private static final List<Integer> isSameOrNewerVersionThan$stringVersionToList(String str) {
        List m35613Y0 = AbstractC13814x12.m35613Y0(str, new char[]{FilenameUtils.EXTENSION_SEPARATOR, '-', ' '});
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m35613Y0, 10));
        Iterator it = m35613Y0.iterator();
        while (it.hasNext()) {
            Integer m1736w0 = E12.m1736w0((String) it.next());
            arrayList.add(Integer.valueOf(m1736w0 != null ? m1736w0.intValue() : 0));
        }
        return arrayList;
    }
}
