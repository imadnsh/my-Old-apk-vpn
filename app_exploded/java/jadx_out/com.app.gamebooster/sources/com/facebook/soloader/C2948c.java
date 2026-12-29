package com.facebook.soloader;

import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p000.C10403c70;
import p000.C11865l50;
import p000.C12028m50;
import p000.Gj2;

/* renamed from: com.facebook.soloader.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2948c extends AbstractC2950e {

    /* renamed from: a */
    public C11865l50[] f26881a;

    /* renamed from: b */
    public final ZipFile f26882b;

    /* renamed from: c */
    public final C12028m50 f26883c;

    /* renamed from: d */
    public final /* synthetic */ C12028m50 f26884d;

    public C2948c(C12028m50 c12028m50, C12028m50 c12028m502) {
        this.f26884d = c12028m50;
        this.f26882b = new ZipFile(c12028m50.f52121e);
        this.f26883c = c12028m502;
    }

    @Override // com.facebook.soloader.AbstractC2950e, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26882b.close();
    }

    @Override // com.facebook.soloader.AbstractC2950e
    /* renamed from: e */
    public final Gj2[] mo3885e() {
        C11865l50[] c11865l50Arr = this.f26881a;
        if (c11865l50Arr != null) {
            return c11865l50Arr;
        }
        C11865l50[] m16287h = m16287h();
        this.f26881a = m16287h;
        return m16287h;
    }

    @Override // com.facebook.soloader.AbstractC2950e
    /* renamed from: g */
    public final void mo3886g(File file) {
        C11865l50[] c11865l50Arr = this.f26881a;
        if (c11865l50Arr == null) {
            c11865l50Arr = m16287h();
            this.f26881a = c11865l50Arr;
        }
        byte[] bArr = new byte[32768];
        for (C11865l50 c11865l50 : c11865l50Arr) {
            InputStream inputStream = this.f26882b.getInputStream(c11865l50.f51357c);
            try {
                C10403c70 c10403c70 = new C10403c70(c11865l50, inputStream);
                inputStream = null;
                try {
                    AbstractC2950e.m16290c(c10403c70, bArr, file);
                    c10403c70.close();
                } finally {
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        }
    }

    /* renamed from: h */
    public final C11865l50[] m16287h() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap hashMap = new HashMap();
        Pattern compile = Pattern.compile(this.f26884d.f52122f);
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        Enumeration<? extends ZipEntry> entries = this.f26882b.entries();
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            Matcher matcher = compile.matcher(nextElement.getName());
            if (matcher.matches()) {
                int groupCount = matcher.groupCount();
                String group = matcher.group(groupCount - 1);
                String group2 = matcher.group(groupCount);
                int i = 0;
                while (true) {
                    if (i >= supportedAbis.length) {
                        i = -1;
                        break;
                    }
                    String str = supportedAbis[i];
                    if (str != null && group.equals(str)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    linkedHashSet.add(group);
                    C11865l50 c11865l50 = (C11865l50) hashMap.get(group2);
                    if (c11865l50 == null || i < c11865l50.f51358d) {
                        hashMap.put(group2, new C11865l50(group2, nextElement, i));
                    }
                }
            }
        }
        this.f26883c.getClass();
        C11865l50[] c11865l50Arr = (C11865l50[]) hashMap.values().toArray(new C11865l50[hashMap.size()]);
        Arrays.sort(c11865l50Arr);
        return c11865l50Arr;
    }
}
