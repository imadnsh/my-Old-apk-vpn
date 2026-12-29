package p000;

import java.io.File;

/* renamed from: w70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13667w70 extends AbstractC13504v70 {

    /* renamed from: b */
    public boolean f59536b;

    /* renamed from: c */
    public File[] f59537c;

    /* renamed from: d */
    public int f59538d;

    /* renamed from: e */
    public boolean f59539e;

    @Override // p000.A70
    /* renamed from: a */
    public final File mo99a() {
        boolean z = this.f59539e;
        File file = this.f73a;
        if (!z && this.f59537c == null) {
            File[] listFiles = file.listFiles();
            this.f59537c = listFiles;
            if (listFiles == null) {
                this.f59539e = true;
            }
        }
        File[] fileArr = this.f59537c;
        if (fileArr == null || this.f59538d >= fileArr.length) {
            if (this.f59536b) {
                return null;
            }
            this.f59536b = true;
            return file;
        }
        AbstractC10379bz0.m10862n(fileArr);
        int i = this.f59538d;
        this.f59538d = i + 1;
        return fileArr[i];
    }
}
