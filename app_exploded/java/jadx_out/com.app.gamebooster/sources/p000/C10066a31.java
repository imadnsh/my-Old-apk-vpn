package p000;

import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: a31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10066a31 implements InterfaceC11861l32, Serializable {

    /* renamed from: a */
    public final int f19788a;

    public C10066a31() {
        Cg2.m1353y(2, "expectedValuesPerKey");
        this.f19788a = 2;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        return new ArrayList(this.f19788a);
    }
}
