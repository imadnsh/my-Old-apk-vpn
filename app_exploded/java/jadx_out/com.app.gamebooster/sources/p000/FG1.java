package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FG1 extends Q01 {

    /* renamed from: FG1$a */
    public static final class C0345a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C0345a f4124i = new C0345a();

        public C0345a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FG1(Q01 q01, String str) {
        super(q01, str);
        AbstractC10379bz0.m10865q(q01, "parentModel");
        AbstractC10379bz0.m10865q(str, "parentProperty");
    }

    public final EnumC10941fS0 getLogLevel() {
        Enum r1 = null;
        Object m5836m = m5836m("logLevel", null);
        if (m5836m != null) {
            if (m5836m instanceof EnumC10941fS0) {
                r1 = (Enum) m5836m;
            } else if (m5836m instanceof String) {
                Enum[] values = EnumC10941fS0.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Enum r5 = values[i];
                    if (AbstractC10379bz0.m10859k(r5.name(), m5836m)) {
                        r1 = r5;
                        break;
                    }
                    i++;
                }
            } else {
                r1 = (EnumC10941fS0) m5836m;
            }
        }
        return (EnumC10941fS0) r1;
    }

    public final boolean isEnabled() {
        return m5833f("isEnabled", C0345a.f4124i);
    }
}
