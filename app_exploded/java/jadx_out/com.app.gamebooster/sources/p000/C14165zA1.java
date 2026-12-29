package p000;

import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.qmdeve.blurview.widget.BlurSwitchButtonView;
import com.sbaiahmed1.reactnativeblur.ReactNativeBlurSwitchManager;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: zA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14165zA1 extends BlurSwitchButtonView {

    /* renamed from: a */
    public Function1 f61707a;

    /* renamed from: b */
    public boolean f61708b;

    /* renamed from: c */
    public boolean f61709c;

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f61709c) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.qmdeve.blurview.widget.BlurSwitchButtonView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.resolveSize((int) TypedValue.applyDimension(1, 65.0f, getContext().getResources().getDisplayMetrics()), i), View.resolveSize((int) TypedValue.applyDimension(1, 36.0f, getContext().getResources().getDisplayMetrics()), i2));
    }

    @Override // com.qmdeve.blurview.widget.BlurSwitchButtonView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f61709c) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setBlurAmount(float f) {
        try {
            setBlurRadius((C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f) / 100.0f) * 100.0f);
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set blur radius: ", e.getMessage(), ReactNativeBlurSwitchManager.NAME, e);
        }
    }

    public final void setDisabled(boolean z) {
        this.f61709c = z;
        setEnabled(!z);
        setClickable(!z);
        setAlpha(z ? 0.5f : 1.0f);
    }

    public final void setOnValueChangeListener(Function1 function1) {
        this.f61707a = function1;
    }

    public final void setRounds(int i) {
        try {
            super.setBlurRounds(C10987fk0.m29587r(i, 1, 15));
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set blur rounds: ", e.getMessage(), ReactNativeBlurSwitchManager.NAME, e);
        }
    }

    public final void setThumbColor(int i) {
    }

    public final void setTrackColorOff(int i) {
    }

    public final void setTrackColorOn(int i) {
        try {
            setBaseColor(i);
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set track color: ", e.getMessage(), ReactNativeBlurSwitchManager.NAME, e);
        }
    }

    public final void setValue(boolean z) {
        if (this.f61708b != z) {
            this.f61708b = z;
            setChecked(z, false);
        }
    }
}
