package p000;

import expo.modules.fetch.NativeResponse;
import kotlin.jvm.functions.Function1;

/* renamed from: w40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13658w40 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f59505a;

    /* renamed from: b */
    public final /* synthetic */ NativeResponse f59506b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC11830kt1 f59507c;

    public /* synthetic */ C13658w40(NativeResponse nativeResponse, InterfaceC11830kt1 interfaceC11830kt1, int i) {
        this.f59505a = i;
        this.f59506b = nativeResponse;
        this.f59507c = interfaceC11830kt1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f59505a) {
            case 0:
                AbstractC10379bz0.m10865q((EnumC10922fI1) obj, "it");
                this.f59507c.resolve(this.f59506b.f44505d.m5390e());
                break;
            default:
                AbstractC10379bz0.m10865q((EnumC10922fI1) obj, "it");
                this.f59507c.resolve(new String(this.f59506b.f44505d.m5390e(), AbstractC6595fw.f45310a));
                break;
        }
        return Ti2.f14964a;
    }
}
