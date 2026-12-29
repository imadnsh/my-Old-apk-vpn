package com.applovin.impl;

import androidx.media3.common.C1848C;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3415H2;
import com.ironsource.C3658Uc;
import com.ironsource.C4933c7;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.c5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2548c5 implements Comparable {

    /* renamed from: A */
    public static final C2548c5 f23422A;

    /* renamed from: A0 */
    public static final C2548c5 f23423A0;

    /* renamed from: A1 */
    public static final C2548c5 f23424A1;

    /* renamed from: A2 */
    public static final C2548c5 f23425A2;

    /* renamed from: A3 */
    public static final C2548c5 f23426A3;

    /* renamed from: A4 */
    public static final C2548c5 f23427A4;

    /* renamed from: A5 */
    public static final C2548c5 f23428A5;

    /* renamed from: A6 */
    public static final C2548c5 f23429A6;

    /* renamed from: B */
    public static final C2548c5 f23430B;

    /* renamed from: B0 */
    public static final C2548c5 f23431B0;

    /* renamed from: B1 */
    public static final C2548c5 f23432B1;

    /* renamed from: B2 */
    public static final C2548c5 f23433B2;

    /* renamed from: B3 */
    public static final C2548c5 f23434B3;

    /* renamed from: B4 */
    public static final C2548c5 f23435B4;

    /* renamed from: B5 */
    public static final C2548c5 f23436B5;

    /* renamed from: B6 */
    public static final C2548c5 f23437B6;

    /* renamed from: C */
    public static final C2548c5 f23438C;

    /* renamed from: C0 */
    public static final C2548c5 f23439C0;

    /* renamed from: C1 */
    public static final C2548c5 f23440C1;

    /* renamed from: C2 */
    public static final C2548c5 f23441C2;

    /* renamed from: C3 */
    public static final C2548c5 f23442C3;

    /* renamed from: C4 */
    public static final C2548c5 f23443C4;

    /* renamed from: C5 */
    public static final C2548c5 f23444C5;

    /* renamed from: C6 */
    public static final C2548c5 f23445C6;

    /* renamed from: D */
    public static final C2548c5 f23446D;

    /* renamed from: D0 */
    public static final C2548c5 f23447D0;

    /* renamed from: D1 */
    public static final C2548c5 f23448D1;

    /* renamed from: D2 */
    public static final C2548c5 f23449D2;

    /* renamed from: D3 */
    public static final C2548c5 f23450D3;

    /* renamed from: D4 */
    public static final C2548c5 f23451D4;

    /* renamed from: D5 */
    public static final C2548c5 f23452D5;

    /* renamed from: D6 */
    public static final C2548c5 f23453D6;

    /* renamed from: E */
    public static final C2548c5 f23454E;

    /* renamed from: E0 */
    public static final C2548c5 f23455E0;

    /* renamed from: E1 */
    public static final C2548c5 f23456E1;

    /* renamed from: E2 */
    public static final C2548c5 f23457E2;

    /* renamed from: E3 */
    public static final C2548c5 f23458E3;

    /* renamed from: E4 */
    public static final C2548c5 f23459E4;

    /* renamed from: E5 */
    public static final C2548c5 f23460E5;

    /* renamed from: E6 */
    public static final C2548c5 f23461E6;

    /* renamed from: F */
    public static final C2548c5 f23462F;

    /* renamed from: F0 */
    public static final C2548c5 f23463F0;

    /* renamed from: F1 */
    public static final C2548c5 f23464F1;

    /* renamed from: F2 */
    public static final C2548c5 f23465F2;

    /* renamed from: F3 */
    public static final C2548c5 f23466F3;

    /* renamed from: F4 */
    public static final C2548c5 f23467F4;

    /* renamed from: F5 */
    public static final C2548c5 f23468F5;

    /* renamed from: F6 */
    public static final C2548c5 f23469F6;

    /* renamed from: G */
    public static final C2548c5 f23470G;

    /* renamed from: G0 */
    public static final C2548c5 f23471G0;

    /* renamed from: G1 */
    public static final C2548c5 f23472G1;

    /* renamed from: G2 */
    public static final C2548c5 f23473G2;

    /* renamed from: G3 */
    public static final C2548c5 f23474G3;

    /* renamed from: G4 */
    public static final C2548c5 f23475G4;

    /* renamed from: G5 */
    public static final C2548c5 f23476G5;

    /* renamed from: G6 */
    public static final C2548c5 f23477G6;

    /* renamed from: H */
    public static final C2548c5 f23478H;

    /* renamed from: H0 */
    public static final C2548c5 f23479H0;

    /* renamed from: H1 */
    public static final C2548c5 f23480H1;

    /* renamed from: H2 */
    public static final C2548c5 f23481H2;

    /* renamed from: H3 */
    public static final C2548c5 f23482H3;

    /* renamed from: H4 */
    public static final C2548c5 f23483H4;

    /* renamed from: H5 */
    public static final C2548c5 f23484H5;

    /* renamed from: H6 */
    public static final C2548c5 f23485H6;

    /* renamed from: I */
    public static final C2548c5 f23486I;

    /* renamed from: I0 */
    public static final C2548c5 f23487I0;

    /* renamed from: I1 */
    public static final C2548c5 f23488I1;

    /* renamed from: I2 */
    public static final C2548c5 f23489I2;

    /* renamed from: I3 */
    public static final C2548c5 f23490I3;

    /* renamed from: I4 */
    public static final C2548c5 f23491I4;

    /* renamed from: I5 */
    public static final C2548c5 f23492I5;

    /* renamed from: I6 */
    public static final C2548c5 f23493I6;

    /* renamed from: J */
    public static final C2548c5 f23494J;

    /* renamed from: J0 */
    public static final C2548c5 f23495J0;

    /* renamed from: J1 */
    public static final C2548c5 f23496J1;

    /* renamed from: J2 */
    public static final C2548c5 f23497J2;

    /* renamed from: J3 */
    public static final C2548c5 f23498J3;

    /* renamed from: J4 */
    public static final C2548c5 f23499J4;

    /* renamed from: J5 */
    public static final C2548c5 f23500J5;

    /* renamed from: J6 */
    public static final C2548c5 f23501J6;

    /* renamed from: K */
    public static final C2548c5 f23502K;

    /* renamed from: K0 */
    public static final C2548c5 f23503K0;

    /* renamed from: K1 */
    public static final C2548c5 f23504K1;

    /* renamed from: K2 */
    public static final C2548c5 f23505K2;

    /* renamed from: K3 */
    public static final C2548c5 f23506K3;

    /* renamed from: K4 */
    public static final C2548c5 f23507K4;

    /* renamed from: K5 */
    public static final C2548c5 f23508K5;

    /* renamed from: K6 */
    public static final C2548c5 f23509K6;

    /* renamed from: L */
    public static final C2548c5 f23510L;

    /* renamed from: L0 */
    public static final C2548c5 f23511L0;

    /* renamed from: L1 */
    public static final C2548c5 f23512L1;

    /* renamed from: L2 */
    public static final C2548c5 f23513L2;

    /* renamed from: L3 */
    public static final C2548c5 f23514L3;

    /* renamed from: L4 */
    public static final C2548c5 f23515L4;

    /* renamed from: L5 */
    public static final C2548c5 f23516L5;

    /* renamed from: L6 */
    public static final C2548c5 f23517L6;

    /* renamed from: M */
    public static final C2548c5 f23518M;

    /* renamed from: M0 */
    public static final C2548c5 f23519M0;

    /* renamed from: M1 */
    public static final C2548c5 f23520M1;

    /* renamed from: M2 */
    public static final C2548c5 f23521M2;

    /* renamed from: M3 */
    public static final C2548c5 f23522M3;

    /* renamed from: M4 */
    public static final C2548c5 f23523M4;

    /* renamed from: M5 */
    public static final C2548c5 f23524M5;

    /* renamed from: M6 */
    public static final C2548c5 f23525M6;

    /* renamed from: N */
    public static final C2548c5 f23526N;

    /* renamed from: N0 */
    public static final C2548c5 f23527N0;

    /* renamed from: N1 */
    public static final C2548c5 f23528N1;

    /* renamed from: N2 */
    public static final C2548c5 f23529N2;

    /* renamed from: N3 */
    public static final C2548c5 f23530N3;

    /* renamed from: N4 */
    public static final C2548c5 f23531N4;

    /* renamed from: N5 */
    public static final C2548c5 f23532N5;

    /* renamed from: N6 */
    public static final C2548c5 f23533N6;

    /* renamed from: O */
    public static final C2548c5 f23534O;

    /* renamed from: O0 */
    public static final C2548c5 f23535O0;

    /* renamed from: O1 */
    public static final C2548c5 f23536O1;

    /* renamed from: O2 */
    public static final C2548c5 f23537O2;

    /* renamed from: O3 */
    public static final C2548c5 f23538O3;

    /* renamed from: O4 */
    public static final C2548c5 f23539O4;

    /* renamed from: O5 */
    public static final C2548c5 f23540O5;

    /* renamed from: O6 */
    public static final C2548c5 f23541O6;

    /* renamed from: P */
    public static final C2548c5 f23542P;

    /* renamed from: P0 */
    public static final C2548c5 f23543P0;

    /* renamed from: P1 */
    public static final C2548c5 f23544P1;

    /* renamed from: P2 */
    public static final C2548c5 f23545P2;

    /* renamed from: P3 */
    public static final C2548c5 f23546P3;

    /* renamed from: P4 */
    public static final C2548c5 f23547P4;

    /* renamed from: P5 */
    public static final C2548c5 f23548P5;

    /* renamed from: P6 */
    public static final C2548c5 f23549P6;

    /* renamed from: Q */
    public static final C2548c5 f23550Q;

    /* renamed from: Q0 */
    public static final C2548c5 f23551Q0;

    /* renamed from: Q1 */
    public static final C2548c5 f23552Q1;

    /* renamed from: Q2 */
    public static final C2548c5 f23553Q2;

    /* renamed from: Q3 */
    public static final C2548c5 f23554Q3;

    /* renamed from: Q4 */
    public static final C2548c5 f23555Q4;

    /* renamed from: Q5 */
    public static final C2548c5 f23556Q5;

    /* renamed from: Q6 */
    public static final C2548c5 f23557Q6;

    /* renamed from: R */
    public static final C2548c5 f23558R;

    /* renamed from: R0 */
    public static final C2548c5 f23559R0;

    /* renamed from: R1 */
    public static final C2548c5 f23560R1;

    /* renamed from: R2 */
    public static final C2548c5 f23561R2;

    /* renamed from: R3 */
    public static final C2548c5 f23562R3;

    /* renamed from: R4 */
    public static final C2548c5 f23563R4;

    /* renamed from: R5 */
    public static final C2548c5 f23564R5;

    /* renamed from: R6 */
    public static final C2548c5 f23565R6;

    /* renamed from: S */
    public static final C2548c5 f23566S;

    /* renamed from: S0 */
    public static final C2548c5 f23567S0;

    /* renamed from: S1 */
    public static final C2548c5 f23568S1;

    /* renamed from: S2 */
    public static final C2548c5 f23569S2;

    /* renamed from: S3 */
    public static final C2548c5 f23570S3;

    /* renamed from: S4 */
    public static final C2548c5 f23571S4;

    /* renamed from: S5 */
    public static final C2548c5 f23572S5;

    /* renamed from: S6 */
    public static final C2548c5 f23573S6;

    /* renamed from: T */
    public static final C2548c5 f23574T;

    /* renamed from: T0 */
    public static final C2548c5 f23575T0;

    /* renamed from: T1 */
    public static final C2548c5 f23576T1;

    /* renamed from: T2 */
    public static final C2548c5 f23577T2;

    /* renamed from: T3 */
    public static final C2548c5 f23578T3;

    /* renamed from: T4 */
    public static final C2548c5 f23579T4;

    /* renamed from: T5 */
    public static final C2548c5 f23580T5;

    /* renamed from: T6 */
    public static final C2548c5 f23581T6;

    /* renamed from: U */
    public static final C2548c5 f23582U;

    /* renamed from: U0 */
    public static final C2548c5 f23583U0;

    /* renamed from: U1 */
    public static final C2548c5 f23584U1;

    /* renamed from: U2 */
    public static final C2548c5 f23585U2;

    /* renamed from: U3 */
    public static final C2548c5 f23586U3;

    /* renamed from: U4 */
    public static final C2548c5 f23587U4;

    /* renamed from: U5 */
    public static final C2548c5 f23588U5;

    /* renamed from: U6 */
    public static final C2548c5 f23589U6;

    /* renamed from: V */
    public static final C2548c5 f23590V;

    /* renamed from: V0 */
    public static final C2548c5 f23591V0;

    /* renamed from: V1 */
    public static final C2548c5 f23592V1;

    /* renamed from: V2 */
    public static final C2548c5 f23593V2;

    /* renamed from: V3 */
    public static final C2548c5 f23594V3;

    /* renamed from: V4 */
    public static final C2548c5 f23595V4;

    /* renamed from: V5 */
    public static final C2548c5 f23596V5;

    /* renamed from: V6 */
    public static final C2548c5 f23597V6;

    /* renamed from: W */
    public static final C2548c5 f23598W;

    /* renamed from: W0 */
    public static final C2548c5 f23599W0;

    /* renamed from: W1 */
    public static final C2548c5 f23600W1;

    /* renamed from: W2 */
    public static final C2548c5 f23601W2;

    /* renamed from: W3 */
    public static final C2548c5 f23602W3;

    /* renamed from: W4 */
    public static final C2548c5 f23603W4;

    /* renamed from: W5 */
    public static final C2548c5 f23604W5;

    /* renamed from: W6 */
    public static final C2548c5 f23605W6;

    /* renamed from: X */
    public static final C2548c5 f23606X;

    /* renamed from: X0 */
    public static final C2548c5 f23607X0;

    /* renamed from: X1 */
    public static final C2548c5 f23608X1;

    /* renamed from: X2 */
    public static final C2548c5 f23609X2;

    /* renamed from: X3 */
    public static final C2548c5 f23610X3;

    /* renamed from: X4 */
    public static final C2548c5 f23611X4;

    /* renamed from: X5 */
    public static final C2548c5 f23612X5;

    /* renamed from: X6 */
    public static final C2548c5 f23613X6;

    /* renamed from: Y */
    public static final C2548c5 f23614Y;

    /* renamed from: Y0 */
    public static final C2548c5 f23615Y0;

    /* renamed from: Y1 */
    public static final C2548c5 f23616Y1;

    /* renamed from: Y2 */
    public static final C2548c5 f23617Y2;

    /* renamed from: Y3 */
    public static final C2548c5 f23618Y3;

    /* renamed from: Y4 */
    public static final C2548c5 f23619Y4;

    /* renamed from: Y5 */
    public static final C2548c5 f23620Y5;

    /* renamed from: Y6 */
    public static final C2548c5 f23621Y6;

    /* renamed from: Z */
    public static final C2548c5 f23622Z;

    /* renamed from: Z0 */
    public static final C2548c5 f23623Z0;

    /* renamed from: Z1 */
    public static final C2548c5 f23624Z1;

    /* renamed from: Z2 */
    public static final C2548c5 f23625Z2;

    /* renamed from: Z3 */
    public static final C2548c5 f23626Z3;

    /* renamed from: Z4 */
    public static final C2548c5 f23627Z4;

    /* renamed from: Z5 */
    public static final C2548c5 f23628Z5;

    /* renamed from: Z6 */
    public static final C2548c5 f23629Z6;

    /* renamed from: a0 */
    public static final C2548c5 f23630a0;

    /* renamed from: a1 */
    public static final C2548c5 f23631a1;

    /* renamed from: a2 */
    public static final C2548c5 f23632a2;

    /* renamed from: a3 */
    public static final C2548c5 f23633a3;

    /* renamed from: a4 */
    public static final C2548c5 f23634a4;

    /* renamed from: a5 */
    public static final C2548c5 f23635a5;

    /* renamed from: a6 */
    public static final C2548c5 f23636a6;

    /* renamed from: a7 */
    public static final C2548c5 f23637a7;

    /* renamed from: b0 */
    public static final C2548c5 f23638b0;

    /* renamed from: b1 */
    public static final C2548c5 f23639b1;

    /* renamed from: b2 */
    public static final C2548c5 f23640b2;

    /* renamed from: b3 */
    public static final C2548c5 f23641b3;

    /* renamed from: b4 */
    public static final C2548c5 f23642b4;

    /* renamed from: b5 */
    public static final C2548c5 f23643b5;

    /* renamed from: b6 */
    public static final C2548c5 f23644b6;

    /* renamed from: b7 */
    public static final C2548c5 f23645b7;

    /* renamed from: c0 */
    public static final C2548c5 f23647c0;

    /* renamed from: c1 */
    public static final C2548c5 f23648c1;

    /* renamed from: c2 */
    public static final C2548c5 f23649c2;

    /* renamed from: c3 */
    public static final C2548c5 f23650c3;

    /* renamed from: c4 */
    public static final C2548c5 f23651c4;

    /* renamed from: c5 */
    public static final C2548c5 f23652c5;

    /* renamed from: c6 */
    public static final C2548c5 f23653c6;

    /* renamed from: c7 */
    public static final C2548c5 f23654c7;

    /* renamed from: d0 */
    public static final C2548c5 f23656d0;

    /* renamed from: d1 */
    public static final C2548c5 f23657d1;

    /* renamed from: d2 */
    public static final C2548c5 f23658d2;

    /* renamed from: d3 */
    public static final C2548c5 f23659d3;

    /* renamed from: d4 */
    public static final C2548c5 f23660d4;

    /* renamed from: d5 */
    public static final C2548c5 f23661d5;

    /* renamed from: d6 */
    public static final C2548c5 f23662d6;

    /* renamed from: d7 */
    public static final C2548c5 f23663d7;

    /* renamed from: e */
    public static final C2548c5 f23664e;

    /* renamed from: e0 */
    public static final C2548c5 f23665e0;

    /* renamed from: e1 */
    public static final C2548c5 f23666e1;

    /* renamed from: e2 */
    public static final C2548c5 f23667e2;

    /* renamed from: e3 */
    public static final C2548c5 f23668e3;

    /* renamed from: e4 */
    public static final C2548c5 f23669e4;

    /* renamed from: e5 */
    public static final C2548c5 f23670e5;

    /* renamed from: e6 */
    public static final C2548c5 f23671e6;

    /* renamed from: e7 */
    public static final C2548c5 f23672e7;

    /* renamed from: f */
    public static final C2548c5 f23673f;

    /* renamed from: f0 */
    public static final C2548c5 f23674f0;

    /* renamed from: f1 */
    public static final C2548c5 f23675f1;

    /* renamed from: f2 */
    public static final C2548c5 f23676f2;

    /* renamed from: f3 */
    public static final C2548c5 f23677f3;

    /* renamed from: f4 */
    public static final C2548c5 f23678f4;

    /* renamed from: f5 */
    public static final C2548c5 f23679f5;

    /* renamed from: f6 */
    public static final C2548c5 f23680f6;

    /* renamed from: f7 */
    public static final C2548c5 f23681f7;

    /* renamed from: g */
    public static final C2548c5 f23682g;

    /* renamed from: g0 */
    public static final C2548c5 f23683g0;

    /* renamed from: g1 */
    public static final C2548c5 f23684g1;

    /* renamed from: g2 */
    public static final C2548c5 f23685g2;

    /* renamed from: g3 */
    public static final C2548c5 f23686g3;

    /* renamed from: g4 */
    public static final C2548c5 f23687g4;

    /* renamed from: g5 */
    public static final C2548c5 f23688g5;

    /* renamed from: g6 */
    public static final C2548c5 f23689g6;

    /* renamed from: g7 */
    public static final C2548c5 f23690g7;

    /* renamed from: h */
    public static final C2548c5 f23691h;

    /* renamed from: h0 */
    public static final C2548c5 f23692h0;

    /* renamed from: h1 */
    public static final C2548c5 f23693h1;

    /* renamed from: h2 */
    public static final C2548c5 f23694h2;

    /* renamed from: h3 */
    public static final C2548c5 f23695h3;

    /* renamed from: h4 */
    public static final C2548c5 f23696h4;

    /* renamed from: h5 */
    public static final C2548c5 f23697h5;

    /* renamed from: h6 */
    public static final C2548c5 f23698h6;

    /* renamed from: h7 */
    public static final C2548c5 f23699h7;

    /* renamed from: i */
    public static final C2548c5 f23700i;

    /* renamed from: i0 */
    public static final C2548c5 f23701i0;

    /* renamed from: i1 */
    public static final C2548c5 f23702i1;

    /* renamed from: i2 */
    public static final C2548c5 f23703i2;

    /* renamed from: i3 */
    public static final C2548c5 f23704i3;

    /* renamed from: i4 */
    public static final C2548c5 f23705i4;

    /* renamed from: i5 */
    public static final C2548c5 f23706i5;

    /* renamed from: i6 */
    public static final C2548c5 f23707i6;

    /* renamed from: i7 */
    public static final C2548c5 f23708i7;

    /* renamed from: j */
    public static final C2548c5 f23709j;

    /* renamed from: j0 */
    public static final C2548c5 f23710j0;

    /* renamed from: j1 */
    public static final C2548c5 f23711j1;

    /* renamed from: j2 */
    public static final C2548c5 f23712j2;

    /* renamed from: j3 */
    public static final C2548c5 f23713j3;

    /* renamed from: j4 */
    public static final C2548c5 f23714j4;

    /* renamed from: j5 */
    public static final C2548c5 f23715j5;

    /* renamed from: j6 */
    public static final C2548c5 f23716j6;

    /* renamed from: j7 */
    public static final C2548c5 f23717j7;

    /* renamed from: k */
    public static final C2548c5 f23718k;

    /* renamed from: k0 */
    public static final C2548c5 f23719k0;

    /* renamed from: k1 */
    public static final C2548c5 f23720k1;

    /* renamed from: k2 */
    public static final C2548c5 f23721k2;

    /* renamed from: k3 */
    public static final C2548c5 f23722k3;

    /* renamed from: k4 */
    public static final C2548c5 f23723k4;

    /* renamed from: k5 */
    public static final C2548c5 f23724k5;

    /* renamed from: k6 */
    public static final C2548c5 f23725k6;

    /* renamed from: k7 */
    public static final C2548c5 f23726k7;

    /* renamed from: l */
    public static final C2548c5 f23727l;

    /* renamed from: l0 */
    public static final C2548c5 f23728l0;

    /* renamed from: l1 */
    public static final C2548c5 f23729l1;

    /* renamed from: l2 */
    public static final C2548c5 f23730l2;

    /* renamed from: l3 */
    public static final C2548c5 f23731l3;

    /* renamed from: l4 */
    public static final C2548c5 f23732l4;

    /* renamed from: l5 */
    public static final C2548c5 f23733l5;

    /* renamed from: l6 */
    public static final C2548c5 f23734l6;

    /* renamed from: l7 */
    public static final C2548c5 f23735l7;

    /* renamed from: m */
    public static final C2548c5 f23736m;

    /* renamed from: m0 */
    public static final C2548c5 f23737m0;

    /* renamed from: m1 */
    public static final C2548c5 f23738m1;

    /* renamed from: m2 */
    public static final C2548c5 f23739m2;

    /* renamed from: m3 */
    public static final C2548c5 f23740m3;

    /* renamed from: m4 */
    public static final C2548c5 f23741m4;

    /* renamed from: m5 */
    public static final C2548c5 f23742m5;

    /* renamed from: m6 */
    public static final C2548c5 f23743m6;

    /* renamed from: m7 */
    public static final C2548c5 f23744m7;

    /* renamed from: n */
    public static final C2548c5 f23745n;

    /* renamed from: n0 */
    public static final C2548c5 f23746n0;

    /* renamed from: n1 */
    public static final C2548c5 f23747n1;

    /* renamed from: n2 */
    public static final C2548c5 f23748n2;

    /* renamed from: n3 */
    public static final C2548c5 f23749n3;

    /* renamed from: n4 */
    public static final C2548c5 f23750n4;

    /* renamed from: n5 */
    public static final C2548c5 f23751n5;

    /* renamed from: n6 */
    public static final C2548c5 f23752n6;

    /* renamed from: n7 */
    public static final C2548c5 f23753n7;

    /* renamed from: o */
    public static final C2548c5 f23754o;

    /* renamed from: o0 */
    public static final C2548c5 f23755o0;

    /* renamed from: o1 */
    public static final C2548c5 f23756o1;

    /* renamed from: o2 */
    public static final C2548c5 f23757o2;

    /* renamed from: o3 */
    public static final C2548c5 f23758o3;

    /* renamed from: o4 */
    public static final C2548c5 f23759o4;

    /* renamed from: o5 */
    public static final C2548c5 f23760o5;

    /* renamed from: o6 */
    public static final C2548c5 f23761o6;

    /* renamed from: o7 */
    public static final C2548c5 f23762o7;

    /* renamed from: p */
    public static final C2548c5 f23763p;

    /* renamed from: p0 */
    public static final C2548c5 f23764p0;

    /* renamed from: p1 */
    public static final C2548c5 f23765p1;

    /* renamed from: p2 */
    public static final C2548c5 f23766p2;

    /* renamed from: p3 */
    public static final C2548c5 f23767p3;

    /* renamed from: p4 */
    public static final C2548c5 f23768p4;

    /* renamed from: p5 */
    public static final C2548c5 f23769p5;

    /* renamed from: p6 */
    public static final C2548c5 f23770p6;

    /* renamed from: p7 */
    public static final C2548c5 f23771p7;

    /* renamed from: q */
    public static final C2548c5 f23772q;

    /* renamed from: q0 */
    public static final C2548c5 f23773q0;

    /* renamed from: q1 */
    public static final C2548c5 f23774q1;

    /* renamed from: q2 */
    public static final C2548c5 f23775q2;

    /* renamed from: q3 */
    public static final C2548c5 f23776q3;

    /* renamed from: q4 */
    public static final C2548c5 f23777q4;

    /* renamed from: q5 */
    public static final C2548c5 f23778q5;

    /* renamed from: q6 */
    public static final C2548c5 f23779q6;

    /* renamed from: q7 */
    public static final C2548c5 f23780q7;

    /* renamed from: r */
    public static final C2548c5 f23781r;

    /* renamed from: r0 */
    public static final C2548c5 f23782r0;

    /* renamed from: r1 */
    public static final C2548c5 f23783r1;

    /* renamed from: r2 */
    public static final C2548c5 f23784r2;

    /* renamed from: r3 */
    public static final C2548c5 f23785r3;

    /* renamed from: r4 */
    public static final C2548c5 f23786r4;

    /* renamed from: r5 */
    public static final C2548c5 f23787r5;

    /* renamed from: r6 */
    public static final C2548c5 f23788r6;

    /* renamed from: r7 */
    public static final C2548c5 f23789r7;

    /* renamed from: s */
    public static final C2548c5 f23790s;

    /* renamed from: s0 */
    public static final C2548c5 f23791s0;

    /* renamed from: s1 */
    public static final C2548c5 f23792s1;

    /* renamed from: s2 */
    public static final C2548c5 f23793s2;

    /* renamed from: s3 */
    public static final C2548c5 f23794s3;

    /* renamed from: s4 */
    public static final C2548c5 f23795s4;

    /* renamed from: s5 */
    public static final C2548c5 f23796s5;

    /* renamed from: s6 */
    public static final C2548c5 f23797s6;

    /* renamed from: s7 */
    public static final C2548c5 f23798s7;

    /* renamed from: t */
    public static final C2548c5 f23799t;

    /* renamed from: t0 */
    public static final C2548c5 f23800t0;

    /* renamed from: t1 */
    public static final C2548c5 f23801t1;

    /* renamed from: t2 */
    public static final C2548c5 f23802t2;

    /* renamed from: t3 */
    public static final C2548c5 f23803t3;

    /* renamed from: t4 */
    public static final C2548c5 f23804t4;

    /* renamed from: t5 */
    public static final C2548c5 f23805t5;

    /* renamed from: t6 */
    public static final C2548c5 f23806t6;

    /* renamed from: t7 */
    public static final C2548c5 f23807t7;

    /* renamed from: u */
    public static final C2548c5 f23808u;

    /* renamed from: u0 */
    public static final C2548c5 f23809u0;

    /* renamed from: u1 */
    public static final C2548c5 f23810u1;

    /* renamed from: u2 */
    public static final C2548c5 f23811u2;

    /* renamed from: u3 */
    public static final C2548c5 f23812u3;

    /* renamed from: u4 */
    public static final C2548c5 f23813u4;

    /* renamed from: u5 */
    public static final C2548c5 f23814u5;

    /* renamed from: u6 */
    public static final C2548c5 f23815u6;

    /* renamed from: u7 */
    public static final C2548c5 f23816u7;

    /* renamed from: v */
    public static final C2548c5 f23817v;

    /* renamed from: v0 */
    public static final C2548c5 f23818v0;

    /* renamed from: v1 */
    public static final C2548c5 f23819v1;

    /* renamed from: v2 */
    public static final C2548c5 f23820v2;

    /* renamed from: v3 */
    public static final C2548c5 f23821v3;

    /* renamed from: v4 */
    public static final C2548c5 f23822v4;

    /* renamed from: v5 */
    public static final C2548c5 f23823v5;

    /* renamed from: v6 */
    public static final C2548c5 f23824v6;

    /* renamed from: v7 */
    public static final C2548c5 f23825v7;

    /* renamed from: w */
    public static final C2548c5 f23826w;

    /* renamed from: w0 */
    public static final C2548c5 f23827w0;

    /* renamed from: w1 */
    public static final C2548c5 f23828w1;

    /* renamed from: w2 */
    public static final C2548c5 f23829w2;

    /* renamed from: w3 */
    public static final C2548c5 f23830w3;

    /* renamed from: w4 */
    public static final C2548c5 f23831w4;

    /* renamed from: w5 */
    public static final C2548c5 f23832w5;

    /* renamed from: w6 */
    public static final C2548c5 f23833w6;

    /* renamed from: w7 */
    public static final C2548c5 f23834w7;

    /* renamed from: x */
    public static final C2548c5 f23835x;

    /* renamed from: x0 */
    public static final C2548c5 f23836x0;

    /* renamed from: x1 */
    public static final C2548c5 f23837x1;

    /* renamed from: x2 */
    public static final C2548c5 f23838x2;

    /* renamed from: x3 */
    public static final C2548c5 f23839x3;

    /* renamed from: x4 */
    public static final C2548c5 f23840x4;

    /* renamed from: x5 */
    public static final C2548c5 f23841x5;

    /* renamed from: x6 */
    public static final C2548c5 f23842x6;

    /* renamed from: x7 */
    public static final C2548c5 f23843x7;

    /* renamed from: y */
    public static final C2548c5 f23844y;

    /* renamed from: y0 */
    public static final C2548c5 f23845y0;

    /* renamed from: y1 */
    public static final C2548c5 f23846y1;

    /* renamed from: y2 */
    public static final C2548c5 f23847y2;

    /* renamed from: y3 */
    public static final C2548c5 f23848y3;

    /* renamed from: y4 */
    public static final C2548c5 f23849y4;

    /* renamed from: y5 */
    public static final C2548c5 f23850y5;

    /* renamed from: y6 */
    public static final C2548c5 f23851y6;

    /* renamed from: z */
    public static final C2548c5 f23852z;

    /* renamed from: z0 */
    public static final C2548c5 f23853z0;

    /* renamed from: z1 */
    public static final C2548c5 f23854z1;

    /* renamed from: z2 */
    public static final C2548c5 f23855z2;

    /* renamed from: z3 */
    public static final C2548c5 f23856z3;

    /* renamed from: z4 */
    public static final C2548c5 f23857z4;

    /* renamed from: z5 */
    public static final C2548c5 f23858z5;

    /* renamed from: z6 */
    public static final C2548c5 f23859z6;

    /* renamed from: a */
    private final String f23860a;

    /* renamed from: b */
    private final Object f23861b;

    /* renamed from: c */
    private static final List f23646c = Arrays.asList(Boolean.class, Float.class, Double.class, Integer.class, Long.class, String.class);

    /* renamed from: d */
    private static final Map f23655d = new HashMap(512);

    static {
        Boolean bool = Boolean.FALSE;
        f23664e = m11994a("is_disabled", bool);
        f23673f = m11994a(AnalyticsEventTypeAdapter.DEVICE_ID, "");
        Boolean bool2 = Boolean.TRUE;
        f23682g = m11994a("rss", bool2);
        f23691h = m11994a("rssoitf", bool);
        f23700i = m11994a("cpoitf", bool);
        f23709j = m11994a("device_token", "");
        f23718k = m11994a("is_verbose_logging", bool);
        f23727l = m11994a("sc", "");
        f23736m = m11994a("sc2", "");
        f23745n = m11994a("sc3", "");
        f23754o = m11994a("server_installed_at", "");
        f23763p = m11994a("clear_completion_callback_on_failure", bool);
        f23772q = m11994a("sicd_ms", 0L);
        f23781r = m11994a("logcat_max_line_size", 1000);
        f23790s = m11994a("exception_handler_enabled", bool2);
        f23799t = m11994a(C4933c7.f34735u, "");
        f23808u = m11994a("lsu", bool);
        f23817v = m11994a("tla_ms", -1L);
        f23826w = m11994a("uactlac", bool);
        f23835x = m11994a("vsk", bool);
        f23844y = m11994a("avt_ms", -1L);
        f23852z = m11994a("avsves", bool);
        f23422A = m11994a("avrctr", "");
        f23430B = m11994a("error_reporter_v1_sample_percent", 100);
        f23438C = m11994a("health_events_reporter_v1_endpoint", "https://sts.applovin.com/v1/stats/sdk");
        f23446D = m11994a("health_events_reporter_v1_event_level_sampling_percentages", "");
        Float valueOf = Float.valueOf(-1.0f);
        f23454E = m11994a("health_events_reporter_v1_ad_sampling_percent", valueOf);
        f23462F = m11994a("health_events_reporter_v1_error_sampling_percent", valueOf);
        f23470G = m11994a("health_events_reporter_v1_user_session_sampling_percent", valueOf);
        f23478H = m11994a("health_events_reporter_v1_sampling_percent", Float.valueOf(1.0f));
        f23486I = m11994a("health_events_reporter_v1_batch_grouped_events", bool);
        f23494J = m11994a("health_events_reporter_should_skip_al_events_in_max", bool);
        f23502K = m11994a("health_events_reporter_valid_network_status_codes", "");
        f23510L = m11994a("health_events_reporter_include_cached_asset_info", bool);
        f23518M = m11994a("health_events_reporter_include_html_source", bool);
        f23526N = m11994a("stps", 2);
        f23534O = m11994a("auxiliary_operations_threads", 1);
        f23542P = m11994a("apsobt", bool2);
        f23550Q = m11994a("tmtp", 1);
        f23558R = m11994a("network_thread_count", 2);
        f23566S = m11994a("ntp", 5);
        f23574T = m11994a("ueq", bool);
        f23582U = m11994a("coretc", 1);
        f23590V = m11994a("cachetc", 1);
        f23598W = m11994a("mtc", 1);
        f23606X = m11994a("ttc", 1);
        f23614Y = m11994a("otc", 1);
        f23622Z = m11994a("uaeq", bool);
        f23630a0 = m11994a("init_omsdk", bool2);
        f23638b0 = m11994a("omsdk_partner_name", "applovin");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f23647c0 = AbstractC13186t92.m34588f("ttc_max_click_duration_ms", 1L, timeUnit);
        f23656d0 = m11994a("ttc_max_click_distance_dp", 10);
        AppLovinTouchToClickListener.ClickRecognitionState clickRecognitionState = AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN;
        f23665e0 = m11994a("ttc_acrsv2a", Integer.valueOf(clickRecognitionState.ordinal()));
        f23674f0 = m11994a("ttc_acrsnv", Integer.valueOf(clickRecognitionState.ordinal()));
        f23683g0 = m11994a("ttc_acrsn", Integer.valueOf(clickRecognitionState.ordinal()));
        f23692h0 = m11994a("ttc_edge_buffer_dp", 0);
        f23701i0 = m11994a("whitelisted_postback_endpoints", "https://prod-a.applovin.com,https://rt.applovin.com/4.0/pix, https://rt.applvn.com/4.0/pix,https://ms.applovin.com/,https://ms.applvn.com/");
        f23710j0 = m11994a("fetch_settings_endpoint", "https://ms.applovin.com/");
        f23719k0 = m11994a("fetch_settings_backup_endpoint", "https://ms.applvn.com/");
        f23728l0 = m11994a("adserver_endpoint", "https://a.applovin.com/");
        f23737m0 = m11994a("adserver_backup_endpoint", "https://a.applvn.com/");
        f23746n0 = m11994a("api_endpoint", "https://d.applovin.com/");
        f23755o0 = m11994a("api_backup_endpoint", "https://d.applvn.com/");
        f23764p0 = m11994a("event_tracking_endpoint_v2", "https://rt.applovin.com/");
        f23773q0 = m11994a("event_tracking_backup_endpoint_v2", "https://rt.applvn.com/");
        f23782r0 = m11994a("eete", "https://b.applovin.com/");
        f23791s0 = m11994a("eetbe", "");
        f23800t0 = m11994a("webview_network_error_endpoints_to_report", "applovin.com,applvn.com");
        f23809u0 = m11994a("vle", "");
        f23818v0 = m11994a("vlbe", "");
        f23827w0 = m11994a("vlep", "");
        f23836x0 = m11994a("token_type_prefixes_r", "4!");
        f23845y0 = m11994a("token_type_prefixes_arj", "json_v3!");
        f23853z0 = m11994a("top_level_events", "landing,paused,resumed,cf_start,tos_ok,gdpr_ok,ref,rdf,checkout,iap");
        f23423A0 = m11994a("axon_events", String.join(",", "rewarded_ad_opportunity", "ad_view", "ad_clicked", "page_view", FirebaseAnalytics.Event.VIEW_ITEM, FirebaseAnalytics.Event.ADD_TO_CART, FirebaseAnalytics.Event.BEGIN_CHECKOUT, FirebaseAnalytics.Event.PURCHASE, FirebaseAnalytics.Event.ADD_PAYMENT_INFO, FirebaseAnalytics.Event.REMOVE_FROM_CART, FirebaseAnalytics.Event.VIEW_CART, "wishlist_updated", "refund_requested", "financial_deposit", "financial_withdraw", "financial_transaction", FirebaseAnalytics.Event.LEVEL_START, "level_complete", "level_fail", "virtual_resource_transaction", FirebaseAnalytics.Event.TUTORIAL_COMPLETE, "energy_depleted", "use_prop", "game_shop_enter", FirebaseAnalytics.Event.GENERATE_LEAD, "login", FirebaseAnalytics.Event.SIGN_UP, "search", "product_review", FirebaseAnalytics.Event.APP_OPEN, "account_verification_start", "account_verification_complete", C3415H2.f28560u, "account_linked", "friend_invite", "gift_transaction", "group_joined", "chat_sent", "post_view", "post_created", "subscribe", "start_trial"));
        f23431B0 = m11994a("max_tracked_axon_events", 20);
        f23439C0 = m11994a("cache_file_ttl_seconds", Long.valueOf(TimeUnit.DAYS.toSeconds(1L)));
        f23447D0 = m11994a("cache_max_size_mb", -1);
        f23455E0 = m11994a("precache_delimiters", ")]', ");
        f23463F0 = m11994a("ad_resource_caching_enabled", bool2);
        f23471G0 = m11994a("resource_cache_prefix", "https://vid.applovin.com/,https://stage-vid.applovin.com/,https://pdn.applovin.com/,https://stage-pdn.applovin.com/,https://img.applovin.com/,https://stage-img.applovin.com/,https://d.applovin.com/,https://assets.applovin.com/,https://stage-assets.applovin.com/,https://cdnjs.cloudflare.com/,http://vid.applovin.com/,http://stage-vid.applovin.com/,http://pdn.applovin.com/,http://stage-pdn.applovin.com/,http://img.applovin.com/,http://stage-img.applovin.com/,http://d.applovin.com/,http://assets.applovin.com/,http://stage-assets.applovin.com/,http://cdnjs.cloudflare.com/,http://u.appl.vn/,https://u.appl.vn/,https://res.applovin.com/,https://res1.applovin.com/,https://res2.applovin.com/,https://res3.applovin.com/,http://res.applovin.com/,http://res1.applovin.com/,http://res2.applovin.com/,http://res3.applovin.com/");
        f23479H0 = m11994a("preserved_cached_assets", "sound_off.png,sound_on.png,closeOptOut.png,1381250003_28x28.png,zepto-1.1.3.min.js,jquery-2.1.1.min.js,jquery-1.9.1.min.js,jquery.knob.js");
        f23487I0 = m11994a("resource_max_filename_length", 255);
        f23495J0 = m11994a("ccrc", bool);
        f23503K0 = m11994a("ustpfcrc", bool);
        f23511L0 = m11994a("mcct", 3);
        f23519M0 = m11994a("mchct", 3);
        f23527N0 = m11994a("dfirf", bool);
        f23535O0 = m11994a("dfipf", bool);
        f23543P0 = m11994a("dcrome", bool);
        f23551Q0 = m11994a("dcrobs", bool);
        f23559R0 = m11994a("pcro", bool);
        f23567S0 = m11994a("serfaad", bool);
        f23575T0 = m11994a("mdafra", 1);
        f23583U0 = m11994a("ssch", bool2);
        f23591V0 = m11994a("suaf", bool);
        f23599W0 = m11994a("lfblrs", bool);
        f23607X0 = m11994a("pawnrrm", bool);
        f23615Y0 = m11994a("rctoa", bool);
        f23623Z0 = m11994a("staurao", bool);
        f23631a1 = m11994a("altb_ms", -1L);
        f23639b1 = m11994a("stcs", bool);
        f23648c1 = m11994a("ape", bool);
        f23657d1 = m11994a("pafqi", bool);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f23666e1 = AbstractC13186t92.m34588f("pae_ms", 5L, timeUnit2);
        f23675f1 = AbstractC13186t92.m34588f("pamttl_ms", 5L, timeUnit);
        f23684g1 = m11994a("saewib", bool);
        f23693h1 = m11994a("fsae_ms", -1L);
        f23702i1 = m11994a("raae", bool);
        f23711j1 = m11994a("vr_retry_count_v1", 1);
        f23720k1 = m11994a("cr_retry_count_v1", 1);
        f23729l1 = m11994a("saru", bool);
        f23738m1 = m11994a("spvtzians", bool);
        f23747n1 = m11994a("close_button_touch_area", 0);
        f23756o1 = m11994a("close_button_outside_touch_area", 0);
        f23765p1 = m11994a("creative_debugger_enabled", bool2);
        f23774q1 = m11994a("smdfhcdb", bool2);
        f23783r1 = m11994a("use_background_view_for_ad_clicks", bool2);
        f23792s1 = AbstractC13186t92.m34588f("viewability_adview_imp_delay_ms", 1L, timeUnit);
        f23801t1 = m11994a("viewability_adview_banner_min_width", Integer.valueOf(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE));
        f23810u1 = m11994a("viewability_adview_banner_min_height", Integer.valueOf(AppLovinAdSize.BANNER.getHeight()));
        MaxAdFormat maxAdFormat = MaxAdFormat.MREC;
        f23819v1 = m11994a("viewability_adview_mrec_min_width", Integer.valueOf(maxAdFormat.getSize().getWidth()));
        f23828w1 = m11994a("viewability_adview_mrec_min_height", Integer.valueOf(maxAdFormat.getSize().getHeight()));
        f23837x1 = m11994a("viewability_adview_leader_min_width", 728);
        f23846y1 = m11994a("viewability_adview_leader_min_height", Integer.valueOf(AppLovinAdSize.LEADER.getHeight()));
        f23854z1 = m11994a("viewability_adview_native_min_width", 0);
        f23424A1 = m11994a("viewability_adview_native_min_height", 0);
        f23432B1 = m11994a("viewability_adview_min_alpha", Float.valueOf(10.0f));
        f23440C1 = AbstractC13186t92.m34588f("viewability_timer_min_visible_ms", 1L, timeUnit);
        f23448D1 = m11994a("viewability_timer_interval_ms", 100L);
        f23456E1 = m11994a("expandable_close_button_size", 27);
        f23464F1 = m11994a("expandable_h_close_button_margin", 10);
        f23472G1 = m11994a("expandable_t_close_button_margin", 10);
        f23480H1 = m11994a("expandable_lhs_close_button", bool);
        f23488I1 = m11994a("expandable_close_button_touch_area", 0);
        f23496J1 = m11994a("forward_lifecycle_events_to_adview_webview", bool);
        f23504K1 = m11994a("forward_in_app_browser_events_to_adview_webview", bool);
        f23512L1 = m11994a("forward_external_redirect_events_to_adview_webview", bool);
        f23520M1 = m11994a("forward_preload_events_to_adview_webview", bool);
        f23528N1 = m11994a("iaad", bool);
        f23536O1 = AbstractC13186t92.m34588f("fullscreen_ad_pending_display_state_timeout_ms", 10L, timeUnit);
        f23544P1 = AbstractC13186t92.m34588f("fullscreen_ad_showing_state_timeout_ms", 2L, timeUnit2);
        f23552Q1 = m11994a("lhs_close_button_video", bool);
        f23560R1 = m11994a("close_button_right_margin_video", 4);
        f23568S1 = m11994a("close_button_size_video", 30);
        f23576T1 = m11994a("close_button_top_margin_video", 8);
        f23584U1 = m11994a("video_countdown_clock_margin", 10);
        f23592V1 = m11994a("video_countdown_clock_gravity", 83);
        f23600W1 = m11994a("countdown_clock_size", 32);
        f23608X1 = m11994a("countdown_clock_stroke_size", 4);
        f23616Y1 = m11994a("countdown_clock_text_size", 28);
        f23624Z1 = m11994a("draw_countdown_clock", bool2);
        f23632a2 = m11994a("inter_display_delay", 200L);
        f23640b2 = m11994a("maximum_close_button_delay_seconds", 999L);
        f23649c2 = m11994a("respect_close_button", bool2);
        f23658d2 = m11994a("lhs_skip_button", bool2);
        f23667e2 = m11994a("mute_controls_enabled", bool);
        f23676f2 = m11994a("allow_user_muting", bool2);
        f23685g2 = m11994a("mute_videos", bool);
        f23694h2 = m11994a("show_mute_by_default", bool);
        f23703i2 = m11994a("mute_with_user_settings", bool2);
        f23712j2 = m11994a("mute_button_size", 32);
        f23721k2 = m11994a("mute_button_margin", 10);
        f23730l2 = m11994a("mute_button_gravity", 85);
        f23739m2 = m11994a("progress_bar_step", 25L);
        f23748n2 = m11994a("progress_bar_scale", 10000);
        f23757o2 = m11994a("progress_bar_vertical_padding", -8);
        f23766p2 = m11994a("vs_buffer_indicator_size", 50);
        f23775q2 = m11994a("video_zero_length_as_computed", bool);
        f23784r2 = m11994a("set_poststitial_muted_initial_delay_ms", 500L);
        f23793s2 = m11994a("fsahrpg", bool2);
        f23802t2 = m11994a("eaafrwsoa", bool2);
        f23811u2 = m11994a("postitial_progress_bar_step_ms", 25L);
        f23820v2 = m11994a("postitial_progress_bar_on_bottom", bool2);
        f23829w2 = m11994a("postitial_progress_bar_vertical_padding", -8);
        f23838x2 = m11994a("postitial_progress_bar_scale", 10000);
        f23847y2 = m11994a("fahosu", bool);
        f23855z2 = m11994a("system_insets_mask", Integer.valueOf(AbstractC2817t7.m15229g()));
        f23425A2 = m11994a("system_bars_hide_list", "");
        f23433B2 = m11994a("aarwdc", bool);
        f23441C2 = m11994a("spirrs", bool2);
        f23449D2 = m11994a("suwvp", bool);
        f23457E2 = m11994a("web_video_player_html", "<!DOCTYPE html><html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><style>* { margin: 0; padding: 0; }body { background: #000; display: flex; justify-content: center; align-items: center; height: 100vh; overflow: hidden; }video { width: 100%; height: 100%; object-fit: contain; }</style></head><body><video {ATTRS}><source src=\"{SOURCE}\" type=\"video/mp4\"></video><script>const video = document.getElementById('video');video.addEventListener('ended', () => AndroidBridge.onEnded());video.addEventListener('play', () => AndroidBridge.onPlay());video.addEventListener('pause', () => AndroidBridge.onPause());video.addEventListener('timeupdate', () => AndroidBridge.onTimeUpdate(video.currentTime, video.duration));video.addEventListener('loadedmetadata', () => AndroidBridge.onLoaded(video.duration));video.addEventListener('error', () => AndroidBridge.onError(video.error?.message || 'Unknown error'));video.addEventListener('waiting', () => AndroidBridge.onBuffering(true));video.addEventListener('playing', () => AndroidBridge.onBuffering(false));</script></body></html>");
        f23465F2 = m11994a("track_app_killed", bool);
        f23473G2 = m11994a("track_ad_duration", bool);
        f23481H2 = AbstractC13186t92.m34588f("track_ad_duration_interval_ms", 1L, timeUnit);
        f23489I2 = m11994a("simplified_app_killed_detection", bool);
        f23497J2 = AbstractC13186t92.m34588f("app_closed_time_threshold_for_app_killed_event_ms", 60L, timeUnit);
        f23505K2 = m11994a("track_app_killed_during_mediated_ad", bool);
        f23513L2 = m11994a("track_mediated_ad_duration_interval_ms", -1L);
        f23521M2 = AbstractC13186t92.m34588f("app_closed_time_threshold_for_app_killed_during_mediated_ad_event_ms", 60L, timeUnit);
        f23529N2 = m11994a("nsuttcl", bool);
        f23537O2 = m11994a("submit_postback_timeout", Integer.valueOf((int) timeUnit.toMillis(10L)));
        f23545P2 = m11994a("submit_postback_retries", 4);
        f23553Q2 = m11994a("max_postback_attempts", 3);
        f23561R2 = m11994a("max_persisted_postbacks", 100);
        f23569S2 = m11994a("submit_web_tracker_timeout", Integer.valueOf((int) timeUnit.toMillis(7L)));
        f23577T2 = m11994a("sossp", bool);
        f23585U2 = m11994a("spp", bool2);
        f23593V2 = m11994a("fire_native_ad_postbacks_from_webview", bool);
        f23601W2 = m11994a("use_requests_for_native_ad_click_postbacks", bool);
        f23609X2 = m11994a("preload_postback_webview", bool);
        f23617Y2 = AbstractC13186t92.m34588f("ejt_ms", 5L, timeUnit);
        f23625Z2 = m11994a("stahcmi", bool);
        f23633a3 = m11994a("get_retry_delay_v1", Integer.valueOf((int) timeUnit.toMillis(10L)));
        f23641b3 = m11994a("http_connection_timeout", Integer.valueOf((int) timeUnit.toMillis(30L)));
        f23650c3 = m11994a("http_socket_timeout", Integer.valueOf((int) timeUnit.toMillis(20L)));
        f23659d3 = m11994a("fetch_ad_connection_timeout", Integer.valueOf((int) timeUnit.toMillis(30L)));
        f23668e3 = m11994a("fetch_ad_retry_count_v1", 1);
        f23677f3 = m11994a("faer", bool);
        f23686g3 = m11994a("faroae", bool);
        f23695h3 = m11994a("submit_data_retry_count_v1", 1);
        f23704i3 = m11994a("response_buffer_size", 16000);
        f23713j3 = m11994a("fetch_basic_settings_connection_timeout_ms", Integer.valueOf((int) timeUnit.toMillis(10L)));
        f23722k3 = m11994a("fetch_basic_settings_retry_count", 3);
        f23731l3 = m11994a("fetch_basic_settings_on_reconnect", bool);
        f23740m3 = m11994a("skip_fetch_basic_settings_if_not_connected", bool);
        f23749n3 = m11994a("fetch_basic_settings_retry_delay_ms", Integer.valueOf((int) timeUnit.toMillis(2L)));
        f23758o3 = m11994a("idflrwbe", bool);
        f23767p3 = m11994a("falawpr", bool);
        f23776q3 = m11994a("sort_query_parameters", bool);
        f23785r3 = AbstractC13186t92.m34588f("communicator_request_timeout_ms", 10L, timeUnit);
        f23794s3 = m11994a("communicator_request_retry_count", 3);
        f23803t3 = AbstractC13186t92.m34588f("communicator_request_retry_delay_ms", 2L, timeUnit);
        f23812u3 = m11994a("rfbsd_ms", -1L);
        f23821v3 = m11994a("ehkpd_ms", 500L);
        f23830w3 = m11994a("rironc", bool);
        f23839x3 = m11994a("rroncbd", bool);
        f23848y3 = AbstractC13186t92.m34588f("wverc_ms", 5L, timeUnit);
        f23856z3 = m11994a("suohfrl", bool);
        f23426A3 = m11994a("lvrc", 1);
        f23434B3 = m11994a("spbuuws", bool);
        f23442C3 = m11994a("session_tracking_cooldown_on_event_fire", bool2);
        f23450D3 = m11994a("session_tracking_resumed_cooldown_minutes", 90L);
        f23458E3 = m11994a("session_tracking_paused_cooldown_minutes", 90L);
        f23466F3 = m11994a("qq", bool);
        f23474G3 = m11994a("qq1", bool2);
        f23482H3 = m11994a("qq2", bool);
        f23490I3 = m11994a("qq3", bool2);
        f23498J3 = m11994a("qq4", bool2);
        f23506K3 = m11994a("qq5", bool2);
        f23514L3 = m11994a("qq6", bool2);
        f23522M3 = m11994a("qq7", bool2);
        f23530N3 = m11994a("qq8", bool2);
        f23538O3 = m11994a("qq9", bool);
        f23546P3 = m11994a("qq10", bool2);
        f23554Q3 = m11994a("qq11", bool2);
        f23562R3 = m11994a("qq12", bool2);
        f23570S3 = m11994a("pui", bool2);
        f23578T3 = m11994a("plugin_version", "");
        f23586U3 = m11994a("validate_admob_adapter_sdk_version", bool2);
        f23594V3 = m11994a("ccbtbsic", bool);
        f23602W3 = m11994a("hgn", bool2);
        f23610X3 = m11994a("cso", bool2);
        f23618Y3 = m11994a("cfs", bool2);
        f23626Z3 = m11994a("cmi", bool2);
        f23634a4 = m11994a("crat", bool2);
        f23642b4 = m11994a("cvs", bool2);
        f23651c4 = m11994a("caf", bool2);
        f23660d4 = m11994a("cf", bool2);
        f23669e4 = m11994a("cmtl", bool2);
        f23678f4 = m11994a("cnr", bool2);
        f23687g4 = m11994a("ccr", bool);
        f23696h4 = m11994a(C5626m.f40433C, bool2);
        f23705i4 = m11994a("volume_normalization_factor", Float.valueOf(100.0f));
        f23714j4 = m11994a("system_user_agent_collection_enabled", bool);
        f23723k4 = m11994a("user_agent_collection_enabled", bool);
        f23732l4 = m11994a("use_cached_user_agent_as_default", bool2);
        f23741m4 = m11994a("collect_user_agent_on_background_thread", bool);
        f23750n4 = m11994a("collect_device_angle", bool2);
        f23759o4 = m11994a("collect_device_movement", bool2);
        f23768p4 = m11994a("movement_degradation", Float.valueOf(0.75f));
        f23777q4 = m11994a("device_sensor_period_ms", 250);
        f23786r4 = m11994a("mps", "");
        f23795s4 = m11994a("mpsl", 3);
        f23804t4 = m11994a(C3658Uc.f29981c, "com.applovin,dalvik,java,android,com.android");
        f23813u4 = m11994a("cmps", bool);
        f23822v4 = m11994a("rmps", bool);
        f23831w4 = m11994a("collect_webview_package_info", bool);
        f23840x4 = m11994a("webview_package_names", "com.google.android.webview,com.android.webview");
        f23849y4 = m11994a("collect_opengl_version", bool);
        f23857z4 = m11994a("ncre", bool);
        f23427A4 = m11994a("ncrs", "4,5,6,7,8,11,16");
        f23435B4 = m11994a("ncrcs", bool);
        f23443C4 = m11994a("ncrcai", bool2);
        f23451D4 = m11994a("tmas", "");
        f23459E4 = m11994a("tmasl", "");
        f23467F4 = m11994a("tmahl", 1);
        f23475G4 = m11994a("suia", bool2);
        f23483H4 = m11994a("asicl", 1);
        f23491I4 = m11994a("aeicl", 1);
        f23499J4 = m11994a("aeisupf", bool);
        f23507K4 = m11994a("aeistl", -1);
        f23515L4 = m11994a("aeistsr", "5");
        f23523M4 = m11994a("csbi", bool);
        f23531N4 = AbstractC13186t92.m34588f("btt_ms", 20L, timeUnit);
        f23539O4 = m11994a("chs", bool);
        f23547P4 = m11994a("dltc", "");
        f23555Q4 = m11994a("sy_stc", JsonUtils.EMPTY_JSON);
        f23563R4 = m11994a("se_stc", JsonUtils.EMPTY_JSON);
        f23571S4 = m11994a("gl_stc", JsonUtils.EMPTY_JSON);
        f23579T4 = m11994a("crpaf", bool);
        f23587U4 = m11994a("sdks_to_detect", "");
        f23595V4 = m11994a("tps_startup", bool2);
        f23603W4 = m11994a("umsm", bool);
        f23611X4 = m11994a("vast_image_html", "<html><head><style>html,body{height:100%;width:100%}body{background-image:url({SOURCE});background-repeat:no-repeat;background-size:contain;background-position:center;}a{position:absolute;top:0;bottom:0;left:0;right:0}</style></head><body><a href=\"applovin://com.applovin.sdk/adservice/track_click_now\"></a></body></html>");
        f23619Y4 = m11994a("vast_link_html", "<html><head><style>html,body,iframe{height:100%;width:100%;}body{margin:0}iframe{border:0;overflow:hidden;position:absolute}</style></head><body><iframe src={SOURCE} frameborder=0></iframe></body></html>");
        f23627Z4 = m11994a("vast_max_response_length", 640000);
        f23635a5 = m11994a("vast_max_wrapper_depth", 5);
        f23643b5 = m11994a("vast_unsupported_video_extensions", "ogv,flv");
        f23652c5 = m11994a("vast_unsupported_video_types", "video/ogg,video/x-flv");
        f23661d5 = m11994a("vast_validate_with_extension_if_no_video_type", bool2);
        f23670e5 = m11994a("vast_wrapper_resolution_retry_count_v1", 1);
        f23679f5 = m11994a("vast_wrapper_resolution_connection_timeout", Integer.valueOf((int) timeUnit.toMillis(30L)));
        f23688g5 = m11994a("vast_industry_icon_max_size", 20);
        f23697h5 = m11994a("vast_industry_icon_margin", 12);
        f23706i5 = m11994a("vast_industry_icon_gravity", 85);
        f23715j5 = m11994a("vast_native_mute_button_size", 24);
        f23724k5 = m11994a("vast_native_play_pause_button_size", 24);
        f23733l5 = m11994a("vast_native_video_widget_padding", 6);
        f23742m5 = m11994a("vast_native_video_widget_alpha", Float.valueOf(0.5f));
        f23751n5 = m11994a("vast_native_video_widgets_enabled", bool2);
        f23760o5 = m11994a("vast_replay_video_upon_completion", bool2);
        f23769p5 = m11994a("vast_replay_icon_size", 64);
        f23778q5 = m11994a("vcjfhr", bool);
        f23787r5 = m11994a("vcjfhrr", "(?:<|%3C)script[^>]*src=\"(https[^\"]*\\.js[^\"]*)\".*?(?:>|%3E)");
        f23796s5 = m11994a("vpenfxr", "(<Error><!\\[CDATA\\[[^>]*><\\/Error>)");
        f23805t5 = m11994a("vast_fire_trackers_from_webview", bool);
        f23814u5 = m11994a("ree", bool2);
        AbstractC2870z4.a aVar = AbstractC2870z4.a.DEFAULT;
        f23823v5 = m11994a("ree_t", Integer.valueOf(aVar.m15873b()));
        f23832w5 = m11994a("btee", bool2);
        f23841x5 = m11994a("btet", Integer.valueOf(aVar.m15873b()));
        f23850y5 = m11994a("reetoa", bool);
        f23858z5 = m11994a("reet_msfs", Integer.valueOf(aVar.m15873b()));
        AbstractC2870z4.a aVar2 = AbstractC2870z4.a.V2;
        f23428A5 = m11994a("reet_msma", Integer.valueOf(aVar2.m15873b()));
        f23436B5 = m11994a("reet_msmd", Integer.valueOf(aVar.m15873b()));
        f23444C5 = m11994a("reet_asfp", Integer.valueOf(aVar.m15873b()));
        f23452D5 = m11994a("reet_asfg", Integer.valueOf(aVar.m15873b()));
        f23460E5 = m11994a("reet_aset", Integer.valueOf(aVar.m15873b()));
        f23468F5 = m11994a("reet_asaet", Integer.valueOf(aVar2.m15873b()));
        f23476G5 = m11994a("reet_esdi", Integer.valueOf(aVar.m15873b()));
        f23484H5 = m11994a("reet_esrp", Integer.valueOf(aVar.m15873b()));
        f23492I5 = m11994a("reet_lv", Integer.valueOf(aVar2.m15873b()));
        f23500J5 = m11994a("apdra", bool);
        f23508K5 = m11994a("apdrfs", bool);
        f23516L5 = m11994a("apdrma", bool);
        f23524M5 = m11994a("apdrmd", bool);
        f23532N5 = m11994a("apdrfa", bool);
        f23540O5 = m11994a("apdrev", bool);
        f23548P5 = m11994a("apdrdi", bool);
        f23556Q5 = m11994a("apdrrp", bool);
        f23564R5 = m11994a("server_timestamp_ms", 0L);
        f23572S5 = m11994a("device_timestamp_ms", 0L);
        f23580T5 = m11994a("stpfef", bool);
        f23588U5 = m11994a("gzip_min_length", 0);
        f23596V5 = m11994a("gzip_encoding_default", bool);
        f23604W5 = m11994a("fetch_settings_gzip", bool);
        f23612X5 = m11994a("device_init_gzip", bool);
        f23620Y5 = m11994a("fetch_ad_gzip", bool);
        f23628Z5 = m11994a("event_tracking_gzip", bool);
        f23636a6 = m11994a("reward_postback_gzip", bool);
        f23644b6 = m11994a("avg", bool);
        f23653c6 = m11994a("handle_render_process_gone", bool2);
        f23662d6 = m11994a("rworpg", bool2);
        f23671e6 = m11994a("fdadaomr", bool2);
        f23680f6 = m11994a("vfswccar", bool);
        f23689g6 = m11994a("sparafad", bool);
        f23698h6 = m11994a("fahctdmr", bool);
        f23707i6 = m11994a("teorpc", bool);
        f23716j6 = m11994a("set_webview_render_process_client", bool);
        f23725k6 = m11994a("disable_webview_hardware_acceleration", bool);
        f23734l6 = m11994a("anr_detection_enabled", bool);
        f23743m6 = m11994a("anr_trigger_millis", 4000L);
        f23752n6 = m11994a("anr_touch_millis", Long.valueOf(C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS));
        f23761o6 = m11994a("anr_check_millis", Long.valueOf(C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS));
        f23770p6 = m11994a("uobid", bool2);
        f23779q6 = m11994a("bvde", bool);
        f23788r6 = m11994a("bvdidm", 1000L);
        f23797s6 = m11994a("bvdim", 4000L);
        f23806t6 = m11994a("bvdrs", 10);
        f23815u6 = m11994a("bvdct", 230);
        f23824v6 = m11994a("bvdict", 3);
        f23833w6 = m11994a("bvad", bool);
        f23842x6 = m11994a("bvebb", bool2);
        f23851y6 = m11994a("bvscb", bool2);
        f23859z6 = m11994a("bvlmtb", -1L);
        f23429A6 = m11994a("bvsafw", bool2);
        f23437B6 = m11994a("bvdtr", 2);
        f23445C6 = m11994a("bvdtc", 2);
        f23453D6 = m11994a("stcpc", bool);
        f23461E6 = m11994a("stcic", bool2);
        f23469F6 = m11994a("qjscwwvl", bool);
        f23477G6 = m11994a("web_contents_debugging_enabled", bool);
        f23485H6 = m11994a("fcioiauiidb", bool2);
        f23493I6 = m11994a("teouauiidb", bool2);
        f23501J6 = m11994a("usc", bool);
        f23509K6 = m11994a("should_apply_web_view_settings_to_web_view_button", bool);
        f23517L6 = m11994a("should_use_cached_screen_size_for_foldable_devices", bool2);
        f23525M6 = m11994a("should_persist_shared_prefs_with_background_commit", bool);
        f23533N6 = m11994a("wvmldt", -1);
        f23541O6 = m11994a("fmldt", -1);
        f23549P6 = m11994a("csl", -1);
        f23557Q6 = m11994a("should_use_applovin_adaptive_sizing_formula", bool);
        f23565R6 = m11994a("cdbpn", bool);
        f23573S6 = m11994a("cavdi", bool);
        f23581T6 = m11994a("pvdiaqp", bool);
        f23589U6 = m11994a("sudbia", bool);
        f23597V6 = m11994a("pbpn", "");
        f23605W6 = m11994a("nvelifapd", bool);
        f23613X6 = m11994a("ssarwusa", bool);
        f23621Y6 = m11994a("ignored_auto_redirect_schemes", String.join(",", "about", "data", "file"));
        f23629Z6 = m11994a("sswskan", bool);
        f23637a7 = m11994a("fraseon", bool);
        f23645b7 = m11994a("mraorpg", -1);
        f23654c7 = m11994a("ardorpgm", 50L);
        f23663d7 = m11994a("rafafe", bool);
        f23672e7 = m11994a("pafafoefc", bool);
        f23681f7 = m11994a("stiofc", 2);
        f23690g7 = m11994a("swvlbparpg", bool2);
        f23699h7 = m11994a("config_consent_dialog_state", "unknown");
        f23708i7 = m11994a("country_code", "");
        f23717j7 = m11994a("approved_installers_for_package_name_override", "com.google.android.packageinstaller");
        f23726k7 = m11994a("consent_flow_doc_url", "https://support.axon.ai/en/max/android/overview/terms-and-privacy-policy-flow");
        f23735l7 = m11994a("consent_flow_unity_doc_url", "https://support.axon.ai/en/max/unity/overview/terms-and-privacy-policy-flow");
        f23744m7 = m11994a("cfadtml", 20);
        f23753n7 = m11994a("cfgcsmrc", -1);
        f23762o7 = m11994a("cfgcsrec", String.valueOf(3));
        f23771p7 = m11994a("enable_custom_tabs_service", bool2);
        f23780q7 = m11994a("custom_tabs_chrome_package_names", "com.android.chrome");
        f23789r7 = m11994a("custom_tabs_prefer_default_browser", bool2);
        f23798s7 = m11994a("custom_tabs_animation_enabled", bool2);
        f23807t7 = m11994a("custom_tabs_open_external_browser_on_failure", bool2);
        f23816u7 = m11994a("gawvbu", "https://applovin.com");
        f23825v7 = m11994a("c_sticky_topics", "safedk_init,user_info");
        f23834w7 = m11994a("communicator_enabled", bool2);
        f23843x7 = m11994a("adse", bool2);
    }

    public C2548c5(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified");
        }
        if (obj == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        this.f23860a = str;
        this.f23861b = obj;
    }

    /* renamed from: c */
    public static Collection m11995c() {
        return Collections.synchronizedCollection(f23655d.values());
    }

    /* renamed from: a */
    public Object m11996a() {
        return this.f23861b;
    }

    /* renamed from: b */
    public String m11998b() {
        return this.f23860a;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof C2548c5)) {
            return 0;
        }
        return this.f23860a.compareTo(((C2548c5) obj).m11998b());
    }

    /* renamed from: a */
    public Object m11997a(Object obj) {
        return this.f23861b.getClass().cast(obj);
    }

    /* renamed from: a */
    public static C2548c5 m11994a(String str, Object obj) {
        if (obj != null) {
            if (f23646c.contains(obj.getClass())) {
                C2548c5 c2548c5 = new C2548c5(str, obj);
                Map map = f23655d;
                if (!map.containsKey(str)) {
                    map.put(str, c2548c5);
                    return c2548c5;
                }
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Setting has already been used: ", str));
            }
            throw new IllegalArgumentException("Unsupported value type: " + obj.getClass());
        }
        throw new IllegalArgumentException("No default value specified");
    }

    /* renamed from: a */
    public static C2548c5 m11993a(String str) {
        return (C2548c5) f23655d.get(str);
    }
}
