package p000;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OD0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ String f10729i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OD0(QD0 qd0, String str) {
        super(1);
        this.f10729i = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        AbstractC10379bz0.m10865q(null, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        String str = this.f10729i;
        try {
            new Mk2(str);
            throw null;
        } catch (Throwable th) {
            Throwable m31478a = C11574jI1.m31478a(AbstractC13426uh0.m34972o(th));
            if (m31478a != null) {
                PS0.m5640g("JwtTokenStore: IUserJwtInvalidatedListener threw for externalId=" + str, m31478a);
            }
            return Ti2.f14964a;
        }
    }
}
