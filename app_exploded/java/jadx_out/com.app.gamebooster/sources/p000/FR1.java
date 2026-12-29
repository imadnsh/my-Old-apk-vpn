package p000;

import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FR1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ HR1 f4248i;

    /* renamed from: j */
    public final /* synthetic */ boolean f4249j;

    /* renamed from: k */
    public final /* synthetic */ long f4250k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FR1(HR1 hr1, boolean z, long j) {
        super(0);
        this.f4248i = hr1;
        this.f4249j = z;
        this.f4250k = j;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        HR1 hr1 = this.f4248i;
        F20 f20 = hr1.f5781e;
        EnumC10941fS0 enumC10941fS0 = EnumC10941fS0.DEBUG;
        StringBuilder sb = new StringBuilder("SessionService.onFocus() - fired from start: ");
        boolean z = this.f4249j;
        sb.append(z);
        PS0.m5637d(enumC10941fS0, sb.toString());
        C14039yR1 c14039yR1 = hr1.f5782f;
        if (c14039yR1 == null) {
            PS0.m5640g("SessionService.onFocus called before bootstrap; ignoring.", null);
        } else {
            if (!hr1.f5785i) {
                hr1.f5785i = true;
                hr1.m3147c();
            }
            boolean isValid = c14039yR1.isValid();
            long j = this.f4250k;
            if (isValid) {
                Q01.m5815D(c14039yR1, "focusTime", j);
                f20.m2065a(ER1.f3402i);
            } else {
                hr1.f5784h = z;
                String uuid = UUID.randomUUID().toString();
                AbstractC10379bz0.m10864p(uuid, "toString(...)");
                Q01.m5820J(c14039yR1, "sessionId", uuid, 12);
                Q01.m5815D(c14039yR1, "startTime", j);
                Q01.m5815D(c14039yR1, "focusTime", c14039yR1.getStartTime());
                Q01.m5827y(c14039yR1, "isValid", true, 12);
                PS0.m5634a("SessionService: New session started at " + c14039yR1.getStartTime(), null);
                f20.m2065a(DR1.f2673i);
            }
        }
        return Ti2.f14964a;
    }
}
