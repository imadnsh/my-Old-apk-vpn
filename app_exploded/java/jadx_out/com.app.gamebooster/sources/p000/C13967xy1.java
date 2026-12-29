package p000;

import com.facebook.react.bridge.Callback;

/* renamed from: xy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C13967xy1 implements Callback {

    /* renamed from: a */
    public final /* synthetic */ C14291zy1 f60847a;

    /* renamed from: b */
    public final /* synthetic */ int f60848b;

    /* renamed from: c */
    public final /* synthetic */ String[] f60849c;

    /* renamed from: d */
    public final /* synthetic */ int[] f60850d;

    public /* synthetic */ C13967xy1(C14291zy1 c14291zy1, int i, String[] strArr, int[] iArr) {
        this.f60847a = c14291zy1;
        this.f60848b = i;
        this.f60849c = strArr;
        this.f60850d = iArr;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object[] objArr) {
        C14291zy1 c14291zy1 = this.f60847a;
        InterfaceC10671dn1 interfaceC10671dn1 = c14291zy1.f62144c;
        if (interfaceC10671dn1 == null || !interfaceC10671dn1.onRequestPermissionsResult(this.f60848b, this.f60849c, this.f60850d)) {
            return;
        }
        c14291zy1.f62144c = null;
    }
}
