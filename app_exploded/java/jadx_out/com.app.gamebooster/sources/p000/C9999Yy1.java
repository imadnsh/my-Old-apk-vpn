package p000;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;

/* renamed from: Yy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9999Yy1 {

    /* renamed from: f */
    public static C9999Yy1 f18936f;

    /* renamed from: a */
    public C13316ty2 f18937a;

    /* renamed from: b */
    public final ArrayDeque[] f18938b;

    /* renamed from: c */
    public int f18939c;

    /* renamed from: d */
    public boolean f18940d;

    /* renamed from: e */
    public final ChoreographerFrameCallbackC10501cl1 f18941e;

    public C9999Yy1(InterfaceC8536yw interfaceC8536yw) {
        int size = EnumC9945Xy1.f18160g.size();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[size];
        for (int i = 0; i < size; i++) {
            arrayDequeArr[i] = new ArrayDeque();
        }
        this.f18938b = arrayDequeArr;
        this.f18941e = new ChoreographerFrameCallbackC10501cl1(this, 2);
        UiThreadUtil.runOnUiThread(new RunnableC9891Wy1(this, interfaceC8536yw));
    }

    /* renamed from: a */
    public final void m8775a() {
        R81.m6234k(this.f18939c >= 0);
        if (this.f18939c == 0 && this.f18940d) {
            C13316ty2 c13316ty2 = this.f18937a;
            if (c13316ty2 != null) {
                ChoreographerFrameCallbackC10501cl1 choreographerFrameCallbackC10501cl1 = this.f18941e;
                AbstractC10379bz0.m10865q(choreographerFrameCallbackC10501cl1, "callback");
                ((Choreographer) c13316ty2.f58126a).removeFrameCallback(choreographerFrameCallbackC10501cl1);
            }
            this.f18940d = false;
        }
    }

    /* renamed from: b */
    public final void m8776b(EnumC9945Xy1 enumC9945Xy1, Choreographer.FrameCallback frameCallback) {
        AbstractC10379bz0.m10865q(frameCallback, "callback");
        synchronized (this.f18938b) {
            this.f18938b[enumC9945Xy1.f18161a].addLast(frameCallback);
            boolean z = true;
            int i = this.f18939c + 1;
            this.f18939c = i;
            if (i <= 0) {
                z = false;
            }
            R81.m6234k(z);
            m8777c();
        }
    }

    /* renamed from: c */
    public final void m8777c() {
        if (this.f18940d) {
            return;
        }
        C13316ty2 c13316ty2 = this.f18937a;
        if (c13316ty2 == null) {
            UiThreadUtil.runOnUiThread(new RunnableC9891Wy1(this));
            return;
        }
        ChoreographerFrameCallbackC10501cl1 choreographerFrameCallbackC10501cl1 = this.f18941e;
        AbstractC10379bz0.m10865q(choreographerFrameCallbackC10501cl1, "callback");
        ((Choreographer) c13316ty2.f58126a).postFrameCallback(choreographerFrameCallbackC10501cl1);
        this.f18940d = true;
    }

    /* renamed from: d */
    public final void m8778d(EnumC9945Xy1 enumC9945Xy1, Choreographer.FrameCallback frameCallback) {
        synchronized (this.f18938b) {
            try {
                if (this.f18938b[enumC9945Xy1.f18161a].removeFirstOccurrence(frameCallback)) {
                    this.f18939c--;
                    m8775a();
                } else {
                    AbstractC13498v50.m35062h("ReactNative", "Tried to remove non-existent frame callback");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
