package p000;

import android.os.Bundle;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import java.util.UUID;

/* renamed from: Q4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1073Q4 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: A */
    public static final C1073Q4 f12190A;

    /* renamed from: B */
    public static final C1073Q4 f12191B;

    /* renamed from: C */
    public static final C1073Q4 f12192C;

    /* renamed from: D */
    public static final C1073Q4 f12193D;

    /* renamed from: E */
    public static final C1073Q4 f12194E;

    /* renamed from: F */
    public static final C1073Q4 f12195F;

    /* renamed from: G */
    public static final C1073Q4 f12196G;

    /* renamed from: H */
    public static final C1073Q4 f12197H;

    /* renamed from: I */
    public static final C1073Q4 f12198I;

    /* renamed from: J */
    public static final C1073Q4 f12199J;

    /* renamed from: K */
    public static final C1073Q4 f12200K;

    /* renamed from: L */
    public static final C1073Q4 f12201L;

    /* renamed from: M */
    public static final C1073Q4 f12202M;

    /* renamed from: j */
    public static final C1073Q4 f12203j;

    /* renamed from: k */
    public static final C1073Q4 f12204k;

    /* renamed from: l */
    public static final C1073Q4 f12205l;

    /* renamed from: m */
    public static final C1073Q4 f12206m;

    /* renamed from: n */
    public static final C1073Q4 f12207n;

    /* renamed from: o */
    public static final C1073Q4 f12208o;

    /* renamed from: p */
    public static final C1073Q4 f12209p;

    /* renamed from: q */
    public static final C1073Q4 f12210q;

    /* renamed from: r */
    public static final C1073Q4 f12211r;

    /* renamed from: s */
    public static final C1073Q4 f12212s;

    /* renamed from: t */
    public static final C1073Q4 f12213t;

    /* renamed from: u */
    public static final C1073Q4 f12214u;

    /* renamed from: v */
    public static final C1073Q4 f12215v;

    /* renamed from: w */
    public static final C1073Q4 f12216w;

    /* renamed from: x */
    public static final C1073Q4 f12217x;

    /* renamed from: y */
    public static final C1073Q4 f12218y;

    /* renamed from: z */
    public static final C1073Q4 f12219z;

    /* renamed from: i */
    public final /* synthetic */ int f12220i;

    static {
        int i = 0;
        f12203j = new C1073Q4(i, 0);
        f12204k = new C1073Q4(i, 1);
        f12205l = new C1073Q4(i, 2);
        f12206m = new C1073Q4(i, 3);
        f12207n = new C1073Q4(i, 4);
        f12208o = new C1073Q4(i, 5);
        f12209p = new C1073Q4(i, 6);
        f12210q = new C1073Q4(i, 7);
        f12211r = new C1073Q4(i, 8);
        f12212s = new C1073Q4(i, 9);
        f12213t = new C1073Q4(i, 10);
        f12214u = new C1073Q4(i, 11);
        f12215v = new C1073Q4(i, 12);
        f12216w = new C1073Q4(i, 13);
        f12217x = new C1073Q4(i, 14);
        f12218y = new C1073Q4(i, 15);
        f12219z = new C1073Q4(i, 16);
        f12190A = new C1073Q4(i, 17);
        f12191B = new C1073Q4(i, 18);
        f12192C = new C1073Q4(i, 19);
        f12193D = new C1073Q4(i, 20);
        f12194E = new C1073Q4(i, 21);
        f12195F = new C1073Q4(i, 22);
        f12196G = new C1073Q4(i, 23);
        f12197H = new C1073Q4(i, 24);
        f12198I = new C1073Q4(i, 25);
        f12199J = new C1073Q4(i, 26);
        f12200K = new C1073Q4(i, 27);
        f12201L = new C1073Q4(i, 28);
        f12202M = new C1073Q4(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1073Q4(int i, int i2) {
        super(i);
        this.f12220i = i2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Choreographer choreographer;
        int i = this.f12220i;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                return Integer.valueOf(AbstractC10541cy1.f42956a.mo4228c(2147418112) + C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
            case 1:
                AbstractC1010P8.m5543b("LocalConfiguration");
                throw null;
            case 2:
                AbstractC1010P8.m5543b("LocalContext");
                throw null;
            case 3:
                AbstractC1010P8.m5543b("LocalImageVectorCache");
                throw null;
            case 4:
                AbstractC1010P8.m5543b("LocalResourceIdCache");
                throw null;
            case 5:
                AbstractC1010P8.m5543b("LocalView");
                throw null;
            case 6:
                return UUID.randomUUID();
            case 7:
                return Boolean.FALSE;
            case 8:
                return "DEFAULT_TEST_TAG";
            case 9:
                return UUID.randomUUID();
            case 10:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    C0027AP c0027ap = AbstractC0624JU.f7176a;
                    choreographer = (Choreographer) AbstractC13263th0.m34699T(AbstractC11925lV0.f51611a, new C6704hb(2, null));
                }
                C7545kb c7545kb = new C7545kb(choreographer, AbstractC12602pe0.m33375n(Looper.getMainLooper()));
                return c7545kb.plus(c7545kb.f51012k);
            case 11:
            case 12:
            case 13:
                return ti2;
            case 14:
                D02 d02 = AbstractC0868Mz.f9806a;
                long j = AbstractC0391Fz.f4701t;
                return new C0737Kz(j, AbstractC0391Fz.f4691j, AbstractC0391Fz.f4702u, AbstractC0391Fz.f4692k, AbstractC0391Fz.f4686e, AbstractC0391Fz.f4704w, AbstractC0391Fz.f4693l, AbstractC0391Fz.f4705x, AbstractC0391Fz.f4694m, AbstractC0391Fz.f4680H, AbstractC0391Fz.f4697p, AbstractC0391Fz.f4681I, AbstractC0391Fz.f4698q, AbstractC0391Fz.f4682a, AbstractC0391Fz.f4688g, AbstractC0391Fz.f4706y, AbstractC0391Fz.f4695n, AbstractC0391Fz.f4679G, AbstractC0391Fz.f4696o, j, AbstractC0391Fz.f4687f, AbstractC0391Fz.f4685d, AbstractC0391Fz.f4683b, AbstractC0391Fz.f4689h, AbstractC0391Fz.f4684c, AbstractC0391Fz.f4690i, AbstractC0391Fz.f4699r, AbstractC0391Fz.f4700s, AbstractC0391Fz.f4703v, AbstractC0391Fz.f4707z, AbstractC0391Fz.f4678F, AbstractC0391Fz.f4673A, AbstractC0391Fz.f4674B, AbstractC0391Fz.f4675C, AbstractC0391Fz.f4676D, AbstractC0391Fz.f4677E);
            case 15:
                return Boolean.TRUE;
            case 16:
                return new LayoutNode(2);
            case 17:
                return null;
            case 18:
                return new Bundle();
            case 19:
                return null;
            case 20:
                AbstractC1277TC.m6963b("LocalAutofillManager");
                throw null;
            case 21:
                AbstractC1277TC.m6963b("LocalAutofillTree");
                throw null;
            case 22:
                AbstractC1277TC.m6963b("LocalClipboard");
                throw null;
            case 23:
                AbstractC1277TC.m6963b("LocalClipboardManager");
                throw null;
            case 24:
                return C0169CY.f1996B;
            case 25:
                throw new IllegalStateException("No default context");
            case 26:
                return Boolean.TRUE;
            case 27:
                AbstractC1277TC.m6963b("LocalDensity");
                throw null;
            case 28:
                AbstractC1277TC.m6963b("LocalFocusManager");
                throw null;
            default:
                AbstractC1277TC.m6963b("LocalFontFamilyResolver");
                throw null;
        }
    }
}
