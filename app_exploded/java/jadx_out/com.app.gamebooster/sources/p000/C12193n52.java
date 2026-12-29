package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: n52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12193n52 extends AbstractC7759nm {

    /* renamed from: a */
    public final /* synthetic */ Context f52939a;

    /* renamed from: b */
    public final /* synthetic */ C11215h52 f52940b;

    /* renamed from: c */
    public final /* synthetic */ Uri f52941c;

    public C12193n52(Context context, C11215h52 c11215h52, Uri uri) {
        this.f52939a = context;
        this.f52940b = c11215h52;
        this.f52941c = uri;
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: d */
    public final void mo16839d(InterfaceC0890NJ interfaceC0890NJ) {
        AbstractC6925S.m30752i("[RNScreens]", AbstractC9327Mm1.m4807n(this.f52941c, "Error loading image: "), ((AbstractC8140t0) interfaceC0890NJ).m34530c());
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: e */
    public final void mo16840e(AbstractC8140t0 abstractC8140t0) {
        C0025AN c0025an;
        if (abstractC8140t0.m34533f() && (c0025an = (C0025AN) abstractC8140t0.getResult()) != null) {
            InterfaceC1458Vy interfaceC1458Vy = (InterfaceC1458Vy) c0025an.m169p();
            if (interfaceC1458Vy instanceof InterfaceC1654Yy) {
                Bitmap bitmap = ((C0091BN) ((InterfaceC1654Yy) interfaceC1458Vy)).f1012e;
                AbstractC10379bz0.m10864p(bitmap, "getUnderlyingBitmap(...)");
                Resources resources = this.f52939a.getResources();
                AbstractC10379bz0.m10864p(resources, "getResources(...)");
                this.f52940b.invoke(new BitmapDrawable(resources, bitmap));
            }
            c0025an.close();
        }
    }
}
