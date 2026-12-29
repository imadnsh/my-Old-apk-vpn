package p000;

import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Qh2 extends AbstractC10657di2 implements Rh2 {

    /* renamed from: b */
    public final int f12617b;

    /* renamed from: c */
    public final ReadableArray f12618c;

    /* renamed from: d */
    public int f12619d;

    /* renamed from: e */
    public final /* synthetic */ C10820ei2 f12620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qh2(C10820ei2 c10820ei2, int i, int i2, ReadableArray readableArray) {
        super(i);
        this.f12620e = c10820ei2;
        this.f12619d = 0;
        this.f12617b = i2;
        this.f12618c = readableArray;
    }

    @Override // p000.Rh2
    /* renamed from: a */
    public final int mo6087a() {
        return this.f12619d;
    }

    @Override // p000.Rh2
    /* renamed from: b */
    public final void mo6088b() {
        this.f12619d++;
    }

    @Override // p000.Rh2
    /* renamed from: c */
    public final void mo6089c() {
        this.f12620e.f44313b.dispatchCommand(this.f43547a, this.f12617b, this.f12618c);
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        try {
            this.f12620e.f44313b.dispatchCommand(this.f43547a, this.f12617b, this.f12618c);
        } catch (Throwable th) {
            ReactSoftExceptionLogger.logSoftException(C10820ei2.f44311A, new RuntimeException("Error dispatching View Command", th));
        }
    }
}
