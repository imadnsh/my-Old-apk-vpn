package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import p000.C0134C2;
import p000.C1267T2;
import p000.C1592Y2;
import p000.Ow2;

/* renamed from: com.google.android.material.timepicker.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2993a extends C0134C2 {

    /* renamed from: d */
    public final /* synthetic */ int f27287d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f27288e;

    public /* synthetic */ C2993a(ViewGroup viewGroup, int i) {
        this.f27287d = i;
        this.f27288e = viewGroup;
    }

    @Override // p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        switch (this.f27287d) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
                this.f1542a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                c1592y2.m8379v(((EditText) view).getText());
                accessibilityNodeInfo.setHintText(((ChipTextInputComboView) this.f27288e).f27253c.getText());
                accessibilityNodeInfo.setMaxTextLength(2);
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c1592y2.f18207a;
                this.f1542a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                int intValue = ((Integer) view.getTag(2131362325)).intValue();
                if (intValue > 0) {
                    accessibilityNodeInfo2.setTraversalAfter((View) ((ClockFaceView) this.f27288e).f27268x.get(intValue - 1));
                }
                c1592y2.m8374q(Ow2.m5453v(0, 1, intValue, 1, view.isSelected()));
                c1592y2.m8372o(true);
                c1592y2.m8361b(C1267T2.f14329g);
                break;
        }
    }

    @Override // p000.C0134C2
    /* renamed from: g */
    public boolean mo993g(View view, int i, Bundle bundle) {
        switch (this.f27287d) {
            case 1:
                ClockFaceView clockFaceView = (ClockFaceView) this.f27288e;
                if (i != 16) {
                    break;
                } else {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    view.getHitRect(clockFaceView.f27265u);
                    float centerX = clockFaceView.f27265u.centerX();
                    float centerY = clockFaceView.f27265u.centerY();
                    clockFaceView.f27264t.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
                    clockFaceView.f27264t.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
                    break;
                }
        }
        return super.mo993g(view, i, bundle);
    }
}
