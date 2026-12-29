package p000;

import com.facebook.common.file.FileUtils$CreateDirectoryException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* renamed from: RN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1160RN implements InterfaceC8573zU {

    /* renamed from: f */
    public static final long f13067f = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: g */
    public static final /* synthetic */ int f13068g = 0;

    /* renamed from: a */
    public final File f13069a;

    /* renamed from: b */
    public final boolean f13070b;

    /* renamed from: c */
    public final File f13071c;

    /* renamed from: d */
    public final U81 f13072d;

    /* renamed from: e */
    public final X81 f13073e;

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|2|3|(3:5|6|7)|11|(4:13|(1:15)|16|17)|19|20|16|17|(1:(1:10))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r4 = r2.f13072d;
        java.util.Objects.toString(r3);
        r4.getClass();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1160RN(java.io.File r3, int r4, p000.U81 r5) {
        /*
            r2 = this;
            r2.<init>()
            r2.f13069a = r3
            r0 = 0
            java.io.File r1 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Exception -> L1d
            if (r1 == 0) goto L20
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L1d
            java.lang.String r3 = r3.getCanonicalPath()     // Catch: java.io.IOException -> L19 java.lang.Exception -> L1d
            boolean r0 = r3.contains(r1)     // Catch: java.io.IOException -> L19 java.lang.Exception -> L1d
            goto L20
        L19:
            r5.getClass()     // Catch: java.lang.Exception -> L1d
            goto L20
        L1d:
            r5.getClass()
        L20:
            r2.f13070b = r0
            java.io.File r3 = new java.io.File
            java.io.File r0 = r2.f13069a
            java.lang.String r1 = "v2.ols100."
            java.lang.String r4 = p000.AbstractC9327Mm1.m4805l(r4, r1)
            r3.<init>(r0, r4)
            r2.f13071c = r3
            r2.f13072d = r5
            java.io.File r4 = r2.f13069a
            boolean r5 = r4.exists()
            if (r5 != 0) goto L3c
            goto L45
        L3c:
            boolean r5 = r3.exists()
            if (r5 != 0) goto L51
            p000.IK1.m3473V(r4)
        L45:
            p000.H02.m2907F(r3)     // Catch: com.facebook.common.file.FileUtils$CreateDirectoryException -> L49
            goto L51
        L49:
            U81 r4 = r2.f13072d
            java.util.Objects.toString(r3)
            r4.getClass()
        L51:
            X81 r3 = p000.X81.f17445k
            r2.f13073e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1160RN.<init>(java.io.File, int, U81):void");
    }

    /* renamed from: h */
    public static C11197gz2 m6354h(C1160RN c1160rn, File file) {
        C11197gz2 c11197gz2;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf > 0) {
            String substring = name.substring(lastIndexOf);
            String str = ".cnt".equals(substring) ? ".cnt" : ".tmp".equals(substring) ? ".tmp" : null;
            if (str != null) {
                String substring2 = name.substring(0, lastIndexOf);
                if (str.equals(".tmp")) {
                    int lastIndexOf2 = substring2.lastIndexOf(46);
                    if (lastIndexOf2 > 0) {
                        substring2 = substring2.substring(0, lastIndexOf2);
                    }
                }
                c11197gz2 = new C11197gz2(10, str, substring2);
                if (c11197gz2 != null && new File(c1160rn.m6363j((String) c11197gz2.f45980c)).equals(file.getParentFile())) {
                    return c11197gz2;
                }
                return null;
            }
        }
        c11197gz2 = null;
        if (c11197gz2 != null) {
            return c11197gz2;
        }
        return null;
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: a */
    public final void mo6355a() {
        IK1.m3501z0(this.f13069a, new C0990Op(this, 2));
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: b */
    public final C0495HS mo6356b(Object obj, String str) {
        File file = new File(m6363j(str));
        boolean exists = file.exists();
        U81 u81 = this.f13072d;
        if (!exists) {
            try {
                H02.m2907F(file);
            } catch (FileUtils$CreateDirectoryException e) {
                u81.getClass();
                throw e;
            }
        }
        try {
            File createTempFile = File.createTempFile(str.concat("."), ".tmp", file);
            C0495HS c0495hs = new C0495HS();
            c0495hs.f5795c = this;
            c0495hs.f5793a = str;
            c0495hs.f5794b = createTempFile;
            return c0495hs;
        } catch (IOException e2) {
            u81.getClass();
            throw e2;
        }
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: c */
    public final P60 mo6357c(String str, C13231tU1 c13231tU1) {
        File m6362i = m6362i(str);
        if (!m6362i.exists()) {
            return null;
        }
        this.f13073e.getClass();
        m6362i.setLastModified(System.currentTimeMillis());
        return new P60(m6362i);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: d */
    public final boolean mo6358d(String str, C13231tU1 c13231tU1) {
        return m6362i(str).exists();
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: e */
    public final long mo6359e(C1025PN c1025pn) {
        File file = c1025pn.f11529b.f11344a;
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: f */
    public final Collection mo6360f() {
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        c9568Qz0.f12838b = this;
        c9568Qz0.f12837a = new ArrayList();
        IK1.m3501z0(this.f13071c, c9568Qz0);
        return Collections.unmodifiableList((ArrayList) c9568Qz0.f12837a);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: g */
    public final void mo6361g() {
        File[] listFiles = this.f13069a.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                IK1.m3473V(file);
            }
        }
    }

    /* renamed from: i */
    public final File m6362i(String str) {
        return new File(GD0.m2530l(File.separator, str, AbstractC8323vk.m35205p(m6363j(str)), ".cnt"));
    }

    @Override // p000.InterfaceC8573zU
    public final boolean isExternal() {
        return this.f13070b;
    }

    /* renamed from: j */
    public final String m6363j(String str) {
        String valueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13071c);
        return AbstractC0804Lz.m4595l(File.separator, valueOf, sb);
    }

    @Override // p000.InterfaceC8573zU
    public final long remove(String str) {
        File m6362i = m6362i(str);
        if (!m6362i.exists()) {
            return 0L;
        }
        long length = m6362i.length();
        if (m6362i.delete()) {
            return length;
        }
        return -1L;
    }
}
