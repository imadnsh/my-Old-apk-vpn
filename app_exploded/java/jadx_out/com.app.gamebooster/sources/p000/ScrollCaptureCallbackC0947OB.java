package p000;

import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import java.util.function.Consumer;

/* renamed from: OB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ScrollCaptureCallbackC0947OB implements ScrollCaptureCallback {

    /* renamed from: a */
    public final QP1 f10715a;

    /* renamed from: b */
    public final C8808Cx0 f10716b;

    /* renamed from: c */
    public final C13316ty2 f10717c;

    /* renamed from: d */
    public final AndroidComposeView f10718d;

    /* renamed from: e */
    public final C8224uF f10719e;

    /* renamed from: f */
    public final C9970Yk0 f10720f;

    public ScrollCaptureCallbackC0947OB(QP1 qp1, C8808Cx0 c8808Cx0, C8224uF c8224uF, C13316ty2 c13316ty2, AndroidComposeView androidComposeView) {
        this.f10715a = qp1;
        this.f10716b = c8808Cx0;
        this.f10717c = c13316ty2;
        this.f10718d = androidComposeView;
        this.f10719e = AbstractC1676ZI.m8913M(c8224uF, C6435dU.f43390b);
        this.f10720f = new C9970Yk0(c8808Cx0.f2323d - c8808Cx0.f2321b, new C0881NB(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        if (r10 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5184a(p000.ScrollCaptureCallbackC0947OB r12, android.view.ScrollCaptureSession r13, p000.C8808Cx0 r14, p000.AbstractC0017AF r15) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ScrollCaptureCallbackC0947OB.m5184a(OB, android.view.ScrollCaptureSession, Cx0, AF):java.lang.Object");
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC13263th0.m34687G(this.f10719e, C12859r91.f55981a, null, new C0680KB(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        C14217zZ1 m34687G = AbstractC13263th0.m34687G(this.f10719e, null, null, new C0751LB(this, scrollCaptureSession, rect, consumer, null), 3);
        m34687G.mo8849A(new C8150t7(cancellationSignal, 13));
        cancellationSignal.setOnCancelListener(new C1013PB(m34687G, 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(AbstractC10369bv2.m10773L(this.f10716b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f10720f.f18802b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ((C9433Ol1) this.f10717c.f58126a).setValue(Boolean.TRUE);
        runnable.run();
    }
}
