package com.ironsource;

/* renamed from: com.ironsource.U0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3646U0 {

    /* renamed from: e */
    public static final int f29959e = -1;

    /* renamed from: a */
    private final a f29960a;

    /* renamed from: b */
    private final long f29961b;

    /* renamed from: c */
    private final long f29962c;

    /* renamed from: d */
    private final long f29963d;

    /* renamed from: com.ironsource.U0$a */
    public enum a {
        MANUAL,
        MANUAL_WITH_AUTOMATIC_RELOAD,
        MANUAL_WITH_LOAD_ON_SHOW,
        AUTOMATIC_LOAD_AFTER_CLOSE,
        AUTOMATIC_LOAD_WHILE_SHOW
    }

    public C3646U0(a aVar, long j, long j2, long j3) {
        this.f29960a = aVar;
        this.f29961b = j;
        this.f29962c = j2;
        this.f29963d = j3;
    }

    /* renamed from: a */
    public a m19819a() {
        return this.f29960a;
    }

    /* renamed from: b */
    public long m19820b() {
        return this.f29963d;
    }

    /* renamed from: c */
    public long m19821c() {
        return this.f29962c;
    }

    /* renamed from: d */
    public long m19822d() {
        return this.f29961b;
    }

    /* renamed from: e */
    public boolean m19823e() {
        a aVar = this.f29960a;
        return aVar == a.AUTOMATIC_LOAD_AFTER_CLOSE || aVar == a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    /* renamed from: f */
    public boolean m19824f() {
        a aVar = this.f29960a;
        return aVar == a.MANUAL || aVar == a.MANUAL_WITH_AUTOMATIC_RELOAD || aVar == a.MANUAL_WITH_LOAD_ON_SHOW;
    }
}
