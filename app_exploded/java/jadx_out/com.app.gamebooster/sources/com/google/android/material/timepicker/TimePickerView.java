package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p000.ViewOnTouchListenerC12731qP0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: r */
    public static final /* synthetic */ int f27285r = 0;

    /* renamed from: q */
    public final Chip f27286q;

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ViewOnClickListenerC2998f viewOnClickListenerC2998f = new ViewOnClickListenerC2998f(this);
        LayoutInflater.from(context).inflate(2131559083, this);
        ClockFaceView clockFaceView = (ClockFaceView) findViewById(2131362308);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(2131362313);
        materialButtonToggleGroup.f27072m.add(new C2996d());
        Chip chip = (Chip) findViewById(2131362318);
        Chip chip2 = (Chip) findViewById(2131362315);
        this.f27286q = chip2;
        clockFaceView.f27263I = new C2997e(this);
        ViewOnTouchListenerC12731qP0 viewOnTouchListenerC12731qP0 = new ViewOnTouchListenerC12731qP0(new GestureDetector(getContext(), new C2999g(this)), 1);
        chip.setOnTouchListener(viewOnTouchListenerC12731qP0);
        chip2.setOnTouchListener(viewOnTouchListenerC12731qP0);
        chip.setTag(2131362511, 12);
        chip2.setTag(2131362511, 10);
        chip.setOnClickListener(viewOnClickListenerC2998f);
        chip2.setOnClickListener(viewOnClickListenerC2998f);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.f27286q.sendAccessibilityEvent(8);
        }
    }
}
