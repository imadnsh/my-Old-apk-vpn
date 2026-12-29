package com.adapty.p007ui.internal.text;

import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10428cG1;
import p000.C10987fk0;
import p000.C11411iI1;
import p000.E12;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \b2\u00020\u0001:\u0005\b\t\n\u000b\fB\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H&\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter;", "", "()V", "format", "", "value", "locale", "Ljava/util/Locale;", "Companion", "DateTime", "Number", "Percent", "Timer", "Lcom/adapty/ui/internal/text/TagConverter$DateTime;", "Lcom/adapty/ui/internal/text/TagConverter$Number;", "Lcom/adapty/ui/internal/text/TagConverter$Percent;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class TagConverter {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u000e\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Companion;", "", "()V", "fromJson", "Lcom/adapty/ui/internal/text/TagConverter;", "spec", "Lcom/adapty/ui/internal/text/ConverterSpec;", "validateNumberFormat", "", "format", "formatParam", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String formatParam(ConverterSpec converterSpec) {
            Map<String, Object> params = converterSpec.getParams();
            Object obj = params != null ? params.get("format") : null;
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        private final String validateNumberFormat(String format) {
            C10428cG1 c10428cG1;
            if (format == null) {
                return null;
            }
            c10428cG1 = TagConverterKt.NUMBER_FORMAT_REGEX;
            if (c10428cG1.m11017c(format)) {
                return format;
            }
            UtilsKt.log(AdaptyLogLevel.WARN, new TagConverter$Companion$validateNumberFormat$1(format));
            return null;
        }

        public final TagConverter fromJson(ConverterSpec spec) {
            AbstractC10379bz0.m10865q(spec, "spec");
            Timer fromParams = Timer.INSTANCE.fromParams(spec.getName(), spec.getParams());
            if (fromParams != null) {
                return fromParams;
            }
            String name = spec.getName();
            int hashCode = name.hashCode();
            if (hashCode != -1034364087) {
                if (hashCode != -678927291) {
                    if (hashCode == -248858434 && name.equals("date_time")) {
                        return DateTime.INSTANCE.fromParams(spec.getParams());
                    }
                } else if (name.equals("percent")) {
                    String validateNumberFormat = validateNumberFormat(formatParam(spec));
                    return new Percent(validateNumberFormat != null ? validateNumberFormat : "%d");
                }
            } else if (name.equals("number")) {
                String validateNumberFormat2 = validateNumberFormat(formatParam(spec));
                return new Number(validateNumberFormat2 != null ? validateNumberFormat2 : "%d");
            }
            UtilsKt.log(AdaptyLogLevel.WARN, new TagConverter$Companion$fromJson$2(spec));
            return null;
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB!\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$DateTime;", "Lcom/adapty/ui/internal/text/TagConverter;", "pattern", "", "dateStyle", "", "timeStyle", "(Ljava/lang/String;II)V", "buildFormatter", "Ljava/text/DateFormat;", "locale", "Ljava/util/Locale;", "format", "value", "", "Factory", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DateTime extends TagConverter {
        public static final int $stable = 0;

        /* renamed from: Factory, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int STYLE_NONE = -1;
        private final int dateStyle;
        private final String pattern;
        private final int timeStyle;

        @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bJ\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;", "", "()V", "STYLE_NONE", "", "fromParams", "Lcom/adapty/ui/internal/text/TagConverter$DateTime;", "params", "", "", "parseStyle", "s", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.text.TagConverter$DateTime$Factory, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
            
                if (r4.equals("none") == false) goto L27;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private final int parseStyle(java.lang.String r4) {
                /*
                    r3 = this;
                    r0 = -1
                    if (r4 == 0) goto L4a
                    int r1 = r4.hashCode()
                    switch(r1) {
                        case -1078030475: goto L35;
                        case 3154575: goto L2a;
                        case 3327612: goto L1f;
                        case 3387192: goto L16;
                        case 109413500: goto Lb;
                        default: goto La;
                    }
                La:
                    goto L3d
                Lb:
                    java.lang.String r1 = "short"
                    boolean r1 = r4.equals(r1)
                    if (r1 != 0) goto L14
                    goto L3d
                L14:
                    r4 = 3
                    return r4
                L16:
                    java.lang.String r1 = "none"
                    boolean r1 = r4.equals(r1)
                    if (r1 != 0) goto L4a
                    goto L3d
                L1f:
                    java.lang.String r1 = "long"
                    boolean r1 = r4.equals(r1)
                    if (r1 != 0) goto L28
                    goto L3d
                L28:
                    r4 = 1
                    return r4
                L2a:
                    java.lang.String r1 = "full"
                    boolean r1 = r4.equals(r1)
                    if (r1 != 0) goto L33
                    goto L3d
                L33:
                    r4 = 0
                    return r4
                L35:
                    java.lang.String r1 = "medium"
                    boolean r1 = r4.equals(r1)
                    if (r1 != 0) goto L48
                L3d:
                    com.adapty.utils.AdaptyLogLevel r1 = com.adapty.utils.AdaptyLogLevel.WARN
                    com.adapty.ui.internal.text.TagConverter$DateTime$Factory$parseStyle$1 r2 = new com.adapty.ui.internal.text.TagConverter$DateTime$Factory$parseStyle$1
                    r2.<init>(r4)
                    com.adapty.p007ui.internal.utils.UtilsKt.log(r1, r2)
                    return r0
                L48:
                    r4 = 2
                    return r4
                L4a:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.internal.text.TagConverter.DateTime.Companion.parseStyle(java.lang.String):int");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final DateTime fromParams(Map<String, ? extends Object> params) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object obj = params != null ? params.get("format") : null;
                String str = obj instanceof String ? (String) obj : null;
                if (str != null) {
                    int i = -1;
                    return new DateTime(str, i, i, defaultConstructorMarker);
                }
                Object obj2 = params != null ? params.get(TagConverterKt.CONVERTER_PARAM_DATE_STYLE) : null;
                int parseStyle = parseStyle(obj2 instanceof String ? (String) obj2 : null);
                Object obj3 = params != null ? params.get(TagConverterKt.CONVERTER_PARAM_TIME_STYLE) : null;
                return new DateTime(objArr2 == true ? 1 : 0, parseStyle, parseStyle(obj3 instanceof String ? (String) obj3 : null), objArr == true ? 1 : 0);
            }

            private Companion() {
            }
        }

        public /* synthetic */ DateTime(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2);
        }

        private final DateFormat buildFormatter(Locale locale) {
            Object m34972o;
            if (this.pattern == null) {
                int i = this.dateStyle;
                if (i == -1) {
                    return DateFormat.getTimeInstance(this.timeStyle, locale);
                }
                int i2 = this.timeStyle;
                return i2 == -1 ? DateFormat.getDateInstance(i, locale) : DateFormat.getDateTimeInstance(i, i2, locale);
            }
            try {
                m34972o = new SimpleDateFormat(this.pattern, locale);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            return (DateFormat) m34972o;
        }

        @Override // com.adapty.p007ui.internal.text.TagConverter
        public String format(Object value, Locale locale) {
            Date date;
            Object m34972o;
            AbstractC10379bz0.m10865q(value, "value");
            AbstractC10379bz0.m10865q(locale, "locale");
            if (value instanceof Date) {
                date = (Date) value;
            } else {
                if ((value instanceof Boolean) || !(value instanceof java.lang.Number)) {
                    return null;
                }
                date = new Date(((java.lang.Number) value).longValue());
            }
            if (this.pattern == null && this.dateStyle == -1 && this.timeStyle == -1) {
                return "";
            }
            DateFormat buildFormatter = buildFormatter(locale);
            if (buildFormatter == null) {
                return null;
            }
            try {
                m34972o = buildFormatter.format(date);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
        }

        private DateTime(String str, int i, int i2) {
            super(null);
            this.pattern = str;
            this.dateStyle = i;
            this.timeStyle = i2;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Number;", "Lcom/adapty/ui/internal/text/TagConverter;", "format", "", "(Ljava/lang/String;)V", "value", "", "locale", "Ljava/util/Locale;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Number extends TagConverter {
        public static final int $stable = 0;
        private final String format;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Number(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "format");
            this.format = str;
        }

        @Override // com.adapty.p007ui.internal.text.TagConverter
        public String format(Object value, Locale locale) {
            Double coerceToDouble;
            Object m34972o;
            AbstractC10379bz0.m10865q(value, "value");
            AbstractC10379bz0.m10865q(locale, "locale");
            coerceToDouble = TagConverterKt.coerceToDouble(value);
            if (coerceToDouble == null) {
                return null;
            }
            try {
                m34972o = E12.m1724k0(this.format, "d", false) ? String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) coerceToDouble.doubleValue())}, 1)) : TagConverterKt.applyDecimalSeparator(String.format(this.format, Arrays.copyOf(new Object[]{coerceToDouble}, 1)), locale);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Percent;", "Lcom/adapty/ui/internal/text/TagConverter;", "format", "", "(Ljava/lang/String;)V", "value", "", "locale", "Ljava/util/Locale;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Percent extends TagConverter {
        public static final int $stable = 0;
        private final String format;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Percent(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "format");
            this.format = str;
        }

        @Override // com.adapty.p007ui.internal.text.TagConverter
        public String format(Object value, Locale locale) {
            Double coerceToDouble;
            Object m34972o;
            AbstractC10379bz0.m10865q(value, "value");
            AbstractC10379bz0.m10865q(locale, "locale");
            coerceToDouble = TagConverterKt.coerceToDouble(value);
            if (coerceToDouble == null) {
                return null;
            }
            double m29583p = C10987fk0.m29583p(coerceToDouble.doubleValue(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d) * 100.0d;
            try {
                m34972o = E12.m1724k0(this.format, "d", false) ? String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) m29583p)}, 1)) : TagConverterKt.applyDecimalSeparator(String.format(this.format, Arrays.copyOf(new Object[]{Double.valueOf(m29583p)}, 1)), locale);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
        }
    }

    @Metadata(m32049d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00132\u00020\u0001:\r\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001cB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\f\u001d\u001e\u001f !\"#$%&'(¨\u0006)"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer;", "Lcom/adapty/ui/internal/text/TagConverter;", "updatesPerSecond", "", "(I)V", "getUpdatesPerSecond", "()I", "format", "", "value", "", "locale", "Ljava/util/Locale;", "formatSeconds", "seconds", "", "Centiseconds", "Days", "Deciseconds", "Factory", "Hours", "Milliseconds", "Minutes", "Seconds", "TotalDays", "TotalHours", "TotalMilliseconds", "TotalMinutes", "TotalSeconds", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Centiseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Days;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Deciseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Hours;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Minutes;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$Seconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalDays;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalHours;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMilliseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMinutes;", "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalSeconds;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class Timer extends TagConverter {
        public static final int $stable = 0;

        /* renamed from: Factory, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final long SECONDS_PER_DAY = 86400;
        private static final long SECONDS_PER_HOUR = 3600;
        private static final long SECONDS_PER_MINUTE = 60;
        private final int updatesPerSecond;

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Centiseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "()V", "formatSeconds", "", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Centiseconds extends Timer {
            public static final int $stable = 0;
            public static final Centiseconds INSTANCE = new Centiseconds();

            private Centiseconds() {
                super(100, null);
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(((long) (seconds * 100)) % 100)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Days;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Days extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Days(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf(((long) seconds) / Timer.SECONDS_PER_DAY)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Deciseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "()V", "formatSeconds", "", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Deciseconds extends Timer {
            public static final int $stable = 0;
            public static final Deciseconds INSTANCE = new Deciseconds();

            private Deciseconds() {
                super(10, null);
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format("%d", Arrays.copyOf(new Object[]{Long.valueOf(((long) (seconds * 10)) % 10)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;", "", "()V", "SECONDS_PER_DAY", "", "SECONDS_PER_HOUR", "SECONDS_PER_MINUTE", "fromParams", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "name", "", "params", "", "validateIntegerFormat", "format", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.text.TagConverter$Timer$Factory, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final String validateIntegerFormat(String format) {
                C10428cG1 c10428cG1;
                c10428cG1 = TagConverterKt.INTEGER_FORMAT_REGEX;
                if (c10428cG1.m11017c(format)) {
                    return format;
                }
                UtilsKt.log(AdaptyLogLevel.WARN, new TagConverter$Timer$Factory$validateIntegerFormat$1(format));
                return null;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            public final Timer fromParams(String name, Map<String, ? extends Object> params) {
                AbstractC10379bz0.m10865q(name, "name");
                Object obj = params != null ? params.get("format") : null;
                String str = obj instanceof String ? (String) obj : null;
                String validateIntegerFormat = str != null ? validateIntegerFormat(str) : null;
                switch (name.hashCode()) {
                    case -910026012:
                        if (name.equals("total_minutes")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%d";
                            }
                            return new TotalMinutes(validateIntegerFormat);
                        }
                        return null;
                    case -705873806:
                        if (name.equals("total_days")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%d";
                            }
                            return new TotalDays(validateIntegerFormat);
                        }
                        return null;
                    case -403144108:
                        if (name.equals("total_hours")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%d";
                            }
                            return new TotalHours(validateIntegerFormat);
                        }
                        return null;
                    case -280554594:
                        if (name.equals("centiseconds")) {
                            return Centiseconds.INSTANCE;
                        }
                        return null;
                    case -242281480:
                        if (name.equals("deciseconds")) {
                            return Deciseconds.INSTANCE;
                        }
                        return null;
                    case -4831100:
                        if (name.equals("total_seconds")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%d";
                            }
                            return new TotalSeconds(validateIntegerFormat);
                        }
                        return null;
                    case 3076183:
                        if (name.equals("days")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%01d";
                            }
                            return new Days(validateIntegerFormat);
                        }
                        return null;
                    case 85195282:
                        if (name.equals("milliseconds")) {
                            return Milliseconds.INSTANCE;
                        }
                        return null;
                    case 99469071:
                        if (name.equals("hours")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%01d";
                            }
                            return new Hours(validateIntegerFormat);
                        }
                        return null;
                    case 524416813:
                        if (name.equals("total_milliseconds")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%d";
                            }
                            return new TotalMilliseconds(validateIntegerFormat);
                        }
                        return null;
                    case 1064901855:
                        if (name.equals("minutes")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%01d";
                            }
                            return new Minutes(validateIntegerFormat);
                        }
                        return null;
                    case 1970096767:
                        if (name.equals("seconds")) {
                            if (validateIntegerFormat == null) {
                                validateIntegerFormat = "%01d";
                            }
                            return new Seconds(validateIntegerFormat);
                        }
                        return null;
                    default:
                        return null;
                }
            }

            private Companion() {
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Hours;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Hours extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Hours(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((((long) seconds) % Timer.SECONDS_PER_DAY) / Timer.SECONDS_PER_HOUR)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "()V", "formatSeconds", "", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Milliseconds extends Timer {
            public static final int $stable = 0;
            public static final Milliseconds INSTANCE = new Milliseconds();

            private Milliseconds() {
                super(120, null);
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format("%03d", Arrays.copyOf(new Object[]{Long.valueOf(((long) (seconds * 1000)) % 1000)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Minutes;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Minutes extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Minutes(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((((long) seconds) % Timer.SECONDS_PER_HOUR) / 60)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$Seconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Seconds extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Seconds(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf(((long) seconds) % 60)}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalDays;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class TotalDays extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TotalDays(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) (seconds / Timer.SECONDS_PER_DAY))}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalHours;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class TotalHours extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TotalHours(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) (seconds / Timer.SECONDS_PER_HOUR))}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMilliseconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class TotalMilliseconds extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TotalMilliseconds(String str) {
                super(120, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) (seconds * 1000))}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMinutes;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class TotalMinutes extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TotalMinutes(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) (seconds / 60))}, 1));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalSeconds;", "Lcom/adapty/ui/internal/text/TagConverter$Timer;", "format", "", "(Ljava/lang/String;)V", "formatSeconds", "seconds", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class TotalSeconds extends Timer {
            public static final int $stable = 0;
            private final String format;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TotalSeconds(String str) {
                super(1, null);
                AbstractC10379bz0.m10865q(str, "format");
                this.format = str;
            }

            @Override // com.adapty.ui.internal.text.TagConverter.Timer
            public String formatSeconds(double seconds) {
                return String.format(this.format, Arrays.copyOf(new Object[]{Long.valueOf((long) seconds)}, 1));
            }
        }

        public /* synthetic */ Timer(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        @Override // com.adapty.p007ui.internal.text.TagConverter
        public final String format(Object value, Locale locale) {
            Object m34972o;
            AbstractC10379bz0.m10865q(value, "value");
            AbstractC10379bz0.m10865q(locale, "locale");
            if (value instanceof Boolean) {
                return null;
            }
            java.lang.Number number = value instanceof java.lang.Number ? (java.lang.Number) value : null;
            if (number == null) {
                return null;
            }
            double doubleValue = number.doubleValue();
            if (doubleValue < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                doubleValue = 0.0d;
            }
            try {
                m34972o = formatSeconds(doubleValue);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
        }

        public abstract String formatSeconds(double seconds);

        public final int getUpdatesPerSecond() {
            return this.updatesPerSecond;
        }

        private Timer(int i) {
            super(null);
            this.updatesPerSecond = i;
        }
    }

    public /* synthetic */ TagConverter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String format(Object value, Locale locale);

    private TagConverter() {
    }
}
