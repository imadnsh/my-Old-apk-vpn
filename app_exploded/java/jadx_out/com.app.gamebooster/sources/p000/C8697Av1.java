package p000;

import com.ironsource.C4933c7;

/* renamed from: Av1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C8697Av1 extends AbstractC11369i22 implements InterfaceC9006Go0 {

    /* renamed from: b */
    public final F20 f669b;

    /* renamed from: c */
    public C8805Cv1 f670c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8697Av1(C13817x22 c13817x22) {
        super(c13817x22);
        AbstractC10379bz0.m10865q(c13817x22, C4933c7.f34604B);
        this.f669b = new F20();
        String m30166a = m30166a();
        C13817x22 c13817x222 = this.f46786a;
        this.f670c = new C8805Cv1(m30166a, c13817x222.getAddress(), c13817x222.getOptedIn() && c13817x222.getStatus() != K22.NO_PERMISSION && c13817x222.getRemoteDisabledReason() == 0);
    }
}
