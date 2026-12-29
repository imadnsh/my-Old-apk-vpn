package p000;

import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: gd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11131gd2 {

    /* renamed from: a */
    public final int f45713a;

    /* renamed from: b */
    public final VG1[] f45714b;

    /* renamed from: c */
    public final InterfaceC10558d40[] f45715c;

    /* renamed from: d */
    public final Tracks f45716d;

    /* renamed from: e */
    public final Object f45717e;

    public C11131gd2(VG1[] vg1Arr, InterfaceC10558d40[] interfaceC10558d40Arr, Tracks tracks, C10459cW0 c10459cW0) {
        Assertions.checkArgument(vg1Arr.length == interfaceC10558d40Arr.length);
        this.f45714b = vg1Arr;
        this.f45715c = (InterfaceC10558d40[]) interfaceC10558d40Arr.clone();
        this.f45716d = tracks;
        this.f45717e = c10459cW0;
        this.f45713a = vg1Arr.length;
    }

    /* renamed from: a */
    public final boolean m29802a(C11131gd2 c11131gd2, int i) {
        return c11131gd2 != null && Util.areEqual(this.f45714b[i], c11131gd2.f45714b[i]) && Util.areEqual(this.f45715c[i], c11131gd2.f45715c[i]);
    }

    /* renamed from: b */
    public final boolean m29803b(int i) {
        return this.f45714b[i] != null;
    }
}
