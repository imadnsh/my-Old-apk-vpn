package p000;

import com.google.gson.JsonIOException;

/* renamed from: yE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8488yE implements InterfaceC9469Pc1 {

    /* renamed from: a */
    public final /* synthetic */ int f60985a;

    /* renamed from: b */
    public final String f60986b;

    public /* synthetic */ C8488yE(String str, int i) {
        this.f60985a = i;
        this.f60986b = str;
    }

    public String toString() {
        switch (this.f60985a) {
            case 1:
                return this.f60986b;
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        throw new JsonIOException(this.f60986b);
    }
}
