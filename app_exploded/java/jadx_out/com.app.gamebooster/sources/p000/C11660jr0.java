package p000;

import java.util.Map;

/* renamed from: jr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11660jr0 implements InterfaceC11497ir0 {

    /* renamed from: a */
    public final int f50415a;

    /* renamed from: b */
    public final int f50416b;

    /* renamed from: c */
    public final Map f50417c;

    public C11660jr0(int i, int i2, Map map) {
        this.f50415a = i;
        this.f50416b = i2;
        this.f50417c = map;
    }

    @Override // p000.InterfaceC11497ir0
    public final Map getExtras() {
        return this.f50417c;
    }

    @Override // p000.InterfaceC11497ir0
    public final int getHeight() {
        return this.f50416b;
    }

    @Override // p000.InterfaceC11497ir0
    public final int getWidth() {
        return this.f50415a;
    }
}
