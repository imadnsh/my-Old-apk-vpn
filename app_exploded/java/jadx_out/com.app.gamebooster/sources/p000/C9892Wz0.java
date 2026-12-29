package p000;

import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: Wz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9892Wz0 {

    /* renamed from: a */
    public final ViewGroup f17338a;

    /* renamed from: b */
    public int f17339b;

    /* renamed from: c */
    public final float[] f17340c;

    /* renamed from: d */
    public boolean f17341d;

    /* renamed from: e */
    public long f17342e;

    /* renamed from: f */
    public final C14213zX1 f17343f;

    public C9892Wz0(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "viewGroup");
        this.f17338a = viewGroup;
        this.f17339b = -1;
        this.f17340c = new float[2];
        this.f17342e = Long.MIN_VALUE;
        this.f17343f = new C14213zX1(3);
    }

    /* renamed from: a */
    public final void m8094a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f17339b == -1) {
            AbstractC13498v50.m35073s("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        R81.m6235l(!this.f17341d, "Expected to not have already sent a cancel for this gesture");
        R81.m6236m(eventDispatcher);
        C13454uq1 c13454uq1 = Fc2.f4394f;
        int m4350F = LV1.m4350F(this.f17338a);
        int i = this.f17339b;
        Gc2 gc2 = Gc2.f5140f;
        long j = this.f17342e;
        float[] fArr = this.f17340c;
        eventDispatcher.mo85g(AbstractC12937rh0.m33899G(m4350F, i, gc2, motionEvent, j, fArr[0], fArr[1], this.f17343f));
    }

    /* renamed from: b */
    public final void m8095b(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager m4352H;
        UIManager m4352H2;
        UIManager m4352H3;
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        AbstractC10379bz0.m10865q(eventDispatcher, "eventDispatcher");
        int action = motionEvent.getAction() & 255;
        float[] fArr = this.f17340c;
        ViewGroup viewGroup = this.f17338a;
        if (action == 0) {
            if (this.f17339b != -1) {
                AbstractC13498v50.m35062h("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.f17341d = false;
            this.f17342e = motionEvent.getEventTime();
            this.f17339b = Jc2.m3849a(motionEvent.getX(), motionEvent.getY(), viewGroup, fArr);
            int m4350F = LV1.m4350F(viewGroup);
            int i = this.f17339b;
            if (reactContext != null && (m4352H3 = LV1.m4352H(reactContext, 2, true)) != null) {
                m4352H3.markActiveTouchForTag(m4350F, i);
            }
            C13454uq1 c13454uq1 = Fc2.f4394f;
            eventDispatcher.mo85g(AbstractC12937rh0.m33899G(LV1.m4350F(viewGroup), this.f17339b, Gc2.f5137c, motionEvent, this.f17342e, fArr[0], fArr[1], this.f17343f));
            return;
        }
        if (this.f17341d) {
            return;
        }
        int i2 = this.f17339b;
        if (i2 == -1) {
            AbstractC13498v50.m35062h("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            Jc2.m3849a(motionEvent.getX(), motionEvent.getY(), viewGroup, fArr);
            int m4350F2 = LV1.m4350F(viewGroup);
            C13454uq1 c13454uq12 = Fc2.f4394f;
            eventDispatcher.mo85g(AbstractC12937rh0.m33899G(m4350F2, this.f17339b, Gc2.f5138d, motionEvent, this.f17342e, fArr[0], fArr[1], this.f17343f));
            int i3 = this.f17339b;
            if (reactContext != null && (m4352H2 = LV1.m4352H(reactContext, 2, true)) != null) {
                m4352H2.sweepActiveTouchForTag(m4350F2, i3);
            }
            this.f17339b = -1;
            this.f17342e = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            Jc2.m3849a(motionEvent.getX(), motionEvent.getY(), viewGroup, fArr);
            C13454uq1 c13454uq13 = Fc2.f4394f;
            eventDispatcher.mo85g(AbstractC12937rh0.m33899G(LV1.m4350F(viewGroup), this.f17339b, Gc2.f5139e, motionEvent, this.f17342e, fArr[0], fArr[1], this.f17343f));
            return;
        }
        if (action == 5) {
            C13454uq1 c13454uq14 = Fc2.f4394f;
            eventDispatcher.mo85g(AbstractC12937rh0.m33899G(LV1.m4350F(viewGroup), this.f17339b, Gc2.f5137c, motionEvent, this.f17342e, fArr[0], fArr[1], this.f17343f));
            return;
        }
        if (action == 6) {
            C13454uq1 c13454uq15 = Fc2.f4394f;
            eventDispatcher.mo85g(AbstractC12937rh0.m33899G(LV1.m4350F(viewGroup), this.f17339b, Gc2.f5138d, motionEvent, this.f17342e, fArr[0], fArr[1], this.f17343f));
            return;
        }
        if (action != 3) {
            AbstractC13498v50.m35073s("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i2);
            return;
        }
        if (((SparseIntArray) this.f17343f.f61867a).get((int) motionEvent.getDownTime(), -1) != -1) {
            m8094a(motionEvent, eventDispatcher);
        } else {
            AbstractC13498v50.m35062h("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
        }
        int m4350F3 = LV1.m4350F(viewGroup);
        int i4 = this.f17339b;
        if (reactContext != null && (m4352H = LV1.m4352H(reactContext, 2, true)) != null) {
            m4352H.sweepActiveTouchForTag(m4350F3, i4);
        }
        this.f17339b = -1;
        this.f17342e = Long.MIN_VALUE;
    }

    /* renamed from: c */
    public final void m8096c(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        AbstractC10379bz0.m10865q(motionEvent, "androidEvent");
        AbstractC10379bz0.m10865q(eventDispatcher, "eventDispatcher");
        if (this.f17341d) {
            return;
        }
        m8094a(motionEvent, eventDispatcher);
        this.f17341d = true;
        this.f17339b = -1;
    }
}
