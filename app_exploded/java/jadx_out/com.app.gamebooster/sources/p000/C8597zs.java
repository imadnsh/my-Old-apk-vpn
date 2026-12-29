package p000;

import java.io.File;
import java.io.FileFilter;

/* renamed from: zs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8597zs implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (file.isDirectory()) {
            String name = file.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            if (E12.m1735v0(name, "cpu", false)) {
                String name2 = file.getName();
                AbstractC10379bz0.m10864p(name2, "getName(...)");
                String m35589A0 = AbstractC13814x12.m35589A0(3, name2);
                for (int i = 0; i < m35589A0.length(); i++) {
                    if (Character.isDigit(m35589A0.charAt(i))) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
