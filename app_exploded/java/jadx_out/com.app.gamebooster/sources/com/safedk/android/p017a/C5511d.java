package com.safedk.android.p017a;

import android.os.Build;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.safedk.android.a.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5511d {

    /* renamed from: a */
    private static final String f38577a = "MultipartUtility";

    /* renamed from: c */
    private static final String f38578c = "\r\n";

    /* renamed from: b */
    private final String f38579b;

    /* renamed from: d */
    private final C5513f f38580d;

    /* renamed from: e */
    private final String f38581e;

    /* renamed from: f */
    private final OutputStream f38582f;

    /* renamed from: g */
    private final PrintWriter f38583g;

    /* renamed from: h */
    private int f38584h = 0;

    public C5511d(String str, String str2, String str3, int i, Map<String, String> map) throws IOException {
        Logger.m26788d(f38577a, "ctor started, requestURL = ", str2);
        this.f38581e = str3;
        this.f38579b = "BOUNDARY-BOUNDARY" + System.currentTimeMillis() + "BOUNDARY";
        this.f38580d = new C5513f(new URL(str2).openConnection());
        this.f38580d.m25172a(str);
        this.f38580d.m25174a(false);
        this.f38580d.m25178b(true);
        this.f38580d.m25182d(true);
        this.f38580d.m25173a("Content-Type", "multipart/form-data; boundary=" + this.f38579b);
        this.f38580d.m25173a("User-Agent", "AppLovinQualityService/5.12.16 (Android " + Build.VERSION.RELEASE + ")");
        this.f38580d.m25173a("Accept-Encoding", "gzip,deflate");
        this.f38580d.m25173a("Connection", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f38580d.m25173a(entry.getKey(), entry.getValue());
        }
        this.f38580d.m25171a(i);
        this.f38580d.m25177b(i);
        this.f38582f = this.f38580d.m25170a();
        this.f38583g = new PrintWriter((Writer) new OutputStreamWriter(this.f38582f, str3), true);
    }

    /* renamed from: a */
    public void m25164a(String str, String str2) {
        this.f38583g.append((CharSequence) "--").append((CharSequence) this.f38579b).append((CharSequence) "\r\n");
        this.f38583g.append((CharSequence) "Content-Disposition: form-data; name=\"").append((CharSequence) str).append((CharSequence) "\"").append((CharSequence) "\r\n");
        this.f38583g.append((CharSequence) "Content-Type: text/plain; charset=").append((CharSequence) this.f38581e).append((CharSequence) "\r\n");
        this.f38583g.append((CharSequence) "\r\n");
        this.f38583g.append((CharSequence) str2).append((CharSequence) "\r\n");
        this.f38583g.flush();
    }

    /* renamed from: a */
    public void m25163a(String str, File file, boolean z) throws IOException {
        String name = file.getName();
        if (z) {
            this.f38583g.append((CharSequence) "--").append((CharSequence) this.f38579b).append((CharSequence) "\r\n");
            this.f38583g.append((CharSequence) "Content-Disposition: form-data; name=\"").append((CharSequence) str).append((CharSequence) "\"; filename=\"").append((CharSequence) name).append((CharSequence) "\"").append((CharSequence) "\r\n");
            this.f38583g.append((CharSequence) "Content-Type: application/octet-stream").append((CharSequence) "\r\n");
            this.f38583g.append((CharSequence) "\r\n");
        }
        this.f38583g.flush();
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[4096];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read != -1) {
                this.f38582f.write(bArr, 0, read);
            } else {
                this.f38582f.flush();
                fileInputStream.close();
                this.f38583g.append((CharSequence) "\r\n");
                this.f38583g.flush();
                return;
            }
        }
    }

    /* renamed from: a */
    public void m25162a(File file) throws IOException {
        this.f38583g.flush();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(this.f38582f);
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[4096];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read != -1) {
                gZIPOutputStream.write(bArr, 0, read);
            } else {
                gZIPOutputStream.finish();
                gZIPOutputStream.close();
                fileInputStream.close();
                this.f38583g.append((CharSequence) "\r\n");
                this.f38583g.flush();
                return;
            }
        }
    }

    /* renamed from: b */
    public void m25166b(String str, String str2) {
        this.f38583g.append((CharSequence) str).append((CharSequence) ": ").append((CharSequence) str2).append((CharSequence) "\r\n");
        this.f38583g.flush();
    }

    /* renamed from: a */
    public List<String> m25161a() throws IOException {
        Logger.m26788d(f38577a, "finish started");
        ArrayList arrayList = new ArrayList();
        this.f38583g.append((CharSequence) "\r\n").flush();
        this.f38583g.append((CharSequence) "--").append((CharSequence) this.f38579b).append((CharSequence) "--").append((CharSequence) "\r\n");
        this.f38583g.close();
        this.f38584h = this.f38580d.m25175b();
        Logger.m26788d(f38577a, "Response code = ", Integer.valueOf(this.f38584h));
        if (this.f38584h < 200 || this.f38584h >= 300) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f38580d.m25185g()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    Logger.m26790e(f38577a, "Error message: ", sb);
                    throw new IOException("Server returned non-OK status: " + this.f38584h);
                }
            }
        } else {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(this.f38580d.m25183e()));
            while (true) {
                String readLine2 = bufferedReader2.readLine();
                if (readLine2 != null) {
                    arrayList.add(readLine2);
                } else {
                    bufferedReader2.close();
                    this.f38580d.m25181d();
                    return arrayList;
                }
            }
        }
    }

    /* renamed from: b */
    public int m25165b() {
        return this.f38584h;
    }
}
