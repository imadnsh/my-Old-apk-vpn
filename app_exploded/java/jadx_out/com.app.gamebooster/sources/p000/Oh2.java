package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Oh2 implements InterfaceC10167ai2 {

    /* renamed from: a */
    public final ReadableMap f11058a;

    /* renamed from: b */
    public final Callback f11059b;

    /* renamed from: c */
    public final /* synthetic */ C10820ei2 f11060c;

    public Oh2(C10820ei2 c10820ei2, ReadableMap readableMap, Callback callback) {
        this.f11060c = c10820ei2;
        this.f11058a = readableMap;
        this.f11059b = callback;
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        this.f11060c.f44313b.configureLayoutAnimation(this.f11058a, this.f11059b);
    }
}
