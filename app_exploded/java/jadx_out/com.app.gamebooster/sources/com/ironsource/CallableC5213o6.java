package com.ironsource;

import android.text.TextUtils;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.o6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
class CallableC5213o6 implements Callable<C5288s5> {

    /* renamed from: d */
    private static final String f36895d = "FileWorkerThread";

    /* renamed from: e */
    private static final String f36896e = "X-Android-Protocols";

    /* renamed from: f */
    private static final String f36897f = "http/1.1,h2";

    /* renamed from: a */
    private final C5269r5 f36898a;

    /* renamed from: b */
    private final String f36899b;

    /* renamed from: c */
    private long f36900c;

    public CallableC5213o6(C5269r5 c5269r5, String str, long j) {
        this.f36898a = c5269r5;
        this.f36899b = str;
        this.f36900c = j;
    }

    /* renamed from: a */
    public int m23213a(byte[] bArr, String str) throws Exception {
        return IronSourceStorageUtils.saveFile(bArr, str);
    }

    /* renamed from: a */
    public boolean m23216a(String str, String str2) throws Exception {
        return IronSourceStorageUtils.renameFile(str, str2);
    }

    /* renamed from: a */
    public byte[] m23217a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr, 0, 8192);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5288s5 call() {
        CallableC5213o6 callableC5213o6;
        if (this.f36900c == 0) {
            this.f36900c = 1L;
        }
        C5288s5 c5288s5 = null;
        int i = 0;
        while (true) {
            if (i >= this.f36900c) {
                callableC5213o6 = this;
                break;
            }
            callableC5213o6 = this;
            c5288s5 = callableC5213o6.m23215a(this.f36898a.m23549e(), i, this.f36898a.m23545a(), this.f36898a.m23547c(), this.f36898a.m23550f());
            int m23670b = c5288s5.m23670b();
            if (m23670b != 1008 && m23670b != 1009) {
                break;
            }
            i++;
        }
        C5288s5 c5288s52 = c5288s5;
        if (c5288s52 != null && c5288s52.m23669a() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(callableC5213o6.f36899b);
            String str = File.separator;
            sb.append(str);
            sb.append(callableC5213o6.f36898a.m23546b().getName());
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            AbstractC0804Lz.m4606w(callableC5213o6.f36898a.m23548d(), str, sb3, C5211o4.f36834E);
            sb3.append(callableC5213o6.f36898a.m23546b().getName());
            String sb4 = sb3.toString();
            try {
                if (m23213a(c5288s52.m23669a(), sb4) == 0) {
                    c5288s52.m23666a(1006);
                    return c5288s52;
                }
                if (!m23216a(sb4, sb2)) {
                    c5288s52.m23666a(C5211o4.f36847j);
                    return c5288s52;
                }
            } catch (FileNotFoundException e) {
                C3327C4.m17884d().m17887a(e);
                c5288s52.m23666a(1018);
            } catch (Error e2) {
                C3327C4.m17884d().m17887a(e2);
                if (!TextUtils.isEmpty(e2.getMessage())) {
                    Logger.m24169i(f36895d, e2.getMessage());
                }
                c5288s52.m23666a(1019);
            } catch (Exception e3) {
                C3327C4.m17884d().m17887a(e3);
                if (!TextUtils.isEmpty(e3.getMessage())) {
                    Logger.m24169i(f36895d, e3.getMessage());
                }
                c5288s52.m23666a(1009);
            }
        }
        return c5288s52;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0099 A[Catch: all -> 0x009d, TRY_ENTER, TryCatch #14 {all -> 0x009d, blocks: (B:20:0x0099, B:21:0x009f, B:44:0x00d9, B:46:0x00de), top: B:8:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193 A[Catch: all -> 0x018f, TRY_LEAVE, TryCatch #6 {all -> 0x018f, blocks: (B:89:0x018b, B:81:0x0193), top: B:88:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ironsource.C5288s5 m23215a(java.lang.String r8, int r9, int r10, int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.CallableC5213o6.m23215a(java.lang.String, int, int, int, boolean):com.ironsource.s5");
    }
}
