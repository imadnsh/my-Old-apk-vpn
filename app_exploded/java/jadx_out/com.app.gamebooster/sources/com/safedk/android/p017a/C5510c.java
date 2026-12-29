package com.safedk.android.p017a;

import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.p017a.AbstractC5514g;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.safedk.android.a.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5510c extends AbstractC5514g {

    /* renamed from: a */
    FileUploadManager.C5552b f38574a;

    /* renamed from: b */
    String f38575b;

    /* renamed from: c */
    String f38576c;

    public C5510c(String str, int i, FileUploadManager.C5552b c5552b, String str2) {
        super(null, str, i);
        this.f38575b = null;
        this.f38576c = "GcsUploadFile";
        this.f38574a = c5552b;
        this.f38575b = str2;
        Logger.m26788d(this.f38576c, "GcsUploadFile object created for File upload, hash=", str, ", params =", c5552b.toString());
    }

    public C5510c(String str, String str2, int i, FileUploadManager.C5552b c5552b) {
        super(str, str2, i);
        this.f38575b = null;
        this.f38576c = "GcsUploadFile";
        this.f38574a = c5552b;
        Logger.m26788d(this.f38576c, "GcsUploadFile object created, File path=", str, ", hash=", str2, ", params =", c5552b.toString());
    }

    @Override // com.safedk.android.p017a.AbstractC5514g
    /* renamed from: a */
    public AbstractC5514g.a mo25153a() throws IOException {
        if (this.f38593j == null) {
            Logger.m26788d(this.f38576c, "File to upload is null");
            return null;
        }
        File file = new File(this.f38593j);
        if (!file.exists()) {
            Logger.m26788d(this.f38576c, "File to upload not found ", this.f38593j);
            return null;
        }
        String m25519d = this.f38574a.m25519d();
        Logger.m26788d(this.f38576c, "About to upload File to ", m25519d, ", prefix=", this.f38574a.m25516a(), ", File path: ", this.f38593j);
        Bundle m25518c = this.f38574a.m25518c();
        Logger.printFullVerboseLog(this.f38576c, "Uploading File with headers: ", m25518c);
        HashMap hashMap = new HashMap();
        for (String str : m25518c.keySet()) {
            Logger.m26788d(this.f38576c, "adding field key: ", str, " with value: ", m25518c.getString(str));
            hashMap.put(str, m25518c.getString(str));
        }
        C5511d c5511d = new C5511d(AbstractC5514g.f38588f, m25519d, Constants.ENCODING, this.f38592i, hashMap);
        c5511d.m25163a("file", file, false);
        c5511d.m25161a();
        String str2 = this.f38574a.m25516a() + this.f38574a.m25517b();
        Logger.m26788d(this.f38576c, "File uploaded successfully to GCS");
        return new AbstractC5514g.a(str2, c5511d.m25165b(), this.f38594k);
    }

    /* renamed from: b */
    public AbstractC5514g.a m25160b() throws IOException {
        String m25519d = this.f38574a.m25519d();
        Logger.m26788d(this.f38576c, "About to upload File to ", m25519d, ", prefix=", this.f38574a.m25516a());
        Bundle m25518c = this.f38574a.m25518c();
        Logger.printFullVerboseLog(this.f38576c, "Uploading File with headers: ", m25518c);
        HashMap hashMap = new HashMap();
        for (String str : m25518c.keySet()) {
            Logger.m26788d(this.f38576c, "adding field key: ", str, " with value: ", m25518c.getString(str));
            hashMap.put(str, m25518c.getString(str));
        }
        C5511d c5511d = new C5511d(AbstractC5514g.f38588f, m25519d, Constants.ENCODING, this.f38592i, hashMap);
        m25159a(c5511d);
        c5511d.m25161a();
        Logger.m26788d(this.f38576c, "File uploaded successfully to GCS");
        return new AbstractC5514g.a(m25519d, c5511d.m25165b(), this.f38594k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m25159a(C5511d c5511d) throws IOException {
        File file;
        File file2 = null;
        File file3 = null;
        try {
            try {
                file = File.createTempFile("file", ".gz");
            } catch (Throwable th) {
                th = th;
                file = file2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            Logger.m26788d(this.f38576c, "created temp file in: ", file.getAbsolutePath());
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(this.f38575b.getBytes(Constants.ENCODING));
            c5511d.m25162a(file);
            file2 = fileOutputStream;
            if (file != null) {
                file2 = fileOutputStream;
                if (file.exists()) {
                    file.delete();
                    file2 = fileOutputStream;
                }
            }
        } catch (IOException e2) {
            e = e2;
            file3 = file;
            Logger.m26788d(this.f38576c, "Error adding gzip file: ", e);
            file2 = file3;
            if (file3 != null) {
                boolean exists = file3.exists();
                file2 = file3;
                if (exists) {
                    file3.delete();
                    file2 = file3;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (file != null && file.exists()) {
                file.delete();
            }
            throw th;
        }
    }
}
