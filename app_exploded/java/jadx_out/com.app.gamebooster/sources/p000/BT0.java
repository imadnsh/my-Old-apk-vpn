package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BT0 extends AbstractC11627jg0 {

    /* renamed from: L */
    public long f1073L;

    /* renamed from: M */
    public final float f1074M;

    /* renamed from: N */
    public float f1075N;

    /* renamed from: O */
    public int f1076O;

    /* renamed from: P */
    public float f1077P;

    /* renamed from: Q */
    public float f1078Q;

    /* renamed from: R */
    public long f1079R;

    /* renamed from: S */
    public long f1080S;

    /* renamed from: T */
    public Handler f1081T;

    /* renamed from: U */
    public int f1082U;

    public BT0(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f1073L = 500L;
        this.f50224y = true;
        float f = context.getResources().getDisplayMetrics().density * 10.0f;
        this.f1074M = f;
        this.f1075N = f;
        this.f1076O = 1;
    }

    /* renamed from: J */
    public static Pair m635J(MotionEvent motionEvent, boolean z) {
        if (z) {
            int pointerCount = motionEvent.getPointerCount();
            float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float f2 = 0.0f;
            for (int i = 0; i < pointerCount; i++) {
                if (i != motionEvent.getActionIndex()) {
                    float x = motionEvent.getX(i) + f;
                    f2 = motionEvent.getY(i) + f2;
                    f = x;
                }
            }
            return new Pair(Float.valueOf(f / (motionEvent.getPointerCount() - 1)), Float.valueOf(f2 / (motionEvent.getPointerCount() - 1)));
        }
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, motionEvent.getPointerCount());
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            arrayList.add(Float.valueOf(motionEvent.getX(it.nextInt())));
        }
        float m34789K0 = (float) AbstractC8207tz.m34789K0(arrayList);
        C8754Bx0 m29598w02 = C10987fk0.m29598w0(0, motionEvent.getPointerCount());
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m29598w02, 10));
        C8700Ax0 it2 = m29598w02.iterator();
        while (it2.f700c) {
            arrayList2.add(Float.valueOf(motionEvent.getY(it2.nextInt())));
        }
        return new Pair(Float.valueOf(m34789K0), Float.valueOf((float) AbstractC8207tz.m34789K0(arrayList2)));
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: A */
    public final void mo636A() {
        super.mo636A();
        this.f1073L = 500L;
        this.f1075N = this.f1074M;
        this.f1076O = 1;
        this.f50224y = true;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: g */
    public final void mo637g(MotionEvent motionEvent) {
        this.f1080S = SystemClock.uptimeMillis();
        super.mo637g(motionEvent);
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: h */
    public final void mo638h(int i, int i2) {
        this.f1080S = SystemClock.uptimeMillis();
        super.mo638h(i, i2);
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        if (m31709G(motionEvent2)) {
            return;
        }
        if (this.f50205f == 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f1080S = uptimeMillis;
            this.f1079R = uptimeMillis;
            m31714d();
            Pair m635J = m635J(motionEvent2, false);
            float floatValue = ((Number) m635J.f51157a).floatValue();
            float floatValue2 = ((Number) m635J.f51158b).floatValue();
            this.f1077P = floatValue;
            this.f1078Q = floatValue2;
            this.f1082U++;
        }
        if (motionEvent2.getActionMasked() == 5) {
            this.f1082U++;
            Pair m635J2 = m635J(motionEvent2, false);
            float floatValue3 = ((Number) m635J2.f51157a).floatValue();
            float floatValue4 = ((Number) m635J2.f51158b).floatValue();
            this.f1077P = floatValue3;
            this.f1078Q = floatValue4;
            if (this.f1082U > this.f1076O) {
                m31720m();
                this.f1082U = 0;
            }
        }
        if (this.f50205f == 2 && this.f1082U == this.f1076O && (motionEvent2.getActionMasked() == 0 || motionEvent2.getActionMasked() == 5 || motionEvent2.getActionMasked() == 11)) {
            Handler handler = new Handler(Looper.getMainLooper());
            this.f1081T = handler;
            long j = this.f1073L;
            if (j > 0) {
                handler.postDelayed(new RunnableC1027PP(this, 25), j);
            } else if (j == 0) {
                mo4104a(false);
            }
        }
        if (motionEvent2.getActionMasked() == 1 || motionEvent2.getActionMasked() == 12) {
            this.f1082U--;
            Handler handler2 = this.f1081T;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                this.f1081T = null;
            }
            if (this.f50205f == 4) {
                m31718k();
                return;
            } else {
                m31720m();
                return;
            }
        }
        if (motionEvent2.getActionMasked() == 6) {
            int i = this.f1082U - 1;
            this.f1082U = i;
            if (i < this.f1076O && this.f50205f != 4) {
                m31720m();
                this.f1082U = 0;
                return;
            }
            Pair m635J3 = m635J(motionEvent2, true);
            float floatValue5 = ((Number) m635J3.f51157a).floatValue();
            float floatValue6 = ((Number) m635J3.f51158b).floatValue();
            this.f1077P = floatValue5;
            this.f1078Q = floatValue6;
            return;
        }
        Pair m635J4 = m635J(motionEvent2, false);
        float floatValue7 = ((Number) m635J4.f51157a).floatValue();
        float floatValue8 = ((Number) m635J4.f51158b).floatValue();
        float f = floatValue7 - this.f1077P;
        float f2 = floatValue8 - this.f1078Q;
        float f3 = (f2 * f2) + (f * f);
        float f4 = this.f1075N;
        if (f3 > f4 * f4) {
            if (this.f50205f == 4) {
                m31715e();
            } else {
                m31720m();
            }
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        this.f1082U = 0;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: z */
    public final void mo641z() {
        Handler handler = this.f1081T;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1081T = null;
        }
    }
}
