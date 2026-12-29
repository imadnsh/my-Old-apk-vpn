package p000;

import java.sql.Timestamp;
import java.util.Date;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RY1 extends AbstractC0617JN {

    /* renamed from: c */
    public final /* synthetic */ int f13209c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RY1(Class cls, int i) {
        super(cls);
        this.f13209c = i;
    }

    @Override // p000.AbstractC0617JN
    /* renamed from: a */
    public final Date mo3535a(Date date) {
        switch (this.f13209c) {
            case 0:
                return new java.sql.Date(date.getTime());
            default:
                return new Timestamp(date.getTime());
        }
    }
}
