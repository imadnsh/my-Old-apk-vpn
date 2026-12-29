package p000;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class S70 {

    /* renamed from: a */
    public final /* synthetic */ int f13666a;

    /* renamed from: b */
    public final /* synthetic */ T70 f13667b;

    public /* synthetic */ S70(T70 t70, int i) {
        this.f13666a = i;
        this.f13667b = t70;
    }

    /* renamed from: a */
    public final boolean m6645a(Object obj) {
        boolean contains;
        switch (this.f13666a) {
            case 0:
                String str = (String) obj;
                AbstractC10379bz0.m10865q(str, "it");
                contains = this.f13667b.f14440b.contains(str);
                break;
            default:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "it");
                contains = this.f13667b.f14440b.contains(entry.getKey());
                break;
        }
        return !contains;
    }
}
