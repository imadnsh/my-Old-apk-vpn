package p000;

import android.content.Context;
import android.graphics.PointF;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ironsource.C3378F1;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.core.data.model.AssetCacheTracker;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.domain.CommonCacheFile;
import com.unity3d.ads.core.domain.CommonShouldAllowInitialization;
import expo.modules.kotlin.exception.EnumNoSuchValueException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Eb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0301Eb implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f3514a;

    public /* synthetic */ C0301Eb(int i) {
        this.f3514a = i;
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence applySafeAreaInsets$lambda$9$lambda$8;
        AssetCacheTracker.CachedAsset invoke$lambda$1;
        InitializationState invoke$lambda$0;
        Ti2 m18276a;
        Ti2 onCreate$lambda$8;
        int i = 16;
        boolean z = false;
        r4 = false;
        boolean z2 = false;
        int i2 = 1;
        switch (this.f3514a) {
            case 0:
                applySafeAreaInsets$lambda$9$lambda$8 = AndroidWebViewContainer.applySafeAreaInsets$lambda$9$lambda$8((Pair) obj);
                return applySafeAreaInsets$lambda$9$lambda$8;
            case 1:
                return Boolean.valueOf(!(((InterfaceC8113sd) obj) instanceof C12787ql1));
            case 2:
                C12017m11 c12017m11 = (C12017m11) obj;
                AbstractC10379bz0.m10865q(c12017m11, "$this$module");
                C0307Eg c0307Eg = new C0307Eg(10);
                C13325u12 c13325u12 = C1320Ts.f15036i;
                EnumC10266bH0 enumC10266bH0 = EnumC10266bH0.f21730a;
                JF1 jf1 = IF1.f6249a;
                c12017m11.m32351a(new PU1(new C8459xn(c13325u12, jf1.mo3768b(InterfaceC0560IU.class), null, c0307Eg, enumC10266bH0)));
                c12017m11.m32351a(new PU1(new C8459xn(c13325u12, jf1.mo3768b(InterfaceC12348o30.class), null, new C0307Eg(11), enumC10266bH0)));
                c12017m11.m32351a(new PU1(new C8459xn(c13325u12, jf1.mo3768b(T42.class), null, new C0307Eg(12), enumC10266bH0)));
                c12017m11.m32351a(new PU1(new C8459xn(c13325u12, jf1.mo3768b(InterfaceC1218SG.class), AbstractC0509Hg.f5929a, new C0307Eg(13), enumC10266bH0)));
                c12017m11.m32351a(new PU1(new C8459xn(c13325u12, jf1.mo3768b(C12407oQ1.class), null, new C0307Eg(14), enumC10266bH0)));
                c12017m11.m32351a(new PU1(new C8459xn(c13325u12, jf1.mo3768b(F51.class), null, new C0307Eg(15), enumC10266bH0)));
                return Ti2.f14964a;
            case 3:
                C12017m11 c12017m112 = (C12017m11) obj;
                AbstractC10379bz0.m10865q(c12017m112, "$this$module");
                C0307Eg c0307Eg2 = new C0307Eg(4);
                C13325u12 c13325u122 = C1320Ts.f15036i;
                EnumC10266bH0 enumC10266bH02 = EnumC10266bH0.f21730a;
                JF1 jf12 = IF1.f6249a;
                c12017m112.m32351a(new PU1(new C8459xn(c13325u122, jf12.mo3768b(G01.class), null, c0307Eg2, enumC10266bH02)));
                c12017m112.m32351a(new PU1(new C8459xn(c13325u122, jf12.mo3768b(C9548Qp0.class), null, new C0307Eg(5), enumC10266bH02)));
                c12017m112.m32351a(new PU1(new C8459xn(c13325u122, jf12.mo3768b(C11659jq2.class), null, new C0307Eg(6), enumC10266bH02)));
                c12017m112.m32351a(new PU1(new C8459xn(c13325u122, jf12.mo3768b(Oq2.class), null, new C0307Eg(7), enumC10266bH02)));
                c12017m112.m32351a(new PU1(new C8459xn(c13325u122, jf12.mo3768b(X70.class), null, new C0307Eg(8), enumC10266bH02)));
                c12017m112.m32351a(new PU1(new C8459xn(c13325u122, jf12.mo3768b(C6452dk.class), null, new C0307Eg(9), enumC10266bH02)));
                return Ti2.f14964a;
            case 4:
                C12017m11 c12017m113 = (C12017m11) obj;
                AbstractC10379bz0.m10865q(c12017m113, "$this$module");
                C0307Eg c0307Eg3 = new C0307Eg(i);
                C13325u12 c13325u123 = C1320Ts.f15036i;
                EnumC10266bH0 enumC10266bH03 = EnumC10266bH0.f21730a;
                JF1 jf13 = IF1.f6249a;
                c12017m113.m32351a(new PU1(new C8459xn(c13325u123, jf13.mo3768b(C11985lq2.class), null, c0307Eg3, enumC10266bH03)));
                C0307Eg c0307Eg4 = new C0307Eg(z ? 1 : 0);
                EnumC10266bH0 enumC10266bH04 = EnumC10266bH0.f21731b;
                c12017m113.m32351a(new D50(new C8459xn(c13325u123, jf13.mo3768b(P61.class), null, c0307Eg4, enumC10266bH04)));
                c12017m113.m32351a(new D50(new C8459xn(c13325u123, jf13.mo3768b(Nq2.class), null, new C0307Eg(i2), enumC10266bH04)));
                c12017m113.m32351a(new D50(new C8459xn(c13325u123, jf13.mo3768b(C11007fq2.class), null, new C0307Eg(2), enumC10266bH04)));
                c12017m113.m32351a(new D50(new C8459xn(c13325u123, jf13.mo3768b(C9869Wn1.class), null, new C0307Eg(3), enumC10266bH04)));
                return Ti2.f14964a;
            case 5:
                int i3 = AbstractC6519en.f44401a;
                return Ti2.f14964a;
            case 6:
                XD0 xd0 = (XD0) obj;
                AbstractC10379bz0.m10865q(xd0, "it");
                return YD0.m8480a(xd0);
            case 7:
                ((C13697wJ0) ((InterfaceC0683KE) obj)).m35344a();
                return Ti2.f14964a;
            case 8:
                InterfaceC13119sn1 interfaceC13119sn1 = (InterfaceC13119sn1) obj;
                D02 d02 = AbstractC1010P8.f11357b;
                interfaceC13119sn1.getClass();
                if (((Context) QF0.m5961O(interfaceC13119sn1, d02)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC0794Lq.f8973b;
                }
                InterfaceC0657Jq.f7452a.getClass();
                return C0582Iq.f6626c;
            case 9:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return Ti2.f14964a;
            case 10:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 11:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 12:
                invoke$lambda$1 = CommonCacheFile.invoke$lambda$1((CacheResult) obj);
                return invoke$lambda$1;
            case 13:
                invoke$lambda$0 = CommonShouldAllowInitialization.invoke$lambda$0((InitializationState) obj);
                return invoke$lambda$0;
            case 14:
                C8070rx c8070rx = (C8070rx) obj;
                AbstractC10379bz0.m10865q(c8070rx, "$this$buildSerialDescriptor");
                c8070rx.f56565b = C12994s00.f56619a;
                return Ti2.f14964a;
            case 15:
                InterfaceC0344FG interfaceC0344FG = (InterfaceC0344FG) obj;
                if (interfaceC0344FG instanceof AbstractC0685KG) {
                    return (AbstractC0685KG) interfaceC0344FG;
                }
                return null;
            case 16:
                int byteValue = (((Byte) obj).byteValue() & 255) + 256;
                AbstractC10379bz0.m10867s(16);
                String num = Integer.toString(byteValue, 16);
                AbstractC10379bz0.m10864p(num, "toString(...)");
                String substring = num.substring(1);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                return substring;
            case 17:
                List list = (List) obj;
                Object obj2 = list.get(0);
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C7887pP(intValue, ((Float) obj3).floatValue(), new C7803oP(list, z ? 1 : 0));
            case 18:
                String str = (String) obj;
                AbstractC10379bz0.m10865q(str, "it");
                return str.concat(IOUtils.LINE_SEPARATOR_UNIX);
            case 19:
                float f = AbstractC6633gW.f45626a;
                return Ti2.f14964a;
            case 20:
                return Boolean.TRUE;
            case 21:
                InterfaceC14176zF0 interfaceC14176zF0 = (InterfaceC14176zF0) obj;
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "it");
                return interfaceC14176zF0.toString();
            case 22:
                Enum r0 = (Enum) obj;
                int i4 = EnumNoSuchValueException.f44512b;
                AbstractC10379bz0.m10865q(r0, "it");
                return AbstractC8323vk.m35203n("'", r0.name(), "'");
            case 23:
                Context context = (Context) obj;
                AbstractC10379bz0.m10865q(context, "it");
                ImageView imageView = new ImageView(context);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                return imageView;
            case 24:
                m18276a = C3378F1.m18276a((Runnable) obj);
                return m18276a;
            case 25:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "<destruct>");
                Y60 y60 = (Y60) entry.getValue();
                y60.getClass();
                if (System.currentTimeMillis() >= y60.f18260b) {
                    try {
                        y60.f18259a.close();
                    } catch (IOException e) {
                        AbstractC13498v50.m35063i(Z60.f19011e, "Failed to close expired file", e);
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 26:
                onCreate$lambda$8 = FullScreenWebViewDisplay.onCreate$lambda$8((AbstractC9309Md1) obj);
                return onCreate$lambda$8;
            case 27:
                AbstractC11627jg0 abstractC11627jg0 = (AbstractC11627jg0) obj;
                AbstractC10379bz0.m10865q(abstractC11627jg0, "it");
                PointF pointF = C11953lg0.f51705o;
                if (C8364wN.m35367k(abstractC11627jg0.f50205f) && !abstractC11627jg0.f50198G) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 28:
                synchronized (VW1.f16303c) {
                    ?? r3 = VW1.f16309i;
                    int size = ((Collection) r3).size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ((Function1) r3.get(i5)).invoke(obj);
                    }
                }
                return Ti2.f14964a;
            default:
                return Ti2.f14964a;
        }
    }

    public /* synthetic */ C0301Eb(C8356wF c8356wF) {
        this.f3514a = 14;
    }
}
