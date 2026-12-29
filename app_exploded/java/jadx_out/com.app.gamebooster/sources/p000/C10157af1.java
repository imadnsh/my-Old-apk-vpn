package p000;

import java.util.List;
import java.util.regex.Pattern;

/* renamed from: af1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10157af1 {

    /* renamed from: a */
    public static final C10157af1 f20200a = new C10157af1();

    /* renamed from: b */
    public static final C13497v42 f20201b = AbstractC13019s81.m34078U(C1770a.f20202i);

    /* renamed from: af1$a */
    public static final class C1770a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C1770a f20202i = new C1770a();

        public C1770a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            String str;
            String str2;
            String m35604P0;
            C10157af1.f20200a.getClass();
            List m35612X0 = AbstractC13814x12.m35612X0("5.10.2", new String[]{"-"}, 2);
            List m35612X02 = AbstractC13814x12.m35612X0((CharSequence) m35612X0.get(0), new String[]{"."}, 6);
            String str3 = (String) AbstractC8207tz.m34798T0(0, m35612X02);
            String str4 = "00";
            if (str3 == null || (str = AbstractC13814x12.m35604P0(2, str3)) == null) {
                str = "00";
            }
            String str5 = (String) AbstractC8207tz.m34798T0(1, m35612X02);
            if (str5 == null || (str2 = AbstractC13814x12.m35604P0(2, str5)) == null) {
                str2 = "00";
            }
            String str6 = (String) AbstractC8207tz.m34798T0(2, m35612X02);
            if (str6 != null && (m35604P0 = AbstractC13814x12.m35604P0(2, str6)) != null) {
                str4 = m35604P0;
            }
            String m35212w = AbstractC8323vk.m35212w(str, str2, str4);
            if (m35612X0.size() <= 1) {
                return m35212w;
            }
            return m35212w + '-' + ((String) m35612X0.get(1));
        }
    }

    private C10157af1() {
    }

    /* renamed from: a */
    public static String m9308a() {
        return (String) f20201b.getValue();
    }

    /* renamed from: b */
    public static boolean m9309b(String str) {
        if (str.length() == 0) {
            return false;
        }
        Pattern compile = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        return compile.matcher(str).matches();
    }

    /* renamed from: c */
    public static boolean m9310c(String str) {
        if (str.length() == 0) {
            return false;
        }
        Pattern compile = Pattern.compile("^\\+?[1-9]\\d{1,14}$");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        return compile.matcher(str).matches();
    }
}
