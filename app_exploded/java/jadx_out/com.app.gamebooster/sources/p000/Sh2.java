package p000;

import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Sh2 extends AbstractC10657di2 implements Rh2 {

    /* renamed from: b */
    public final String f14069b;

    /* renamed from: c */
    public final ReadableArray f14070c;

    /* renamed from: d */
    public int f14071d;

    /* renamed from: e */
    public final /* synthetic */ C10820ei2 f14072e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sh2(C10820ei2 c10820ei2, int i, String str, ReadableArray readableArray) {
        super(i);
        this.f14072e = c10820ei2;
        this.f14071d = 0;
        this.f14069b = str;
        this.f14070c = readableArray;
    }

    @Override // p000.Rh2
    /* renamed from: a */
    public final int mo6087a() {
        return this.f14071d;
    }

    @Override // p000.Rh2
    /* renamed from: b */
    public final void mo6088b() {
        this.f14071d++;
    }

    @Override // p000.Rh2
    /* renamed from: c */
    public final void mo6089c() {
        this.f14072e.f44313b.dispatchCommand(this.f43547a, this.f14069b, this.f14070c);
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        try {
            this.f14072e.f44313b.dispatchCommand(this.f43547a, this.f14069b, this.f14070c);
        } catch (Throwable th) {
            ReactSoftExceptionLogger.logSoftException(C10820ei2.f44311A, new RuntimeException("Error dispatching View Command", th));
        }
    }
}
