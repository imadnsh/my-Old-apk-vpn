package p000;

import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: Xe0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9904Xe0 implements InterfaceC9796Ve0 {

    /* renamed from: a */
    public Og2 f17805a;

    /* renamed from: b */
    public InterfaceC7602lM f17806b;

    /* renamed from: c */
    public N01 f17807c;

    /* renamed from: d */
    public C0621JR f17808d;

    /* renamed from: e */
    public InterfaceC9850We0 f17809e;

    /* renamed from: f */
    public int f17810f;

    /* renamed from: g */
    public List f17811g;

    /* renamed from: h */
    public final List f17812h;

    /* renamed from: i */
    public C11251hK0 f17813i;

    /* renamed from: j */
    public C11251hK0 f17814j;

    /* renamed from: k */
    public AbstractC13206tI0 f17815k;

    /* renamed from: l */
    public C12352o41 f17816l;

    /* renamed from: m */
    public boolean f17817m;

    /* renamed from: n */
    public boolean f17818n;

    /* renamed from: o */
    public boolean f17819o;

    /* renamed from: p */
    public boolean f17820p;

    /* renamed from: q */
    public boolean f17821q;

    /* renamed from: r */
    public C12994s00 f17822r;

    /* renamed from: s */
    public InterfaceC1368Ud f17823s;

    /* renamed from: t */
    public boolean f17824t;

    /* renamed from: u */
    public final LinkedHashMap f17825u;

    /* renamed from: v */
    public Boolean f17826v;

    /* renamed from: w */
    public boolean f17827w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC9958Ye0 f17828x;

    public C9904Xe0(AbstractC9958Ye0 abstractC9958Ye0, Og2 og2, InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr, int i, List list, List list2, C11251hK0 c11251hK0, AbstractC13206tI0 abstractC13206tI0) {
        if (og2 == null) {
            m8233a(0);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m8233a(1);
            throw null;
        }
        if (n01 == null) {
            m8233a(2);
            throw null;
        }
        if (c0621jr == null) {
            m8233a(3);
            throw null;
        }
        if (i == 0) {
            m8233a(4);
            throw null;
        }
        if (list == null) {
            m8233a(5);
            throw null;
        }
        if (list2 == null) {
            m8233a(6);
            throw null;
        }
        if (abstractC13206tI0 == null) {
            m8233a(7);
            throw null;
        }
        this.f17828x = abstractC9958Ye0;
        this.f17809e = null;
        this.f17814j = abstractC9958Ye0.f18721k;
        this.f17817m = true;
        this.f17818n = false;
        this.f17819o = false;
        this.f17820p = false;
        this.f17821q = abstractC9958Ye0.f18730t;
        this.f17822r = null;
        this.f17823s = null;
        this.f17824t = abstractC9958Ye0.f18731u;
        this.f17825u = new LinkedHashMap();
        this.f17826v = null;
        this.f17827w = false;
        this.f17805a = og2;
        this.f17806b = interfaceC7602lM;
        this.f17807c = n01;
        this.f17808d = c0621jr;
        this.f17810f = i;
        this.f17811g = list;
        this.f17812h = list2;
        this.f17813i = c11251hK0;
        this.f17815k = abstractC13206tI0;
        this.f17816l = null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m8233a(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case 42:
                i2 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                objArr[1] = "putUserData";
                break;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case 42:
                throw new IllegalStateException(format);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: D */
    public final InterfaceC9796Ve0 mo7693D() {
        this.f17825u.put(C12369oA0.f53792H, Boolean.TRUE);
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: F */
    public final InterfaceC9796Ve0 mo7694F(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 != null) {
            this.f17815k = abstractC13206tI0;
            return this;
        }
        m8233a(23);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: K */
    public final InterfaceC9796Ve0 mo7695K(C12352o41 c12352o41) {
        if (c12352o41 != null) {
            this.f17816l = c12352o41;
            return this;
        }
        m8233a(17);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: O */
    public final InterfaceC9796Ve0 mo7696O() {
        this.f17818n = true;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: b */
    public final InterfaceC9796Ve0 mo7697b(List list) {
        this.f17811g = list;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    public final InterfaceC9850We0 build() {
        return this.f17828x.mo8660K0(this);
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: d */
    public final InterfaceC9796Ve0 mo7698d(int i) {
        if (i != 0) {
            this.f17810f = i;
            return this;
        }
        m8233a(14);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: f */
    public final InterfaceC9796Ve0 mo7699f() {
        this.f17824t = true;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: h */
    public final InterfaceC9796Ve0 mo7700h(InterfaceC1368Ud interfaceC1368Ud) {
        if (interfaceC1368Ud != null) {
            this.f17823s = interfaceC1368Ud;
            return this;
        }
        m8233a(35);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: k */
    public final InterfaceC9796Ve0 mo7701k(C0621JR c0621jr) {
        if (c0621jr != null) {
            this.f17808d = c0621jr;
            return this;
        }
        m8233a(12);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: l */
    public final InterfaceC9796Ve0 mo7702l() {
        this.f17817m = false;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: p */
    public final InterfaceC9796Ve0 mo7703p(N01 n01) {
        if (n01 != null) {
            this.f17807c = n01;
            return this;
        }
        m8233a(10);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: r */
    public final InterfaceC9796Ve0 mo7704r() {
        this.f17822r = C12994s00.f56619a;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: s */
    public final InterfaceC9796Ve0 mo7705s() {
        this.f17821q = true;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: t */
    public final InterfaceC9796Ve0 mo7706t(InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM != null) {
            this.f17806b = interfaceC7602lM;
            return this;
        }
        m8233a(8);
        throw null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: y */
    public final InterfaceC9796Ve0 mo7707y(C11251hK0 c11251hK0) {
        this.f17814j = c11251hK0;
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: z */
    public final InterfaceC9796Ve0 mo7708z() {
        this.f17819o = true;
        return this;
    }
}
