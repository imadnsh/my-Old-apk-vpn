package com.safedk.android.p017a;

import com.safedk.android.utils.Logger;
import java.io.IOException;

/* renamed from: com.safedk.android.a.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC5514g {

    /* renamed from: e */
    public static final String f38587e = "POST";

    /* renamed from: f */
    public static final String f38588f = "PUT";

    /* renamed from: g */
    public static final int f38589g = 2;

    /* renamed from: h */
    public static final int[] f38590h = {1000, 2000};

    /* renamed from: d */
    protected String f38591d = "ServerUploadFile";

    /* renamed from: i */
    protected int f38592i;

    /* renamed from: j */
    protected String f38593j;

    /* renamed from: k */
    protected String f38594k;

    /* renamed from: a */
    public abstract a mo25153a() throws IOException;

    public AbstractC5514g(String str, String str2, int i) {
        this.f38592i = i;
        this.f38593j = str;
        this.f38594k = str2;
        Logger.m26788d(this.f38591d, "object created, File path=", str, ", hash=", str2);
    }

    /* renamed from: com.safedk.android.a.g$a */
    public static class a {

        /* renamed from: a */
        private final String f38595a;

        /* renamed from: b */
        private final int f38596b;

        /* renamed from: c */
        private final String f38597c;

        a(String str, int i, String str2) {
            Logger.m26788d("ServerResponseData", "object created, URL=", str, ", response=", Integer.valueOf(i), ", file hash=", str2);
            this.f38595a = str;
            this.f38596b = i;
            this.f38597c = str2;
        }

        /* renamed from: a */
        public String m25186a() {
            return this.f38595a;
        }

        /* renamed from: b */
        public int m25187b() {
            return this.f38596b;
        }

        /* renamed from: c */
        public String m25188c() {
            return this.f38597c;
        }
    }
}
