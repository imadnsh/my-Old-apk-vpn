package p000;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function1;

/* renamed from: h52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C11215h52 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f46037a;

    /* renamed from: b */
    public final /* synthetic */ C12522p52 f46038b;

    public /* synthetic */ C11215h52(C12522p52 c12522p52, int i) {
        this.f46037a = i;
        this.f46038b = c12522p52;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f46037a) {
            case 0:
                C13174t52 c13174t52 = (C13174t52) obj;
                AbstractC10379bz0.m10865q(c13174t52, "it");
                return Boolean.valueOf(c13174t52.f57538a == this.f46038b);
            default:
                Drawable drawable = (Drawable) obj;
                AbstractC10379bz0.m10865q(drawable, "drawable");
                new Handler(Looper.getMainLooper()).post(new QI1(18, this.f46038b, drawable));
                return Ti2.f14964a;
        }
    }
}
