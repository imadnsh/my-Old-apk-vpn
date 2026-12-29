package androidx.core.util;

import com.ironsource.C3415H2;
import p000.AbstractC10379bz0;
import p000.InterfaceC13291tq1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Pools$SimplePool implements InterfaceC13291tq1 {

    /* renamed from: a */
    public final Object[] f20847a;

    /* renamed from: b */
    public int f20848b;

    public Pools$SimplePool(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f20847a = new Object[i];
    }

    @Override // p000.InterfaceC13291tq1
    /* renamed from: a */
    public boolean mo3939a(Object obj) {
        Object[] objArr;
        boolean z;
        AbstractC10379bz0.m10865q(obj, C3415H2.f28555p);
        int i = this.f20848b;
        int i2 = 0;
        while (true) {
            objArr = this.f20847a;
            if (i2 >= i) {
                z = false;
                break;
            }
            if (objArr[i2] == obj) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i3 = this.f20848b;
        if (i3 >= objArr.length) {
            return false;
        }
        objArr[i3] = obj;
        this.f20848b = i3 + 1;
        return true;
    }

    @Override // p000.InterfaceC13291tq1
    /* renamed from: b */
    public Object mo3940b() {
        int i = this.f20848b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f20847a;
        Object obj = objArr[i2];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i2] = null;
        this.f20848b--;
        return obj;
    }
}
