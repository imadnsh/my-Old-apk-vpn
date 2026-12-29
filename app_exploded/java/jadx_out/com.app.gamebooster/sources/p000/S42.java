package p000;

import android.os.StrictMode;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S42 extends AbstractC13237tX1 {
    @Override // p000.AbstractC13237tX1
    /* renamed from: b */
    public final String mo4174b() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: c */
    public final int mo4175c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Error loading library: ", str, "SoLoader", e);
            return 0;
        }
    }

    @Override // p000.AbstractC13237tX1
    public final String toString() {
        return "SystemLoadWrapperSoSource[" + AbstractC14148z42.getClassLoaderLdLoadLibrary() + C5126m4.j.f36039e;
    }
}
