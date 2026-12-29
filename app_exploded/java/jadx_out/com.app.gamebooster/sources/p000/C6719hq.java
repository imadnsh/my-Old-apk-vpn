package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: hq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C6719hq implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f46617a;

    /* renamed from: b */
    public final /* synthetic */ Object f46618b;

    /* renamed from: c */
    public final /* synthetic */ Object f46619c;

    public /* synthetic */ C6719hq(int i, Object obj, Object obj2) {
        this.f46617a = i;
        this.f46619c = obj;
        this.f46618b = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        boolean z;
        C13512v92 c13512v92;
        Object obj3;
        List actions;
        List actions2;
        int i2 = this.f46617a;
        Z81 z81 = C1472WB.f16785a;
        int i3 = 1;
        Ti2 ti2 = Ti2.f14964a;
        Object obj4 = this.f46618b;
        Object obj5 = this.f46619c;
        switch (i2) {
            case 0:
                Z12 z12 = (Z12) obj;
                C7945qE c7945qE = (C7945qE) obj2;
                break;
            case 1:
                C8352wB c8352wB = (C8352wB) obj4;
                C7560kq c7560kq = (C7560kq) obj5;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    c8352wB.invoke(c7560kq, c6548fC, 0);
                    break;
                } else {
                    c6548fC.m29330R();
                    break;
                }
            case 2:
                C13366uG1 c13366uG1 = (C13366uG1) obj5;
                C11602jW1 c11602jW1 = (C11602jW1) obj4;
                int intValue2 = ((Integer) obj).intValue();
                if (obj2 instanceof InterfaceC0476HB) {
                    c13366uG1.f58321f.m8107b((InterfaceC0476HB) obj2);
                    break;
                } else if (!(obj2 instanceof CI1)) {
                    if (obj2 instanceof C13692wG1) {
                        AbstractC11188gw2.m29883Q(c11602jW1, intValue2, obj2);
                        c13366uG1.m34868e((C13692wG1) obj2);
                        break;
                    } else if (obj2 instanceof ND1) {
                        AbstractC11188gw2.m29883Q(c11602jW1, intValue2, obj2);
                        ((ND1) obj2).m4906d();
                        break;
                    }
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((C7793oF) obj5).m32957a((C7726nF) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC8016rJ.m33794e((Js2) obj5, (C8668Ah0) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                AbstractC1486WP.m7934a((InterfaceC12691q72) obj5, (C10242b72) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 6:
                InterfaceC10405c72 interfaceC10405c72 = (InterfaceC10405c72) obj5;
                InterfaceC12691q72 interfaceC12691q72 = (InterfaceC12691q72) obj4;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue3 & 1, (intValue3 & 3) != 2)) {
                    boolean m29349f = c6548fC2.m29349f(interfaceC10405c72);
                    Object m29325L = c6548fC2.m29325L();
                    if (m29349f || m29325L == z81) {
                        m29325L = AbstractC11621je0.m31691t(new C7870p8(0, interfaceC10405c72, InterfaceC10405c72.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, 3));
                        c6548fC2.m29358j0(m29325L);
                    }
                    AbstractC1486WP.m7934a(interfaceC12691q72, (C10242b72) ((InterfaceC10548d02) m29325L).getValue(), c6548fC2, 0);
                    break;
                } else {
                    c6548fC2.m29330R();
                    break;
                }
            case 7:
                ((Integer) obj2).getClass();
                AbstractC9028Gz0.m2881g((InterfaceC11202h11) obj5, (C11637jj1) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(7));
                break;
            case 8:
                DL0 dl0 = (DL0) obj5;
                CL0 cl0 = (CL0) obj4;
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                if (c6548fC3.m29327O(intValue4 & 1, (intValue4 & 3) != 2)) {
                    EL0 el0 = (EL0) dl0.f2593b.invoke();
                    int i4 = cl0.f1809c;
                    Object obj6 = cl0.f1807a;
                    if (i4 >= el0.mo1852a() || !el0.mo1856e(i4).equals(obj6)) {
                        i4 = el0.mo1855d(obj6);
                        i = -1;
                        if (i4 != -1) {
                            cl0.f1809c = i4;
                        }
                    } else {
                        i = -1;
                    }
                    if (i4 != i) {
                        c6548fC3.m29337Y(-1664741271);
                        IK1.m3461I(el0, dl0.f2592a, i4, cl0.f1807a, c6548fC3, 0);
                        z = false;
                    } else {
                        z = false;
                        c6548fC3.m29337Y(-1668376610);
                    }
                    c6548fC3.m29367p(z);
                    boolean m29353h = c6548fC3.m29353h(cl0);
                    Object m29325L2 = c6548fC3.m29325L();
                    if (m29353h || m29325L2 == z81) {
                        m29325L2 = new C7507k0(cl0, 23);
                        c6548fC3.m29358j0(m29325L2);
                    }
                    AbstractC9028Gz0.m2877e(obj6, (Function1) m29325L2, c6548fC3);
                    break;
                } else {
                    c6548fC3.m29330R();
                    break;
                }
            case 9:
                break;
            case 10:
                C8352wB c8352wB2 = (C8352wB) obj4;
                CM0 cm0 = (CM0) obj5;
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                int intValue5 = ((Integer) obj2).intValue();
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB4;
                if (c6548fC4.m29327O(intValue5 & 1, (intValue5 & 3) != 2)) {
                    c8352wB2.invoke(cm0, c6548fC4, 0);
                    break;
                } else {
                    c6548fC4.m29330R();
                    break;
                }
            case 11:
                ((Integer) obj2).getClass();
                AbstractC0492HP.m3123e((XN0) obj5, (Function1) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(7));
                break;
            case 12:
                VE1 ve1 = (VE1) obj5;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ve1.f16160a += ((C12888rM0) obj4).f56087b.mo1881a(floatValue - ve1.f16160a);
                break;
            case 13:
                VE1 ve12 = (VE1) obj5;
                float floatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).floatValue();
                float f = ve12.f16160a;
                ve12.f16160a = ((FN1) obj4).mo1881a(floatValue2 - f) + f;
                break;
            case 14:
                ((Integer) obj2).getClass();
                AbstractC12776qh2.m33635e((InterfaceC11202h11) obj5, (C8352wB) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(49));
                break;
            case 15:
                ((Integer) obj2).getClass();
                ((Y81) obj5).m8449c((Drawable) obj4, (InterfaceC1537XB) obj, Cg2.m1345r0(49));
                break;
            default:
                C12694q82 c12694q82 = (C12694q82) obj5;
                InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) obj4;
                Z62 z62 = (Z62) obj;
                Context context = (Context) obj2;
                boolean m33487j = c12694q82.m33487j();
                C8380wd m33490m = c12694q82.m33490m();
                TextClassification textClassification = null;
                String str = m33490m != null ? m33490m.f59823b : null;
                C13512v92 c13512v922 = c12694q82.f55357w;
                if (c13512v922 != null) {
                    long j = c13512v922.f58877a;
                    InterfaceC13578vd1 interfaceC13578vd1 = c12694q82.f55336b;
                    c13512v92 = new C13512v92(AbstractC10369bv2.m10785g(interfaceC13578vd1.mo238N((int) (j >> 32)), interfaceC13578vd1.mo238N((int) (j & 4294967295L))));
                } else {
                    c13512v92 = null;
                }
                C9385No1 c9385No1 = c12694q82.f55344j;
                C0567Ib c0567Ib = new C0567Ib(c12694q82, interfaceC1218SG, context, 14);
                D02 d02 = AbstractC9493Po1.f11893a;
                if (Build.VERSION.SDK_INT >= 28 && str != null && c13512v92 != null && c9385No1 != null && (c9385No1 instanceof C9385No1)) {
                    long j2 = c13512v92.f58877a;
                    Object obj7 = c9385No1.f10447h;
                    C11537j41 c11537j41 = c9385No1.f10444e;
                    if (c11537j41.m31420f()) {
                        Y62 y62 = (Y62) c9385No1.f10446g.getValue();
                        obj3 = obj7;
                        TextClassification textClassification2 = (y62 != null && C13512v92.m35087b(j2, y62.f18263b) && AbstractC10379bz0.m10859k(str, y62.f18262a)) ? y62.f18264c : null;
                        c11537j41.m31421g(null);
                        textClassification = textClassification2;
                    } else {
                        obj3 = obj7;
                    }
                    if (textClassification == null) {
                        c0567Ib.invoke(z62);
                    } else {
                        actions = textClassification.getActions();
                        if (!actions.isEmpty()) {
                            z62.f19017a.m1768a(new C12854r72(obj3, textClassification, 0));
                        } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                            z62.f19017a.m1768a(new C12854r72(obj3, textClassification, -1));
                        }
                        c0567Ib.invoke(z62);
                        actions2 = textClassification.getActions();
                        int size = actions2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            if (i5 > 0) {
                                z62.f19017a.m1768a(new C12854r72(obj3, textClassification, i5));
                            }
                        }
                    }
                    AbstractC0677K8.m4039o(z62, context, m33487j, str, c13512v92.f58877a);
                    break;
                } else {
                    String str2 = str;
                    c0567Ib.invoke(z62);
                    if (str2 != null && c13512v92 != null) {
                        AbstractC0677K8.m4039o(z62, context, m33487j, str2, c13512v92.f58877a);
                        break;
                    }
                }
                break;
        }
        return ti2;
    }

    public /* synthetic */ C6719hq(C8352wB c8352wB, Object obj, int i) {
        this.f46617a = i;
        this.f46618b = c8352wB;
        this.f46619c = obj;
    }

    public /* synthetic */ C6719hq(Object obj, Object obj2, int i, int i2) {
        this.f46617a = i2;
        this.f46619c = obj;
        this.f46618b = obj2;
    }
}
