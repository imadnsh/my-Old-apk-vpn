package com.ironsource;

/* renamed from: com.ironsource.Ag */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3303Ag {

    /* renamed from: a */
    protected long f28022a;

    /* renamed from: b */
    protected long f28023b;

    /* renamed from: c */
    protected long f28024c;

    /* renamed from: a */
    public long m17660a() {
        return Math.max(0L, this.f28022a - System.currentTimeMillis());
    }

    /* renamed from: b */
    public void m17663b(long j) {
        this.f28024c = j;
        this.f28022a = (j - this.f28023b) + this.f28022a;
    }

    /* renamed from: c */
    public void m17664c(long j) {
        this.f28023b = j;
        this.f28024c = 0L;
    }

    /* renamed from: a */
    public void m17661a(long j) {
        this.f28022a = System.currentTimeMillis() + j;
    }

    /* renamed from: b */
    public void m17662b() {
        this.f28022a = 0L;
        this.f28023b = 0L;
        this.f28024c = 0L;
    }
}
