package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Nw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9401Nw1 extends AbstractC11627jg0 {

    /* renamed from: L */
    public final /* synthetic */ C9455Ow1 f10544L;

    public C9401Nw1(C9455Ow1 c9455Ow1, int i) {
        this.f10544L = c9455Ow1;
        this.f50203d = i;
    }

    /* renamed from: J */
    public final void m5067J(MotionEvent motionEvent) {
        C11953lg0 c11953lg0;
        ArrayList arrayList;
        if (this.f50205f == 0) {
            C9455Ow1 c9455Ow1 = this.f10544L;
            if (c9455Ow1.f11271e && (c11953lg0 = this.f50225z) != null && ((arrayList = c11953lg0.f51714e) == null || !arrayList.isEmpty())) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((AbstractC11627jg0) it.next()).f50205f == 4) {
                        break;
                    }
                }
            }
            m31714d();
            c9455Ow1.f11271e = false;
        }
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
            m31718k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC11627jg0
    /* renamed from: t */
    public final void mo4632t() {
        C9455Ow1 c9455Ow1 = this.f10544L;
        c9455Ow1.f11271e = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        obtain.setAction(3);
        ViewGroup viewGroup = c9455Ow1.f11270d;
        if (viewGroup instanceof DJ1) {
            ((DJ1) viewGroup).mo1491a(viewGroup, obtain);
        }
        obtain.recycle();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        m5067J(motionEvent);
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: w */
    public final void mo5068w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        m5067J(motionEvent);
    }
}
