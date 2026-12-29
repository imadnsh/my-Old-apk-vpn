package p000;

import java.io.File;

/* renamed from: y70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13993y70 extends AbstractC13504v70 {

    /* renamed from: b */
    public boolean f60913b;

    /* renamed from: c */
    public File[] f60914c;

    /* renamed from: d */
    public int f60915d;

    @Override // p000.A70
    /* renamed from: a */
    public final File mo99a() {
        boolean z = this.f60913b;
        File file = this.f73a;
        if (!z) {
            this.f60913b = true;
            return file;
        }
        File[] fileArr = this.f60914c;
        if (fileArr != null && this.f60915d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] listFiles = file.listFiles();
            this.f60914c = listFiles;
            if (listFiles == null || listFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.f60914c;
        AbstractC10379bz0.m10862n(fileArr2);
        int i = this.f60915d;
        this.f60915d = i + 1;
        return fileArr2[i];
    }
}
