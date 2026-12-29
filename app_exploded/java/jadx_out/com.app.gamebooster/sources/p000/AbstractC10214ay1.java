package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* renamed from: ay1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10214ay1 extends ConstraintLayout {

    /* renamed from: q */
    public final RunnableC12416oV0 f21589q;

    /* renamed from: r */
    public int f21590r;

    /* renamed from: s */
    public final RW0 f21591s;

    public AbstractC10214ay1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969528);
        LayoutInflater.from(context).inflate(2131559079, this);
        RW0 rw0 = new RW0();
        this.f21591s = rw0;
        rw0.setShapeAppearanceModel(rw0.f13172b.f11613a.mo632d(new C12387oG1(0.5f)));
        this.f21591s.m6417q(ColorStateList.valueOf(-1));
        setBackground(this.f21591s);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13471D, 2130969528, 0);
        this.f21590r = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f21589q = new RunnableC12416oV0(this, 26);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC12416oV0 runnableC12416oV0 = this.f21589q;
            handler.removeCallbacks(runnableC12416oV0);
            handler.post(runnableC12416oV0);
        }
    }

    /* renamed from: m */
    public abstract void mo10491m();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        mo10491m();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC12416oV0 runnableC12416oV0 = this.f21589q;
            handler.removeCallbacks(runnableC12416oV0);
            handler.post(runnableC12416oV0);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.f21591s.m6417q(ColorStateList.valueOf(i));
    }
}
