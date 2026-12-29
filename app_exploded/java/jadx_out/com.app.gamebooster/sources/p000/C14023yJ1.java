package p000;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* renamed from: yJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14023yJ1 extends C8874Ec0 {

    /* renamed from: d */
    public Drawable f61023d;

    /* renamed from: e */
    public C1631Ye f61024e;

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            C1631Ye c1631Ye = this.f61024e;
            if (c1631Ye != null && !c1631Ye.f18708d) {
                AbstractC13498v50.m35071q(C1757aX.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(c1631Ye)), Integer.valueOf(System.identityHashCode((InterfaceC1623YW) c1631Ye.f18706b)), c1631Ye.toString());
                c1631Ye.f18709e = true;
                c1631Ye.f18710f = true;
                c1631Ye.m8650d();
            }
            super.draw(canvas);
            Drawable drawable = this.f61023d;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f61023d.draw(canvas);
            }
        }
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        C1631Ye c1631Ye = this.f61024e;
        if (c1631Ye != null) {
            c1631Ye.m8654h(z);
        }
        return super.setVisible(z, z2);
    }
}
