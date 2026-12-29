package p000;

import java.util.RandomAccess;

/* renamed from: mi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7692mi extends AbstractC7581l1 implements RandomAccess {

    /* renamed from: a */
    public final /* synthetic */ int[] f52629a;

    public C7692mi(int[] iArr) {
        this.f52629a = iArr;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return AbstractC7626li.m32284c0(this.f52629a, ((Number) obj).intValue());
    }

    @Override // java.util.List
    public final Object get(int i) {
        return Integer.valueOf(this.f52629a[i]);
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        return this.f52629a.length;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f52629a;
        AbstractC10379bz0.m10865q(iArr, "<this>");
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (intValue == iArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection
    public final boolean isEmpty() {
        return this.f52629a.length == 0;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f52629a;
        AbstractC10379bz0.m10865q(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (intValue == iArr[length]) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }
}
