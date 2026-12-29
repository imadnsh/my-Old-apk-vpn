package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import p000.C1603YD;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Guideline extends View {

    /* renamed from: a */
    public boolean f20799a;

    public Guideline(Context context) {
        super(context);
        this.f20799a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.f20799a = z;
    }

    public void setGuidelineBegin(int i) {
        C1603YD c1603yd = (C1603YD) getLayoutParams();
        if (this.f20799a && c1603yd.f18376a == i) {
            return;
        }
        c1603yd.f18376a = i;
        setLayoutParams(c1603yd);
    }

    public void setGuidelineEnd(int i) {
        C1603YD c1603yd = (C1603YD) getLayoutParams();
        if (this.f20799a && c1603yd.f18378b == i) {
            return;
        }
        c1603yd.f18378b = i;
        setLayoutParams(c1603yd);
    }

    public void setGuidelinePercent(float f) {
        C1603YD c1603yd = (C1603YD) getLayoutParams();
        if (this.f20799a && c1603yd.f18380c == f) {
            return;
        }
        c1603yd.f18380c = f;
        setLayoutParams(c1603yd);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20799a = true;
        super.setVisibility(8);
    }
}
