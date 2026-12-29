package p000;

import java.sql.Timestamp;
import java.util.Date;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class QY1 extends AbstractC12607pf2 {

    /* renamed from: b */
    public static final PY1 f12527b = new PY1();

    /* renamed from: a */
    public final AbstractC12607pf2 f12528a;

    public QY1(AbstractC12607pf2 abstractC12607pf2) {
        this.f12528a = abstractC12607pf2;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        Date date = (Date) this.f12528a.read(c12541pC0);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        this.f12528a.write(hc0, (Timestamp) obj);
    }
}
