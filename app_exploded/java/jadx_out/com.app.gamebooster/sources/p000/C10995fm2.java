package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* renamed from: fm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10995fm2 extends Drawable.ConstantState {

    /* renamed from: a */
    public final Drawable.ConstantState f45193a;

    public C10995fm2(Drawable.ConstantState constantState) {
        this.f45193a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f45193a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f45193a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C11158gm2 c11158gm2 = new C11158gm2();
        c11158gm2.f17976a = (VectorDrawable) this.f45193a.newDrawable();
        return c11158gm2;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C11158gm2 c11158gm2 = new C11158gm2();
        c11158gm2.f17976a = (VectorDrawable) this.f45193a.newDrawable(resources);
        return c11158gm2;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C11158gm2 c11158gm2 = new C11158gm2();
        c11158gm2.f17976a = (VectorDrawable) this.f45193a.newDrawable(resources, theme);
        return c11158gm2;
    }
}
