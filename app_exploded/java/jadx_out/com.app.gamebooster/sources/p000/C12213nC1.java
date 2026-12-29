package p000;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.ListView;

/* renamed from: nC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12213nC1 extends AbstractC11375i42 {

    /* renamed from: L */
    public boolean f53019L;

    /* renamed from: M */
    public boolean f53020M;

    /* renamed from: N */
    public float f53021N;

    /* renamed from: O */
    public final int f53022O;

    /* renamed from: P */
    public float f53023P;

    /* renamed from: Q */
    public boolean f53024Q;

    /* renamed from: R */
    public boolean f53025R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12213nC1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "reactContext");
        this.f53022O = ViewConfiguration.get(s92).getScaledTouchSlop();
    }

    @Override // p000.AbstractC11375i42
    /* renamed from: a */
    public final boolean mo30172a() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return childAt.canScrollVertically(-1);
        }
        View view = this.f46877a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    @Override // p000.AbstractC11375i42, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f53023P = motionEvent.getX();
            this.f53024Q = false;
        } else if (action == 2) {
            float abs = Math.abs(motionEvent.getX() - this.f53023P);
            if (this.f53024Q || abs > this.f53022O) {
                this.f53024Q = true;
                return false;
            }
        }
        if (!super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        Uv2.m7489X(this, motionEvent);
        this.f53025R = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    @Override // p000.AbstractC11375i42, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f53019L) {
            return;
        }
        this.f53019L = true;
        setProgressViewOffset(this.f53021N);
        setRefreshing(this.f53020M);
    }

    @Override // p000.AbstractC11375i42, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 1 && this.f53025R) {
            Uv2.m7488W(this, motionEvent);
            this.f53025R = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void setProgressViewOffset(float f) {
        this.f53021N = f;
        if (this.f53019L) {
            int progressCircleDiameter = getProgressCircleDiameter();
            int round = Math.round(AbstractC13263th0.m34703X(f)) - progressCircleDiameter;
            int round2 = Math.round(AbstractC13263th0.m34703X(f + 64.0f)) - progressCircleDiameter;
            this.f46899w = round;
            this.f46900x = round2;
            this.f46873G = true;
            m30177l();
            this.f46879c = false;
        }
    }

    @Override // p000.AbstractC11375i42
    public void setRefreshing(boolean z) {
        this.f53020M = z;
        if (this.f53019L) {
            super.setRefreshing(z);
        }
    }
}
