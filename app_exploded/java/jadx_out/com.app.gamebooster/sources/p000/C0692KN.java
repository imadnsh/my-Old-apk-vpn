package p000;

import com.google.gson.JsonSyntaxException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* renamed from: KN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0692KN extends AbstractC12607pf2 {

    /* renamed from: c */
    public static final C0490HN f7877c = new C0490HN();

    /* renamed from: a */
    public final AbstractC0617JN f7878a;

    /* renamed from: b */
    public final ArrayList f7879b;

    public C0692KN(AbstractC0617JN abstractC0617JN, int i, int i2) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        this.f7879b = arrayList;
        Objects.requireNonNull(abstractC0617JN);
        this.f7878a = abstractC0617JN;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (VA0.f16109a >= 9) {
            StringBuilder sb = new StringBuilder();
            if (i == 0) {
                str = "EEEE, MMMM d, yyyy";
            } else if (i == 1) {
                str = "MMMM d, yyyy";
            } else if (i == 2) {
                str = "MMM d, yyyy";
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown DateFormat style: "));
                }
                str = "M/d/yy";
            }
            sb.append(str);
            sb.append(" ");
            if (i2 == 0 || i2 == 1) {
                str2 = "h:mm:ss a z";
            } else if (i2 == 2) {
                str2 = "h:mm:ss a";
            } else {
                if (i2 != 3) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "Unknown DateFormat style: "));
                }
                str2 = "h:mm a";
            }
            sb.append(str2);
            arrayList.add(new SimpleDateFormat(sb.toString(), locale));
        }
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        Date m8268b;
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        String nextString = c12541pC0.nextString();
        synchronized (this.f7879b) {
            try {
                Iterator it = this.f7879b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            m8268b = AbstractC9924Xo0.m8268b(nextString, new ParsePosition(0));
                            break;
                        } catch (ParseException e) {
                            StringBuilder m4597n = AbstractC0804Lz.m4597n("Failed parsing '", nextString, "' as Date; at path ");
                            m4597n.append(c12541pC0.getPreviousPath());
                            throw new JsonSyntaxException(m4597n.toString(), e);
                        }
                    }
                    DateFormat dateFormat = (DateFormat) it.next();
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            m8268b = dateFormat.parse(nextString);
                            break;
                        } finally {
                            dateFormat.setTimeZone(timeZone);
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f7878a.mo3535a(m8268b);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.f7879b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            hc0.mo1836i();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f7879b.get(0);
        synchronized (this.f7879b) {
            format = dateFormat.format(date);
        }
        hc0.mo1833Q(format);
    }
}
