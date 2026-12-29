package p000;

import com.google.gson.JsonSyntaxException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OY1 extends AbstractC12607pf2 {

    /* renamed from: b */
    public static final C0971a f10952b = new C0971a();

    /* renamed from: a */
    public final SimpleDateFormat f10953a;

    /* renamed from: OY1$a */
    public class C0971a implements InterfaceC12770qf2 {
        @Override // p000.InterfaceC12770qf2
        public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
            if (rg2.getRawType() == Time.class) {
                return new OY1(0);
            }
            return null;
        }
    }

    public /* synthetic */ OY1(int i) {
        this();
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        Time time;
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        String nextString = c12541pC0.nextString();
        synchronized (this) {
            TimeZone timeZone = this.f10953a.getTimeZone();
            try {
                try {
                    time = new Time(this.f10953a.parse(nextString).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + nextString + "' as SQL Time; at path " + c12541pC0.getPreviousPath(), e);
                }
            } finally {
                this.f10953a.setTimeZone(timeZone);
            }
        }
        return time;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            hc0.mo1836i();
            return;
        }
        synchronized (this) {
            format = this.f10953a.format((Date) time);
        }
        hc0.mo1833Q(format);
    }

    private OY1() {
        this.f10953a = new SimpleDateFormat("hh:mm:ss a");
    }
}
