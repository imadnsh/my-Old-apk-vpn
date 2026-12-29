package p000;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Kj2 extends RippleDrawable {

    /* renamed from: a */
    public final boolean f8148a;

    /* renamed from: b */
    public C8604zz f8149b;

    /* renamed from: c */
    public Integer f8150c;

    /* renamed from: d */
    public boolean f8151d;

    public Kj2(boolean z) {
        super(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
        this.f8148a = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f8148a) {
            this.f8151d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f8151d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f8151d;
    }
}
