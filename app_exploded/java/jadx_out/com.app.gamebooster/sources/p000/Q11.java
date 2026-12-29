package p000;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q11 implements Comparable, Parcelable {
    public static final Parcelable.Creator<Q11> CREATOR = new DX0(6);

    /* renamed from: a */
    public final Calendar f12152a;

    /* renamed from: b */
    public final int f12153b;

    /* renamed from: c */
    public final int f12154c;

    /* renamed from: d */
    public final int f12155d;

    /* renamed from: e */
    public final int f12156e;

    /* renamed from: f */
    public final long f12157f;

    /* renamed from: g */
    public String f12158g;

    public Q11(Calendar calendar) {
        calendar.set(5, 1);
        Calendar m6774a = Sk2.m6774a(calendar);
        this.f12152a = m6774a;
        this.f12153b = m6774a.get(2);
        this.f12154c = m6774a.get(1);
        this.f12155d = m6774a.getMaximum(7);
        this.f12156e = m6774a.getActualMaximum(5);
        this.f12157f = m6774a.getTimeInMillis();
    }

    /* renamed from: a */
    public static Q11 m5852a(int i, int i2) {
        Calendar m6776c = Sk2.m6776c(null);
        m6776c.set(1, i);
        m6776c.set(2, i2);
        return new Q11(m6776c);
    }

    /* renamed from: b */
    public static Q11 m5853b(long j) {
        Calendar m6776c = Sk2.m6776c(null);
        m6776c.setTimeInMillis(j);
        return new Q11(m6776c);
    }

    /* renamed from: c */
    public final String m5854c() {
        if (this.f12158g == null) {
            long timeInMillis = this.f12152a.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = Sk2.f14108a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f12158g = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f12158g;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f12152a.compareTo(((Q11) obj).f12152a);
    }

    /* renamed from: d */
    public final int m5855d(Q11 q11) {
        if (!(this.f12152a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (q11.f12153b - this.f12153b) + ((q11.f12154c - this.f12154c) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q11)) {
            return false;
        }
        Q11 q11 = (Q11) obj;
        return this.f12153b == q11.f12153b && this.f12154c == q11.f12154c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12153b), Integer.valueOf(this.f12154c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12154c);
        parcel.writeInt(this.f12153b);
    }
}
