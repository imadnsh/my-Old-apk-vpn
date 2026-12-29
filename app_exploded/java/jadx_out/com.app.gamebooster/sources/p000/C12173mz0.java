package p000;

import android.os.RemoteException;
import io.sentry.android.core.AbstractC6925S;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: mz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12173mz0 {

    /* renamed from: a */
    public final L21 f52848a;

    /* renamed from: b */
    public final int[] f52849b;

    /* renamed from: c */
    public final String[] f52850c;

    /* renamed from: d */
    public final Set f52851d;

    public C12173mz0(L21 l21, int[] iArr, String[] strArr) {
        this.f52848a = l21;
        this.f52849b = iArr;
        this.f52850c = strArr;
        this.f52851d = strArr.length == 0 ? C13972y00.f60869a : AbstractC13019s81.m34095f0(strArr[0]);
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* renamed from: a */
    public final void m32562a(Set set) {
        AbstractC10379bz0.m10865q(set, "invalidatedTablesIds");
        int[] iArr = this.f52849b;
        int length = iArr.length;
        Collection collection = C13972y00.f60869a;
        if (length != 0) {
            if (length != 1) {
                C10126aS1 c10126aS1 = new C10126aS1();
                int length2 = iArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length2) {
                    int i3 = i2 + 1;
                    if (set.contains(Integer.valueOf(iArr[i]))) {
                        c10126aS1.add(this.f52850c[i2]);
                    }
                    i++;
                    i2 = i3;
                }
                collection = AbstractC13019s81.m34104k(c10126aS1);
            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                collection = this.f52851d;
            }
        }
        if (collection.isEmpty()) {
            return;
        }
        AbstractC10379bz0.m10865q(collection, "tables");
        C13734wb0 c13734wb0 = this.f52848a.f8388b;
        if (((AtomicBoolean) c13734wb0.f59807i).get()) {
            return;
        }
        try {
            InterfaceC13118sn0 interfaceC13118sn0 = (InterfaceC13118sn0) c13734wb0.f59805g;
            if (interfaceC13118sn0 != null) {
                int i4 = c13734wb0.f59799a;
                Object[] array = collection.toArray(new String[0]);
                AbstractC10379bz0.m10863o(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                interfaceC13118sn0.mo5111d(i4, (String[]) array);
            }
        } catch (RemoteException e) {
            AbstractC6925S.m30742A("ROOM", "Cannot broadcast invalidation", e);
        }
    }
}
