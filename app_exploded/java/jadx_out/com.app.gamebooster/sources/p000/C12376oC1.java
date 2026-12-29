package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;

/* renamed from: oC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12376oC1 extends AbstractC12027m42 {

    /* renamed from: T */
    public boolean f53834T;

    /* renamed from: U */
    public Integer f53835U;

    /* renamed from: V */
    public Integer f53836V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12376oC1(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f53834T = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i}), new ColorDrawable(i), null));
    }

    @Override // p000.AbstractC12027m42, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f53834T || isChecked() == z) {
            super.setChecked(isChecked());
            return;
        }
        this.f53834T = false;
        super.setChecked(z);
        setTrackColor(z);
    }

    public final void setOn(boolean z) {
        if (isChecked() != z) {
            super.setChecked(z);
            setTrackColor(z);
        }
        this.f53834T = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        AbstractC10379bz0.m10864p(thumbDrawable, "getThumbDrawable(...)");
        if (num == null) {
            thumbDrawable.clearColorFilter();
        } else {
            thumbDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        if (num == null || !(getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{num.intValue()});
        Drawable background = getBackground();
        AbstractC10379bz0.m10863o(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        ((RippleDrawable) background).setColor(colorStateList);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        AbstractC10379bz0.m10864p(trackDrawable, "getTrackDrawable(...)");
        if (num == null) {
            trackDrawable.clearColorFilter();
        } else {
            trackDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void setTrackColorForFalse(Integer num) {
        if (AbstractC10379bz0.m10859k(num, this.f53835U)) {
            return;
        }
        this.f53835U = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.f53835U);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (AbstractC10379bz0.m10859k(num, this.f53836V)) {
            return;
        }
        this.f53836V = num;
        if (isChecked()) {
            setTrackColor(this.f53836V);
        }
    }

    private final void setTrackColor(boolean z) {
        Integer num = this.f53836V;
        if (num == null && this.f53835U == null) {
            return;
        }
        if (!z) {
            num = this.f53835U;
        }
        setTrackColor(num);
    }
}
