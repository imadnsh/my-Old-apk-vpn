package p000;

import java.io.File;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: wU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8371wU {

    /* renamed from: a */
    public final String f59748a;

    /* renamed from: b */
    public final long[] f59749b;

    /* renamed from: c */
    public final File[] f59750c;

    /* renamed from: d */
    public final File[] f59751d;

    /* renamed from: e */
    public boolean f59752e;

    /* renamed from: f */
    public C12273ne0 f59753f;

    /* renamed from: g */
    public final /* synthetic */ C8440xU f59754g;

    public C8371wU(C8440xU c8440xU, String str) {
        this.f59754g = c8440xU;
        this.f59748a = str;
        int i = c8440xU.f60405g;
        File file = c8440xU.f60399a;
        this.f59749b = new long[i];
        this.f59750c = new File[i];
        this.f59751d = new File[i];
        StringBuilder sb = new StringBuilder(str);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        int length = sb.length();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(i2);
            this.f59750c[i2] = new File(file, sb.toString());
            sb.append(".tmp");
            this.f59751d[i2] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    /* renamed from: a */
    public final String m35399a() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.f59749b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
