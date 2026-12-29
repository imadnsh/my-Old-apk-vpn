package p000;

import android.view.MotionEvent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JJ1 {

    /* renamed from: a */
    public final C13893xZ1 f7024a;

    /* renamed from: b */
    public long f7025b;

    /* renamed from: c */
    public long f7026c;

    /* renamed from: d */
    public double f7027d;

    /* renamed from: e */
    public double f7028e;

    /* renamed from: f */
    public float f7029f;

    /* renamed from: g */
    public float f7030g;

    /* renamed from: h */
    public boolean f7031h;

    /* renamed from: i */
    public final int[] f7032i = new int[2];

    /* renamed from: j */
    public boolean f7033j;

    public JJ1(C13893xZ1 c13893xZ1) {
        this.f7024a = c13893xZ1;
    }

    /* renamed from: a */
    public final void m3782a(MotionEvent motionEvent) {
        this.f7026c = this.f7025b;
        this.f7025b = motionEvent.getEventTime();
        int[] iArr = this.f7032i;
        int findPointerIndex = motionEvent.findPointerIndex(iArr[0]);
        int findPointerIndex2 = motionEvent.findPointerIndex(iArr[1]);
        if (findPointerIndex == -1 || findPointerIndex2 == -1) {
            return;
        }
        float x = motionEvent.getX(findPointerIndex);
        float y = motionEvent.getY(findPointerIndex);
        float x2 = motionEvent.getX(findPointerIndex2);
        float y2 = motionEvent.getY(findPointerIndex2);
        this.f7029f = (x + x2) * 0.5f;
        this.f7030g = (y + y2) * 0.5f;
        double d = -Math.atan2(y2 - y, x2 - x);
        if (this.f7033j) {
            this.f7027d = d;
            this.f7033j = false;
        }
        double d2 = Double.isNaN(this.f7027d) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.f7027d - d;
        this.f7028e = d2;
        this.f7027d = d;
        if (d2 > 3.141592653589793d) {
            this.f7028e = d2 - 3.141592653589793d;
        } else if (d2 < -3.141592653589793d) {
            this.f7028e = d2 + 3.141592653589793d;
        }
        double d3 = this.f7028e;
        if (d3 > 1.5707963267948966d) {
            this.f7028e = d3 - 3.141592653589793d;
        } else if (d3 < -1.5707963267948966d) {
            this.f7028e = d3 + 3.141592653589793d;
        }
    }
}
