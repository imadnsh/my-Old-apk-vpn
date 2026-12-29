package p000;

import expo.modules.splashscreen.SplashScreenOptions;
import kotlin.jvm.functions.Function1;

/* renamed from: rY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12913rY1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f56201a;

    /* renamed from: b */
    public final /* synthetic */ C13076sY1 f56202b;

    public /* synthetic */ C12913rY1(C13076sY1 c13076sY1, int i) {
        this.f56201a = i;
        this.f56202b = c13076sY1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f56201a) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                this.f56202b.f57052c = true;
                AbstractC12587pY1.f54876b = true;
                return Boolean.TRUE;
            case 1:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                if (!this.f56202b.f57052c) {
                    AbstractC12587pY1.f54875a = false;
                }
                return Ti2.f14964a;
            default:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                return AbstractC13263th0.m34687G(this.f56202b.m32571b().f46456g, null, null, new C12750qY1((SplashScreenOptions) objArr[0], null), 3);
        }
    }
}
