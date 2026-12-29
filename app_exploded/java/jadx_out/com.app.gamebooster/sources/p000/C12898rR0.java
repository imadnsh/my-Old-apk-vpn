package p000;

/* renamed from: rR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12898rR0 extends C13387uR0 implements B91 {

    /* renamed from: d */
    public volatile C11254hL1 f56155d;

    /* renamed from: e */
    public final /* synthetic */ C0463H f56156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12898rR0(C14038yR0 c14038yR0, C6733i2 c6733i2, C0463H c0463h) {
        super(c14038yR0, c6733i2);
        this.f56156e = c0463h;
        if (c14038yR0 == null) {
            m33822d(0);
            throw null;
        }
        this.f56155d = null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m33821a(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i != 2 ? 2 : 3];
        if (i != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        String format = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalArgumentException(format);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m33822d(int i) {
        String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 2 ? 3 : 2];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i != 2) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalStateException(format);
        }
    }

    @Override // p000.C13387uR0
    /* renamed from: b */
    public final void mo33823b(Object obj) {
        C11254hL1 c11254hL1 = new C11254hL1();
        c11254hL1.f46234a = obj;
        c11254hL1.f46235b = Thread.currentThread();
        this.f56155d = c11254hL1;
        try {
            if (obj != null) {
                this.f56156e.invoke(obj);
            } else {
                m33821a(2);
                throw null;
            }
        } finally {
            this.f56155d = null;
        }
    }

    @Override // p000.C13387uR0
    /* renamed from: c */
    public final C0990Op mo33535c(boolean z) {
        return new C0990Op(new C7509k2(Uv2.m7483R(X10.f17362d)), false, 4);
    }

    @Override // p000.C13387uR0, p000.InterfaceC13254te0
    public final Object invoke() {
        Object invoke;
        C11254hL1 c11254hL1 = this.f56155d;
        if (c11254hL1 == null || ((Thread) c11254hL1.f46235b) != Thread.currentThread()) {
            invoke = super.invoke();
        } else {
            if (((Thread) c11254hL1.f46235b) != Thread.currentThread()) {
                throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
            }
            invoke = c11254hL1.f46234a;
        }
        if (invoke != null) {
            return invoke;
        }
        m33822d(2);
        throw null;
    }
}
