package com.ironsource;

/* renamed from: com.ironsource.V0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3664V0 {

    /* renamed from: e */
    public static final int f30015e = -1;

    /* renamed from: a */
    private final a f30016a;

    /* renamed from: b */
    private final long f30017b;

    /* renamed from: c */
    private final long f30018c;

    /* renamed from: d */
    private final long f30019d;

    /* renamed from: com.ironsource.V0$a */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public C3664V0(a aVar, long j, long j2, long j3) {
        this.f30016a = aVar;
        this.f30017b = j;
        this.f30018c = j2;
        this.f30019d = j3;
    }

    /* renamed from: a */
    public a m19896a() {
        return this.f30016a;
    }

    /* renamed from: b */
    public long m19897b() {
        return this.f30019d;
    }

    /* renamed from: c */
    public long m19898c() {
        return this.f30018c;
    }

    /* renamed from: d */
    public long m19899d() {
        return this.f30017b;
    }

    /* renamed from: e */
    public boolean m19900e() {
        a aVar = this.f30016a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    /* renamed from: f */
    public boolean m19901f() {
        a aVar = this.f30016a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD;
    }
}
