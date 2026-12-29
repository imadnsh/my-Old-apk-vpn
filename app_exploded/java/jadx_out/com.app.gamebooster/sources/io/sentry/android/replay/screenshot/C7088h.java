package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import io.sentry.android.replay.C7115y;
import p000.C0834MR;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.screenshot.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7088h extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f48500i;

    /* renamed from: j */
    public final /* synthetic */ C0834MR f48501j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7088h(C0834MR c0834mr, int i) {
        super(0);
        this.f48500i = i;
        this.f48501j = c0834mr;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f48500i) {
            case 0:
                Matrix matrix = new Matrix();
                C7115y c7115y = (C7115y) this.f48501j.f9336c;
                matrix.preScale(c7115y.f48569c, c7115y.f48570d);
                return matrix;
            default:
                return new Canvas((Bitmap) this.f48501j.f9340g);
        }
    }
}
