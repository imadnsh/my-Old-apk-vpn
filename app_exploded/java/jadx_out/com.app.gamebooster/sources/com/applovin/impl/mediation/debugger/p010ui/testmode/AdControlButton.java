package com.applovin.impl.mediation.debugger.p010ui.testmode;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.C2496a;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AdControlButton extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    private final GradientDrawable f24972a;

    /* renamed from: b */
    private final Button f24973b;

    /* renamed from: c */
    private final C2496a f24974c;

    /* renamed from: d */
    private EnumC2678b f24975d;

    /* renamed from: e */
    private MaxAdFormat f24976e;

    /* renamed from: f */
    private InterfaceC2677a f24977f;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$a */
    public interface InterfaceC2677a {
        void onClick(AdControlButton adControlButton);
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$b */
    public enum EnumC2678b {
        LOAD,
        LOADING,
        SHOW
    }

    public AdControlButton(Context context) {
        this(context, null, 0);
    }

    /* renamed from: a */
    private int m13299a(EnumC2678b enumC2678b) {
        return EnumC2678b.LOAD == enumC2678b ? getContext().getColor(C2912R.color.applovin_sdk_brand_color) : EnumC2678b.LOADING == enumC2678b ? getContext().getColor(C2912R.color.applovin_sdk_brand_color) : getContext().getColor(C2912R.color.applovin_sdk_adControlbutton_brightBlueColor);
    }

    /* renamed from: b */
    private String m13301b(EnumC2678b enumC2678b) {
        return EnumC2678b.LOAD == enumC2678b ? "Load" : EnumC2678b.LOADING == enumC2678b ? "" : "Show";
    }

    /* renamed from: c */
    private void m13302c(EnumC2678b enumC2678b) {
        if (EnumC2678b.LOADING == enumC2678b) {
            setEnabled(false);
            this.f24974c.m11462a();
        } else {
            setEnabled(true);
            this.f24974c.m11463b();
        }
        this.f24973b.setText(m13301b(enumC2678b));
        this.f24972a.setColor(m13299a(enumC2678b));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public EnumC2678b getControlState() {
        return this.f24975d;
    }

    public MaxAdFormat getFormat() {
        return this.f24976e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC2677a interfaceC2677a = this.f24977f;
        if (interfaceC2677a != null) {
            interfaceC2677a.onClick(this);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setControlState(EnumC2678b enumC2678b) {
        if (this.f24975d != enumC2678b) {
            m13302c(enumC2678b);
        }
        this.f24975d = enumC2678b;
    }

    public void setFormat(MaxAdFormat maxAdFormat) {
        this.f24976e = maxAdFormat;
    }

    public void setOnClickListener(InterfaceC2677a interfaceC2677a) {
        this.f24977f = interfaceC2677a;
    }

    public AdControlButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f24972a = gradientDrawable;
        Button button = new Button(getContext());
        this.f24973b = button;
        C2496a c2496a = new C2496a(getContext(), 20, R.attr.progressBarStyleSmall);
        this.f24974c = c2496a;
        EnumC2678b enumC2678b = EnumC2678b.LOAD;
        this.f24975d = enumC2678b;
        setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1, 17));
        button.setOnClickListener(this);
        frameLayout.addView(button, new FrameLayout.LayoutParams(-1, -1, 17));
        gradientDrawable.setCornerRadius(20.0f);
        button.setBackground(gradientDrawable);
        m13300a();
        c2496a.setColor(-1);
        addView(c2496a, new FrameLayout.LayoutParams(-1, -1, 17));
        m13302c(enumC2678b);
    }

    /* renamed from: a */
    private void m13300a() {
        this.f24973b.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{getContext().getColor(C2912R.color.applovin_sdk_highlightTextColor), -1}));
    }
}
