package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: e90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10736e90 extends AbstractC11627jg0 {

    /* renamed from: T */
    public static final double f43855T = Math.cos(Math.toRadians(30.0d / 2.0d));

    /* renamed from: U */
    public static final double f43856U = Math.cos(Math.toRadians(60.0d / 2.0d));

    /* renamed from: P */
    public Handler f43861P;

    /* renamed from: Q */
    public int f43862Q;

    /* renamed from: S */
    public VelocityTracker f43864S;

    /* renamed from: L */
    public int f43857L = 1;

    /* renamed from: M */
    public int f43858M = 1;

    /* renamed from: N */
    public final long f43859N = 800;

    /* renamed from: O */
    public final long f43860O = 2000;

    /* renamed from: R */
    public final RunnableC1027PP f43863R = new RunnableC1027PP(this, 13);

    /* renamed from: K */
    public static final boolean m29003K(C10736e90 c10736e90, Ul2 ul2, int i, double d) {
        Ul2 ul22;
        if ((c10736e90.f43858M & i) != i) {
            return false;
        }
        Ul2 ul23 = Ul2.f15701d;
        switch (i) {
            case 1:
                ul22 = Ul2.f15702e;
                break;
            case 2:
                ul22 = Ul2.f15701d;
                break;
            case 3:
            case 7:
            default:
                ul22 = Ul2.f15709l;
                break;
            case 4:
                ul22 = Ul2.f15703f;
                break;
            case 5:
                ul22 = Ul2.f15705h;
                break;
            case 6:
                ul22 = Ul2.f15707j;
                break;
            case 8:
                ul22 = Ul2.f15704g;
                break;
            case 9:
                ul22 = Ul2.f15706i;
                break;
            case 10:
                ul22 = Ul2.f15708k;
                break;
        }
        AbstractC10379bz0.m10865q(ul22, "vector");
        return (ul2.f15711b * ul22.f15711b) + (ul2.f15710a * ul22.f15710a) > d;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: A */
    public final void mo636A() {
        super.mo636A();
        this.f43857L = 1;
        this.f43858M = 1;
    }

    /* renamed from: J */
    public final boolean m29004J(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        VelocityTracker velocityTracker = this.f43864S;
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        AbstractC10379bz0.m10862n(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
        Ul2 ul2 = Ul2.f15701d;
        VelocityTracker velocityTracker2 = this.f43864S;
        AbstractC10379bz0.m10862n(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        Ul2 ul22 = new Ul2(velocityTracker2.getXVelocity(), velocityTracker2.getYVelocity());
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(Boolean.valueOf(m29003K(this, ul22, numArr[i].intValue(), f43855T)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(Boolean.valueOf(m29003K(this, ul22, numArr2[i2].intValue(), f43856U)));
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue()) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (((Boolean) it2.next()).booleanValue()) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        boolean z3 = z | z2;
        boolean z4 = ul22.f15712c > ((double) this.f43860O);
        if (this.f43862Q != this.f43857L || !z3 || !z4) {
            return false;
        }
        Handler handler = this.f43861P;
        AbstractC10379bz0.m10862n(handler);
        handler.removeCallbacksAndMessages(null);
        mo4104a(false);
        return true;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: a */
    public final void mo4104a(boolean z) {
        super.mo4104a(z);
        m31718k();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: t */
    public final void mo4632t() {
        Handler handler = this.f43861P;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        if (m31709G(motionEvent2)) {
            return;
        }
        int i = this.f50205f;
        if (i == 0) {
            this.f43864S = VelocityTracker.obtain();
            m31714d();
            this.f43862Q = 1;
            Handler handler = this.f43861P;
            if (handler == null) {
                this.f43861P = new Handler(Looper.getMainLooper());
            } else {
                handler.removeCallbacksAndMessages(null);
            }
            Handler handler2 = this.f43861P;
            AbstractC10379bz0.m10862n(handler2);
            handler2.postDelayed(this.f43863R, this.f43859N);
        }
        if (i == 2) {
            m29004J(motionEvent2);
            if (motionEvent2.getPointerCount() > this.f43862Q) {
                this.f43862Q = motionEvent2.getPointerCount();
            }
            if (motionEvent2.getActionMasked() != 1 || m29004J(motionEvent2)) {
                return;
            }
            m31720m();
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        VelocityTracker velocityTracker = this.f43864S;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f43864S = null;
        Handler handler = this.f43861P;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
