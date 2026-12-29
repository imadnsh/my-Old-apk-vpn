package p000;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: Rn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1188Rn {

    /* renamed from: a */
    public final int[] f13345a;

    /* renamed from: b */
    public final int f13346b;

    /* renamed from: c */
    public final int f13347c;

    /* renamed from: d */
    public final int f13348d;

    /* renamed from: e */
    public final List f13349e;

    public AbstractC1188Rn(int... iArr) {
        List list;
        AbstractC10379bz0.m10865q(iArr, "numbers");
        this.f13345a = iArr;
        Integer m32307z0 = AbstractC7626li.m32307z0(0, iArr);
        this.f13346b = m32307z0 != null ? m32307z0.intValue() : -1;
        Integer m32307z02 = AbstractC7626li.m32307z0(1, iArr);
        this.f13347c = m32307z02 != null ? m32307z02.intValue() : -1;
        Integer m32307z03 = AbstractC7626li.m32307z0(2, iArr);
        this.f13348d = m32307z03 != null ? m32307z03.intValue() : -1;
        if (iArr.length <= 3) {
            list = C12994s00.f56619a;
        } else {
            if (iArr.length > 1024) {
                throw new IllegalArgumentException(AbstractC8323vk.m35204o(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), iArr.length, FilenameUtils.EXTENSION_SEPARATOR));
            }
            list = AbstractC8207tz.m34825u1(new C7692mi(iArr).subList(3, iArr.length));
        }
        this.f13349e = list;
    }

    /* renamed from: a */
    public final boolean m6476a(int i, int i2, int i3) {
        int i4 = this.f13346b;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.f13347c;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.f13348d >= i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        AbstractC1188Rn abstractC1188Rn = (AbstractC1188Rn) obj;
        return this.f13346b == abstractC1188Rn.f13346b && this.f13347c == abstractC1188Rn.f13347c && this.f13348d == abstractC1188Rn.f13348d && AbstractC10379bz0.m10859k(this.f13349e, abstractC1188Rn.f13349e);
    }

    public final int hashCode() {
        int i = this.f13346b;
        int i2 = (i * 31) + this.f13347c + i;
        int i3 = (i2 * 31) + this.f13348d + i2;
        return this.f13349e.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.f13345a) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? "unknown" : AbstractC8207tz.m34802X0(arrayList, ".", null, null, null, 62);
    }
}
