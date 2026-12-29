package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.w4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5398w4 {

    /* renamed from: com.ironsource.w4$a */
    public static final class a implements InterfaceC5398w4 {

        /* renamed from: a */
        private final boolean f38135a;

        public a(boolean z) {
            this.f38135a = z;
        }

        @Override // com.ironsource.InterfaceC5398w4
        /* renamed from: a */
        public void mo24562a() {
            C3511M8.m19033a(C3319Be.f28180x, new C3421H8().m18526a(C3597R5.f29703y, Boolean.valueOf(this.f38135a)).m18527a());
        }
    }

    /* renamed from: com.ironsource.w4$b */
    public static final class b implements InterfaceC5398w4 {

        /* renamed from: a */
        private final boolean f38136a;

        /* renamed from: b */
        private final long f38137b;

        /* renamed from: c */
        private final InterfaceC3363E4 f38138c;

        public b(boolean z, long j, InterfaceC3363E4 interfaceC3363E4) {
            AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
            this.f38136a = z;
            this.f38137b = j;
            this.f38138c = interfaceC3363E4;
        }

        @Override // com.ironsource.InterfaceC5398w4
        /* renamed from: a */
        public void mo24562a() {
            C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29703y, Boolean.valueOf(this.f38136a));
            if (this.f38137b > 0) {
                m18526a.m18526a(C3597R5.f29658B, Long.valueOf(this.f38138c.mo18200a() - this.f38137b));
            }
            C3511M8.m19033a(C3319Be.f28179w, m18526a.m18527a());
        }

        /* renamed from: b */
        public final InterfaceC3363E4 m24563b() {
            return this.f38138c;
        }
    }

    /* renamed from: a */
    void mo24562a();
}
