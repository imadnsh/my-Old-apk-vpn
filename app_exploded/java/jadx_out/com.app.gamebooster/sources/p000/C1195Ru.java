package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: Ru */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1195Ru implements InterfaceC13419ue2 {

    /* renamed from: b */
    public final ConnectivityManager f13436b;

    /* renamed from: c */
    public final Context f13437c;

    /* renamed from: e */
    public final InterfaceC0128By f13439e;

    /* renamed from: f */
    public final InterfaceC0128By f13440f;

    /* renamed from: a */
    public final DataEncoder f13435a = new JsonDataEncoderBuilder().configureWith(X81.f17437c).ignoreNullValues(true).build();

    /* renamed from: d */
    public final URL f13438d = m6497b(C8532ys.f61453c);

    /* renamed from: g */
    public final int f13441g = 130000;

    public C1195Ru(Context context, InterfaceC0128By interfaceC0128By, InterfaceC0128By interfaceC0128By2) {
        this.f13437c = context;
        this.f13436b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f13439e = interfaceC0128By2;
        this.f13440f = interfaceC0128By;
    }

    /* renamed from: b */
    public static URL m6497b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(AbstractC8323vk.m35202m("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (((p000.N71) p000.N71.f9924a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C0853Mk m6498a(p000.C0853Mk r7) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1195Ru.m6498a(Mk):Mk");
    }
}
