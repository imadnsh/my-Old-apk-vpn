package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: Hc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0505Hc extends Drawable.ConstantState {

    /* renamed from: a */
    public final /* synthetic */ int f5866a;

    /* renamed from: b */
    public final Object f5867b;

    public /* synthetic */ C0505Hc(Object obj, int i) {
        this.f5866a = i;
        this.f5867b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f5866a) {
            case 0:
                return ((Drawable.ConstantState) this.f5867b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f5866a) {
            case 0:
                return ((Drawable.ConstantState) this.f5867b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f5866a) {
            case 0:
                C0568Ic c0568Ic = new C0568Ic(null, 0);
                Drawable newDrawable = ((Drawable.ConstantState) this.f5867b).newDrawable();
                c0568Ic.f17976a = newDrawable;
                newDrawable.setCallback(c0568Ic.f6488f);
                return c0568Ic;
            default:
                return new C13260tg0(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f5866a) {
            case 0:
                C0568Ic c0568Ic = new C0568Ic(null, 0);
                Drawable newDrawable = ((Drawable.ConstantState) this.f5867b).newDrawable(resources);
                c0568Ic.f17976a = newDrawable;
                newDrawable.setCallback(c0568Ic.f6488f);
                return c0568Ic;
            default:
                return new C13260tg0(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f5866a) {
            case 0:
                C0568Ic c0568Ic = new C0568Ic(null, 0);
                Drawable newDrawable = ((Drawable.ConstantState) this.f5867b).newDrawable(resources, theme);
                c0568Ic.f17976a = newDrawable;
                newDrawable.setCallback(c0568Ic.f6488f);
                return c0568Ic;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
