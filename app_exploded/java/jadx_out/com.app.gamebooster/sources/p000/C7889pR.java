package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: pR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7889pR implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f54807a;

    /* renamed from: b */
    public final /* synthetic */ int f54808b;

    /* renamed from: c */
    public final /* synthetic */ Object f54809c;

    /* renamed from: d */
    public final /* synthetic */ Object f54810d;

    /* renamed from: e */
    public final /* synthetic */ Object f54811e;

    public /* synthetic */ C7889pR(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f54807a = i2;
        this.f54809c = obj;
        this.f54810d = obj2;
        this.f54811e = obj3;
        this.f54808b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f54807a) {
            case 0:
                C8024rR c8024rR = (C8024rR) this.f54809c;
                C8862Dx0 c8862Dx0 = (C8862Dx0) this.f54810d;
                A31 a31 = (A31) this.f54811e;
                if (obj == c8024rR) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof InterfaceC12507p02) {
                    int i = c8862Dx0.f3025a - this.f54808b;
                    int m71d = a31.m71d(obj);
                    a31.m74g(Math.min(i, m71d >= 0 ? a31.f39c[m71d] : Integer.MAX_VALUE), obj);
                }
                return Ti2.f14964a;
            case 1:
                C10337bl0 c10337bl0 = (C10337bl0) this.f54809c;
                InterfaceC12584pX0 interfaceC12584pX0 = (InterfaceC12584pX0) this.f54810d;
                AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) this.f54811e;
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                int i2 = c10337bl0.f22020b;
                C10735e82 c10735e82 = c10337bl0.f22019a;
                Md2 md2 = c10337bl0.f22021c;
                C10901f92 c10901f92 = (C10901f92) c10337bl0.f22022d.invoke();
                c10735e82.m29002a(EnumC8937Fg1.f4455b, U51.m7250i(abstractC10674do1, i2, md2, c10901f92 != null ? c10901f92.f44681a : null, interfaceC12584pX0.getLayoutDirection() == EnumC10270bJ0.f21743b, abstractC10837eo1.f44409a), this.f54808b, abstractC10837eo1.f44409a);
                AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo1, Math.round(-c10735e82.f43847a.m4181h()), 0);
                return Ti2.f14964a;
            default:
                AbstractC10837eo1[] abstractC10837eo1Arr = (AbstractC10837eo1[]) this.f54809c;
                C11578jK1 c11578jK1 = (C11578jK1) this.f54810d;
                int[] iArr = (int[]) this.f54811e;
                AbstractC10674do1 abstractC10674do12 = (AbstractC10674do1) obj;
                int length = abstractC10837eo1Arr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    AbstractC10837eo1 abstractC10837eo12 = abstractC10837eo1Arr[i3];
                    int i5 = i4 + 1;
                    AbstractC10379bz0.m10862n(abstractC10837eo12);
                    Object mo3081t = abstractC10837eo12.mo3081t();
                    C10763eK1 c10763eK1 = mo3081t instanceof C10763eK1 ? (C10763eK1) mo3081t : null;
                    AbstractC0492HP abstractC0492HP = c10763eK1 != null ? c10763eK1.f44021c : null;
                    int i6 = this.f54808b;
                    abstractC10674do12.m28918k(abstractC10837eo12, iArr[i4], abstractC0492HP != null ? abstractC0492HP.mo3143h(i6, abstractC10837eo12.f44410b, EnumC10270bJ0.f21742a) : ((C0184Cn) c11578jK1.f49941b).m1393a(abstractC10837eo12.f44410b, i6), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    i3++;
                    i4 = i5;
                }
                return Ti2.f14964a;
        }
    }

    public /* synthetic */ C7889pR(AbstractC10837eo1[] abstractC10837eo1Arr, C11578jK1 c11578jK1, int i, int[] iArr) {
        this.f54807a = 2;
        this.f54809c = abstractC10837eo1Arr;
        this.f54810d = c11578jK1;
        this.f54808b = i;
        this.f54811e = iArr;
    }
}
