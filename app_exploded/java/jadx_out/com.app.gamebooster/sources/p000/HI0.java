package p000;

import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HI0 {

    /* renamed from: b */
    public static final Set f5607b;

    /* renamed from: a */
    public final InterfaceC13254te0 f5608a;

    /* renamed from: HI0$a */
    public /* synthetic */ class C0484a extends C10319bf0 implements InterfaceC13254te0 {

        /* renamed from: b */
        public static final C0484a f5609b = new C0484a();

        public C0484a() {
            super(0, Locale.class, "getDefault", "getDefault()Ljava/util/Locale;", 0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return Locale.getDefault();
        }
    }

    /* renamed from: HI0$b */
    public static final class C0485b {
        public /* synthetic */ C0485b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0485b() {
        }
    }

    static {
        new C0485b(null);
        f5607b = AbstractC7626li.m32280R0(new String[]{"HK", "MO", "TW"});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HI0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final String m3037a() {
        Locale locale = (Locale) this.f5608a.invoke();
        String language = locale.getLanguage();
        if (language != null) {
            int hashCode = language.hashCode();
            if (hashCode != 3365) {
                if (hashCode != 3374) {
                    if (hashCode != 3391) {
                        if (hashCode == 3886 && language.equals("zh")) {
                            String script = locale.getScript();
                            return AbstractC10379bz0.m10859k(script, "Hans") ? "zh-Hans" : (AbstractC10379bz0.m10859k(script, "Hant") || f5607b.contains(locale.getCountry())) ? "zh-Hant" : "zh-Hans";
                        }
                    } else if (language.equals("ji")) {
                        return "yi";
                    }
                } else if (language.equals("iw")) {
                    return "he";
                }
            } else if (language.equals("in")) {
                return "id";
            }
        }
        AbstractC10379bz0.m10862n(language);
        return language;
    }

    public HI0(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "localeProvider");
        this.f5608a = interfaceC13254te0;
    }

    public /* synthetic */ HI0(InterfaceC13254te0 interfaceC13254te0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C0484a.f5609b : interfaceC13254te0);
    }
}
