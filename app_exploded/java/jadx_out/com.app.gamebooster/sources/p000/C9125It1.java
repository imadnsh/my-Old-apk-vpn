package p000;

import com.google.android.gms.ads.mediation.MediationConfiguration;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: It1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9125It1 extends AbstractC13463ut1 implements InterfaceC13300tt1 {

    /* renamed from: n */
    public Ml2 f6671n;

    /* renamed from: o */
    public final C9125It1 f6672o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9125It1(InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, N01 n01, C0621JR c0621jr, boolean z, boolean z2, boolean z3, int i, C9125It1 c9125It1, IX1 ix1) {
        super(n01, c0621jr, interfaceC14276zt1, interfaceC1368Ud, C12352o41.m32910g("<set-" + interfaceC14276zt1.getName() + ">"), z, z2, z3, i, ix1);
        if (interfaceC1368Ud == null) {
            m3690t0(1);
            throw null;
        }
        if (n01 == null) {
            m3690t0(2);
            throw null;
        }
        if (c0621jr == null) {
            m3690t0(3);
            throw null;
        }
        if (i == 0) {
            m3690t0(4);
            throw null;
        }
        if (ix1 == null) {
            m3690t0(5);
            throw null;
        }
        this.f6672o = c9125It1 != null ? c9125It1 : this;
    }

    /* renamed from: J0 */
    public static Ml2 m3689J0(C9125It1 c9125It1, AbstractC13206tI0 abstractC13206tI0, InterfaceC1368Ud interfaceC1368Ud) {
        if (abstractC13206tI0 == null) {
            m3690t0(8);
            throw null;
        }
        if (interfaceC1368Ud != null) {
            return new Ml2(c9125It1, null, 0, interfaceC1368Ud, AbstractC10954fY1.f45048g, abstractC13206tI0, false, false, false, null, IX1.f6443j9);
        }
        m3690t0(9);
        throw null;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m3690t0(int i) {
        String str;
        int i2;
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 9:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD;
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public final C9125It1 mo191a() {
        C9125It1 c9125It1 = this.f6672o;
        if (c9125It1 != null) {
            return c9125It1;
        }
        m3690t0(13);
        throw null;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5885D(this, obj);
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: g */
    public final Collection mo913g() {
        return m35009I0(false);
    }

    @Override // p000.InterfaceC7564kt
    public final AbstractC13206tI0 getReturnType() {
        return AbstractC0557IR.m3544e(this).m30024x();
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: z */
    public final List mo1413z() {
        Ml2 ml2 = this.f6671n;
        if (ml2 == null) {
            throw new IllegalStateException();
        }
        List singletonList = Collections.singletonList(ml2);
        if (singletonList != null) {
            return singletonList;
        }
        m3690t0(11);
        throw null;
    }
}
