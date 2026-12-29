package com.facebook.soloader;

import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import p000.C10068a40;
import p000.C10403c70;
import p000.Gj2;

/* renamed from: com.facebook.soloader.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2947b extends AbstractC2950e {

    /* renamed from: a */
    public final C10068a40[] f26880a;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r11 + com.ironsource.C5126m4.j.f36039e);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2947b(p000.C10231b40 r18, p000.C10231b40 r19) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.C2947b.<init>(b40, b40):void");
    }

    @Override // com.facebook.soloader.AbstractC2950e
    /* renamed from: e */
    public final Gj2[] mo3885e() {
        return this.f26880a;
    }

    @Override // com.facebook.soloader.AbstractC2950e
    /* renamed from: g */
    public final void mo3886g(File file) {
        byte[] bArr = new byte[32768];
        for (C10068a40 c10068a40 : this.f26880a) {
            File file2 = c10068a40.f19799c;
            FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file2), file2);
            try {
                C10403c70 c10403c70 = new C10403c70(c10068a40, m31037g);
                m31037g = null;
                try {
                    AbstractC2950e.m16290c(c10403c70, bArr, file);
                    c10403c70.close();
                } finally {
                }
            } catch (Throwable th) {
                if (m31037g != null) {
                    m31037g.close();
                }
                throw th;
            }
        }
    }
}
