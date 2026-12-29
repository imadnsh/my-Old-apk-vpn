package p000;

import android.content.Context;

/* renamed from: FN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0352FN implements InterfaceC0826MJ {

    /* renamed from: a */
    public final Context f4186a;

    /* renamed from: b */
    public final C8498yO f4187b;

    public C0352FN(Context context) {
        C8498yO c8498yO = new C8498yO();
        this.f4186a = context.getApplicationContext();
        this.f4187b = c8498yO;
    }

    @Override // p000.InterfaceC0826MJ
    public final InterfaceC0955OJ createDataSource() {
        return new C0416GN(this.f4186a, this.f4187b.createDataSource());
    }
}
