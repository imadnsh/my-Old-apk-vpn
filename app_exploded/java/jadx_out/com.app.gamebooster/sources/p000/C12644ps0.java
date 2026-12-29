package p000;

/* renamed from: ps0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12644ps0 {

    /* renamed from: a */
    public final Object f55148a;

    /* renamed from: b */
    public final Object f55149b;

    /* renamed from: c */
    public final Object f55150c;

    public C12644ps0(Object obj, Object obj2, Object obj3) {
        this.f55148a = obj;
        this.f55149b = obj2;
        this.f55150c = obj3;
    }

    /* renamed from: a */
    public final IllegalArgumentException m33436a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f55148a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f55149b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f55150c);
        return new IllegalArgumentException(sb.toString());
    }
}
