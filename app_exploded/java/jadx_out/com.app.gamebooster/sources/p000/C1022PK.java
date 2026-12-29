package p000;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* renamed from: PK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1022PK extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C0827MK f11477i;

    /* renamed from: j */
    public final /* synthetic */ V31 f11478j;

    /* renamed from: k */
    public final /* synthetic */ Function1 f11479k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC6657gt f11480l;

    /* renamed from: m */
    public final /* synthetic */ C1222SK f11481m;

    /* renamed from: n */
    public final /* synthetic */ Locale f11482n;

    /* renamed from: o */
    public final /* synthetic */ V31 f11483o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022PK(C0827MK c0827mk, V31 v31, Function1 function1, AbstractC6657gt abstractC6657gt, C1222SK c1222sk, Locale locale, V31 v312) {
        super(1);
        this.f11477i = c0827mk;
        this.f11478j = v31;
        this.f11479k = function1;
        this.f11480l = abstractC6657gt;
        this.f11481m = c1222sk;
        this.f11482n = locale;
        this.f11483o = v312;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C6525et c6525et;
        B82 b82 = (B82) obj;
        C8380wd c8380wd = b82.f882a;
        String str = c8380wd.f59823b;
        String str2 = c8380wd.f59823b;
        int length = str.length();
        String str3 = this.f11477i.f9287c;
        if (length <= str3.length()) {
            int i = 0;
            while (true) {
                if (i >= str2.length()) {
                    this.f11483o.setValue(b82);
                    String obj2 = AbstractC13814x12.m35628n1(str2).toString();
                    int length2 = obj2.length();
                    Function1 function1 = this.f11479k;
                    String str4 = "";
                    V31 v31 = this.f11478j;
                    Long l = null;
                    if (length2 != 0 && obj2.length() >= str3.length()) {
                        ((C6722ht) this.f11480l).getClass();
                        try {
                            LocalDate parse = LocalDate.parse(obj2, DateTimeFormatter.ofPattern(str3));
                            c6525et = new C6525et(parse.getYear(), parse.getMonth().getValue(), parse.getDayOfMonth(), parse.atTime(LocalTime.MIDNIGHT).atZone(C6722ht.f46639d).toInstant().toEpochMilli());
                        } catch (DateTimeParseException unused) {
                            c6525et = null;
                        }
                        C1222SK c1222sk = this.f11481m;
                        C8754Bx0 c8754Bx0 = c1222sk.f13806a;
                        if (c6525et == null) {
                            String str5 = c1222sk.f13810e;
                            String upperCase = c1222sk.f13808c.f9285a.toUpperCase(Locale.ROOT);
                            AbstractC10379bz0.m10864p(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                            str4 = String.format(str5, Arrays.copyOf(new Object[]{upperCase}, 1));
                        } else {
                            int i2 = c6525et.f44444a;
                            long j = c6525et.f44447d;
                            if (c8754Bx0.m941h(i2)) {
                                InterfaceC11588jP1 interfaceC11588jP1 = c1222sk.f13807b;
                                if (!interfaceC11588jP1.isSelectableYear(i2) || !interfaceC11588jP1.isSelectableDate(j)) {
                                    str4 = String.format(c1222sk.f13812g, Arrays.copyOf(new Object[]{c1222sk.f13809d.m10638a(Long.valueOf(j), this.f11482n, false)}, 1));
                                }
                            } else {
                                str4 = String.format(c1222sk.f13811f, Arrays.copyOf(new Object[]{AbstractC6592ft.m29652a(c8754Bx0.f62137a, 7), AbstractC6592ft.m29652a(c8754Bx0.f62138b, 7)}, 2));
                            }
                        }
                        v31.setValue(str4);
                        if (((CharSequence) v31.getValue()).length() == 0 && c6525et != null) {
                            l = Long.valueOf(c6525et.f44447d);
                        }
                        function1.invoke(l);
                    } else {
                        v31.setValue("");
                        function1.invoke(null);
                    }
                } else {
                    if (!Character.isDigit(str2.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        return Ti2.f14964a;
    }
}
