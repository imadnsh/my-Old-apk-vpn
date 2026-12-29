package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GR1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ HR1 f4980i;

    /* renamed from: j */
    public final /* synthetic */ long f4981j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR1(HR1 hr1, long j) {
        super(0);
        this.f4980i = hr1;
        this.f4981j = j;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C14039yR1 c14039yR1 = this.f4980i.f5782f;
        if (c14039yR1 == null) {
            PS0.m5640g("SessionService.onUnfocused called before bootstrap; ignoring.", null);
        } else {
            long focusTime = this.f4981j - c14039yR1.getFocusTime();
            Q01.m5815D(c14039yR1, "activeDuration", c14039yR1.getActiveDuration() + focusTime);
            EnumC10941fS0 enumC10941fS0 = EnumC10941fS0.DEBUG;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(focusTime, "SessionService.onUnfocused adding time ", " for total: ");
            m4815v.append(c14039yR1.getActiveDuration());
            PS0.m5637d(enumC10941fS0, m4815v.toString());
        }
        return Ti2.f14964a;
    }
}
