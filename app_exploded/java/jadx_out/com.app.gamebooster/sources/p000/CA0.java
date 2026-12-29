package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.webkit.WebView;
import androidx.javascriptengine.SandboxUnsupportedException;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CA0 implements AutoCloseable {

    /* renamed from: j */
    public static final AtomicBoolean f1676j = new AtomicBoolean(true);

    /* renamed from: a */
    public final Object f1677a = new Object();

    /* renamed from: b */
    public final C13316ty2 f1678b;

    /* renamed from: c */
    public final InterfaceC9920Xm0 f1679c;

    /* renamed from: d */
    public final AtomicReference f1680d;

    /* renamed from: e */
    public final Context f1681e;

    /* renamed from: f */
    public Set f1682f;

    /* renamed from: g */
    public int f1683g;

    /* renamed from: h */
    public final ExecutorService f1684h;

    /* renamed from: i */
    public final HashSet f1685i;

    public CA0(Context context, BA0 ba0, InterfaceC9920Xm0 interfaceC9920Xm0) {
        C13316ty2 c13316ty2 = Build.VERSION.SDK_INT >= 30 ? new C13316ty2(new C1135Qy()) : new C13316ty2(new W81(15));
        this.f1678b = c13316ty2;
        this.f1684h = Executors.newCachedThreadPool(new AA0(this));
        this.f1681e = context;
        this.f1680d = new AtomicReference(ba0);
        this.f1679c = interfaceC9920Xm0;
        C9812Vm0 c9812Vm0 = (C9812Vm0) interfaceC9920Xm0;
        c9812Vm0.getClass();
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC9920Xm0.f17987d9);
            c9812Vm0.f16471a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            ArrayList<String> createStringArrayList = obtain2.createStringArrayList();
            obtain2.recycle();
            obtain.recycle();
            HashSet hashSet = new HashSet();
            if (createStringArrayList.contains("ISOLATE_TERMINATION")) {
                hashSet.add("JS_FEATURE_ISOLATE_TERMINATION");
            }
            if (createStringArrayList.contains("WASM_FROM_ARRAY_BUFFER")) {
                hashSet.add("JS_FEATURE_PROMISE_RETURN");
                hashSet.add("JS_FEATURE_PROVIDE_CONSUME_ARRAY_BUFFER");
                hashSet.add("JS_FEATURE_WASM_COMPILATION");
            }
            if (createStringArrayList.contains("ISOLATE_MAX_HEAP_SIZE_LIMIT")) {
                hashSet.add("JS_FEATURE_ISOLATE_MAX_HEAP_SIZE");
            }
            if (createStringArrayList.contains("EVALUATE_WITHOUT_TRANSACTION_LIMIT")) {
                hashSet.add("JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT");
            }
            if (createStringArrayList.contains("CONSOLE_MESSAGING")) {
                hashSet.add("JS_FEATURE_CONSOLE_MESSAGING");
            }
            if (createStringArrayList.contains("ISOLATE_CLIENT")) {
                hashSet.add("JS_FEATURE_ISOLATE_CLIENT");
            }
            if (createStringArrayList.contains("EVALUATE_FROM_FD")) {
                hashSet.add("JS_FEATURE_EVALUATE_FROM_FD");
            }
            this.f1685i = hashSet;
            this.f1682f = new HashSet();
            this.f1683g = 1;
            ((InterfaceC1199Ry) c13316ty2.f58126a).mo6123a();
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    public static C8533yt m1115c(Context context) {
        PackageInfo currentWebViewPackage;
        Objects.requireNonNull(context);
        PackageInfo currentWebViewPackage2 = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage2 != null && (currentWebViewPackage = WebView.getCurrentWebViewPackage()) != null) {
            long m32170f = Build.VERSION.SDK_INT >= 28 ? AbstractC7595lF.m32170f(currentWebViewPackage) : currentWebViewPackage.versionCode;
            if (m32170f >= 497600000 || (495102400 <= m32170f && m32170f < 495200000)) {
                ComponentName componentName = new ComponentName(currentWebViewPackage2.packageName, "org.chromium.android_webview.js_sandbox.service.JsSandboxService0");
                Intent intent = new Intent();
                intent.setComponent(componentName);
                return AbstractC14007yB2.m36045v(new C8585zg(15, context, intent));
            }
        }
        throw new SandboxUnsupportedException("The system does not support JavaScriptSandbox");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Set set;
        synchronized (this.f1677a) {
            try {
                if (this.f1683g == 3) {
                    return;
                }
                BA0 ba0 = (BA0) this.f1680d.getAndSet(null);
                if (ba0 != null) {
                    this.f1681e.unbindService(ba0);
                }
                f1676j.set(true);
                this.f1683g = 3;
                synchronized (this.f1677a) {
                    set = this.f1682f;
                    this.f1682f = Collections.EMPTY_SET;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((C13676wA0) it.next()).m35330h(new C0383Fr(2, "sandbox closed"));
                }
                this.f1684h.shutdownNow();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040 A[Catch: all -> 0x0020, TryCatch #1 {all -> 0x0020, blocks: (B:4:0x000a, B:10:0x0018, B:11:0x001f, B:13:0x0022, B:14:0x0029, B:15:0x002a, B:16:0x0054, B:17:0x0059, B:20:0x0031, B:25:0x0039, B:27:0x0040, B:30:0x0049, B:29:0x0043, B:23:0x004b), top: B:3:0x000a, inners: #4, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0043 A[Catch: all -> 0x0020, TryCatch #1 {all -> 0x0020, blocks: (B:4:0x000a, B:10:0x0018, B:11:0x001f, B:13:0x0022, B:14:0x0029, B:15:0x002a, B:16:0x0054, B:17:0x0059, B:20:0x0031, B:25:0x0039, B:27:0x0040, B:30:0x0049, B:29:0x0043, B:23:0x004b), top: B:3:0x000a, inners: #4, #3 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C13676wA0 m1116e() {
        /*
            r3 = this;
            V81 r0 = new V81
            r1 = 26
            r0.<init>(r1)
            java.lang.Object r1 = r3.f1677a
            monitor-enter(r1)
            int r2 = r3.f1683g     // Catch: java.lang.Throwable -> L20
            int r2 = p000.AbstractC0804Lz.m4582A(r2)     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L31
            r0 = 1
            if (r2 == r0) goto L2a
            r0 = 2
            if (r2 == r0) goto L22
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "unreachable"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L20
        L20:
            r0 = move-exception
            goto L5b
        L22:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "Cannot create isolate in closed sandbox"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L20
        L2a:
            java.lang.String r0 = "sandbox was dead before call to createIsolate"
            wA0 r0 = p000.C13676wA0.m35328e(r3, r0)     // Catch: java.lang.Throwable -> L20
            goto L54
        L31:
            wA0 r0 = p000.C13676wA0.m35327c(r3, r0)     // Catch: java.lang.Throwable -> L20 java.lang.RuntimeException -> L36 android.os.RemoteException -> L38 android.os.DeadObjectException -> L4a
            goto L54
        L36:
            r0 = move-exception
            goto L39
        L38:
            r0 = move-exception
        L39:
            r3.m1118h(r0)     // Catch: java.lang.Throwable -> L20
            boolean r2 = r0 instanceof java.lang.RuntimeException     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L43
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L20
            goto L49
        L43:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L20
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L20
            r0 = r2
        L49:
            throw r0     // Catch: java.lang.Throwable -> L20
        L4a:
            r0 = move-exception
            r3.m1118h(r0)     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = "sandbox found dead during call to createIsolate"
            wA0 r0 = p000.C13676wA0.m35328e(r3, r0)     // Catch: java.lang.Throwable -> L20
        L54:
            java.util.Set r2 = r3.f1682f     // Catch: java.lang.Throwable -> L20
            r2.add(r0)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            return r0
        L5b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CA0.m1116e():wA0");
    }

    public final void finalize() {
        try {
            ((InterfaceC1199Ry) this.f1678b.f58126a).mo6124g();
            close();
        } finally {
            super.finalize();
        }
    }

    /* renamed from: g */
    public final InterfaceC9596Rm0 m1117g(V81 v81, BinderC13513vA0 binderC13513vA0) {
        synchronized (this.f1677a) {
            try {
                if (this.f1685i.contains("JS_FEATURE_ISOLATE_CLIENT")) {
                    return ((C9812Vm0) this.f1679c).m7744g(binderC13513vA0);
                }
                if (this.f1685i.contains("JS_FEATURE_ISOLATE_MAX_HEAP_SIZE")) {
                    return ((C9812Vm0) this.f1679c).m7745h();
                }
                return ((C9812Vm0) this.f1679c).m7743f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: h */
    public final void m1118h(Exception exc) {
        if (exc instanceof DeadObjectException) {
            AbstractC6925S.m30752i("JavaScriptSandbox", "Sandbox died before or during during remote call", exc);
        } else {
            AbstractC6925S.m30752i("JavaScriptSandbox", "Killing sandbox due to exception", exc);
        }
        BA0 ba0 = (BA0) this.f1680d.getAndSet(null);
        Context context = this.f1681e;
        if (ba0 != null) {
            context.unbindService(ba0);
        }
        AbstractC6490eM.m29045N(context).execute(new RunnableC1027PP(this, 21));
    }

    /* renamed from: i */
    public final void m1119i() {
        int i;
        C13676wA0[] c13676wA0Arr;
        synchronized (this.f1677a) {
            try {
                if (this.f1683g != 1) {
                    return;
                }
                this.f1683g = 2;
                BA0 ba0 = (BA0) this.f1680d.getAndSet(null);
                if (ba0 != null) {
                    this.f1681e.unbindService(ba0);
                }
                synchronized (this.f1677a) {
                    c13676wA0Arr = (C13676wA0[]) this.f1682f.toArray(new C13676wA0[0]);
                }
                for (C13676wA0 c13676wA0 : c13676wA0Arr) {
                    c13676wA0.m35331i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
