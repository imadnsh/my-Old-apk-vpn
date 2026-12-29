package p000;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* renamed from: s12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12999s12 implements V01 {

    /* renamed from: a */
    public final /* synthetic */ int f56628a;

    /* renamed from: b */
    public final V01 f56629b;

    public /* synthetic */ C12999s12(V01 v01, int i) {
        this.f56628a = i;
        this.f56629b = v01;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo296a(Object obj) {
        switch (this.f56628a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        Uri fromFile;
        switch (this.f56628a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    fromFile = null;
                } else if (str.charAt(0) == '/') {
                    fromFile = Uri.fromFile(new File(str));
                } else {
                    Uri parse = Uri.parse(str);
                    fromFile = parse.getScheme() == null ? Uri.fromFile(new File(str)) : parse;
                }
                if (fromFile == null) {
                    return null;
                }
                V01 v01 = this.f56629b;
                if (v01.mo296a(fromFile)) {
                    return v01.mo297b(fromFile, i, i2, c8721Bg1);
                }
                return null;
            default:
                return this.f56629b.mo297b(new C8776Ch0((URL) obj), i, i2, c8721Bg1);
        }
    }
}
