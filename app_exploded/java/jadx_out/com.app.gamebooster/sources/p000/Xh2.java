package p000;

import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Xh2 extends AbstractC10657di2 {

    /* renamed from: b */
    public final int f17907b;

    /* renamed from: c */
    public final /* synthetic */ C10820ei2 f17908c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xh2(C10820ei2 c10820ei2, int i, int i2) {
        super(i);
        this.f17908c = c10820ei2;
        this.f17907b = i2;
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        try {
            this.f17908c.f44313b.sendAccessibilityEvent(this.f43547a, this.f17907b);
        } catch (RetryableMountingLayerException e) {
            ReactSoftExceptionLogger.logSoftException(C10820ei2.f44311A, e);
        }
    }
}
