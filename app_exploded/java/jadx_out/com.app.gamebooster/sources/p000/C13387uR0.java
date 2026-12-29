package p000;

/* renamed from: uR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C13387uR0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final C14038yR0 f58440a;

    /* renamed from: b */
    public final InterfaceC13254te0 f58441b;

    /* renamed from: c */
    public volatile Object f58442c;

    public C13387uR0(C14038yR0 c14038yR0, InterfaceC13254te0 interfaceC13254te0) {
        if (c14038yR0 == null) {
            m34904a(0);
            throw null;
        }
        this.f58442c = EnumC13876xR0.f60372a;
        this.f58440a = c14038yR0;
        this.f58441b = interfaceC13254te0;
    }

    /* renamed from: a */
    public static /* synthetic */ void m34904a(int i) {
        String str = (i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i == 2 || i == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 2) {
            objArr[1] = "recursionDetected";
        } else if (i != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i != 2 && i != 3) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 2 && i != 3) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: b */
    public void mo33823b(Object obj) {
    }

    /* renamed from: c */
    public C0990Op mo33535c(boolean z) {
        C0990Op mo33226d = this.f58440a.mo33226d(null, "in a lazy value");
        if (mo33226d != null) {
            return mo33226d;
        }
        m34904a(2);
        throw null;
    }

    @Override // p000.InterfaceC13254te0
    public Object invoke() {
        Object invoke;
        EnumC13876xR0 enumC13876xR0 = EnumC13876xR0.f60374c;
        EnumC13876xR0 enumC13876xR02 = EnumC13876xR0.f60373b;
        Object obj = this.f58442c;
        if (!(obj instanceof EnumC13876xR0)) {
            AbstractC12586pY0.m33269L(obj);
            return obj;
        }
        this.f58440a.f61141a.lock();
        try {
            Object obj2 = this.f58442c;
            if (!(obj2 instanceof EnumC13876xR0)) {
                AbstractC12586pY0.m33269L(obj2);
                return obj2;
            }
            try {
                if (obj2 == enumC13876xR02) {
                    this.f58442c = enumC13876xR0;
                    C0990Op mo33535c = mo33535c(true);
                    if (!mo33535c.f11155b) {
                        invoke = mo33535c.f11156c;
                        return invoke;
                    }
                }
                if (obj2 == enumC13876xR0) {
                    C0990Op mo33535c2 = mo33535c(false);
                    if (!mo33535c2.f11155b) {
                        invoke = mo33535c2.f11156c;
                        return invoke;
                    }
                }
                invoke = this.f58441b.invoke();
                mo33823b(invoke);
                this.f58442c = invoke;
                return invoke;
            } catch (Throwable th) {
                if (AbstractC6490eM.m29055Y(th)) {
                    this.f58442c = EnumC13876xR0.f60372a;
                    throw th;
                }
                if (this.f58442c == enumC13876xR02) {
                    this.f58442c = new Jv2(th);
                }
                this.f58440a.f61142b.getClass();
                throw th;
            }
            this.f58442c = enumC13876xR02;
        } finally {
            this.f58440a.f61141a.unlock();
        }
    }
}
