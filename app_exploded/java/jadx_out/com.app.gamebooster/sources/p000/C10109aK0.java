package p000;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: aK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10109aK0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f19955i;

    /* renamed from: j */
    public final /* synthetic */ Context f19956j;

    /* renamed from: k */
    public final /* synthetic */ String f19957k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10109aK0(Context context, String str, int i) {
        super(0);
        this.f19955i = i;
        this.f19956j = context;
        this.f19957k = str;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f19955i) {
            case 0:
                return AbstractC12586pY0.m33285m(this.f19956j, this.f19957k);
            case 1:
                return Uv2.m7493a0(this.f19956j, this.f19957k);
            default:
                SharedPreferences sharedPreferences = this.f19956j.getSharedPreferences(this.f19957k, 0);
                AbstractC10379bz0.m10864p(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences;
        }
    }
}
