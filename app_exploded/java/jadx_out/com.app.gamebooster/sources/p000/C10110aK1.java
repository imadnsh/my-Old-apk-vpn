package p000;

import android.graphics.Canvas;

/* renamed from: aK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10110aK1 extends ZJ1 {
    @Override // p000.ZJ1, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        AbstractC12602pe0.m33331F();
        if (!this.f19164b) {
            super.draw(canvas);
            AbstractC12602pe0.m33331F();
            return;
        }
        mo6001b();
        m8949a();
        canvas.clipPath(this.f19165c);
        super.draw(canvas);
        AbstractC12602pe0.m33331F();
    }
}
