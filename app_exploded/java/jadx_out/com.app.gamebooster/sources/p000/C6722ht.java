package p000;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Pair;

/* renamed from: ht */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6722ht extends AbstractC6657gt {

    /* renamed from: d */
    public static final ZoneId f46639d = ZoneId.of("UTC");

    /* renamed from: b */
    public final int f46640b;

    /* renamed from: c */
    public final ArrayList f46641c;

    public C6722ht(Locale locale) {
        this.f46640b = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        DayOfWeek[] values = DayOfWeek.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (DayOfWeek dayOfWeek : values) {
            arrayList.add(new Pair(dayOfWeek.getDisplayName(TextStyle.FULL, locale), dayOfWeek.getDisplayName(TextStyle.NARROW, locale)));
        }
        this.f46641c = arrayList;
    }

    @Override // p000.AbstractC6657gt
    /* renamed from: a */
    public final C7498jt mo29856a(long j) {
        return m30135d(Instant.ofEpochMilli(j).atZone(f46639d).withDayOfMonth(1).toLocalDate());
    }

    @Override // p000.AbstractC6657gt
    /* renamed from: b */
    public final C6525et mo29857b() {
        LocalDate now = LocalDate.now();
        return new C6525et(now.getYear(), now.getMonthValue(), now.getDayOfMonth(), now.atTime(LocalTime.MIDNIGHT).atZone(f46639d).toInstant().toEpochMilli());
    }

    /* renamed from: c */
    public final C6525et m30134c(long j) {
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(f46639d).toLocalDate();
        return new C6525et(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth(), 1000 * localDate.atStartOfDay().toEpochSecond(ZoneOffset.UTC));
    }

    /* renamed from: d */
    public final C7498jt m30135d(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.f46640b;
        if (value < 0) {
            value += 7;
        }
        int i = value;
        return new C7498jt(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), localDate.atTime(LocalTime.MIDNIGHT).atZone(f46639d).toInstant().toEpochMilli(), i);
    }

    public final String toString() {
        return "CalendarModel";
    }
}
