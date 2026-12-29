package p000;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import io.sentry.C6864U2;
import io.sentry.C6889a3;
import io.sentry.C7125c;
import io.sentry.C7226j3;
import io.sentry.EnumC7361t2;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: yQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8500yQ implements InterfaceC10519cr0 {

    /* renamed from: g */
    public static C8500yQ f61101g;

    /* renamed from: a */
    public final /* synthetic */ int f61102a;

    /* renamed from: b */
    public Object f61103b;

    /* renamed from: c */
    public Object f61104c;

    /* renamed from: d */
    public Object f61105d;

    /* renamed from: e */
    public Object f61106e;

    /* renamed from: f */
    public Object f61107f;

    public /* synthetic */ C8500yQ(int i, boolean z) {
        this.f61102a = i;
    }

    /* renamed from: f */
    public static C8500yQ m36082f(C6889a3 c6889a3, C7125c c7125c, C6864U2 c6864u2) {
        if (c6864u2 != null) {
            String effectiveOrgId = c6864u2.getEffectiveOrgId();
            String m30960b = c7125c.m30960b("sentry-org_id");
            String trim = (m30960b == null || m30960b.trim().isEmpty()) ? null : m30960b.trim();
            if ((effectiveOrgId != null && trim != null && !effectiveOrgId.equals(trim)) || (c6864u2.isStrictTraceContinuation() && ((effectiveOrgId != null || trim != null) && (effectiveOrgId == null || !effectiveOrgId.equals(trim))))) {
                c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not continuing trace due to strict org ID validation failure.", new Object[0]);
                return new C8500yQ(6);
            }
        }
        return new C8500yQ(c6889a3.f47632a, new C7226j3(), c6889a3.f47633b, c7125c, c6889a3.f47634c);
    }

    /* renamed from: a */
    public InterfaceC7855ou m36083a(AbstractC8121sl abstractC8121sl, InterfaceC13254te0 interfaceC13254te0) {
        int i;
        int i2;
        int i3;
        WE1 we1 = new WE1();
        we1.f16818a = -1;
        synchronized (this.f61103b) {
            Throwable th = (Throwable) this.f61104c;
            if (th != null) {
                abstractC8121sl.mo4828b(th);
                return C10381bz2.f22191c;
            }
            C6451dj c6451dj = (C6451dj) this.f61105d;
            do {
                i = c6451dj.get();
                i2 = i + 1;
            } while (!c6451dj.compareAndSet(i, i2));
            boolean z = (134217727 & i2) == 1;
            we1.f16818a = (i2 >>> 27) & 15;
            ((E31) this.f61106e).m1768a(abstractC8121sl);
            if (z && interfaceC13254te0 != null) {
                try {
                    interfaceC13254te0.invoke();
                } catch (Throwable th2) {
                    synchronized (this.f61103b) {
                        try {
                            if (((Throwable) this.f61104c) == null) {
                                this.f61104c = th2;
                                E31 e31 = (E31) this.f61106e;
                                Object[] objArr = e31.f3111a;
                                int i4 = e31.f3112b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    ((AbstractC8121sl) objArr[i5]).mo4828b(th2);
                                }
                                ((E31) this.f61106e).m1771d();
                                C6451dj c6451dj2 = (C6451dj) this.f61105d;
                                do {
                                    i3 = c6451dj2.get();
                                } while (!c6451dj2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new C9076Hw0(new C8058rl(abstractC8121sl, this, we1, 0));
        }
    }

    /* renamed from: b */
    public void m36084b(InterfaceC8436xQ interfaceC8436xQ) {
        synchronized (this.f61103b) {
            ((ArrayList) this.f61105d).remove(interfaceC8436xQ);
        }
    }

    /* renamed from: c */
    public C0091BN m36085c(F00 f00, C10192ar0 c10192ar0) {
        C0025AN mo3177a = ((InterfaceC12304no1) this.f61106e).mo3177a(f00, c10192ar0.f21546a);
        try {
            mo3177a.getClass();
            C13296ts0 c13296ts0 = C13296ts0.f58034d;
            f00.m2053H();
            int i = f00.f3895c;
            f00.m2053H();
            int i2 = f00.f3896d;
            int i3 = C0091BN.f1010i;
            C0091BN c0091bn = new C0091BN(mo3177a, c13296ts0, i, i2);
            Boolean bool = Boolean.FALSE;
            if (AbstractC6779im.f47302c.contains("is_rounded")) {
                c0091bn.f47303a.put("is_rounded", bool);
            }
            mo3177a.close();
            return c0091bn;
        } catch (Throwable th) {
            C0025AN.m164h(mo3177a);
            throw th;
        }
    }

    @Override // p000.InterfaceC10519cr0
    /* renamed from: d */
    public InterfaceC1458Vy mo3201d(F00 f00, int i, InterfaceC9345Mv1 interfaceC9345Mv1, C10192ar0 c10192ar0) {
        InputStream m2056i;
        c10192ar0.getClass();
        f00.m2053H();
        C10845er0 c10845er0 = f00.f3894b;
        if ((c10845er0 == null || c10845er0 == C10845er0.f44427c) && (m2056i = f00.m2056i()) != null) {
            Object obj = C11008fr0.f45237d;
            try {
                f00.f3894b = AbstractC1609YI.m8532n(m2056i);
            } catch (IOException e) {
                AbstractC1676ZI.m8914N(e);
                throw null;
            }
        }
        return ((Q71) this.f61107f).mo3201d(f00, i, interfaceC9345Mv1, c10192ar0);
    }

    /* renamed from: e */
    public void m36086e(Function1 function1) {
        int i;
        synchronized (this.f61103b) {
            try {
                E31 e31 = (E31) this.f61106e;
                this.f61106e = (E31) this.f61107f;
                this.f61107f = e31;
                C6451dj c6451dj = (C6451dj) this.f61105d;
                do {
                    i = c6451dj.get();
                } while (!c6451dj.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = e31.f3112b;
                for (int i3 = 0; i3 < i2; i3++) {
                    function1.invoke(e31.m1773f(i3));
                }
                e31.m1771d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public boolean m36087g(Uri uri) {
        if (uri.getScheme() == null || !uri.getScheme().equals("data")) {
            return false;
        }
        String substring = uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";"));
        String str = (String) this.f61104c;
        if (str == null) {
            this.f61104c = substring;
            return true;
        }
        if (!str.equalsIgnoreCase(substring) && ((String) this.f61104c).split("/")[0].equalsIgnoreCase(substring.split("/")[0])) {
            this.f61104c = ((String) this.f61104c).split("/")[0].concat("/*");
            return true;
        }
        if (((String) this.f61104c).equalsIgnoreCase(substring)) {
            return true;
        }
        this.f61104c = "*/*";
        return true;
    }

    /* renamed from: h */
    public boolean m36088h(Uri uri) {
        if ((uri.getScheme() == null || !uri.getScheme().equals("content")) && !"file".equals(uri.getScheme())) {
            return false;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null;
        if (mimeTypeFromExtension == null) {
            String fileExtensionFromUrl2 = MimeTypeMap.getFileExtensionFromUrl(AbstractC9511Px1.m5786c((ReactApplicationContext) this.f61103b, uri, (Boolean) this.f61107f));
            mimeTypeFromExtension = fileExtensionFromUrl2 != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl2) : null;
        }
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "*/*";
        }
        String str = (String) this.f61104c;
        if (str == null) {
            this.f61104c = mimeTypeFromExtension;
            return true;
        }
        if (!str.equalsIgnoreCase(mimeTypeFromExtension) && ((String) this.f61104c).split("/")[0].equalsIgnoreCase(mimeTypeFromExtension.split("/")[0])) {
            this.f61104c = ((String) this.f61104c).split("/")[0].concat("/*");
            return true;
        }
        if (((String) this.f61104c).equalsIgnoreCase(mimeTypeFromExtension)) {
            return true;
        }
        this.f61104c = "*/*";
        return true;
    }

    public String toString() {
        switch (this.f61102a) {
            case 3:
                StringBuilder sb = new StringBuilder("KmVersionRequirement(kind=");
                EnumC10105aI0 enumC10105aI0 = (EnumC10105aI0) this.f61103b;
                if (enumC10105aI0 == null) {
                    AbstractC10379bz0.m10851d0("kind");
                    throw null;
                }
                sb.append(enumC10105aI0);
                sb.append(", level=");
                ZH0 zh0 = (ZH0) this.f61104c;
                if (zh0 == null) {
                    AbstractC10379bz0.m10851d0("level");
                    throw null;
                }
                sb.append(zh0);
                sb.append(", version=");
                YH0 yh0 = (YH0) this.f61107f;
                if (yh0 == null) {
                    AbstractC10379bz0.m10851d0("version");
                    throw null;
                }
                sb.append(yh0);
                sb.append(", errorCode=");
                sb.append((Integer) this.f61105d);
                sb.append(", message=");
                return GD0.m2531m(sb, (String) this.f61106e, ')');
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8500yQ(int i) {
        this(new C7307w(), new C7226j3(), null, null, null);
        this.f61102a = i;
        switch (i) {
            case 1:
                this.f61103b = new Object();
                this.f61105d = new C6451dj(0);
                this.f61106e = new E31();
                this.f61107f = new E31();
                break;
            case 6:
                break;
            default:
                this.f61103b = new Object();
                this.f61107f = new RunnableC1464W3(this, 10);
                this.f61105d = new ArrayList();
                this.f61106e = new ArrayList();
                this.f61104c = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public C8500yQ(ReadableArray readableArray, ArrayList arrayList, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f61102a = 5;
        this.f61105d = new ArrayList();
        for (int i = 0; i < readableArray.size(); i++) {
            String string = readableArray.getString(i);
            if (string != null) {
                ((ArrayList) this.f61105d).add(Uri.parse(string));
            }
        }
        this.f61106e = arrayList;
        this.f61107f = bool;
        this.f61103b = reactApplicationContext;
    }

    public C8500yQ(C7307w c7307w, C7226j3 c7226j3, C7226j3 c7226j32, C7125c c7125c, Boolean bool) {
        this.f61102a = 6;
        this.f61103b = c7307w;
        this.f61104c = c7226j3;
        this.f61105d = c7226j32;
        this.f61107f = AbstractC7386b.m31267h(c7125c, bool, null, null);
        this.f61106e = bool;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8500yQ(C8500yQ c8500yQ) {
        this((C7307w) c8500yQ.f61103b, (C7226j3) c8500yQ.f61104c, (C7226j3) c8500yQ.f61105d, (C7125c) c8500yQ.f61107f, (Boolean) c8500yQ.f61106e);
        this.f61102a = 6;
    }

    public C8500yQ(Ow2 ow2, C7647m c7647m, HU1 hu1, InterfaceC12304no1 interfaceC12304no1) {
        this.f61102a = 2;
        this.f61107f = new Q71(this);
        this.f61103b = ow2;
        this.f61104c = c7647m;
        this.f61105d = hu1;
        this.f61106e = interfaceC12304no1;
    }
}
