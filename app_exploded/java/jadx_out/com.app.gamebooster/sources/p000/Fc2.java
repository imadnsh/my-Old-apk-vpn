package p000;

import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Fc2 extends AbstractC10552d20 {

    /* renamed from: f */
    public static final C13454uq1 f4394f = new C13454uq1(3);

    /* renamed from: a */
    public MotionEvent f4395a;

    /* renamed from: b */
    public Gc2 f4396b;

    /* renamed from: c */
    public short f4397c;

    /* renamed from: d */
    public float f4398d;

    /* renamed from: e */
    public float f4399e;

    @Override // p000.AbstractC10552d20
    public final boolean canCoalesce() {
        Gc2 gc2 = this.f4396b;
        R81.m6236m(gc2);
        int i = Ec2.f3530a[gc2.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.f4396b);
    }

    @Override // p000.AbstractC10552d20
    public final void dispatch(RCTEventEmitter rCTEventEmitter) {
        AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
        if (this.f4395a == null) {
            ReactSoftExceptionLogger.logSoftException("Fc2", new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        } else {
            AbstractC13100sh0.m34345W(rCTEventEmitter, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:20:0x0050, B:26:0x006d, B:27:0x00b3, B:28:0x00b7, B:30:0x00bd, B:32:0x00c5, B:34:0x00de, B:40:0x0075, B:41:0x007a, B:42:0x007b, B:43:0x007e, B:45:0x0081, B:47:0x0085, B:49:0x008b, B:54:0x0092, B:55:0x009f, B:57:0x00a7, B:58:0x00ad), top: B:19:0x0050 }] */
    @Override // p000.AbstractC10552d20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchModern(com.facebook.react.uimanager.events.RCTModernEventEmitter r14) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Fc2.dispatchModern(com.facebook.react.uimanager.events.RCTModernEventEmitter):void");
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return this.f4397c;
    }

    @Override // p000.AbstractC10552d20
    public final int getEventCategory() {
        Gc2 gc2 = this.f4396b;
        if (gc2 == null) {
            return 2;
        }
        int ordinal = gc2.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return 4;
            }
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return 1;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        C13750wg1 c13750wg1 = Gc2.f5136b;
        Gc2 gc2 = this.f4396b;
        R81.m6236m(gc2);
        c13750wg1.getClass();
        return gc2.f5142a;
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        MotionEvent motionEvent = this.f4395a;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f4395a = null;
        try {
            f4394f.mo3939a(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("Fc2", e);
        }
    }
}
