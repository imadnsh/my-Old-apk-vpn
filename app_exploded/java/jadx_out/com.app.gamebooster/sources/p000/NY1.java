package p000;

import com.google.gson.JsonSyntaxException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NY1 extends AbstractC12607pf2 {

    /* renamed from: b */
    public static final C0906a f10254b = new C0906a();

    /* renamed from: a */
    public final SimpleDateFormat f10255a;

    /* renamed from: NY1$a */
    public class C0906a implements InterfaceC12770qf2 {
        @Override // p000.InterfaceC12770qf2
        public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
            if (rg2.getRawType() == Date.class) {
                return new NY1(0);
            }
            return null;
        }
    }

    public /* synthetic */ NY1(int i) {
        this();
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        Date date;
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        String nextString = c12541pC0.nextString();
        synchronized (this) {
            TimeZone timeZone = this.f10255a.getTimeZone();
            try {
                try {
                    date = new Date(this.f10255a.parse(nextString).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + nextString + "' as SQL Date; at path " + c12541pC0.getPreviousPath(), e);
                }
            } finally {
                this.f10255a.setTimeZone(timeZone);
            }
        }
        return date;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            hc0.mo1836i();
            return;
        }
        synchronized (this) {
            format = this.f10255a.format((java.util.Date) date);
        }
        hc0.mo1833Q(format);
    }

    private NY1() {
        this.f10255a = new SimpleDateFormat("MMM d, yyyy");
    }
}
