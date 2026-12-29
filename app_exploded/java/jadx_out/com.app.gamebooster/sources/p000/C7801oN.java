package p000;

import android.content.Context;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.ironsource.C3463Je;
import com.ironsource.C3597R5;
import com.ironsource.InterfaceC3727Y9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.imap.IMAP;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.net.telnet.TelnetCommand;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: oN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7801oN {

    /* renamed from: a */
    public final Context f53948a;

    /* renamed from: b */
    public final HashMap f53949b;

    /* renamed from: c */
    public final int f53950c;

    /* renamed from: d */
    public final Clock f53951d;

    /* renamed from: e */
    public final boolean f53952e;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C7801oN(Context context) {
        int[] iArr;
        this.f53948a = context == null ? null : context.getApplicationContext();
        String countryCode = Util.getCountryCode(context);
        C11081gG1 c11081gG1 = C7885pN.f54763n;
        countryCode.getClass();
        char c = 65535;
        switch (countryCode.hashCode()) {
            case 2083:
                if (countryCode.equals("AD")) {
                    c = 0;
                    break;
                }
                break;
            case 2084:
                if (countryCode.equals("AE")) {
                    c = 1;
                    break;
                }
                break;
            case 2085:
                if (countryCode.equals("AF")) {
                    c = 2;
                    break;
                }
                break;
            case 2086:
                if (countryCode.equals("AG")) {
                    c = 3;
                    break;
                }
                break;
            case 2088:
                if (countryCode.equals("AI")) {
                    c = 4;
                    break;
                }
                break;
            case 2091:
                if (countryCode.equals("AL")) {
                    c = 5;
                    break;
                }
                break;
            case 2092:
                if (countryCode.equals("AM")) {
                    c = 6;
                    break;
                }
                break;
            case 2094:
                if (countryCode.equals("AO")) {
                    c = 7;
                    break;
                }
                break;
            case 2096:
                if (countryCode.equals("AQ")) {
                    c = '\b';
                    break;
                }
                break;
            case 2097:
                if (countryCode.equals("AR")) {
                    c = '\t';
                    break;
                }
                break;
            case 2098:
                if (countryCode.equals("AS")) {
                    c = '\n';
                    break;
                }
                break;
            case 2099:
                if (countryCode.equals("AT")) {
                    c = 11;
                    break;
                }
                break;
            case C3463Je.f28779g /* 2100 */:
                if (countryCode.equals("AU")) {
                    c = '\f';
                    break;
                }
                break;
            case 2102:
                if (countryCode.equals("AW")) {
                    c = '\r';
                    break;
                }
                break;
            case 2103:
                if (countryCode.equals("AX")) {
                    c = 14;
                    break;
                }
                break;
            case 2105:
                if (countryCode.equals("AZ")) {
                    c = 15;
                    break;
                }
                break;
            case 2111:
                if (countryCode.equals("BA")) {
                    c = 16;
                    break;
                }
                break;
            case 2112:
                if (countryCode.equals("BB")) {
                    c = 17;
                    break;
                }
                break;
            case 2114:
                if (countryCode.equals("BD")) {
                    c = 18;
                    break;
                }
                break;
            case 2115:
                if (countryCode.equals("BE")) {
                    c = 19;
                    break;
                }
                break;
            case 2116:
                if (countryCode.equals("BF")) {
                    c = 20;
                    break;
                }
                break;
            case 2117:
                if (countryCode.equals("BG")) {
                    c = 21;
                    break;
                }
                break;
            case 2118:
                if (countryCode.equals("BH")) {
                    c = 22;
                    break;
                }
                break;
            case 2119:
                if (countryCode.equals("BI")) {
                    c = 23;
                    break;
                }
                break;
            case 2120:
                if (countryCode.equals("BJ")) {
                    c = 24;
                    break;
                }
                break;
            case 2122:
                if (countryCode.equals("BL")) {
                    c = 25;
                    break;
                }
                break;
            case 2123:
                if (countryCode.equals("BM")) {
                    c = 26;
                    break;
                }
                break;
            case 2124:
                if (countryCode.equals("BN")) {
                    c = 27;
                    break;
                }
                break;
            case 2125:
                if (countryCode.equals("BO")) {
                    c = 28;
                    break;
                }
                break;
            case 2127:
                if (countryCode.equals("BQ")) {
                    c = 29;
                    break;
                }
                break;
            case 2128:
                if (countryCode.equals("BR")) {
                    c = 30;
                    break;
                }
                break;
            case 2129:
                if (countryCode.equals("BS")) {
                    c = 31;
                    break;
                }
                break;
            case 2130:
                if (countryCode.equals("BT")) {
                    c = ' ';
                    break;
                }
                break;
            case 2133:
                if (countryCode.equals("BW")) {
                    c = '!';
                    break;
                }
                break;
            case 2135:
                if (countryCode.equals("BY")) {
                    c = '\"';
                    break;
                }
                break;
            case 2136:
                if (countryCode.equals("BZ")) {
                    c = '#';
                    break;
                }
                break;
            case 2142:
                if (countryCode.equals("CA")) {
                    c = '$';
                    break;
                }
                break;
            case 2145:
                if (countryCode.equals("CD")) {
                    c = '%';
                    break;
                }
                break;
            case 2147:
                if (countryCode.equals("CF")) {
                    c = '&';
                    break;
                }
                break;
            case 2148:
                if (countryCode.equals("CG")) {
                    c = '\'';
                    break;
                }
                break;
            case 2149:
                if (countryCode.equals("CH")) {
                    c = '(';
                    break;
                }
                break;
            case 2150:
                if (countryCode.equals("CI")) {
                    c = ')';
                    break;
                }
                break;
            case 2152:
                if (countryCode.equals("CK")) {
                    c = '*';
                    break;
                }
                break;
            case 2153:
                if (countryCode.equals("CL")) {
                    c = '+';
                    break;
                }
                break;
            case 2154:
                if (countryCode.equals("CM")) {
                    c = ',';
                    break;
                }
                break;
            case 2155:
                if (countryCode.equals("CN")) {
                    c = '-';
                    break;
                }
                break;
            case 2156:
                if (countryCode.equals("CO")) {
                    c = FilenameUtils.EXTENSION_SEPARATOR;
                    break;
                }
                break;
            case 2159:
                if (countryCode.equals("CR")) {
                    c = IOUtils.DIR_SEPARATOR_UNIX;
                    break;
                }
                break;
            case 2162:
                if (countryCode.equals("CU")) {
                    c = '0';
                    break;
                }
                break;
            case 2163:
                if (countryCode.equals("CV")) {
                    c = '1';
                    break;
                }
                break;
            case 2164:
                if (countryCode.equals("CW")) {
                    c = '2';
                    break;
                }
                break;
            case 2165:
                if (countryCode.equals("CX")) {
                    c = '3';
                    break;
                }
                break;
            case 2166:
                if (countryCode.equals("CY")) {
                    c = '4';
                    break;
                }
                break;
            case 2167:
                if (countryCode.equals("CZ")) {
                    c = '5';
                    break;
                }
                break;
            case 2177:
                if (countryCode.equals("DE")) {
                    c = '6';
                    break;
                }
                break;
            case 2182:
                if (countryCode.equals("DJ")) {
                    c = '7';
                    break;
                }
                break;
            case 2183:
                if (countryCode.equals("DK")) {
                    c = '8';
                    break;
                }
                break;
            case 2185:
                if (countryCode.equals("DM")) {
                    c = '9';
                    break;
                }
                break;
            case 2187:
                if (countryCode.equals("DO")) {
                    c = ':';
                    break;
                }
                break;
            case 2198:
                if (countryCode.equals("DZ")) {
                    c = ';';
                    break;
                }
                break;
            case 2206:
                if (countryCode.equals("EC")) {
                    c = '<';
                    break;
                }
                break;
            case 2208:
                if (countryCode.equals("EE")) {
                    c = C3597R5.f29677U;
                    break;
                }
                break;
            case InterfaceC3727Y9.a.f30241e /* 2210 */:
                if (countryCode.equals("EG")) {
                    c = '>';
                    break;
                }
                break;
            case 2221:
                if (countryCode.equals("ER")) {
                    c = '?';
                    break;
                }
                break;
            case 2222:
                if (countryCode.equals("ES")) {
                    c = '@';
                    break;
                }
                break;
            case 2223:
                if (countryCode.equals("ET")) {
                    c = 'A';
                    break;
                }
                break;
            case 2243:
                if (countryCode.equals("FI")) {
                    c = 'B';
                    break;
                }
                break;
            case 2244:
                if (countryCode.equals("FJ")) {
                    c = 'C';
                    break;
                }
                break;
            case 2245:
                if (countryCode.equals("FK")) {
                    c = 'D';
                    break;
                }
                break;
            case 2247:
                if (countryCode.equals("FM")) {
                    c = 'E';
                    break;
                }
                break;
            case 2249:
                if (countryCode.equals("FO")) {
                    c = 'F';
                    break;
                }
                break;
            case 2252:
                if (countryCode.equals("FR")) {
                    c = 'G';
                    break;
                }
                break;
            case 2266:
                if (countryCode.equals("GA")) {
                    c = 'H';
                    break;
                }
                break;
            case 2267:
                if (countryCode.equals("GB")) {
                    c = 'I';
                    break;
                }
                break;
            case 2269:
                if (countryCode.equals("GD")) {
                    c = 'J';
                    break;
                }
                break;
            case 2270:
                if (countryCode.equals("GE")) {
                    c = 'K';
                    break;
                }
                break;
            case 2271:
                if (countryCode.equals("GF")) {
                    c = 'L';
                    break;
                }
                break;
            case 2272:
                if (countryCode.equals("GG")) {
                    c = 'M';
                    break;
                }
                break;
            case 2273:
                if (countryCode.equals("GH")) {
                    c = 'N';
                    break;
                }
                break;
            case 2274:
                if (countryCode.equals("GI")) {
                    c = 'O';
                    break;
                }
                break;
            case 2277:
                if (countryCode.equals("GL")) {
                    c = 'P';
                    break;
                }
                break;
            case 2278:
                if (countryCode.equals("GM")) {
                    c = 'Q';
                    break;
                }
                break;
            case 2279:
                if (countryCode.equals("GN")) {
                    c = 'R';
                    break;
                }
                break;
            case 2281:
                if (countryCode.equals("GP")) {
                    c = 'S';
                    break;
                }
                break;
            case 2282:
                if (countryCode.equals("GQ")) {
                    c = 'T';
                    break;
                }
                break;
            case 2283:
                if (countryCode.equals("GR")) {
                    c = 'U';
                    break;
                }
                break;
            case 2285:
                if (countryCode.equals("GT")) {
                    c = 'V';
                    break;
                }
                break;
            case 2286:
                if (countryCode.equals("GU")) {
                    c = 'W';
                    break;
                }
                break;
            case 2288:
                if (countryCode.equals("GW")) {
                    c = 'X';
                    break;
                }
                break;
            case 2290:
                if (countryCode.equals("GY")) {
                    c = 'Y';
                    break;
                }
                break;
            case 2307:
                if (countryCode.equals("HK")) {
                    c = 'Z';
                    break;
                }
                break;
            case 2314:
                if (countryCode.equals("HR")) {
                    c = '[';
                    break;
                }
                break;
            case 2316:
                if (countryCode.equals("HT")) {
                    c = IOUtils.DIR_SEPARATOR_WINDOWS;
                    break;
                }
                break;
            case 2317:
                if (countryCode.equals("HU")) {
                    c = ']';
                    break;
                }
                break;
            case 2331:
                if (countryCode.equals("ID")) {
                    c = '^';
                    break;
                }
                break;
            case 2332:
                if (countryCode.equals("IE")) {
                    c = '_';
                    break;
                }
                break;
            case 2339:
                if (countryCode.equals("IL")) {
                    c = '`';
                    break;
                }
                break;
            case 2340:
                if (countryCode.equals("IM")) {
                    c = 'a';
                    break;
                }
                break;
            case 2341:
                if (countryCode.equals("IN")) {
                    c = 'b';
                    break;
                }
                break;
            case 2342:
                if (countryCode.equals("IO")) {
                    c = 'c';
                    break;
                }
                break;
            case 2344:
                if (countryCode.equals("IQ")) {
                    c = 'd';
                    break;
                }
                break;
            case 2345:
                if (countryCode.equals("IR")) {
                    c = 'e';
                    break;
                }
                break;
            case 2346:
                if (countryCode.equals(IronSourceConstants.INTERSTITIAL_EVENT_TYPE)) {
                    c = 'f';
                    break;
                }
                break;
            case 2347:
                if (countryCode.equals("IT")) {
                    c = 'g';
                    break;
                }
                break;
            case 2363:
                if (countryCode.equals("JE")) {
                    c = 'h';
                    break;
                }
                break;
            case 2371:
                if (countryCode.equals("JM")) {
                    c = 'i';
                    break;
                }
                break;
            case 2373:
                if (countryCode.equals("JO")) {
                    c = 'j';
                    break;
                }
                break;
            case 2374:
                if (countryCode.equals("JP")) {
                    c = 'k';
                    break;
                }
                break;
            case 2394:
                if (countryCode.equals("KE")) {
                    c = 'l';
                    break;
                }
                break;
            case 2396:
                if (countryCode.equals("KG")) {
                    c = 'm';
                    break;
                }
                break;
            case 2397:
                if (countryCode.equals("KH")) {
                    c = 'n';
                    break;
                }
                break;
            case 2398:
                if (countryCode.equals("KI")) {
                    c = 'o';
                    break;
                }
                break;
            case 2402:
                if (countryCode.equals("KM")) {
                    c = 'p';
                    break;
                }
                break;
            case 2403:
                if (countryCode.equals("KN")) {
                    c = 'q';
                    break;
                }
                break;
            case 2407:
                if (countryCode.equals("KR")) {
                    c = 'r';
                    break;
                }
                break;
            case 2412:
                if (countryCode.equals("KW")) {
                    c = 's';
                    break;
                }
                break;
            case 2414:
                if (countryCode.equals("KY")) {
                    c = 't';
                    break;
                }
                break;
            case 2415:
                if (countryCode.equals("KZ")) {
                    c = 'u';
                    break;
                }
                break;
            case 2421:
                if (countryCode.equals("LA")) {
                    c = 'v';
                    break;
                }
                break;
            case 2422:
                if (countryCode.equals("LB")) {
                    c = 'w';
                    break;
                }
                break;
            case 2423:
                if (countryCode.equals("LC")) {
                    c = 'x';
                    break;
                }
                break;
            case 2429:
                if (countryCode.equals("LI")) {
                    c = 'y';
                    break;
                }
                break;
            case 2431:
                if (countryCode.equals("LK")) {
                    c = 'z';
                    break;
                }
                break;
            case 2438:
                if (countryCode.equals("LR")) {
                    c = '{';
                    break;
                }
                break;
            case 2439:
                if (countryCode.equals("LS")) {
                    c = '|';
                    break;
                }
                break;
            case 2440:
                if (countryCode.equals("LT")) {
                    c = '}';
                    break;
                }
                break;
            case 2441:
                if (countryCode.equals("LU")) {
                    c = '~';
                    break;
                }
                break;
            case 2442:
                if (countryCode.equals("LV")) {
                    c = 127;
                    break;
                }
                break;
            case 2445:
                if (countryCode.equals("LY")) {
                    c = 128;
                    break;
                }
                break;
            case 2452:
                if (countryCode.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_MA)) {
                    c = 129;
                    break;
                }
                break;
            case 2454:
                if (countryCode.equals("MC")) {
                    c = 130;
                    break;
                }
                break;
            case 2455:
                if (countryCode.equals("MD")) {
                    c = 131;
                    break;
                }
                break;
            case 2456:
                if (countryCode.equals("ME")) {
                    c = 132;
                    break;
                }
                break;
            case 2457:
                if (countryCode.equals("MF")) {
                    c = 133;
                    break;
                }
                break;
            case 2458:
                if (countryCode.equals("MG")) {
                    c = 134;
                    break;
                }
                break;
            case 2459:
                if (countryCode.equals("MH")) {
                    c = 135;
                    break;
                }
                break;
            case 2462:
                if (countryCode.equals("MK")) {
                    c = 136;
                    break;
                }
                break;
            case 2463:
                if (countryCode.equals("ML")) {
                    c = 137;
                    break;
                }
                break;
            case 2464:
                if (countryCode.equals("MM")) {
                    c = 138;
                    break;
                }
                break;
            case 2465:
                if (countryCode.equals("MN")) {
                    c = 139;
                    break;
                }
                break;
            case 2466:
                if (countryCode.equals("MO")) {
                    c = 140;
                    break;
                }
                break;
            case 2467:
                if (countryCode.equals("MP")) {
                    c = 141;
                    break;
                }
                break;
            case 2468:
                if (countryCode.equals("MQ")) {
                    c = 142;
                    break;
                }
                break;
            case 2469:
                if (countryCode.equals("MR")) {
                    c = 143;
                    break;
                }
                break;
            case 2470:
                if (countryCode.equals("MS")) {
                    c = 144;
                    break;
                }
                break;
            case 2471:
                if (countryCode.equals("MT")) {
                    c = 145;
                    break;
                }
                break;
            case 2472:
                if (countryCode.equals("MU")) {
                    c = 146;
                    break;
                }
                break;
            case 2473:
                if (countryCode.equals("MV")) {
                    c = 147;
                    break;
                }
                break;
            case 2474:
                if (countryCode.equals("MW")) {
                    c = 148;
                    break;
                }
                break;
            case 2475:
                if (countryCode.equals("MX")) {
                    c = 149;
                    break;
                }
                break;
            case 2476:
                if (countryCode.equals("MY")) {
                    c = 150;
                    break;
                }
                break;
            case 2477:
                if (countryCode.equals("MZ")) {
                    c = 151;
                    break;
                }
                break;
            case 2483:
                if (countryCode.equals("NA")) {
                    c = 152;
                    break;
                }
                break;
            case 2485:
                if (countryCode.equals("NC")) {
                    c = 153;
                    break;
                }
                break;
            case 2487:
                if (countryCode.equals("NE")) {
                    c = 154;
                    break;
                }
                break;
            case 2488:
                if (countryCode.equals("NF")) {
                    c = 155;
                    break;
                }
                break;
            case 2489:
                if (countryCode.equals("NG")) {
                    c = 156;
                    break;
                }
                break;
            case 2491:
                if (countryCode.equals("NI")) {
                    c = 157;
                    break;
                }
                break;
            case 2494:
                if (countryCode.equals("NL")) {
                    c = 158;
                    break;
                }
                break;
            case 2497:
                if (countryCode.equals("NO")) {
                    c = 159;
                    break;
                }
                break;
            case 2498:
                if (countryCode.equals("NP")) {
                    c = 160;
                    break;
                }
                break;
            case UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL /* 2500 */:
                if (countryCode.equals("NR")) {
                    c = 161;
                    break;
                }
                break;
            case InterfaceC3727Y9.b.f30251e /* 2503 */:
                if (countryCode.equals("NU")) {
                    c = 162;
                    break;
                }
                break;
            case 2508:
                if (countryCode.equals("NZ")) {
                    c = 163;
                    break;
                }
                break;
            case 2526:
                if (countryCode.equals("OM")) {
                    c = 164;
                    break;
                }
                break;
            case 2545:
                if (countryCode.equals("PA")) {
                    c = 165;
                    break;
                }
                break;
            case 2549:
                if (countryCode.equals("PE")) {
                    c = 166;
                    break;
                }
                break;
            case 2550:
                if (countryCode.equals("PF")) {
                    c = 167;
                    break;
                }
                break;
            case 2551:
                if (countryCode.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_PG)) {
                    c = 168;
                    break;
                }
                break;
            case 2552:
                if (countryCode.equals("PH")) {
                    c = 169;
                    break;
                }
                break;
            case 2555:
                if (countryCode.equals("PK")) {
                    c = 170;
                    break;
                }
                break;
            case 2556:
                if (countryCode.equals("PL")) {
                    c = 171;
                    break;
                }
                break;
            case 2557:
                if (countryCode.equals("PM")) {
                    c = 172;
                    break;
                }
                break;
            case 2562:
                if (countryCode.equals("PR")) {
                    c = 173;
                    break;
                }
                break;
            case 2563:
                if (countryCode.equals("PS")) {
                    c = 174;
                    break;
                }
                break;
            case 2564:
                if (countryCode.equals("PT")) {
                    c = 175;
                    break;
                }
                break;
            case 2567:
                if (countryCode.equals("PW")) {
                    c = 176;
                    break;
                }
                break;
            case 2569:
                if (countryCode.equals("PY")) {
                    c = 177;
                    break;
                }
                break;
            case 2576:
                if (countryCode.equals("QA")) {
                    c = 178;
                    break;
                }
                break;
            case 2611:
                if (countryCode.equals("RE")) {
                    c = 179;
                    break;
                }
                break;
            case 2621:
                if (countryCode.equals("RO")) {
                    c = 180;
                    break;
                }
                break;
            case 2625:
                if (countryCode.equals("RS")) {
                    c = 181;
                    break;
                }
                break;
            case 2627:
                if (countryCode.equals("RU")) {
                    c = 182;
                    break;
                }
                break;
            case 2629:
                if (countryCode.equals("RW")) {
                    c = 183;
                    break;
                }
                break;
            case 2638:
                if (countryCode.equals("SA")) {
                    c = 184;
                    break;
                }
                break;
            case 2639:
                if (countryCode.equals("SB")) {
                    c = 185;
                    break;
                }
                break;
            case 2640:
                if (countryCode.equals("SC")) {
                    c = 186;
                    break;
                }
                break;
            case 2641:
                if (countryCode.equals("SD")) {
                    c = 187;
                    break;
                }
                break;
            case 2642:
                if (countryCode.equals("SE")) {
                    c = 188;
                    break;
                }
                break;
            case 2644:
                if (countryCode.equals("SG")) {
                    c = 189;
                    break;
                }
                break;
            case 2645:
                if (countryCode.equals("SH")) {
                    c = 190;
                    break;
                }
                break;
            case 2646:
                if (countryCode.equals("SI")) {
                    c = 191;
                    break;
                }
                break;
            case 2647:
                if (countryCode.equals("SJ")) {
                    c = 192;
                    break;
                }
                break;
            case 2648:
                if (countryCode.equals("SK")) {
                    c = 193;
                    break;
                }
                break;
            case 2649:
                if (countryCode.equals("SL")) {
                    c = 194;
                    break;
                }
                break;
            case 2650:
                if (countryCode.equals("SM")) {
                    c = 195;
                    break;
                }
                break;
            case 2651:
                if (countryCode.equals("SN")) {
                    c = 196;
                    break;
                }
                break;
            case 2652:
                if (countryCode.equals("SO")) {
                    c = 197;
                    break;
                }
                break;
            case 2655:
                if (countryCode.equals("SR")) {
                    c = 198;
                    break;
                }
                break;
            case 2656:
                if (countryCode.equals("SS")) {
                    c = 199;
                    break;
                }
                break;
            case 2657:
                if (countryCode.equals("ST")) {
                    c = 200;
                    break;
                }
                break;
            case 2659:
                if (countryCode.equals("SV")) {
                    c = 201;
                    break;
                }
                break;
            case 2661:
                if (countryCode.equals("SX")) {
                    c = 202;
                    break;
                }
                break;
            case 2662:
                if (countryCode.equals("SY")) {
                    c = 203;
                    break;
                }
                break;
            case 2663:
                if (countryCode.equals("SZ")) {
                    c = 204;
                    break;
                }
                break;
            case 2671:
                if (countryCode.equals("TC")) {
                    c = 205;
                    break;
                }
                break;
            case 2672:
                if (countryCode.equals("TD")) {
                    c = 206;
                    break;
                }
                break;
            case 2675:
                if (countryCode.equals("TG")) {
                    c = 207;
                    break;
                }
                break;
            case 2676:
                if (countryCode.equals("TH")) {
                    c = 208;
                    break;
                }
                break;
            case 2678:
                if (countryCode.equals("TJ")) {
                    c = 209;
                    break;
                }
                break;
            case 2680:
                if (countryCode.equals("TL")) {
                    c = 210;
                    break;
                }
                break;
            case 2681:
                if (countryCode.equals("TM")) {
                    c = 211;
                    break;
                }
                break;
            case 2682:
                if (countryCode.equals("TN")) {
                    c = 212;
                    break;
                }
                break;
            case 2683:
                if (countryCode.equals("TO")) {
                    c = 213;
                    break;
                }
                break;
            case 2686:
                if (countryCode.equals("TR")) {
                    c = 214;
                    break;
                }
                break;
            case 2688:
                if (countryCode.equals("TT")) {
                    c = 215;
                    break;
                }
                break;
            case 2690:
                if (countryCode.equals("TV")) {
                    c = 216;
                    break;
                }
                break;
            case 2691:
                if (countryCode.equals("TW")) {
                    c = 217;
                    break;
                }
                break;
            case 2694:
                if (countryCode.equals("TZ")) {
                    c = 218;
                    break;
                }
                break;
            case 2700:
                if (countryCode.equals("UA")) {
                    c = 219;
                    break;
                }
                break;
            case 2706:
                if (countryCode.equals("UG")) {
                    c = 220;
                    break;
                }
                break;
            case 2718:
                if (countryCode.equals("US")) {
                    c = 221;
                    break;
                }
                break;
            case 2724:
                if (countryCode.equals("UY")) {
                    c = 222;
                    break;
                }
                break;
            case 2725:
                if (countryCode.equals("UZ")) {
                    c = 223;
                    break;
                }
                break;
            case 2731:
                if (countryCode.equals("VA")) {
                    c = 224;
                    break;
                }
                break;
            case 2733:
                if (countryCode.equals("VC")) {
                    c = 225;
                    break;
                }
                break;
            case 2735:
                if (countryCode.equals("VE")) {
                    c = 226;
                    break;
                }
                break;
            case 2737:
                if (countryCode.equals("VG")) {
                    c = 227;
                    break;
                }
                break;
            case 2739:
                if (countryCode.equals("VI")) {
                    c = 228;
                    break;
                }
                break;
            case 2744:
                if (countryCode.equals("VN")) {
                    c = 229;
                    break;
                }
                break;
            case 2751:
                if (countryCode.equals("VU")) {
                    c = 230;
                    break;
                }
                break;
            case 2767:
                if (countryCode.equals("WF")) {
                    c = 231;
                    break;
                }
                break;
            case 2780:
                if (countryCode.equals("WS")) {
                    c = 232;
                    break;
                }
                break;
            case 2803:
                if (countryCode.equals("XK")) {
                    c = 233;
                    break;
                }
                break;
            case 2828:
                if (countryCode.equals("YE")) {
                    c = 234;
                    break;
                }
                break;
            case 2843:
                if (countryCode.equals("YT")) {
                    c = 235;
                    break;
                }
                break;
            case 2855:
                if (countryCode.equals("ZA")) {
                    c = 236;
                    break;
                }
                break;
            case 2867:
                if (countryCode.equals("ZM")) {
                    c = 237;
                    break;
                }
                break;
            case 2877:
                if (countryCode.equals("ZW")) {
                    c = 238;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 4:
            case 17:
            case 29:
            case '2':
            case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
            case 'q':
            case GZIP_ENCODE_ERROR_VALUE:
            case 202:
            case 225:
                iArr = new int[]{1, 2, 0, 0, 2, 2};
                break;
            case 1:
                iArr = new int[]{1, 4, 2, 3, 4, 1};
                break;
            case 2:
            case 204:
                iArr = new int[]{4, 4, 3, 4, 2, 2};
                break;
            case 3:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                iArr = new int[]{2, 4, 3, 4, 2, 2};
                break;
            case 5:
                iArr = new int[]{1, 1, 1, 2, 2, 2};
                break;
            case 6:
            case 165:
                iArr = new int[]{2, 3, 2, 3, 2, 2};
                break;
            case 7:
                iArr = new int[]{3, 4, 4, 3, 2, 2};
                break;
            case '\b':
            case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
            case 162:
            case 186:
            case 190:
                iArr = new int[]{4, 2, 2, 2, 2, 2};
                break;
            case '\t':
                iArr = new int[]{2, 2, 2, 2, 1, 2};
                break;
            case '\n':
                iArr = new int[]{2, 2, 3, 3, 2, 2};
                break;
            case 11:
            case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
            case ']':
            case 'f':
            case 127:
            case 145:
            case 188:
                iArr = new int[]{0, 0, 0, 0, 0, 2};
                break;
            case '\f':
                iArr = new int[]{0, 3, 1, 1, 3, 0};
                break;
            case '\r':
                iArr = new int[]{2, 2, 3, 4, 2, 2};
                break;
            case 14:
            case AD_REWARD_USER_VALUE:
            case TPAT_ERROR_VALUE:
            case 144:
            case 172:
            case 195:
            case AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE:
                iArr = new int[]{0, 2, 2, 2, 2, 2};
                break;
            case 15:
            case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
            case 128:
            case 194:
                iArr = new int[]{4, 2, 3, 3, 2, 2};
                break;
            case 16:
            case INVALID_REQUEST_BUILDER_ERROR_VALUE:
            case 214:
                iArr = new int[]{1, 1, 1, 1, 2, 2};
                break;
            case 18:
                iArr = new int[]{2, 1, 3, 2, 4, 2};
                break;
            case 19:
                iArr = new int[]{0, 0, 1, 0, 1, 2};
                break;
            case 20:
            case 187:
            case 203:
            case 206:
                iArr = new int[]{4, 3, 4, 4, 2, 2};
                break;
            case 21:
            case 175:
            case 191:
                iArr = new int[]{0, 0, 0, 0, 1, 2};
                break;
            case 22:
                iArr = new int[]{1, 3, 1, 3, 4, 2};
                break;
            case 23:
            case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
            case NATIVE_AD_CREATIVE_SIZE_VALUE:
            case 154:
            case 226:
            case FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE /* 234 */:
                iArr = new int[]{4, 4, 4, 4, 2, 2};
                break;
            case 24:
                iArr = new int[]{4, 4, 2, 3, 2, 2};
                break;
            case 25:
            case 141:
            case 177:
                iArr = new int[]{1, 2, 2, 2, 2, 2};
                break;
            case 26:
                iArr = new int[]{0, 2, 0, 0, 2, 2};
                break;
            case 27:
                iArr = new int[]{3, 2, 0, 0, 2, 2};
                break;
            case 28:
                iArr = new int[]{1, 2, 4, 4, 2, 2};
                break;
            case 30:
                iArr = new int[]{1, 1, 1, 1, 2, 4};
                break;
            case 31:
                iArr = new int[]{3, 2, 1, 1, 2, 2};
                break;
            case ' ':
                iArr = new int[]{3, 1, 2, 2, 3, 2};
                break;
            case '!':
                iArr = new int[]{3, 2, 1, 0, 2, 2};
                break;
            case '\"':
                iArr = new int[]{1, 2, 3, 3, 2, 2};
                break;
            case '#':
            case '*':
                iArr = new int[]{2, 2, 2, 1, 2, 2};
                break;
            case '$':
            case MRAID_JS_COPY_FAILED_VALUE:
                iArr = new int[]{0, 2, 1, 2, 3, 3};
                break;
            case '%':
            case TPAT_RETRY_FAILED_VALUE:
                iArr = new int[]{3, 3, 2, 2, 2, 2};
                break;
            case '&':
                iArr = new int[]{4, 2, 4, 2, 2, 2};
                break;
            case '\'':
            case '>':
            case STORE_REGION_CODE_ERROR_VALUE:
                iArr = new int[]{3, 4, 3, 3, 2, 2};
                break;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                iArr = new int[]{0, 1, 0, 0, 0, 2};
                break;
            case '+':
            case INVALID_BID_PAYLOAD_VALUE:
                iArr = new int[]{0, 1, 2, 2, 2, 2};
                break;
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
            case IMAP.DEFAULT_PORT /* 143 */:
                iArr = new int[]{4, 3, 3, 4, 2, 2};
                break;
            case SDK_INIT_API_VALUE:
                iArr = new int[]{2, 0, 1, 1, 3, 1};
                break;
            case AD_START_EVENT_VALUE:
                iArr = new int[]{2, 3, 3, 2, 2, 2};
                break;
            case AD_CLICK_EVENT_VALUE:
            case 157:
                iArr = new int[]{2, 4, 4, 4, 2, 2};
                break;
            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
            case 'o':
            case 161:
            case AD_NOT_LOADED_VALUE:
                iArr = new int[]{4, 2, 4, 4, 2, 2};
                break;
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                iArr = new int[]{2, 3, 0, 1, 2, 2};
                break;
            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                iArr = new int[]{1, 0, 1, 0, 0, 2};
                break;
            case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                iArr = new int[]{0, 0, 2, 0, 1, 2};
                break;
            case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                iArr = new int[]{0, 1, 4, 2, 2, 1};
                break;
            case AD_VISIBILITY_VALUE:
                iArr = new int[]{0, 0, 2, 0, 0, 2};
                break;
            case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case '{':
                iArr = new int[]{3, 4, 4, 4, 2, 2};
                break;
            case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
            case INVALID_JSON_BID_PAYLOAD_VALUE:
                iArr = new int[]{3, 3, 4, 4, 2, 2};
                break;
            case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                iArr = new int[]{1, 3, 2, 1, 2, 2};
                break;
            case '@':
                iArr = new int[]{0, 0, 0, 0, 1, 0};
                break;
            case 'A':
                iArr = new int[]{4, 3, 4, 4, 4, 2};
                break;
            case BLACK_SCREEN_IS_DETECTED_VALUE:
                iArr = new int[]{0, 0, 0, 1, 0, 2};
                break;
            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                iArr = new int[]{3, 2, 2, 3, 2, 2};
                break;
            case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
            case 155:
            case 192:
                iArr = new int[]{3, 2, 2, 2, 2, 2};
                break;
            case 'E':
                iArr = new int[]{4, 2, 4, 0, 2, 2};
                break;
            case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
                iArr = new int[]{0, 2, 2, 0, 2, 2};
                break;
            case AD_VISIBLE_DURATION_MS_VALUE:
                iArr = new int[]{1, 1, 1, 1, 0, 2};
                break;
            case VM_TEMPLATE_CACHE_HIT_VALUE:
                iArr = new int[]{3, 4, 0, 0, 2, 2};
                break;
            case VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE:
                iArr = new int[]{1, 1, 3, 2, 2, 2};
                break;
            case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                iArr = new int[]{2, 2, 0, 0, 2, 2};
                break;
            case BANNER_SIZE_NEGOTIATED_VALUE:
                iArr = new int[]{1, 1, 0, 2, 2, 2};
                break;
            case DNS_OVER_HTTP_FLOW_VALUE:
                iArr = new int[]{3, 2, 3, 3, 2, 2};
                break;
            case TEMP_PLACEMENT_BID_LOAD_VALUE:
                iArr = new int[]{0, 2, 1, 1, 2, 2};
                break;
            case NATIVE_IMAGE_DOWNSAMPLED_VALUE:
                iArr = new int[]{3, 3, 3, 2, 2, 2};
                break;
            case 'O':
            case 'a':
            case 'h':
                iArr = new int[]{0, 2, 0, 1, 2, 2};
                break;
            case 'P':
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                iArr = new int[]{1, 2, 2, 0, 2, 2};
                break;
            case 'Q':
            case NNTPReply.DEBUG_OUTPUT /* 199 */:
                iArr = new int[]{4, 3, 2, 4, 2, 2};
                break;
            case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                iArr = new int[]{3, 4, 4, 2, 2, 2};
                break;
            case EMBEDDED_BROWSER_FALLBACK_VALUE:
                iArr = new int[]{2, 1, 1, 3, 2, 2};
                break;
            case EMBEDDED_BROWSER_APP_OPENED_VALUE:
                iArr = new int[]{1, 0, 0, 0, 1, 2};
                break;
            case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                iArr = new int[]{2, 1, 2, 1, 2, 2};
                break;
            case ILRD_SUBSCRIPTION_RESULT_VALUE:
                iArr = new int[]{2, 2, 4, 3, 3, 2};
                break;
            case ILRD_CALLBACK_RESULT_VALUE:
                iArr = new int[]{4, 4, 1, 2, 2, 2};
                break;
            case ILRD_DELIVERY_RESULT_VALUE:
                iArr = new int[]{3, 1, 1, 3, 2, 2};
                break;
            case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                iArr = new int[]{0, 1, 0, 1, 1, 0};
                break;
            case AD_UNPLAYED_AT_CLEANUP_VALUE:
            case INVALID_INDEX_URL_VALUE:
                iArr = new int[]{1, 0, 0, 0, 0, 2};
                break;
            case C5609l.f39863f /* 94 */:
                iArr = new int[]{3, 1, 3, 3, 2, 4};
                break;
            case '_':
                iArr = new int[]{1, 1, 1, 1, 1, 2};
                break;
            case '`':
                iArr = new int[]{1, 2, 2, 3, 4, 2};
                break;
            case 'b':
                iArr = new int[]{1, 1, 3, 2, 2, 3};
                break;
            case 'c':
                iArr = new int[]{3, 2, 2, 0, 2, 2};
                break;
            case 'd':
                iArr = new int[]{3, 2, 3, 2, 2, 2};
                break;
            case 'e':
                iArr = new int[]{4, 2, 3, 3, 4, 3};
                break;
            case 'g':
                iArr = new int[]{0, 1, 1, 2, 1, 2};
                break;
            case 'i':
                iArr = new int[]{2, 4, 3, 1, 2, 2};
                break;
            case 'k':
                iArr = new int[]{0, 3, 2, 3, 4, 2};
                break;
            case 'l':
                iArr = new int[]{3, 2, 1, 1, 1, 2};
                break;
            case 'm':
                iArr = new int[]{2, 1, 1, 2, 2, 2};
                break;
            case 'n':
                iArr = new int[]{1, 0, 4, 2, 2, 2};
                break;
            case 'p':
            case 230:
                iArr = new int[]{4, 3, 3, 2, 2, 2};
                break;
            case ASSET_WRITE_ERROR_VALUE:
                iArr = new int[]{0, 2, 2, 4, 4, 4};
                break;
            case ASSET_FAILED_STATUS_CODE_VALUE:
                iArr = new int[]{2, 1, 2, 2, 3, 2};
                break;
            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                iArr = new int[]{1, 2, 1, 3, 2, 2};
                break;
            case 'w':
                iArr = new int[]{3, 1, 1, 2, 2, 2};
                break;
            case 'x':
                iArr = new int[]{2, 2, 1, 1, 2, 2};
                break;
            case INVALID_ADS_ENDPOINT_VALUE:
            case CONFIG_REFRESH_FAILED_VALUE:
                iArr = new int[]{3, 2, 3, 3, 4, 2};
                break;
            case INVALID_LOG_ERROR_ENDPOINT_VALUE:
            case 168:
                iArr = new int[]{4, 3, 3, 3, 2, 2};
                break;
            case '}':
                iArr = new int[]{0, 1, 0, 1, 0, 2};
                break;
            case '~':
                iArr = new int[]{4, 0, 3, 2, 1, 3};
                break;
            case EMPTY_TPAT_ERROR_VALUE:
                iArr = new int[]{3, 3, 1, 1, 2, 2};
                break;
            case MRAID_JS_WRITE_FAILED_VALUE:
                iArr = new int[]{1, 0, 0, 0, 2, 2};
                break;
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                iArr = new int[]{2, 0, 0, 1, 3, 2};
                break;
            case OMSDK_JS_WRITE_FAILED_VALUE:
                iArr = new int[]{1, 2, 2, 3, 2, 2};
                break;
            case INVALID_CONFIG_RESPONSE_VALUE:
            case 211:
            case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
            case NNTPReply.NEW_NEWSGROUP_LIST_FOLLOWS /* 231 */:
                iArr = new int[]{4, 2, 2, 4, 2, 2};
                break;
            case PRIVACY_URL_ERROR_VALUE:
                iArr = new int[]{1, 0, 0, 1, 3, 2};
                break;
            case 139:
                iArr = new int[]{2, 0, 2, 2, 2, 2};
                break;
            case 140:
                iArr = new int[]{0, 2, 4, 4, 3, 1};
                break;
            case 142:
                iArr = new int[]{2, 1, 2, 3, 2, 2};
                break;
            case 146:
                iArr = new int[]{3, 1, 0, 2, 2, 2};
                break;
            case 147:
                iArr = new int[]{3, 2, 1, 3, 4, 2};
                break;
            case 148:
                iArr = new int[]{3, 2, 2, 1, 2, 2};
                break;
            case 149:
                iArr = new int[]{2, 4, 4, 4, 3, 2};
                break;
            case FTPReply.FILE_STATUS_OK /* 150 */:
                iArr = new int[]{1, 0, 4, 1, 1, 0};
                break;
            case 151:
            case 232:
                iArr = new int[]{3, 1, 2, 2, 2, 2};
                break;
            case 152:
                iArr = new int[]{3, 4, 3, 2, 2, 2};
                break;
            case 153:
            case 235:
                iArr = new int[]{2, 3, 3, 4, 2, 2};
                break;
            case 156:
                iArr = new int[]{3, 4, 2, 1, 2, 2};
                break;
            case 158:
                iArr = new int[]{2, 1, 4, 3, 0, 4};
                break;
            case 159:
                iArr = new int[]{0, 0, 3, 0, 0, 2};
                break;
            case 160:
                iArr = new int[]{2, 2, 4, 3, 2, 2};
                break;
            case 163:
                iArr = new int[]{0, 0, 1, 2, 4, 2};
                break;
            case 164:
                iArr = new int[]{2, 3, 1, 2, 4, 2};
                break;
            case 166:
                iArr = new int[]{1, 2, 4, 4, 3, 2};
                break;
            case 167:
                iArr = new int[]{2, 2, 3, 1, 2, 2};
                break;
            case 169:
                iArr = new int[]{2, 1, 2, 3, 2, 1};
                break;
            case 170:
                iArr = new int[]{3, 3, 3, 3, 2, 2};
                break;
            case 171:
                iArr = new int[]{1, 0, 2, 2, 4, 4};
                break;
            case 173:
                iArr = new int[]{2, 0, 2, 1, 2, 0};
                break;
            case 174:
                iArr = new int[]{3, 4, 1, 3, 2, 2};
                break;
            case 176:
                iArr = new int[]{2, 2, 4, 1, 2, 2};
                break;
            case 178:
                iArr = new int[]{1, 4, 4, 4, 4, 2};
                break;
            case 179:
                iArr = new int[]{0, 3, 2, 3, 1, 2};
                break;
            case 180:
                iArr = new int[]{0, 0, 1, 1, 3, 2};
                break;
            case 181:
                iArr = new int[]{1, 0, 0, 1, 2, 2};
                break;
            case 182:
                iArr = new int[]{1, 0, 0, 1, 3, 3};
                break;
            case 183:
                iArr = new int[]{3, 3, 2, 0, 2, 2};
                break;
            case 184:
                iArr = new int[]{3, 1, 1, 2, 2, 0};
                break;
            case ModuleDescriptor.MODULE_VERSION /* 185 */:
            case TelnetCommand.ABORT /* 238 */:
                iArr = new int[]{4, 2, 4, 3, 2, 2};
                break;
            case 189:
                iArr = new int[]{2, 3, 3, 3, 1, 1};
                break;
            case 193:
                iArr = new int[]{0, 1, 1, 1, 2, 2};
                break;
            case 196:
                iArr = new int[]{4, 4, 3, 2, 2, 2};
                break;
            case 197:
                iArr = new int[]{2, 2, 3, 4, 4, 2};
                break;
            case 198:
                iArr = new int[]{2, 4, 4, 1, 2, 2};
                break;
            case 200:
                iArr = new int[]{2, 2, 1, 2, 2, 2};
                break;
            case 201:
                iArr = new int[]{2, 3, 2, 1, 2, 2};
                break;
            case 205:
                iArr = new int[]{3, 2, 1, 2, 2, 2};
                break;
            case 207:
                iArr = new int[]{3, 4, 1, 0, 2, 2};
                break;
            case 212:
                iArr = new int[]{3, 1, 1, 1, 2, 2};
                break;
            case 213:
                iArr = new int[]{3, 2, 4, 3, 2, 2};
                break;
            case 215:
                iArr = new int[]{2, 4, 1, 0, 2, 2};
                break;
            case AD_RESPONSE_TIMED_OUT_VALUE:
                iArr = new int[]{0, 0, 0, 0, 0, 0};
                break;
            case MRAID_JS_DOES_NOT_EXIST_VALUE:
                iArr = new int[]{3, 4, 2, 1, 3, 2};
                break;
            case 220:
                iArr = new int[]{3, 3, 2, 3, 4, 2};
                break;
            case 221:
                iArr = new int[]{2, 2, 4, 1, 3, 1};
                break;
            case 222:
                iArr = new int[]{2, 1, 1, 2, 1, 2};
                break;
            case 223:
                iArr = new int[]{1, 2, 3, 4, 3, 2};
                break;
            case 227:
                iArr = new int[]{2, 2, 1, 1, 2, 4};
                break;
            case 228:
                iArr = new int[]{0, 2, 1, 2, 2, 2};
                break;
            case FTPReply.ENTERING_EPSV_MODE /* 229 */:
                iArr = new int[]{0, 0, 1, 2, 2, 2};
                break;
            case 233:
                iArr = new int[]{1, 2, 1, 1, 2, 2};
                break;
            case TelnetCommand.EOF /* 236 */:
                iArr = new int[]{2, 4, 2, 1, 1, 2};
                break;
            case TelnetCommand.SUSP /* 237 */:
                iArr = new int[]{4, 4, 4, 3, 2, 2};
                break;
            default:
                iArr = new int[]{2, 2, 2, 2, 2, 2};
                break;
        }
        HashMap hashMap = new HashMap(8);
        hashMap.put(0, Long.valueOf(C1848C.MICROS_PER_SECOND));
        C11081gG1 c11081gG12 = C7885pN.f54763n;
        hashMap.put(2, (Long) c11081gG12.get(iArr[0]));
        hashMap.put(3, (Long) C7885pN.f54764o.get(iArr[1]));
        hashMap.put(4, (Long) C7885pN.f54765p.get(iArr[2]));
        hashMap.put(5, (Long) C7885pN.f54766q.get(iArr[3]));
        hashMap.put(10, (Long) C7885pN.f54767r.get(iArr[4]));
        hashMap.put(9, (Long) C7885pN.f54768s.get(iArr[5]));
        hashMap.put(7, (Long) c11081gG12.get(iArr[0]));
        this.f53949b = hashMap;
        this.f53950c = 2000;
        this.f53951d = Clock.DEFAULT;
        this.f53952e = true;
    }
}
