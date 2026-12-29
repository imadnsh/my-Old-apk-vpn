package p000;

import android.view.ViewGroup;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: y50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13987y50 extends ViewGroup {

    /* renamed from: a */
    public InterfaceC13159t02 f60898a;

    /* renamed from: b */
    public float f60899b;

    /* renamed from: c */
    public float f60900c;

    /* renamed from: d */
    public float f60901d;

    /* renamed from: a */
    public final void m35981a(int i, int i2, int i3) {
        float m34702W = AbstractC13263th0.m34702W(i);
        float m34702W2 = AbstractC13263th0.m34702W(i2);
        float m34702W3 = AbstractC13263th0.m34702W(i3);
        if (Math.abs(this.f60899b - m34702W) >= 0.9f || Math.abs(this.f60900c - m34702W2) >= 0.9f || Math.abs(this.f60901d - m34702W3) >= 0.9f) {
            this.f60899b = m34702W;
            this.f60900c = m34702W2;
            this.f60901d = m34702W3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", m34702W);
            writableNativeMap.putDouble("frameHeight", m34702W2);
            writableNativeMap.putDouble("contentOffsetX", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            writableNativeMap.putDouble("contentOffsetY", m34702W3);
            InterfaceC13159t02 interfaceC13159t02 = this.f60898a;
            if (interfaceC13159t02 != null) {
                interfaceC13159t02.updateState(writableNativeMap);
            }
        }
    }

    public final void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f60898a = interfaceC13159t02;
    }
}
