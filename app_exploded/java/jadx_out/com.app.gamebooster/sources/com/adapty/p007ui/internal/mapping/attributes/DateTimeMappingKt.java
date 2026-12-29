package com.adapty.p007ui.internal.mapping.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.DateTime;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Calendar;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a$\u0010\u0004\u001a\u00020\u0005*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0001H\u0002\u001a\u0016\u0010\t\u001a\u0004\u0018\u00010\n*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0002\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\fH\u0000\u001a\u001e\u0010\r\u001a\u0004\u0018\u00010\n*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¨\u0006\u000f"}, m32050d2 = {"parseTimeZone", "Ljava/util/TimeZone;", "value", "", "applyIntervalComponents", "", "", "baseMs", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "toDateComponentsDateTime", "Lcom/adapty/ui/internal/ui/attributes/DateTime;", "toDateTime", "", "toRelativeDateTime", "anchorStr", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimeMappingKt {
    private static final long applyIntervalComponents(Map<?, ?> map, long j, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        Object obj = map.get("year");
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            Integer valueOf = Integer.valueOf(number.intValue());
            if (valueOf.intValue() == 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                calendar.add(1, valueOf.intValue());
            }
        }
        Object obj2 = map.get("month");
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        if (number2 != null) {
            Integer valueOf2 = Integer.valueOf(number2.intValue());
            if (valueOf2.intValue() == 0) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                calendar.add(2, valueOf2.intValue());
            }
        }
        Object obj3 = map.get("day");
        Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
        if (number3 != null) {
            Integer valueOf3 = Integer.valueOf(number3.intValue());
            if (valueOf3.intValue() == 0) {
                valueOf3 = null;
            }
            if (valueOf3 != null) {
                calendar.add(5, valueOf3.intValue());
            }
        }
        Object obj4 = map.get("hour");
        Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
        if (number4 != null) {
            Integer valueOf4 = Integer.valueOf(number4.intValue());
            if (valueOf4.intValue() == 0) {
                valueOf4 = null;
            }
            if (valueOf4 != null) {
                calendar.add(11, valueOf4.intValue());
            }
        }
        Object obj5 = map.get("minute");
        Number number5 = obj5 instanceof Number ? (Number) obj5 : null;
        if (number5 != null) {
            Integer valueOf5 = Integer.valueOf(number5.intValue());
            if (valueOf5.intValue() == 0) {
                valueOf5 = null;
            }
            if (valueOf5 != null) {
                calendar.add(12, valueOf5.intValue());
            }
        }
        Object obj6 = map.get("second");
        Number number6 = obj6 instanceof Number ? (Number) obj6 : null;
        if (number6 != null) {
            Integer valueOf6 = Integer.valueOf(number6.intValue());
            Integer num = valueOf6.intValue() != 0 ? valueOf6 : null;
            if (num != null) {
                calendar.add(13, num.intValue());
            }
        }
        return calendar.getTimeInMillis();
    }

    public static final TimeZone parseTimeZone(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        if (str.equals("UTC")) {
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            AbstractC10379bz0.m10864p(timeZone, "getTimeZone(\"UTC\")");
            return timeZone;
        }
        if (str.length() <= 0 || !(str.charAt(0) == '+' || str.charAt(0) == '-')) {
            TimeZone timeZone2 = TimeZone.getTimeZone(str);
            AbstractC10379bz0.m10864p(timeZone2, "getTimeZone(value)");
            return timeZone2;
        }
        TimeZone timeZone3 = TimeZone.getTimeZone("GMT".concat(str));
        AbstractC10379bz0.m10864p(timeZone3, "getTimeZone(\"GMT$value\")");
        return timeZone3;
    }

    private static final DateTime toDateComponentsDateTime(Map<?, ?> map) {
        TimeZone timeZone;
        Object obj = map.get("year");
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            int intValue = number.intValue();
            Object obj2 = map.get("month");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            if (number2 != null) {
                int intValue2 = number2.intValue();
                Object obj3 = map.get("day");
                Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
                if (number3 != null) {
                    int intValue3 = number3.intValue();
                    Object obj4 = map.get("hour");
                    Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
                    int intValue4 = number4 != null ? number4.intValue() : 0;
                    Object obj5 = map.get("minute");
                    Number number5 = obj5 instanceof Number ? (Number) obj5 : null;
                    int intValue5 = number5 != null ? number5.intValue() : 0;
                    Object obj6 = map.get("second");
                    Number number6 = obj6 instanceof Number ? (Number) obj6 : null;
                    int intValue6 = number6 != null ? number6.intValue() : 0;
                    Object obj7 = map.get("time_zone");
                    String str = obj7 instanceof String ? (String) obj7 : null;
                    if (str == null || (timeZone = parseTimeZone(str)) == null) {
                        timeZone = TimeZone.getDefault();
                    }
                    Calendar calendar = Calendar.getInstance(timeZone);
                    calendar.set(1, intValue);
                    calendar.set(2, intValue2 - 1);
                    calendar.set(5, intValue3);
                    calendar.set(11, intValue4);
                    calendar.set(12, intValue5);
                    calendar.set(13, intValue6);
                    calendar.set(14, 0);
                    return new DateTime.Absolute(calendar.getTimeInMillis());
                }
            }
        }
        return null;
    }

    public static final DateTime toDateTime(Object obj) {
        if (obj instanceof Number) {
            return new DateTime.Absolute(((Number) obj).longValue());
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        Map map = (Map) obj;
        Object obj2 = map.get("anchor");
        String str = obj2 instanceof String ? (String) obj2 : null;
        return str == null ? toDateComponentsDateTime(map) : toRelativeDateTime(map, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final DateTime toRelativeDateTime(Map<?, ?> map, String str) {
        long timeInMillis;
        boolean m10859k = AbstractC10379bz0.m10859k(str, "start");
        Object obj = map.get("anchor_time_zone");
        String str2 = obj instanceof String ? (String) obj : null;
        TimeZone parseTimeZone = str2 != null ? parseTimeZone(str2) : null;
        if (parseTimeZone == null) {
            parseTimeZone = TimeZone.getDefault();
        }
        switch (str.hashCode()) {
            case -110632015:
                if (str.equals("start_of_day")) {
                    Calendar calendar = Calendar.getInstance(parseTimeZone);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    timeInMillis = calendar.getTimeInMillis();
                    break;
                }
                return null;
            case 109757538:
                if (str.equals("start")) {
                    timeInMillis = System.currentTimeMillis();
                    break;
                }
                return null;
            case 865944191:
                if (str.equals("start_of_week")) {
                    Calendar calendar2 = Calendar.getInstance(parseTimeZone);
                    calendar2.setFirstDayOfWeek(2);
                    calendar2.set(7, 2);
                    calendar2.set(11, 0);
                    calendar2.set(12, 0);
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                    timeInMillis = calendar2.getTimeInMillis();
                    break;
                }
                return null;
            case 866003656:
                if (str.equals("start_of_year")) {
                    Calendar calendar3 = Calendar.getInstance(parseTimeZone);
                    calendar3.set(2, 0);
                    calendar3.set(5, 1);
                    calendar3.set(11, 0);
                    calendar3.set(12, 0);
                    calendar3.set(13, 0);
                    calendar3.set(14, 0);
                    timeInMillis = calendar3.getTimeInMillis();
                    break;
                }
                return null;
            case 1065537877:
                if (str.equals("start_of_month")) {
                    Calendar calendar4 = Calendar.getInstance(parseTimeZone);
                    calendar4.set(5, 1);
                    calendar4.set(11, 0);
                    calendar4.set(12, 0);
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                    timeInMillis = calendar4.getTimeInMillis();
                    break;
                }
                return null;
            default:
                return null;
        }
        Object obj2 = map.get("offset");
        if (obj2 == null) {
            return m10859k ? new DateTime.FromStart(0L) : new DateTime.Absolute(timeInMillis);
        }
        if (obj2 instanceof Number) {
            long longValue = ((Number) obj2).longValue();
            return m10859k ? new DateTime.FromStart(longValue) : new DateTime.Absolute(timeInMillis + longValue);
        }
        if (!(obj2 instanceof Map)) {
            return null;
        }
        AbstractC10379bz0.m10864p(parseTimeZone, "tz");
        long applyIntervalComponents = applyIntervalComponents((Map) obj2, timeInMillis, parseTimeZone);
        return m10859k ? new DateTime.FromStart(applyIntervalComponents - timeInMillis) : new DateTime.Absolute(applyIntervalComponents);
    }
}
