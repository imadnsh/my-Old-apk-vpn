package p000;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: OZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0972OZ {

    /* renamed from: j */
    public static final Object f10954j = new Object();

    /* renamed from: k */
    public static volatile C0972OZ f10955k;

    /* renamed from: a */
    public final ReentrantReadWriteLock f10956a;

    /* renamed from: b */
    public final C6646gi f10957b;

    /* renamed from: c */
    public volatile int f10958c;

    /* renamed from: d */
    public final Handler f10959d;

    /* renamed from: e */
    public final C0711KZ f10960e;

    /* renamed from: f */
    public final InterfaceC0907NZ f10961f;

    /* renamed from: g */
    public final W81 f10962g;

    /* renamed from: h */
    public final int f10963h;

    /* renamed from: i */
    public final C7802oO f10964i;

    public C0972OZ(C9789Vb0 c9789Vb0) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f10956a = reentrantReadWriteLock;
        this.f10958c = 3;
        InterfaceC0907NZ interfaceC0907NZ = (InterfaceC0907NZ) c9789Vb0.f57988b;
        this.f10961f = interfaceC0907NZ;
        int i = c9789Vb0.f57987a;
        this.f10963h = i;
        this.f10964i = (C7802oO) c9789Vb0.f57989c;
        this.f10959d = new Handler(Looper.getMainLooper());
        this.f10957b = new C6646gi(0);
        this.f10962g = new W81(20);
        C0711KZ c0711kz = new C0711KZ(this);
        this.f10960e = c0711kz;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.f10958c = 0;
            } catch (Throwable th) {
                this.f10956a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m5264c() == 0) {
            try {
                interfaceC0907NZ.mo2046a(new C0629JZ(c0711kz));
            } catch (Throwable th2) {
                m5266f(th2);
            }
        }
    }

    /* renamed from: a */
    public static C0972OZ m5261a() {
        C0972OZ c0972oz;
        synchronized (f10954j) {
            try {
                c0972oz = f10955k;
                if (!(c0972oz != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c0972oz;
    }

    /* renamed from: d */
    public static boolean m5262d() {
        return f10955k != null;
    }

    /* renamed from: b */
    public final int m5263b(int i, CharSequence charSequence) {
        if (!(m5264c() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        AbstractC12776qh2.m33656q(charSequence, "charSequence cannot be null");
        C7473jU c7473jU = this.f10960e.f8043b;
        c7473jU.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            C11469ih2[] c11469ih2Arr = (C11469ih2[]) spanned.getSpans(i, i + 1, C11469ih2.class);
            if (c11469ih2Arr.length > 0) {
                return spanned.getSpanStart(c11469ih2Arr[0]);
            }
        }
        return ((C10056a00) c7473jU.m31536u(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new C10056a00(i))).f19750b;
    }

    /* renamed from: c */
    public final int m5264c() {
        this.f10956a.readLock().lock();
        try {
            return this.f10958c;
        } finally {
            this.f10956a.readLock().unlock();
        }
    }

    /* renamed from: e */
    public final void m5265e() {
        if (!(this.f10963h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (m5264c() == 1) {
            return;
        }
        this.f10956a.writeLock().lock();
        try {
            if (this.f10958c == 0) {
                return;
            }
            this.f10958c = 0;
            this.f10956a.writeLock().unlock();
            C0711KZ c0711kz = this.f10960e;
            C0972OZ c0972oz = c0711kz.f8042a;
            try {
                c0972oz.f10961f.mo2046a(new C0629JZ(c0711kz));
            } catch (Throwable th) {
                c0972oz.m5266f(th);
            }
        } finally {
            this.f10956a.writeLock().unlock();
        }
    }

    /* renamed from: f */
    public final void m5266f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f10956a.writeLock().lock();
        try {
            this.f10958c = 2;
            arrayList.addAll(this.f10957b);
            this.f10957b.clear();
            this.f10956a.writeLock().unlock();
            this.f10959d.post(new RunnableC8598zt(arrayList, this.f10958c, th));
        } catch (Throwable th2) {
            this.f10956a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:30:0x0060, B:33:0x0065, B:35:0x0069, B:37:0x0076, B:39:0x0095, B:41:0x009f, B:43:0x00a2, B:45:0x00a5, B:47:0x00b5, B:48:0x00b8), top: B:29:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence m5267g(int r12, int r13, int r14, java.lang.CharSequence r15) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0972OZ.m5267g(int, int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    /* renamed from: h */
    public final void m5268h(AbstractC0842MZ abstractC0842MZ) {
        AbstractC12776qh2.m33656q(abstractC0842MZ, "initCallback cannot be null");
        this.f10956a.writeLock().lock();
        try {
            if (this.f10958c != 1 && this.f10958c != 2) {
                this.f10957b.add(abstractC0842MZ);
                this.f10956a.writeLock().unlock();
            }
            this.f10959d.post(new RunnableC8598zt(Arrays.asList(abstractC0842MZ), this.f10958c, (Throwable) null));
            this.f10956a.writeLock().unlock();
        } catch (Throwable th) {
            this.f10956a.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: i */
    public final void m5269i(EditorInfo editorInfo) {
        if (m5264c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C0711KZ c0711kz = this.f10960e;
        c0711kz.getClass();
        Bundle bundle = editorInfo.extras;
        C11525j01 c11525j01 = (C11525j01) c0711kz.f8044c.f15038b;
        int m2293a = c11525j01.m2293a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", m2293a != 0 ? ((ByteBuffer) c11525j01.f4284d).getInt(m2293a + c11525j01.f4281a) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
