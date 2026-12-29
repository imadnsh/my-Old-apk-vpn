package p000;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Sk2 {

    /* renamed from: a */
    public static final AtomicReference f14108a = new AtomicReference();

    /* renamed from: a */
    public static Calendar m6774a(Calendar calendar) {
        Calendar m6776c = m6776c(calendar);
        Calendar m6776c2 = m6776c(null);
        m6776c2.set(m6776c.get(1), m6776c.get(2), m6776c.get(5));
        return m6776c2;
    }

    /* renamed from: b */
    public static Calendar m6775b() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    /* renamed from: c */
    public static Calendar m6776c(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
