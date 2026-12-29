package p000;

import android.net.Uri;
import androidx.media3.common.FileTypes;
import androidx.media3.common.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: jO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7467jO implements InterfaceC13009s50 {

    /* renamed from: e */
    public static final int[] f49968e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* renamed from: f */
    public static final C9076Hw0 f49969f = new C9076Hw0(new C1224SM(27));

    /* renamed from: g */
    public static final C9076Hw0 f49970g = new C9076Hw0(new C1224SM(28));

    /* renamed from: a */
    public C11081gG1 f49971a;

    /* renamed from: d */
    public int f49974d;

    /* renamed from: c */
    public C1162RP f49973c = new C1162RP(0);

    /* renamed from: b */
    public boolean f49972b = true;

    /* renamed from: a */
    public final void m31481a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new C7999r2());
                break;
            case 1:
                arrayList.add(new C8211u2());
                break;
            case 2:
                arrayList.add(new C0008A6(0));
                break;
            case 3:
                arrayList.add(new C0075B7());
                break;
            case 4:
                InterfaceC12354o50 m3337C = f49969f.m3337C(0);
                if (m3337C == null) {
                    arrayList.add(new D80());
                    break;
                } else {
                    arrayList.add(m3337C);
                    break;
                }
            case 5:
                arrayList.add(new C8868Ea0());
                break;
            case 6:
                arrayList.add(new ZW0(this.f49972b ? 0 : 2, this.f49973c));
                break;
            case 7:
                arrayList.add(new C13490v21(0));
                break;
            case 8:
                arrayList.add(new C9362Nd0(this.f49972b ? 0 : 32, this.f49973c));
                arrayList.add(new C13816x21(this.f49972b ? 0 : 16, this.f49973c));
                break;
            case 9:
                arrayList.add(new C14228zd1());
                break;
            case 10:
                arrayList.add(new C11510iv1());
                break;
            case 11:
                if (this.f49971a == null) {
                    C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                    this.f49971a = C11081gG1.f45491e;
                }
                arrayList.add(new C10158af2(1, !this.f49972b ? 1 : 0, this.f49973c, new TimestampAdjuster(0L), new C7888pQ(0, this.f49971a)));
                break;
            case 12:
                arrayList.add(new C10521cr2());
                break;
            case 14:
                arrayList.add(new C7494jp(this.f49974d));
                break;
            case 15:
                InterfaceC12354o50 m3337C2 = f49970g.m3337C(new Object[0]);
                if (m3337C2 != null) {
                    arrayList.add(m3337C2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new C6714hl(!this.f49972b ? 1 : 0, this.f49973c));
                break;
            case 17:
                arrayList.add(new C7494jp(1, (byte) 0));
                break;
            case 18:
                arrayList.add(new C7555kl(2));
                break;
            case 19:
                arrayList.add(new C7494jp(0, (byte) 0));
                break;
            case 20:
                arrayList.add(new C7555kl(1));
                break;
            case 21:
                arrayList.add(new C7555kl(0));
                break;
        }
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: b */
    public final synchronized InterfaceC12354o50[] mo31482b(Uri uri, Map map) {
        InterfaceC12354o50[] interfaceC12354o50Arr;
        try {
            int[] iArr = f49968e;
            ArrayList arrayList = new ArrayList(21);
            int inferFileTypeFromResponseHeaders = FileTypes.inferFileTypeFromResponseHeaders(map);
            if (inferFileTypeFromResponseHeaders != -1) {
                m31481a(inferFileTypeFromResponseHeaders, arrayList);
            }
            int inferFileTypeFromUri = FileTypes.inferFileTypeFromUri(uri);
            if (inferFileTypeFromUri != -1 && inferFileTypeFromUri != inferFileTypeFromResponseHeaders) {
                m31481a(inferFileTypeFromUri, arrayList);
            }
            for (int i = 0; i < 21; i++) {
                int i2 = iArr[i];
                if (i2 != inferFileTypeFromResponseHeaders && i2 != inferFileTypeFromUri) {
                    m31481a(i2, arrayList);
                }
            }
            interfaceC12354o50Arr = new InterfaceC12354o50[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                InterfaceC12354o50 interfaceC12354o50 = (InterfaceC12354o50) arrayList.get(i3);
                if (this.f49972b && !(interfaceC12354o50.mo8383e() instanceof C9362Nd0) && !(interfaceC12354o50.mo8383e() instanceof C13816x21) && !(interfaceC12354o50.mo8383e() instanceof C10158af2) && !(interfaceC12354o50.mo8383e() instanceof C6714hl) && !(interfaceC12354o50.mo8383e() instanceof ZW0)) {
                    interfaceC12354o50 = new Y22(interfaceC12354o50, this.f49973c);
                }
                interfaceC12354o50Arr[i3] = interfaceC12354o50;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC12354o50Arr;
    }

    @Override // p000.InterfaceC13009s50
    /* renamed from: e */
    public final synchronized InterfaceC12354o50[] mo3197e() {
        return mo31482b(Uri.EMPTY, new HashMap());
    }
}
