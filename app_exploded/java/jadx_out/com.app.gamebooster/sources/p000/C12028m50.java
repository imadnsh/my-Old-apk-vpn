package p000;

import android.content.Context;
import com.facebook.soloader.AbstractC2950e;
import com.facebook.soloader.C2948c;
import java.io.File;
import java.io.IOException;

/* renamed from: m50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12028m50 extends Hj2 {

    /* renamed from: e */
    public final File f52121e;

    /* renamed from: f */
    public final String f52122f;

    public C12028m50(Context context, File file, String str) {
        super(context, str, true);
        this.f52121e = file;
        this.f52122f = "^lib/([^/]+)/([^/]+\\.so)$";
    }

    @Override // p000.C2019cU, p000.AbstractC13237tX1
    /* renamed from: b */
    public final String mo4174b() {
        return "ExtractFromZipSoSource";
    }

    @Override // p000.Hj2
    /* renamed from: g */
    public final AbstractC2950e mo3310g() {
        return new C2948c(this, this);
    }

    @Override // p000.C2019cU, p000.AbstractC13237tX1
    public final String toString() {
        File file = this.f52121e;
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return file.getName();
        }
    }
}
