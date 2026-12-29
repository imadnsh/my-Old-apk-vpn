package com.ironsource.adqualitysdk.sdk.p016i;

import android.util.Pair;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ー */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4695 {

    /* renamed from: טּ */
    public static final String f33793;

    /* renamed from: סּ */
    public static final String f33794;

    /* renamed from: ףּ */
    public static final String f33795;

    /* renamed from: ﭖ */
    public static final String f33796;

    /* renamed from: ﭴ */
    public static final String f33797;

    /* renamed from: ﭸ */
    public static final String f33798;

    /* renamed from: ﮉ */
    public static final String f33799;

    /* renamed from: ﮌ */
    public static final String f33800;

    /* renamed from: ﮐ */
    public static final String f33801;

    /* renamed from: ﱟ */
    public static final String f33802;

    /* renamed from: ﱡ */
    public static final String f33803;

    /* renamed from: ﺙ */
    public static final String f33804;

    /* renamed from: ﻏ */
    public static final String f33805;

    /* renamed from: ﻐ */
    public static final HashMap f33806;

    /* renamed from: ﻛ */
    public static final HashMap f33807;

    /* renamed from: ﾒ */
    public int f33810 = 0;

    /* renamed from: ﾇ */
    public int f33809 = 0;

    /* renamed from: ｋ */
    public byte f33808 = 0;

    static {
        StringFog.decrypt("dxcrBkK1\n", "J3ZZdSfHYiQ=\n");
        f33805 = StringFog.decrypt("09g=\n", "ur4EkG3l8os=\n");
        f33804 = StringFog.decrypt("LKJ1mQ==\n", "Sc4G/GHfZn4=\n");
        f33803 = StringFog.decrypt("PgSQ\n", "WGviSjidJ2k=\n");
        f33802 = StringFog.decrypt("dx4c3+Y=\n", "AHZ1s4POjTc=\n");
        f33801 = StringFog.decrypt("ly34Ewt3\n", "5UiMZnkZbd0=\n");
        f33800 = StringFog.decrypt("pwT5G8M=\n", "xXaceqigB8A=\n");
        f33799 = StringFog.decrypt("dBbFYBnnux4=\n", "F3mrFHCJzns=\n");
        f33798 = StringFog.decrypt("lw==\n", "7Pgep6Gh4HM=\n");
        f33797 = StringFog.decrypt("0yFR\n", "p1MobOw+IKk=\n");
        f33796 = StringFog.decrypt("nOX7DCM=\n", "/4SPb0uF6tE=\n");
        f33795 = StringFog.decrypt("fWGAnw==\n", "ExTs83flnW0=\n");
        f33794 = StringFog.decrypt("VQhSnt0=\n", "Jn0i+69GyWI=\n");
        f33793 = StringFog.decrypt("MDmo\n", "RljaRdfbaPA=\n");
        f33807 = new HashMap();
        f33806 = new HashMap();
    }

    /* renamed from: ﱟ */
    public final C3877r m20981(List list) {
        try {
            if (this.f33810 < list.size()) {
                return (C3877r) list.get(this.f33810);
            }
            return null;
        } catch (Exception e) {
            throw new C4459(this.f33809, StringFog.decrypt("RKuPwLiK3JVv85vNoZLQ2nG2ic6hkNLaYKfMy62Gwdp1vIfApg==\n", "AdPspcj+tfo=\n"), e);
        }
    }

    /* renamed from: ﱡ */
    public final AbstractC4631 m20982(List list) {
        char c;
        AbstractC4631 m20985 = m20985(list);
        if (this.f33810 >= list.size()) {
            return m20985;
        }
        String str = m20990(list).f30891;
        int hashCode = str.hashCode();
        if (hashCode == 43) {
            if (str.equals(StringFog.decrypt("WQ==\n", "ctpwV0qksLU=\n"))) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 45) {
            if (str.equals(StringFog.decrypt("gg==\n", "r46JjVduzlQ=\n"))) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 1376) {
            if (hashCode == 1440 && str.equals(StringFog.decrypt("FjU=\n", "OxgIpow2i1o=\n"))) {
                c = 3;
            }
            c = 65535;
        } else {
            if (str.equals(StringFog.decrypt("UfM=\n", "etjwlxSBwRk=\n"))) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            return m20979(new C4613(m20985, m20982(list)));
        }
        if (c == 1) {
            return m20979(new C4797(m20985, m20982(list)));
        }
        if (c == 2) {
            return m20979(new C4780((C3839e0) m20985));
        }
        if (c == 3) {
            return m20979(new C4896((C3839e0) m20985));
        }
        this.f33810--;
        return m20985;
    }

    /* renamed from: ﺙ */
    public final AbstractC4631 m20983(List list) {
        char c;
        AbstractC4631 m20989 = m20989(list);
        if (this.f33810 >= list.size()) {
            return m20989;
        }
        String str = m20990(list).f30891;
        int hashCode = str.hashCode();
        if (hashCode != 1216) {
            if (hashCode == 3968 && str.equals(StringFog.decrypt("CUw=\n", "dTAlPAXgFUU=\n"))) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals(StringFog.decrypt("dN4=\n", "UvgTYkjRoRY=\n"))) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return m20979(new C4467(m20989, m20983(list)));
        }
        if (c == 1) {
            return m20979(new C4745(m20989, m20983(list)));
        }
        this.f33810--;
        return m20989;
    }

    /* renamed from: ﻏ */
    public final AbstractC4631 m20984(List list) {
        char c;
        AbstractC4631 m20987 = m20987(list);
        while (this.f33810 < list.size()) {
            String str = m20990(list).f30891;
            int hashCode = str.hashCode();
            if (hashCode != 46) {
                if (hashCode == 91 && str.equals(StringFog.decrypt("eg==\n", "IV+mQ+ejr8E=\n"))) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (str.equals(StringFog.decrypt("Cw==\n", "JYJ3EqOCLHQ=\n"))) {
                    c = 0;
                }
                c = 65535;
            }
            if (c == 0) {
                m20987 = m20992(m20987, list);
            } else {
                if (c != 1) {
                    this.f33810--;
                    return m20987;
                }
                AbstractC4631 m20986 = m20986(list);
                m20994(m20990(list), StringFog.decrypt("Aw==\n", "XiQxVkP/RaU=\n"), m20986, StringFog.decrypt("ckoFuHamhT51HxSjeqGAKiFdAut2uIM9ZFtHvHyghG4mYkA=\n", "AT9nyxXU7E4=\n"));
                if (m20990(list).f30891.equals(StringFog.decrypt("ZQ==\n", "WIVdEyByEJw=\n"))) {
                    m20987 = m20979(new C4032(m20987, m20986, m20986(list)));
                } else {
                    this.f33810--;
                    m20987 = m20979(new C4036(m20987, m20986));
                }
            }
        }
        return m20987;
    }

    /* renamed from: ﻐ */
    public final AbstractC4631 m20985(List list) {
        char c;
        AbstractC4631 m20984 = m20984(list);
        if (this.f33810 >= list.size()) {
            return m20984;
        }
        String str = m20990(list).f30891;
        int hashCode = str.hashCode();
        if (hashCode == 37) {
            if (str.equals(StringFog.decrypt("Ug==\n", "dzYkOGCOJtw=\n"))) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 42) {
            if (hashCode == 47 && str.equals(StringFog.decrypt("NA==\n", "G/Cbf710+vM=\n"))) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals(StringFog.decrypt("lA==\n", "vjYeM9/06gI=\n"))) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return m20979(new C4699(m20984, m20985(list)));
        }
        if (c == 1) {
            return m20979(new C4871(m20984, m20985(list)));
        }
        if (c == 2) {
            return m20979(new C4793(m20984, m20985(list)));
        }
        this.f33810--;
        return m20984;
    }

    /* renamed from: ﻛ */
    public final AbstractC4631 m20986(List list) {
        AbstractC4631 m20983 = m20983(list);
        if (this.f33810 < list.size()) {
            if (m20981(list).f30891.equals(StringFog.decrypt("dg==\n", "SZ5KPahvLlI=\n"))) {
                this.f33810++;
                AbstractC4631 m20986 = m20986(list);
                m20994(m20990(list), StringFog.decrypt("Gw==\n", "IXRI8GQ9nyk=\n"), m20986, StringFog.decrypt("J7qQ5wkwP5904MWpBTc1y3O9h6kOLSrTPKiH7UggP5905cU=\n", "U9/iiWhCRr8=\n"));
                return m20979(new C3856k(m20983, m20986, m20986(list)));
            }
        }
        return m20983;
    }

    /* renamed from: ｋ */
    public final AbstractC4631 m20987(List list) {
        C3877r m20990 = m20990(list);
        EnumC3874q enumC3874q = m20990.f30892;
        char c = 65535;
        if (enumC3874q == EnumC3874q.f30887) {
            String str = m20990.f30891;
            String str2 = m20990(list).f30891;
            int hashCode = str2.hashCode();
            if (hashCode != 40) {
                if (hashCode == 61 && str2.equals(StringFog.decrypt("1w==\n", "6qO4Th9TIy0=\n"))) {
                    c = 0;
                }
            } else if (str2.equals(StringFog.decrypt("2w==\n", "8yEEpNMVw48=\n"))) {
                c = 1;
            }
            if (c == 0) {
                return m20979(new C4254((C3839e0) m20979(new C3839e0(str)), m20986(list)));
            }
            if (c == 1) {
                return m20979(new C4645(str, m20993(list, StringFog.decrypt("Sw==\n", "YplcTyWN5Tk=\n"), new C4698(this))));
            }
            this.f33810--;
            return m20979(new C3839e0(str));
        }
        if (enumC3874q == EnumC3874q.f30885 || enumC3874q == EnumC3874q.f30884 || enumC3874q == EnumC3874q.f30883 || enumC3874q == EnumC3874q.f30882) {
            if (enumC3874q == EnumC3874q.f30884) {
                try {
                    try {
                        return m20979(new C4318(Integer.valueOf(Integer.parseInt(m20990.f30891))));
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    return m20979(new C4746(Long.valueOf(Long.parseLong(m20990.f30891))));
                }
            } else {
                if (enumC3874q == EnumC3874q.f30883) {
                    return m20979(new C4863(Double.valueOf(Double.parseDouble(m20990.f30891))));
                }
                if (enumC3874q == EnumC3874q.f30882) {
                    return m20979(new C4002(Boolean.valueOf(Boolean.parseBoolean(m20990.f30891))));
                }
            }
            return m20979(new C4900(m20990.f30891));
        }
        if (enumC3874q == EnumC3874q.f30881) {
            return m20979(new C4516(m20990.f30891));
        }
        if (enumC3874q == EnumC3874q.f30888) {
            String str3 = m20990.f30891;
            int hashCode2 = str3.hashCode();
            if (hashCode2 != 3392903) {
                if (hashCode2 == 109801339 && str3.equals(f33794)) {
                    c = 1;
                }
            } else if (str3.equals(f33795)) {
                c = 0;
            }
            if (c == 0) {
                synchronized (C4463.class) {
                }
                return C4463.f32929;
            }
            if (c != 1) {
                return null;
            }
            m20994(m20990(list), StringFog.decrypt("WA==\n", "duqorXTe3+g=\n"), m20990, StringFog.decrypt("ENbu4flqNcQM1vLgqygjjAXM8ujkPSPIQ8HnpOpqK8kXy/HgqyMo2gzA//DiJSg=\n", "Y6OehItKRqw=\n"));
            return m20992(m20979(new C3839e0(f33794)), list);
        }
        if (enumC3874q != EnumC3874q.f30886) {
            m20995(StringFog.decrypt("0cFDHWI+Y7DhywYRfTBlqqQ=\n", "hK8mZRJbAMQ=\n") + m20990);
            throw null;
        }
        String str4 = m20990.f30891;
        int hashCode3 = str4.hashCode();
        if (hashCode3 != 33) {
            if (hashCode3 != 40) {
                if (hashCode3 != 45) {
                    if (hashCode3 != 91) {
                        if (hashCode3 == 123 && str4.equals(f33798)) {
                            c = 2;
                        }
                    } else if (str4.equals(StringFog.decrypt("jQ==\n", "1ujNWbOSdMA=\n"))) {
                        c = 1;
                    }
                } else if (str4.equals(StringFog.decrypt("Tg==\n", "Y29hMpARlYo=\n"))) {
                    c = 4;
                }
            } else if (str4.equals(StringFog.decrypt("Vg==\n", "frTSOVQQQ/E=\n"))) {
                c = 0;
            }
        } else if (str4.equals(StringFog.decrypt("TQ==\n", "bCdmaiAk/Cs=\n"))) {
            c = 3;
        }
        if (c == 0) {
            AbstractC4631 m20979 = m20979(new C4735(m20986(list)));
            m20994(m20990(list), StringFog.decrypt("Xg==\n", "d17uwfxkcaM=\n"), m20979, StringFog.decrypt("Os2H1fXBIlE0yJvV9cEiUXCN0w==\n", "V6T0ppyvRXE=\n"));
            return m20979;
        }
        if (c == 1) {
            return m20979(new C4256(m20993(list, StringFog.decrypt("Jg==\n", "e7fFLOiM3Ss=\n"), new C4698(this))));
        }
        if (c == 2) {
            HashMap hashMap = new HashMap();
            Iterator it = m20993(list, StringFog.decrypt("fg==\n", "A4r63U5j1cc=\n"), new C4725(this)).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                hashMap.put((String) pair.first, (AbstractC4631) pair.second);
            }
            return m20979(new C4610(hashMap));
        }
        if (c == 3) {
            return m20979(new C4506(m20984(list)));
        }
        if (c == 4) {
            return m20979(new C4797(m20979(new C4318(0)), m20987(list)));
        }
        m20995(StringFog.decrypt("l280HiuW6VenZXEJK5b4QrZuI0Y=\n", "wgFRZlvziiM=\n") + m20990.f30891);
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: ﾇ */
    public final AbstractC4140 m20988(ArrayList arrayList) {
        char c;
        AbstractC4631 abstractC4631;
        String str = m20990((List) arrayList).f30891;
        switch (str.hashCode()) {
            case -934396624:
                if (str.equals(f33801)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -567202649:
                if (str.equals(f33799)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                if (str.equals(StringFog.decrypt("2Q==\n", "4ukBn/Pghxc=\n"))) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 123:
                if (str.equals(f33798)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 3357:
                if (str.equals(f33805)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 101577:
                if (str.equals(f33803)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 115131:
                if (str.equals(f33797)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 116519:
                if (str.equals(f33793)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 94001407:
                if (str.equals(f33800)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 113101617:
                if (str.equals(f33802)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        AbstractC4140 abstractC4140 = null;
        AbstractC4631 abstractC46312 = null;
        abstractC4140 = null;
        switch (c) {
            case 0:
                return m20978(new C4059(null));
            case 1:
                m20996(arrayList, StringFog.decrypt("uQ==\n", "kWAblQ69ADY=\n"), StringFog.decrypt("+LKBTgfeVQf8sc9JU8xJDeS4xR0R2gEE/rjNUgTaRULzrYFcU5gJRQ==\n", "kdShPXO/IWI=\n"));
                AbstractC4631 m20986 = m20986(arrayList);
                m20994(m20990((List) arrayList), StringFog.decrypt("1w==\n", "/ghJZFxfqFU=\n"), m20986, StringFog.decrypt("/xMQH2klxM/7EF4YPSffxPIcRAVyKpDZ/hpFAHlk0s+2HF4fdCDVirFdGUs=\n", "lnUwbB1EsKo=\n"));
                AbstractC4140 m20988 = m20988(arrayList);
                if (this.f33810 < arrayList.size()) {
                    if (m20981(arrayList).f30891.equals(f33804)) {
                        this.f33810++;
                        abstractC4140 = m20988(arrayList);
                    }
                }
                return m20978(new C3958(m20986, m20988, abstractC4140, this.f33808));
            case 2:
                m20996(arrayList, StringFog.decrypt("qg==\n", "ggR2K/S2ngg=\n"), StringFog.decrypt("4nIxaVo8YUbhcCYnXWhzWutoLy0JKmUS4nIvJUY/ZVakfzppSGgnGqM=\n", "hB1DSSlIADI=\n"));
                String decrypt = StringFog.decrypt("oQ==\n", "mk/Hcn3VXjQ=\n");
                if (m20981(arrayList).f30891.equals(decrypt)) {
                    abstractC4631 = null;
                } else {
                    abstractC4631 = m20986(arrayList);
                    m20994(m20990((List) arrayList), decrypt, abstractC4631, MA2.m4662k("AQZBHXFIZ/hOE00EbEN15wcZW1RtTmnhAhIVEXBCJuMHAl1U\n", "bnY1dB4mBpQ=\n", decrypt));
                }
                AbstractC4631 m209862 = m20986(arrayList);
                m20994(m20990((List) arrayList), StringFog.decrypt("HA==\n", "J/s+BhFFPFs=\n"), m209862, StringFog.decrypt("lVLSoMtPc6qaScnvxgBuppxIzOSIRXOq00rJ9MAAOvXU\n", "8z2ggKggHc4=\n"));
                String decrypt2 = StringFog.decrypt("Jg==\n", "DxSRrXRgTOs=\n");
                if (!m20981(arrayList).f30891.equals(decrypt2)) {
                    abstractC46312 = m20986(arrayList);
                    m20994(m20990((List) arrayList), decrypt2, abstractC46312, MA2.m4662k("AQZBHXFIZ/hOE00EbEN15wcZW1RtTmnhAhIVEXBCJuMHAl1U\n", "bnY1dB4mBpQ=\n", decrypt2));
                }
                return m20978(new C4100(abstractC4631, m209862, abstractC46312, m20988(arrayList)));
            case 3:
                m20996(arrayList, StringFog.decrypt("Ng==\n", "HrMrJDRL7fQ=\n"), StringFog.decrypt("rfcsZK7BeBy76yBlro9/SKn3Kn2nhSsKv78jZ6eNZB+/+2VqssFqSP23Yg==\n", "2p9FCMvhC2g=\n"));
                AbstractC4631 m209863 = m20986(arrayList);
                m20996(arrayList, StringFog.decrypt("ag==\n", "QznbttSDNIc=\n"), StringFog.decrypt("rxQSWyC4j5e5CB5aIPaIw7sTFVMs7JWMtlwIXyrtkIf4Hh4XLPaPirwZWxBtsds=\n", "2Hx7N0WY/OM=\n"));
                return m20978(new C3855j1(m209863, m20988(arrayList)));
            case 4:
                AbstractC4140 m20978 = m20981(arrayList).f30891.equals(StringFog.decrypt("Jw==\n", "HHETYFR4H0Y=\n")) ? m20978(new C4565(null)) : m20978(new C4565(m20986(arrayList)));
                m20994(m20990((List) arrayList), StringFog.decrypt("YA==\n", "W3uiPHrR1fU=\n"), m20978, StringFog.decrypt("bM2uzNZ+k7hqya7cyXXdvz7bstbRfNfre8a+mdN5x6M+j+Ge\n", "HqjauaQQs8s=\n"));
                return m20978;
            case 5:
                m20996(arrayList, StringFog.decrypt("EQ==\n", "Kqrn3nVPD/4=\n"), StringFog.decrypt("2cGSBjCEPQ7ax5IKPso6WsjbmBI3wG4f1dfXEDLQJlqciNA=\n", "u7P3Z1ukTno=\n"));
                return m20978(new C3996());
            case 6:
                m20996(arrayList, StringFog.decrypt("MQ==\n", "ChkqZhzedWo=\n"), StringFog.decrypt("pOkZXarhatHn9QNIt+py0anyV1qr4GrYo6YSR6evaN2z7lcO+Kg=\n", "x4Z3KcOPH7Q=\n"));
                return m20978(new C4055());
            case 7:
                return m20991(arrayList);
            case '\b':
                String str2 = f33798;
                m20996(arrayList, str2, StringFog.decrypt("DQezqojTG9kcGK/kj4cX2AoB6uiehxnCFAWl/5XDWoUQG7njn8JaigII7aM=\n", "eXXKivuneq0=\n"));
                C4494 m20991 = m20991(arrayList);
                m20996(arrayList, f33796, StringFog.decrypt("lmE9Hbe+YhqHfiFTsOpwBo1mKFnkqGZOhHwoUau9ZgrCcT0dpepgD5ZwLB23vmIah34hU7A=\n", "4hNEPcTKA24=\n"));
                m20996(arrayList, StringFog.decrypt("Lg==\n", "BjO7Gvk2Q5A=\n"), StringFog.decrypt("uUjiyxu8hTSjXvnaF7ydObVc+sxT/otxvEb6xBzrizX6S++IErzJef0=\n", "2imWqHOc7lE=\n"));
                C3877r m20990 = m20990((List) arrayList);
                EnumC3874q enumC3874q = EnumC3874q.f30887;
                String decrypt3 = StringFog.decrypt("bsJKZgUfO7Vgyk12BFEq9HHCWHcAFHz7YsZc\n", "A6s5FWxxXJU=\n");
                if (!m20990.f30892.equals(enumC3874q)) {
                    m20995(m20980(enumC3874q.toString(), m20990.f30892.toString(), m20991, decrypt3));
                    throw null;
                }
                C3839e0 c3839e0 = (C3839e0) m20979(new C3839e0(m20990.f30891));
                m20996(arrayList, StringFog.decrypt("Gw==\n", "Mhl2TZvNzr0=\n"), StringFog.decrypt("C/nVPyEXlyUa+cx8Ol+IMQT8gT4sF4ErBPTOKyxTxyYRuMB8bh7A\n", "aJihXEk350Q=\n"));
                m20996(arrayList, str2, StringFog.decrypt("1MC3XwJPdKLW1aZRDwFz9trUsEhKDWL21M6uTAUaabKXiapSGQZjs5eGuEFNRg==\n", "t6HDPGpvB9Y=\n"));
                return m20978(new C3895x(m20991, m20991(arrayList), c3839e0));
            case '\t':
                return m20978(new C3842f0(m20993(arrayList, StringFog.decrypt("OQ==\n", "Au30Krv3C8M=\n"), new C4731(this))));
            default:
                this.f33810--;
                AbstractC4631 m209864 = m20986(arrayList);
                m20994(m20990((List) arrayList), StringFog.decrypt("1A==\n", "780WlgnHMes=\n"), m209864, StringFog.decrypt("2HKwzu5Ql46SIOSd5krQy9t/49LhHoPa1G+m0OJQhA==\n", "tRvDvYc+8K4=\n"));
                return m20978(new C4059(m209864));
        }
    }

    /* renamed from: ﾒ */
    public final void m20994(C3877r c3877r, String str, Object obj, String str2) {
        if (c3877r.f30891.equals(str)) {
            return;
        }
        String m20998 = AbstractC4697.m20998("3w==\n", "+D3im46ShPA=\n", AbstractC4229.m20707("rw==\n", "iKnt4UmEusY=\n", new StringBuilder(), str));
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("LQ==\n", "ChP/0C0EYKA=\n"));
        sb.append(c3877r.f30891);
        m20995(m20980(m20998, AbstractC4697.m20998("JQ==\n", "Al0IaIFO6U0=\n", sb), obj, str2));
        throw null;
    }

    /* renamed from: ﾒ */
    public static AbstractC4631 m20979(AbstractC4631 abstractC4631) {
        HashMap hashMap = f33807;
        AbstractC4631 abstractC46312 = (AbstractC4631) hashMap.get(abstractC4631);
        if (abstractC46312 != null) {
            return abstractC46312;
        }
        hashMap.put(abstractC4631, abstractC4631);
        return abstractC4631;
    }

    /* renamed from: ﾒ */
    public static AbstractC4140 m20978(AbstractC4140 abstractC4140) {
        HashMap hashMap = f33806;
        AbstractC4140 abstractC41402 = (AbstractC4140) hashMap.get(abstractC4140);
        if (abstractC41402 != null) {
            return abstractC41402;
        }
        hashMap.put(abstractC4140, abstractC4140);
        return abstractC4140;
    }

    /* renamed from: ﾒ */
    public final C4494 m20991(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        byte b = (byte) (this.f33808 + 1);
        this.f33808 = b;
        C3877r m20981 = m20981(arrayList);
        while (!m20981.f30891.equals(StringFog.decrypt("1w==\n", "qr/nCXM57yM=\n"))) {
            this.f33809++;
            arrayList2.add(m20988(arrayList));
            m20981 = m20981(arrayList);
        }
        this.f33810++;
        this.f33809++;
        this.f33808 = (byte) (this.f33808 - 1);
        return (C4494) m20978(new C4494(arrayList2, b));
    }

    /* renamed from: ﾒ */
    public final AbstractC4631 m20992(AbstractC4631 abstractC4631, List list) {
        C3877r m20990 = m20990(list);
        ArrayList arrayList = null;
        if (m20990.f30892 == EnumC3874q.f30887) {
            String str = m20990.f30891;
            C3877r m209902 = m20990(list);
            if (m209902.f30891.equals(StringFog.decrypt("xw==\n", "+30U7FwMZzk=\n"))) {
                arrayList = m20993(list, StringFog.decrypt("kg==\n", "rAqQF/PD21M=\n"), new C4721(this));
                m20994(m20990(list), StringFog.decrypt("7A==\n", "xN+9MJ73a/4=\n"), arrayList, StringFog.decrypt("xJkduazStcvZklu2pdCy0ZaSGriswuHR3pMOua2Ro8eWmhS5pd62x9LcGazp2K/U2Z8aoaDer4KR\n1FX755jm\n", "tvx71cmxwaI=\n"));
            } else {
                if (!m209902.f30891.equals(StringFog.decrypt("VA==\n", "fERkALPvhKw=\n"))) {
                    this.f33810--;
                    return m20979(new C4403(abstractC4631, str));
                }
            }
            return m20979(new C4150(abstractC4631, str, arrayList, m20993(list, StringFog.decrypt("Rg==\n", "b10JqswMKDo=\n"), new C4698(this))));
        }
        throw new C4459(this.f33809, StringFog.decrypt("nspeyfg2hhf720rJ9TaKFbLXXIz5N5dTvN1ajA==\n", "27IurJtC43M=\n") + m20990, null);
    }

    /* renamed from: ﾒ */
    public static Pair m20977(C4695 c4695, List list) {
        C3877r m20990 = c4695.m20990(list);
        if (m20990.f30892 == EnumC3874q.f30885) {
            String str = m20990.f30891;
            c4695.m20994(c4695.m20990(list), StringFog.decrypt("qw==\n", "kZvuRGBUiKM=\n"), str, StringFog.decrypt("EIDUT5RU2ARagNNOwVPZXRiWm0fbU9ESDZbfAdZGnRxahdpNwVqdHByH3lOUGIda\n", "evO7IbQ/vX0=\n"));
            return new Pair(str, c4695.m20986(list));
        }
        throw new C4459(c4695.f33809, StringFog.decrypt("YnFFvwwYCuQHWkGoBgIIoEV8QfoIAxug\n", "Jwk12m9sb4A=\n") + m20990, null);
    }

    /* renamed from: ﾒ */
    public final ArrayList m20993(List list, String str, InterfaceC4696 interfaceC4696) {
        ArrayList arrayList = new ArrayList();
        if (!m20990(list).f30891.equals(str)) {
            this.f33810--;
            arrayList.add(interfaceC4696.mo20997(list));
            C3877r m20990 = m20990(list);
            while (m20990.f30891.equals(StringFog.decrypt("PA==\n", "EC7AMUEcLg4=\n"))) {
                arrayList.add(interfaceC4696.mo20997(list));
                m20990 = m20990(list);
            }
            m20994(m20990, str, arrayList, AbstractC4697.m20998("Jw==\n", "AHKr4bcIkq4=\n", AbstractC4229.m20707("NglNZ+fVba8vDFozoshh4C0JSnvngQ==\n", "WmA+E8emBcA=\n", new StringBuilder(), str)));
        }
        return arrayList;
    }

    /* renamed from: ﾒ */
    public final C3877r m20990(List list) {
        try {
            if (this.f33810 < list.size()) {
                int i = this.f33810;
                this.f33810 = i + 1;
                return (C3877r) list.get(i);
            }
            throw new C4459(this.f33809, StringFog.decrypt("jLGgzJNkPpS8u+XRjWV9j7//sduIZDOT\n", "2d/FtOMBXeA=\n"), null);
        } catch (Exception e) {
            throw new C4459(this.f33809, StringFog.decrypt("J6CwDjmVl1gM+KQDII2bFwW9px8gj5kXDL2rH2mVkVwHtg==\n", "YtjTa0nh/jc=\n"), e);
        }
    }

    /* renamed from: ﾒ */
    public final void m20996(ArrayList arrayList, String str, String str2) {
        m20994(m20990((List) arrayList), str, (Object) null, str2);
    }

    /* renamed from: ﾒ */
    public static String m20980(String str, String str2, Object obj, String str3) {
        String str4;
        if (obj != null) {
            str4 = StringFog.decrypt("Iux4YY3z2w==\n", "Ao0eFeiB+7U=\n") + obj;
        } else {
            str4 = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("r1kNdQJ+l2PK\n", "6iF9EGEK8gc=\n"));
        sb.append(str);
        sb.append(str4);
        StringBuilder m20707 = AbstractC4229.m20707("S7fmOUapQ6oOvOUoAvs=\n", "a9WTTWbbJsk=\n", sb, str2);
        m20707.append(str3 != null ? MA2.m4662k("lMH/\n", "tOzfbHh+OTA=\n", str3) : "");
        return m20707.toString();
    }

    /* renamed from: ﾇ */
    public final AbstractC4631 m20989(List list) {
        char c;
        AbstractC4631 m20982 = m20982(list);
        if (this.f33810 >= list.size()) {
            return m20982;
        }
        String str = m20990(list).f30891;
        int hashCode = str.hashCode();
        if (hashCode == 60) {
            if (str.equals(StringFog.decrypt("MQ==\n", "DeSwKgkgcYQ=\n"))) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 62) {
            if (str.equals(StringFog.decrypt("wg==\n", "/OEFdHUH1y4=\n"))) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 1084) {
            if (str.equals(StringFog.decrypt("PpI=\n", "H68o2Uditn4=\n"))) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 1921) {
            if (str.equals(StringFog.decrypt("PkM=\n", "An5Rkx8LuFA=\n"))) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode != 1952) {
            if (hashCode == 1983 && str.equals(StringFog.decrypt("vWM=\n", "g14lfl/uTPc=\n"))) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str.equals(StringFog.decrypt("jp8=\n", "s6JqO13F7vc=\n"))) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return m20979(new C4832(m20982, m20989(list)));
        }
        if (c == 1) {
            return m20979(new C4524(m20982, m20989(list)));
        }
        if (c == 2) {
            return m20979(new C4482(m20982, m20989(list)));
        }
        if (c == 3) {
            return m20979(new C4421(m20982, m20989(list)));
        }
        if (c == 4) {
            return m20979(new C4407(m20982, m20989(list)));
        }
        if (c != 5) {
            this.f33810--;
            return m20982;
        }
        return m20979(new C4420(m20982, m20989(list)));
    }

    /* renamed from: ﾒ */
    public final void m20995(String str) {
        throw new C4459(this.f33809, str, null);
    }
}
