package com.safedk.android.p017a;

import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: com.safedk.android.a.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5513f {

    /* renamed from: a */
    private static final String f38585a = C5513f.class.getSimpleName();

    /* renamed from: b */
    private HttpURLConnection f38586b;

    public C5513f(URLConnection uRLConnection) {
        this.f38586b = (HttpURLConnection) uRLConnection;
    }

    /* renamed from: a */
    public void m25174a(boolean z) {
        this.f38586b.setUseCaches(z);
    }

    /* renamed from: a */
    public void m25172a(String str) throws ProtocolException {
        this.f38586b.setRequestMethod(str);
    }

    /* renamed from: a */
    public void m25173a(String str, String str2) {
        this.f38586b.setRequestProperty(str, str2);
    }

    /* renamed from: b */
    public void m25178b(boolean z) {
        this.f38586b.setDoOutput(z);
    }

    /* renamed from: a */
    public OutputStream m25170a() throws IOException {
        return this.f38586b.getOutputStream();
    }

    /* renamed from: c */
    public void m25180c(boolean z) {
        this.f38586b.setInstanceFollowRedirects(z);
    }

    /* renamed from: b */
    public int m25175b() throws IOException {
        return this.f38586b.getResponseCode();
    }

    /* renamed from: c */
    public URL m25179c() {
        return this.f38586b.getURL();
    }

    /* renamed from: a */
    public void m25171a(int i) {
        this.f38586b.setConnectTimeout(i);
    }

    /* renamed from: d */
    public void m25181d() {
        this.f38586b.disconnect();
    }

    /* renamed from: e */
    public InputStream m25183e() throws IOException {
        return this.f38586b.getInputStream();
    }

    /* renamed from: f */
    public void m25184f() throws IOException {
        if (SafeDK.getInstance().m25147t()) {
            Logger.m26790e(f38585a, "SafeDK network activity in offline mode ");
            Logger.printStackTrace();
        }
        this.f38586b.connect();
    }

    /* renamed from: b */
    public String m25176b(String str) {
        return this.f38586b.getHeaderField(str);
    }

    /* renamed from: g */
    public InputStream m25185g() {
        return this.f38586b.getErrorStream();
    }

    /* renamed from: d */
    public void m25182d(boolean z) {
        this.f38586b.setDoInput(z);
    }

    /* renamed from: b */
    public void m25177b(int i) {
        this.f38586b.setReadTimeout(i);
    }
}
