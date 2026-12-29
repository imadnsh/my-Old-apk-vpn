package p000;

import java.util.Comparator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AL0 implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f185a;

    /* renamed from: b */
    public final /* synthetic */ C0473H9 f186b;

    public /* synthetic */ AL0(C0473H9 c0473h9, int i) {
        this.f185a = i;
        this.f186b = c0473h9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f185a) {
            case 0:
                Object key = ((IL0) obj).getKey();
                C0473H9 c0473h9 = this.f186b;
                return AbstractC0492HP.m3133q(Integer.valueOf(c0473h9.m2993k(key)), Integer.valueOf(c0473h9.m2993k(((IL0) obj2).getKey())));
            case 1:
                Object key2 = ((IL0) obj).getKey();
                C0473H9 c0473h92 = this.f186b;
                return AbstractC0492HP.m3133q(Integer.valueOf(c0473h92.m2993k(key2)), Integer.valueOf(c0473h92.m2993k(((IL0) obj2).getKey())));
            case 2:
                Object key3 = ((IL0) obj2).getKey();
                C0473H9 c0473h93 = this.f186b;
                return AbstractC0492HP.m3133q(Integer.valueOf(c0473h93.m2993k(key3)), Integer.valueOf(c0473h93.m2993k(((IL0) obj).getKey())));
            default:
                Object key4 = ((IL0) obj2).getKey();
                C0473H9 c0473h94 = this.f186b;
                return AbstractC0492HP.m3133q(Integer.valueOf(c0473h94.m2993k(key4)), Integer.valueOf(c0473h94.m2993k(((IL0) obj).getKey())));
        }
    }
}
