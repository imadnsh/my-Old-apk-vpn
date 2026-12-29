package p000;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* renamed from: vn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13609vn2 {
    /* renamed from: a */
    public static String[] m35221a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* renamed from: b */
    public static C1406VE m35222b(View view, C1406VE c1406ve) {
        ContentInfo mo6918g = c1406ve.f16159a.mo6918g();
        Objects.requireNonNull(mo6918g);
        ContentInfo performReceiveContent = view.performReceiveContent(mo6918g);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == mo6918g ? c1406ve : new C1406VE(new T41(performReceiveContent));
    }
}
