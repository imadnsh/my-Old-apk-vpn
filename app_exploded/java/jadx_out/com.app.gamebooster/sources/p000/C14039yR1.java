package p000;

/* renamed from: yR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14039yR1 extends Q01 {

    /* renamed from: yR1$a */
    public static final class C8502a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8502a f61144i = new C8502a();

        public C8502a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 0L;
        }
    }

    /* renamed from: yR1$b */
    public static final class C8503b extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8503b f61145i = new C8503b();

        public C8503b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* renamed from: yR1$c */
    public static final class C8504c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8504c f61146i = new C8504c();

        public C8504c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* renamed from: yR1$d */
    public static final class C8505d extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8505d f61147i = new C8505d();

        public C8505d() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public C14039yR1() {
        super(null, null, 3, null);
    }

    public final long getActiveDuration() {
        return m5835l("activeDuration", C8502a.f61144i);
    }

    public final long getFocusTime() {
        return m5835l("focusTime", C8503b.f61145i);
    }

    public final String getSessionId() {
        return m5839s("sessionId", null);
    }

    public final long getStartTime() {
        return m5835l("startTime", C8505d.f61147i);
    }

    public final boolean isValid() {
        return m5833f("isValid", C8504c.f61146i);
    }
}
