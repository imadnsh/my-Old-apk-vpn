package p000;

import android.text.TextUtils;
import android.view.View;

/* renamed from: ln2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11976ln2 extends FV0 {

    /* renamed from: e */
    public final /* synthetic */ int f51832e;

    public C11976ln2(int i, Class cls, int i2, int i3, int i4) {
        this.f51832e = i4;
        this.f4281a = i;
        this.f4284d = cls;
        this.f4283c = i2;
        this.f4282b = i3;
    }

    @Override // p000.FV0
    /* renamed from: c */
    public final Object mo2295c(View view) {
        switch (this.f51832e) {
            case 0:
                return Boolean.valueOf(AbstractC13120sn2.m34421c(view));
            case 1:
                return AbstractC13120sn2.m34419a(view);
            case 2:
                return AbstractC13446un2.m34992b(view);
            default:
                return Boolean.valueOf(AbstractC13120sn2.m34420b(view));
        }
    }

    @Override // p000.FV0
    /* renamed from: d */
    public final void mo2296d(View view, Object obj) {
        switch (this.f51832e) {
            case 0:
                AbstractC13120sn2.m34424f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                AbstractC13120sn2.m34423e(view, (CharSequence) obj);
                break;
            case 2:
                AbstractC13446un2.m34994d(view, (CharSequence) obj);
                break;
            default:
                AbstractC13120sn2.m34422d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // p000.FV0
    /* renamed from: g */
    public final boolean mo2299g(Object obj, Object obj2) {
        boolean equals;
        switch (this.f51832e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !equals;
    }
}
