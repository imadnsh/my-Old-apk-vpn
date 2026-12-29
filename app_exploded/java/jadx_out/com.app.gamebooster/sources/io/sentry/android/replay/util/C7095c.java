package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Paint;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.util.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7095c extends EI0 implements InterfaceC13254te0 {

    /* renamed from: j */
    public static final C7095c f48517j;

    /* renamed from: k */
    public static final C7095c f48518k;

    /* renamed from: i */
    public final /* synthetic */ int f48519i;

    static {
        int i = 0;
        f48517j = new C7095c(i, 0);
        f48518k = new C7095c(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7095c(int i, int i2) {
        super(i);
        this.f48519i = i2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f48519i) {
            case 0:
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            default:
                return new Paint();
        }
    }
}
