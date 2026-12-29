package p000;

import android.util.Log;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.Utils;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E51 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ F51 f3133f;

    /* renamed from: g */
    public final /* synthetic */ File f3134g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E51(F51 f51, File file, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3133f = f51;
        this.f3134g = file;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new E51(this.f3133f, this.f3134g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        E51 e51 = (E51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        e51.invokeSuspend(ti2);
        return ti2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4, types: [w51] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        F51 f51;
        String str3;
        F51 f512;
        C13499v51 c13499v51;
        B51 b51;
        long m2084d;
        long m2084d2;
        long m2084d3;
        long m2084d4;
        long m2084d5;
        int i;
        int i2;
        long j;
        StringBuilder sb;
        int i3;
        int i4;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        File file = this.f3134g;
        F51 f513 = this.f3133f;
        C13336u51 c13336u51 = f513.f3975c;
        InterfaceC12348o30 interfaceC12348o30 = f513.f3973a;
        InterfaceC13254te0 interfaceC13254te0 = f513.f3980h;
        String name = Thread.currentThread().getName();
        try {
            long longValue = ((Number) interfaceC13254te0.invoke()).longValue();
            f513.f3974b.getClass();
            System.loadLibrary("app");
            long longValue2 = ((Number) interfaceC13254te0.invoke()).longValue();
            String m33901I = AbstractC12937rh0.m33901I(file);
            String concat = m33901I.concat("/logs");
            String concat2 = m33901I.concat("/data");
            long longValue3 = ((Number) interfaceC13254te0.invoke()).longValue();
            boolean booleanValue = ((Boolean) f513.f3978f.invoke()).booleanValue();
            try {
                c13336u51.getClass();
                f51 = f513;
                try {
                    ((C12514p30) interfaceC12348o30).getClass();
                    str3 = name;
                    try {
                        AbstractC10379bz0.m10865q(concat, "logDir");
                        int i5 = SoftrouterService.setupLogger(concat, booleanValue ? 1 : 0, 1, "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1MT/+CM9msfGWve4+cee\nnhtvff9ZvW53y8UrmPbm1IuwMhkZ/Evp/rEVPOrvm3A53zS5PxI2GhEPTCkd9B9t\nomcTC5NZaSPwGj8PcNSjP/LgUsto/RnUjOJrWBW6nmDw6N/980robxwp4fLVXEh0\nMjUnrFIhrNdylOXYeFzKEXiataiEa7ktPeZDKIpPSgkYrTFs2UD1WQslJOIl5UBM\n8pLi5pEkzQQECBDo49XXfuYK1WZ5URdcZH4i1Nw3EbIwzW6D/NuMhHi1J9tvCckL\nGnZ7jFNNfGHXcynklCSy3k+xQ1vvTLX7MD80se2YsKdagHFqOh+iVldoprz3hnyH\nkwIDAQAB\n-----END PUBLIC KEY-----\n");
                        long longValue4 = ((Number) interfaceC13254te0.invoke()).longValue();
                        ((C12514p30) interfaceC12348o30).getClass();
                        AbstractC10379bz0.m10865q(concat2, "dataDir");
                        int init = SoftrouterService.init(concat2);
                        long longValue5 = ((Number) interfaceC13254te0.invoke()).longValue();
                        ((C12514p30) interfaceC12348o30).getClass();
                        Utils.setRttStatEndpoint("https://report.mobile.app.com:9004/insert");
                        ((C12514p30) interfaceC12348o30).getClass();
                        Utils.setRttStatInterval(1);
                        try {
                            long longValue6 = ((Number) interfaceC13254te0.invoke()).longValue();
                            str2 = "NativeCoreInit";
                            try {
                                m2084d = F51.m2084d(longValue, longValue2);
                                m2084d2 = F51.m2084d(longValue2, longValue3);
                                m2084d3 = F51.m2084d(longValue3, longValue4);
                                m2084d4 = F51.m2084d(longValue4, longValue5);
                                m2084d5 = F51.m2084d(longValue5, longValue6);
                                b51 = new B51(m2084d, m2084d2, m2084d3, m2084d4, m2084d5);
                                if (i5 != 0) {
                                    StringBuilder sb2 = new StringBuilder("setupLogger returned ");
                                    i = i5;
                                    sb2.append(i);
                                    AbstractC6925S.m30769z(str2, sb2.toString());
                                } else {
                                    i = i5;
                                }
                                if (init != 0) {
                                    StringBuilder sb3 = new StringBuilder("init returned ");
                                    i2 = init;
                                    sb3.append(i2);
                                    AbstractC6925S.m30769z(str2, sb3.toString());
                                } else {
                                    i2 = init;
                                }
                                j = m2084d + m2084d2 + m2084d3 + m2084d4 + m2084d5;
                                i3 = i2;
                                str = "mode=async thread=";
                                try {
                                    sb = new StringBuilder(str);
                                    i4 = i;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str = "mode=async thread=";
                                AbstractC6925S.m30752i(str2, str + str3 + " native init failed", th);
                                f512 = f51;
                                f512.f3981i.m32993a(new W51(th));
                                c13499v51 = new C13499v51(th);
                                C11037g02 c11037g02 = f512.f3985m;
                                C13988y51 c13988y51 = new C13988y51(c13499v51);
                                c11037g02.getClass();
                                c11037g02.m29682k(null, c13988y51);
                                f512.f3984l.m32623T(c13499v51);
                                return Ti2.f14964a;
                            }
                            try {
                                sb.append(str3);
                                str3 = str3;
                                sb.append(" total=");
                                sb.append(j);
                                sb.append("ms loadLibrary=");
                                sb.append(m2084d);
                                sb.append("ms directories=");
                                sb.append(m2084d2);
                                sb.append("ms logger=");
                                sb.append(m2084d3);
                                sb.append("ms init=");
                                sb.append(m2084d4);
                                sb.append("ms rtt=");
                                sb.append(m2084d5);
                                sb.append("ms");
                                Log.i(str2, sb.toString());
                                f512 = f51;
                                c13499v51 = new C13662w51(concat, concat2, i4, i3, b51);
                            } catch (Throwable th3) {
                                th = th3;
                                str3 = str3;
                                AbstractC6925S.m30752i(str2, str + str3 + " native init failed", th);
                                f512 = f51;
                                f512.f3981i.m32993a(new W51(th));
                                c13499v51 = new C13499v51(th);
                                C11037g02 c11037g022 = f512.f3985m;
                                C13988y51 c13988y512 = new C13988y51(c13499v51);
                                c11037g022.getClass();
                                c11037g022.m29682k(null, c13988y512);
                                f512.f3984l.m32623T(c13499v51);
                                return Ti2.f14964a;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str2 = "NativeCoreInit";
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str = "mode=async thread=";
                        str2 = "NativeCoreInit";
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str = "mode=async thread=";
                    str2 = "NativeCoreInit";
                    str3 = name;
                    AbstractC6925S.m30752i(str2, str + str3 + " native init failed", th);
                    f512 = f51;
                    f512.f3981i.m32993a(new W51(th));
                    c13499v51 = new C13499v51(th);
                    C11037g02 c11037g0222 = f512.f3985m;
                    C13988y51 c13988y5122 = new C13988y51(c13499v51);
                    c11037g0222.getClass();
                    c11037g0222.m29682k(null, c13988y5122);
                    f512.f3984l.m32623T(c13499v51);
                    return Ti2.f14964a;
                }
            } catch (Throwable th7) {
                th = th7;
                f51 = f513;
            }
        } catch (Throwable th8) {
            th = th8;
            str = "mode=async thread=";
            str2 = "NativeCoreInit";
            f51 = f513;
        }
        C11037g02 c11037g02222 = f512.f3985m;
        C13988y51 c13988y51222 = new C13988y51(c13499v51);
        c11037g02222.getClass();
        c11037g02222.m29682k(null, c13988y51222);
        f512.f3984l.m32623T(c13499v51);
        return Ti2.f14964a;
    }
}
