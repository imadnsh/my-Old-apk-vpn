package p000;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class If2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        int nextInt;
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        c12541pC0.beginObject();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (c12541pC0.peek() != EnumC13193tC0.f57610d) {
            String nextName = c12541pC0.nextName();
            nextInt = c12541pC0.nextInt();
            nextName.getClass();
            switch (nextName) {
                case "dayOfMonth":
                    i3 = nextInt;
                    break;
                case "minute":
                    i5 = nextInt;
                    break;
                case "second":
                    i6 = nextInt;
                    break;
                case "year":
                    i = nextInt;
                    break;
                case "month":
                    i2 = nextInt;
                    break;
                case "hourOfDay":
                    i4 = nextInt;
                    break;
            }
        }
        c12541pC0.endObject();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        if (((Calendar) obj) == null) {
            hc0.mo1836i();
            return;
        }
        hc0.beginObject();
        hc0.mo1834g("year");
        hc0.mo1830H(r4.get(1));
        hc0.mo1834g("month");
        hc0.mo1830H(r4.get(2));
        hc0.mo1834g("dayOfMonth");
        hc0.mo1830H(r4.get(5));
        hc0.mo1834g("hourOfDay");
        hc0.mo1830H(r4.get(11));
        hc0.mo1834g("minute");
        hc0.mo1830H(r4.get(12));
        hc0.mo1834g("second");
        hc0.mo1830H(r4.get(13));
        hc0.endObject();
    }
}
