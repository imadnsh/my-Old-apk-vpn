package com.adapty.p007ui.internal.text;

import com.vungle.ads.internal.protos.Sdk;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.Metadata;
import org.apache.commons.p027io.FilenameUtils;
import p000.C10428cG1;
import p000.D12;
import p000.E12;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e¨\u0006\u0014"}, m32050d2 = {"", "", "coerceToDouble", "(Ljava/lang/Object;)Ljava/lang/Double;", "", "Ljava/util/Locale;", "locale", "applyDecimalSeparator", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "LcG1;", "NUMBER_FORMAT_REGEX", "LcG1;", "INTEGER_FORMAT_REGEX", "DEFAULT_NUMBER_FORMAT", "Ljava/lang/String;", "DEFAULT_TIMER_COMPONENT_FORMAT", "DEFAULT_TIMER_TOTAL_FORMAT", "CONVERTER_PARAM_FORMAT", "CONVERTER_PARAM_DATE_STYLE", "CONVERTER_PARAM_TIME_STYLE", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TagConverterKt {
    public static final String CONVERTER_PARAM_DATE_STYLE = "date_style";
    public static final String CONVERTER_PARAM_FORMAT = "format";
    public static final String CONVERTER_PARAM_TIME_STYLE = "time_style";
    private static final String DEFAULT_NUMBER_FORMAT = "%d";
    private static final String DEFAULT_TIMER_COMPONENT_FORMAT = "%01d";
    private static final String DEFAULT_TIMER_TOTAL_FORMAT = "%d";
    private static final C10428cG1 NUMBER_FORMAT_REGEX = new C10428cG1("^%[+\\-0 ]*(\\d+)?(\\.\\d+)?[df]$");
    private static final C10428cG1 INTEGER_FORMAT_REGEX = new C10428cG1("^%[+\\-0 ]*\\d*d$");

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyDecimalSeparator(String str, Locale locale) {
        char decimalSeparator = DecimalFormatSymbols.getInstance(locale).getDecimalSeparator();
        return decimalSeparator == '.' ? str : E12.m1731r0(str, FilenameUtils.EXTENSION_SEPARATOR, decimalSeparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Double coerceToDouble(Object obj) {
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            return D12.m1439h0((String) obj);
        }
        return null;
    }
}
