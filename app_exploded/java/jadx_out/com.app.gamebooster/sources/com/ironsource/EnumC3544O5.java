package com.ironsource;

import androidx.media3.common.PlaybackException;
import com.adjust.sdk.network.ErrorCodes;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.ironsource.InterfaceC3727Y9;
import com.ironsource.InterfaceC5210o3;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.InterfaceC5463ze;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5145b;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5148e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.safedk.android.internal.C5651d;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.enums.EnumEntries;
import org.apache.commons.net.bsd.RCommandClient;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.imap.IMAP;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.net.smtp.SMTPReply;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.O5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC3544O5 {

    /* renamed from: o7 */
    private static final /* synthetic */ EnumC3544O5[] f29416o7;

    /* renamed from: p7 */
    private static final /* synthetic */ EnumEntries f29425p7;

    /* renamed from: a */
    private final int f29506a;

    /* renamed from: b */
    public static final EnumC3544O5 f29291b = new EnumC3544O5("FIRST_INSTANCE", 0, 14);

    /* renamed from: c */
    public static final EnumC3544O5 f29300c = new EnumC3544O5("CONSENT_TRUE_CODE", 1, 40);

    /* renamed from: d */
    public static final EnumC3544O5 f29309d = new EnumC3544O5("CONSENT_FALSE_CODE", 2, 41);

    /* renamed from: e */
    public static final EnumC3544O5 f29318e = new EnumC3544O5("CONSENT_TCF_CODE", 3, 42);

    /* renamed from: f */
    public static final EnumC3544O5 f29327f = new EnumC3544O5("CONSENT_IADS", 4, 43);

    /* renamed from: g */
    public static final EnumC3544O5 f29336g = new EnumC3544O5("APP_ENTER_BACKGROUND", 5, 44);

    /* renamed from: h */
    public static final EnumC3544O5 f29345h = new EnumC3544O5("APP_ENTER_FOREGROUND", 6, 45);

    /* renamed from: i */
    public static final EnumC3544O5 f29354i = new EnumC3544O5("SET_META_DATA", 7, 50);

    /* renamed from: j */
    public static final EnumC3544O5 f29363j = new EnumC3544O5("SET_META_DATA_AFTER_INIT", 8, 51);

    /* renamed from: k */
    public static final EnumC3544O5 f29372k = new EnumC3544O5("SET_USER_ID", 9, 52);

    /* renamed from: l */
    public static final EnumC3544O5 f29381l = new EnumC3544O5("SET_WATERFALL_CONFIGURATION", 10, 53);

    /* renamed from: m */
    public static final EnumC3544O5 f29390m = new EnumC3544O5("REGISTER_TRIGGER", 11, 54);

    /* renamed from: n */
    public static final EnumC3544O5 f29399n = new EnumC3544O5("REGISTER_TRIGGER_SUCCESS", 12, 55);

    /* renamed from: o */
    public static final EnumC3544O5 f29408o = new EnumC3544O5("REGISTER_TRIGGER_FAIL", 13, 56);

    /* renamed from: p */
    public static final EnumC3544O5 f29417p = new EnumC3544O5("SET_NETWORK_DATA", 14, 57);

    /* renamed from: q */
    public static final EnumC3544O5 f29426q = new EnumC3544O5("SET_CLIENT_SIDE_CALLBACKS", 15, 59);

    /* renamed from: r */
    public static final EnumC3544O5 f29434r = new EnumC3544O5("GET_ADVERTISING_ID", 16, 65);

    /* renamed from: s */
    public static final EnumC3544O5 f29442s = new EnumC3544O5("SHOULD_TRACK_NETWORK_STATE", 17, 66);

    /* renamed from: t */
    public static final EnumC3544O5 f29450t = new EnumC3544O5("SET_LOG_LISTENER", 18, 67);

    /* renamed from: u */
    public static final EnumC3544O5 f29458u = new EnumC3544O5("SET_RV_SERVER_PARAMS", 19, 68);

    /* renamed from: v */
    public static final EnumC3544O5 f29466v = new EnumC3544O5("TEST_SUITE_LAUNCH_TS", 20, 70);

    /* renamed from: w */
    public static final EnumC3544O5 f29474w = new EnumC3544O5("TEST_SUITE_OPENED_SUCCESSFULLY", 21, 71);

    /* renamed from: x */
    public static final EnumC3544O5 f29482x = new EnumC3544O5("TEST_SUITE_FAILED_TO_OPEN", 22, 72);

    /* renamed from: y */
    public static final EnumC3544O5 f29490y = new EnumC3544O5("TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY", 23, 73);

    /* renamed from: z */
    public static final EnumC3544O5 f29498z = new EnumC3544O5("TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD", 24, 74);

    /* renamed from: A */
    public static final EnumC3544O5 f29075A = new EnumC3544O5("TROUBLESHOOTING_INITIALIZING_AD_QUALITY_SDK_EVENT", 25, 80);

    /* renamed from: B */
    public static final EnumC3544O5 f29083B = new EnumC3544O5("TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT", 26, 81);

    /* renamed from: C */
    public static final EnumC3544O5 f29091C = new EnumC3544O5("TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT", 27, 82);

    /* renamed from: D */
    public static final EnumC3544O5 f29099D = new EnumC3544O5("TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT", 28, 83);

    /* renamed from: E */
    public static final EnumC3544O5 f29107E = new EnumC3544O5("TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST", 29, 84);

    /* renamed from: F */
    public static final EnumC3544O5 f29115F = new EnumC3544O5("TROUBLESHOOTING_AD_QUALITY_REVENUE_DATA_REPORTING_ENABLED_EVENT", 30, 85);

    /* renamed from: G */
    public static final EnumC3544O5 f29123G = new EnumC3544O5("GDPR_CONSENTS", 31, 90);

    /* renamed from: H */
    public static final EnumC3544O5 f29131H = new EnumC3544O5("SET_CCPA", 32, 91);

    /* renamed from: I */
    public static final EnumC3544O5 f29139I = new EnumC3544O5("SET_COPPA", 33, 92);

    /* renamed from: J */
    public static final EnumC3544O5 f29147J = new EnumC3544O5("GDPR_CONSENT", 34, 93);

    /* renamed from: K */
    public static final EnumC3544O5 f29155K = new EnumC3544O5("REWARDED_VIDEO_FETCH_AVAILABILITY_FALSE", 35, 102);

    /* renamed from: L */
    public static final EnumC3544O5 f29163L = new EnumC3544O5("FIRST_INSTANCE_RESULT", 36, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);

    /* renamed from: M */
    public static final EnumC3544O5 f29171M = new EnumC3544O5("INIT_AFTER_REACHABILITY_CHANGE", 37, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);

    /* renamed from: N */
    public static final EnumC3544O5 f29179N = new EnumC3544O5("USING_CACHE_FOR_INIT_EVENT", 38, 140);

    /* renamed from: O */
    public static final EnumC3544O5 f29187O = new EnumC3544O5("REWARDED_VIDEO_DAILY_CAPPED", 39, FTPReply.FILE_STATUS_OK);

    /* renamed from: P */
    public static final EnumC3544O5 f29195P = new EnumC3544O5("INTERSTITIAL_DAILY_CAPPED", 40, 250);

    /* renamed from: Q */
    public static final EnumC3544O5 f29203Q = new EnumC3544O5("INIT_COMPLETE", 41, RCommandClient.DEFAULT_PORT);

    /* renamed from: R */
    public static final EnumC3544O5 f29211R = new EnumC3544O5("SDK_INIT_FAILED", 42, 515);

    /* renamed from: S */
    public static final EnumC3544O5 f29219S = new EnumC3544O5("SDK_INIT_SUCCESS", 43, 516);

    /* renamed from: T */
    public static final EnumC3544O5 f29227T = new EnumC3544O5("INIT_DEFERRED_DATA", 44, 517);

    /* renamed from: U */
    public static final EnumC3544O5 f29235U = new EnumC3544O5("IADS_INIT", 45, 600);

    /* renamed from: V */
    public static final EnumC3544O5 f29243V = new EnumC3544O5("IADS_INIT_SUCCESS", 46, 601);

    /* renamed from: W */
    public static final EnumC3544O5 f29251W = new EnumC3544O5("IADS_INIT_FAIL", 47, IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD);

    /* renamed from: X */
    public static final EnumC3544O5 f29259X = new EnumC3544O5("RV_BUSINESS_MEDIATION_LOAD", 48, 1000);

    /* renamed from: Y */
    public static final EnumC3544O5 f29267Y = new EnumC3544O5("RV_BUSINESS_INSTANCE_LOAD", 49, 1001);

    /* renamed from: Z */
    public static final EnumC3544O5 f29275Z = new EnumC3544O5("RV_BUSINESS_INSTANCE_LOAD_SUCCESS", 50, 1002);

    /* renamed from: a0 */
    public static final EnumC3544O5 f29283a0 = new EnumC3544O5("RV_BUSINESS_MEDIATION_LOAD_SUCCESS", 51, 1003);

    /* renamed from: b0 */
    public static final EnumC3544O5 f29292b0 = new EnumC3544O5("RV_BUSINESS_INSTANCE_OPENED", 52, 1005);

    /* renamed from: c0 */
    public static final EnumC3544O5 f29301c0 = new EnumC3544O5("RV_BUSINESS_INSTANCE_CLICKED", 53, 1006);

    /* renamed from: d0 */
    public static final EnumC3544O5 f29310d0 = new EnumC3544O5("RV_BUSINESS_INSTANCE_REWARDED", 54, 1010);

    /* renamed from: e0 */
    public static final EnumC3544O5 f29319e0 = new EnumC3544O5("RV_INSTANCE_COLLECT_TOKEN", 55, 1020);

    /* renamed from: f0 */
    public static final EnumC3544O5 f29328f0 = new EnumC3544O5("RV_INSTANCE_COLLECT_TOKEN_SUCCESS", 56, IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT);

    /* renamed from: g0 */
    public static final EnumC3544O5 f29337g0 = new EnumC3544O5("RV_INSTANCE_COLLECT_TOKEN_FAILED", 57, IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW);

    /* renamed from: h0 */
    public static final EnumC3544O5 f29346h0 = new EnumC3544O5("RV_INSTANCE_COLLECT_TOKEN_TIMED_OUT", 58, 1023);

    /* renamed from: i0 */
    public static final EnumC3544O5 f29355i0 = new EnumC3544O5("RV_SET_CONFIGURATION", 59, 1053);

    /* renamed from: j0 */
    public static final EnumC3544O5 f29364j0 = new EnumC3544O5("RV_API_SHOW_CALLED", 60, ErrorCodes.THROWABLE);

    /* renamed from: k0 */
    public static final EnumC3544O5 f29373k0 = new EnumC3544O5("RV_API_HAS_AVAILABILITY_TRUE", 61, 1101);

    /* renamed from: l0 */
    public static final EnumC3544O5 f29382l0 = new EnumC3544O5("RV_API_HAS_AVAILABILITY_FALSE", 62, 1102);

    /* renamed from: m0 */
    public static final EnumC3544O5 f29391m0 = new EnumC3544O5("RV_CHECK_PLACEMENT_CAPPED", 63, 1104);

    /* renamed from: n0 */
    public static final EnumC3544O5 f29400n0 = new EnumC3544O5("RV_API_IS_CAPPED_TRUE", 64, 1110);

    /* renamed from: o0 */
    public static final EnumC3544O5 f29409o0 = new EnumC3544O5("RV_CALLBACK_AVAILABILITY_TRUE", 65, 1111);

    /* renamed from: p0 */
    public static final EnumC3544O5 f29418p0 = new EnumC3544O5("RV_CALLBACK_AVAILABILITY_FALSE", 66, 1112);

    /* renamed from: q0 */
    public static final EnumC3544O5 f29427q0 = new EnumC3544O5("RV_CALLBACK_SHOW_FAILED", 67, 1113);

    /* renamed from: r0 */
    public static final EnumC3544O5 f29435r0 = new EnumC3544O5("RV_CALLBACK_AD_CLICKED", 68, 1114);

    /* renamed from: s0 */
    public static final EnumC3544O5 f29443s0 = new EnumC3544O5("RV_CALLBACK_AD_INFO_CHANGED", 69, 1115);

    /* renamed from: t0 */
    public static final EnumC3544O5 f29451t0 = new EnumC3544O5("RV_CHECK_READY_TRUE", 70, 1116);

    /* renamed from: u0 */
    public static final EnumC3544O5 f29459u0 = new EnumC3544O5("RV_CHECK_READY_FALSE", 71, 1117);

    /* renamed from: v0 */
    public static final EnumC3544O5 f29467v0 = new EnumC3544O5("RV_INSTANCE_LOAD_FAILED", 72, InterfaceC5463ze.c.f38402d);

    /* renamed from: w0 */
    public static final EnumC3544O5 f29475w0 = new EnumC3544O5("RV_INSTANCE_SHOW", 73, InterfaceC5463ze.a.f38388b);

    /* renamed from: x0 */
    public static final EnumC3544O5 f29483x0 = new EnumC3544O5("RV_INSTANCE_SHOW_FAILED", 74, InterfaceC5463ze.a.f38389c);

    /* renamed from: y0 */
    public static final EnumC3544O5 f29491y0 = new EnumC3544O5("RV_INSTANCE_CLOSED", 75, InterfaceC5463ze.a.f38393g);

    /* renamed from: z0 */
    public static final EnumC3544O5 f29499z0 = new EnumC3544O5("RV_INSTANCE_STARTED", 76, 1204);

    /* renamed from: A0 */
    public static final EnumC3544O5 f29076A0 = new EnumC3544O5("RV_INSTANCE_ENDED", 77, 1205);

    /* renamed from: B0 */
    public static final EnumC3544O5 f29084B0 = new EnumC3544O5("RV_INSTANCE_VISIBLE", 78, InterfaceC5463ze.a.f38391e);

    /* renamed from: C0 */
    public static final EnumC3544O5 f29092C0 = new EnumC3544O5("RV_INSTANCE_AVAILABILITY_TRUE", 79, 1207);

    /* renamed from: D0 */
    public static final EnumC3544O5 f29100D0 = new EnumC3544O5("RV_INSTANCE_AVAILABILITY_FALSE", 80, 1208);

    /* renamed from: E0 */
    public static final EnumC3544O5 f29108E0 = new EnumC3544O5("RV_INSTANCE_SHOW_CHANCE", 81, 1209);

    /* renamed from: F0 */
    public static final EnumC3544O5 f29116F0 = new EnumC3544O5("RV_INSTANCE_READY_TRUE", 82, InterfaceC5463ze.a.f38396j);

    /* renamed from: G0 */
    public static final EnumC3544O5 f29124G0 = new EnumC3544O5("RV_INSTANCE_READY_FALSE", 83, InterfaceC5463ze.a.f38397k);

    /* renamed from: H0 */
    public static final EnumC3544O5 f29132H0 = new EnumC3544O5("RV_INSTANCE_LOAD_FAILED_REASON", 84, 1212);

    /* renamed from: I0 */
    public static final EnumC3544O5 f29140I0 = new EnumC3544O5("RV_INSTANCE_LOAD_NO_FILL", 85, 1213);

    /* renamed from: J0 */
    public static final EnumC3544O5 f29148J0 = new EnumC3544O5("RV_MEDIATION_LOAD_ERROR", 86, 1220);

    /* renamed from: K0 */
    public static final EnumC3544O5 f29156K0 = new EnumC3544O5("RV_AUCTION_REQUEST", 87, 1300);

    /* renamed from: L0 */
    public static final EnumC3544O5 f29164L0 = new EnumC3544O5("RV_AUCTION_FAILED", 88, InterfaceC5463ze.c.f38403e);

    /* renamed from: M0 */
    public static final EnumC3544O5 f29172M0 = new EnumC3544O5("RV_AUCTION_SUCCESS", 89, 1302);

    /* renamed from: N0 */
    public static final EnumC3544O5 f29180N0 = new EnumC3544O5("RV_AD_UNIT_CAPPED", 90, 1303);

    /* renamed from: O0 */
    public static final EnumC3544O5 f29188O0 = new EnumC3544O5("RV_AUCTION_REQUEST_WATERFALL", 91, 1310);

    /* renamed from: P0 */
    public static final EnumC3544O5 f29196P0 = new EnumC3544O5("RV_AUCTION_RESPONSE_WATERFALL", 92, 1311);

    /* renamed from: Q0 */
    public static final EnumC3544O5 f29204Q0 = new EnumC3544O5("RV_COLLECT_TOKENS", 93, 1320);

    /* renamed from: R0 */
    public static final EnumC3544O5 f29212R0 = new EnumC3544O5("RV_COLLECT_TOKENS_COMPLETED", 94, 1321);

    /* renamed from: S0 */
    public static final EnumC3544O5 f29220S0 = new EnumC3544O5("RV_COLLECT_TOKENS_FAILED", 95, 1322);

    /* renamed from: T0 */
    public static final EnumC3544O5 f29228T0 = new EnumC3544O5("RV_CAP_PLACEMENT", 96, 1400);

    /* renamed from: U0 */
    public static final EnumC3544O5 f29236U0 = new EnumC3544O5("RV_CAP_SESSION", 97, 1401);

    /* renamed from: V0 */
    public static final EnumC3544O5 f29244V0 = new EnumC3544O5("RV_DO_INSTANCE_NOT_FOUND_IN_AVAILABILITY_CHECK", 98, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);

    /* renamed from: W0 */
    public static final EnumC3544O5 f29252W0 = new EnumC3544O5("RV_DO_BUSINESS_INSTANCE_NOT_FOUND_IN_LOAD", 99, InterfaceC5463ze.c.f38404f);

    /* renamed from: X0 */
    public static final EnumC3544O5 f29260X0 = new EnumC3544O5("RV_DO_BUSINESS_INSTANCE_NOT_FOUND_IN_SHOW", 100, InterfaceC5463ze.a.f38394h);

    /* renamed from: Y0 */
    public static final EnumC3544O5 f29268Y0 = new EnumC3544O5("RV_OPERATIONAL_LOAD_AD", 101, 1600);

    /* renamed from: Z0 */
    public static final EnumC3544O5 f29276Z0 = new EnumC3544O5("RV_OPERATIONAL_LOAD_SUCCESS", 102, 1601);

    /* renamed from: a1 */
    public static final EnumC3544O5 f29284a1 = new EnumC3544O5("RV_OPERATIONAL_LOAD_FAILED", 103, 1602);

    /* renamed from: b1 */
    public static final EnumC3544O5 f29293b1 = new EnumC3544O5("RV_OPERATIONAL_GET_REWARD", 104, 1603);

    /* renamed from: c1 */
    public static final EnumC3544O5 f29302c1 = new EnumC3544O5("RV_PRELOAD_ADUNIT_INITIATED", 105, 1604);

    /* renamed from: d1 */
    public static final EnumC3544O5 f29311d1 = new EnumC3544O5("RV_PRELOAD_ADUNIT_FAILED", Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE, 1605);

    /* renamed from: e1 */
    public static final EnumC3544O5 f29320e1 = new EnumC3544O5("RV_PRELOAD_ADUNIT_LOAD_SUCCESS", 107, 1606);

    /* renamed from: f1 */
    public static final EnumC3544O5 f29329f1 = new EnumC3544O5("IS_AUCTION_REQUEST", 108, 2000);

    /* renamed from: g1 */
    public static final EnumC3544O5 f29338g1 = new EnumC3544O5("IS_LOAD_CALLED", 109, 2001);

    /* renamed from: h1 */
    public static final EnumC3544O5 f29347h1 = new EnumC3544O5("IS_INSTANCE_LOAD", 110, 2002);

    /* renamed from: i1 */
    public static final EnumC3544O5 f29356i1 = new EnumC3544O5("IS_INSTANCE_LOAD_SUCCESS", 111, 2003);

    /* renamed from: j1 */
    public static final EnumC3544O5 f29365j1 = new EnumC3544O5("IS_CALLBACK_LOAD_SUCCESS", 112, 2004);

    /* renamed from: k1 */
    public static final EnumC3544O5 f29374k1 = new EnumC3544O5("IS_INSTANCE_OPENED", 113, 2005);

    /* renamed from: l1 */
    public static final EnumC3544O5 f29383l1 = new EnumC3544O5("IS_INSTANCE_CLICKED", Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 2006);

    /* renamed from: m1 */
    public static final EnumC3544O5 f29392m1 = new EnumC3544O5("IS_INSTANCE_COLLECT_TOKEN", Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, IronSourceError.ERROR_NEW_INIT_API_ALREADY_CALLED);

    /* renamed from: n1 */
    public static final EnumC3544O5 f29401n1 = new EnumC3544O5("IS_INSTANCE_COLLECT_TOKEN_SUCCESS", Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 2021);

    /* renamed from: o1 */
    public static final EnumC3544O5 f29410o1 = new EnumC3544O5("IS_INSTANCE_COLLECT_TOKEN_FAILED", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 2022);

    /* renamed from: p1 */
    public static final EnumC3544O5 f29419p1 = new EnumC3544O5("IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT", Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 2023);

    /* renamed from: q1 */
    public static final EnumC3544O5 f29428q1 = new EnumC3544O5("IS_SET_CONFIGURATION", 119, 2053);

    /* renamed from: r1 */
    public static final EnumC3544O5 f29436r1 = new EnumC3544O5("IS_SHOW_CALLED", 120, C3463Je.f28779g);

    /* renamed from: s1 */
    public static final EnumC3544O5 f29444s1 = new EnumC3544O5("IS_CHECK_READY_TRUE", Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 2101);

    /* renamed from: t1 */
    public static final EnumC3544O5 f29452t1 = new EnumC3544O5("IS_CHECK_READY_FALSE", Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 2102);

    /* renamed from: u1 */
    public static final EnumC3544O5 f29460u1 = new EnumC3544O5("IS_CHECK_CAPPED_TRUE", 123, 2103);

    /* renamed from: v1 */
    public static final EnumC3544O5 f29468v1 = new EnumC3544O5("IS_CHECK_PLACEMENT_CAPPED", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 2104);

    /* renamed from: w1 */
    public static final EnumC3544O5 f29476w1 = new EnumC3544O5("IS_CALLBACK_LOAD_ERROR", 125, C3463Je.f28780h);

    /* renamed from: x1 */
    public static final EnumC3544O5 f29484x1 = new EnumC3544O5("IS_CALLBACK_AD_SHOW_ERROR", 126, 2111);

    /* renamed from: y1 */
    public static final EnumC3544O5 f29492y1 = new EnumC3544O5("IS_CALLBACK_AD_CLOSED", 127, 2113);

    /* renamed from: z1 */
    public static final EnumC3544O5 f29500z1 = new EnumC3544O5("IS_CALLBACK_AD_CLICKED", 128, 2114);

    /* renamed from: A1 */
    public static final EnumC3544O5 f29077A1 = new EnumC3544O5("IS_CALLBACK_AD_INFO_CHANGED", Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE, 2115);

    /* renamed from: B1 */
    public static final EnumC3544O5 f29085B1 = new EnumC3544O5("IS_INSTANCE_LOAD_FAILED", Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, InterfaceC3727Y9.b.f30250d);

    /* renamed from: C1 */
    public static final EnumC3544O5 f29093C1 = new EnumC3544O5("IS_INSTANCE_SHOW", Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, InterfaceC3727Y9.a.f30238b);

    /* renamed from: D1 */
    public static final EnumC3544O5 f29101D1 = new EnumC3544O5("IS_INSTANCE_SHOW_FAILED", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, InterfaceC3727Y9.a.f30239c);

    /* renamed from: E1 */
    public static final EnumC3544O5 f29109E1 = new EnumC3544O5("IS_INSTANCE_CLOSED", Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, InterfaceC3727Y9.a.f30243g);

    /* renamed from: F1 */
    public static final EnumC3544O5 f29117F1 = new EnumC3544O5("IS_INSTANCE_INIT_SUCCESS", Sdk.SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE, 2205);

    /* renamed from: G1 */
    public static final EnumC3544O5 f29125G1 = new EnumC3544O5("IS_INSTANCE_INIT_FAILED", Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE, 2206);

    /* renamed from: H1 */
    public static final EnumC3544O5 f29133H1 = new EnumC3544O5("IS_INSTANCE_VISIBLE", Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, InterfaceC3727Y9.a.f30241e);

    /* renamed from: I1 */
    public static final EnumC3544O5 f29141I1 = new EnumC3544O5("IS_INSTANCE_READY_TRUE", Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, InterfaceC3727Y9.a.f30245i);

    /* renamed from: J1 */
    public static final EnumC3544O5 f29149J1 = new EnumC3544O5("IS_INSTANCE_READY_FALSE", Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, InterfaceC3727Y9.a.f30246j);

    /* renamed from: K1 */
    public static final EnumC3544O5 f29157K1 = new EnumC3544O5("IS_INSTANCE_LOAD_NO_FILL", 139, 2213);

    /* renamed from: L1 */
    public static final EnumC3544O5 f29165L1 = new EnumC3544O5("IS_AUCTION_FAILED", 140, InterfaceC3727Y9.b.f30253g);

    /* renamed from: M1 */
    public static final EnumC3544O5 f29173M1 = new EnumC3544O5("IS_AUCTION_SUCCESS", 141, 2301);

    /* renamed from: N1 */
    public static final EnumC3544O5 f29181N1 = new EnumC3544O5("IS_AD_FORMAT_CAPPED", 142, InterfaceC5148e.a.f36288k);

    /* renamed from: O1 */
    public static final EnumC3544O5 f29189O1 = new EnumC3544O5("IS_AD_UNIT_CAPPED", IMAP.DEFAULT_PORT, 2304);

    /* renamed from: P1 */
    public static final EnumC3544O5 f29197P1 = new EnumC3544O5("IS_AUCTION_REQUEST_WATERFALL", 144, 2310);

    /* renamed from: Q1 */
    public static final EnumC3544O5 f29205Q1 = new EnumC3544O5("IS_RESULT_WATERFALL", 145, 2311);

    /* renamed from: R1 */
    public static final EnumC3544O5 f29213R1 = new EnumC3544O5("IS_COLLECT_TOKENS", 146, 2320);

    /* renamed from: S1 */
    public static final EnumC3544O5 f29221S1 = new EnumC3544O5("IS_COLLECT_TOKENS_COMPLETED", 147, 2321);

    /* renamed from: T1 */
    public static final EnumC3544O5 f29229T1 = new EnumC3544O5("IS_COLLECT_TOKENS_FAILED", 148, 2322);

    /* renamed from: U1 */
    public static final EnumC3544O5 f29237U1 = new EnumC3544O5("IS_CAP_PLACEMENT", 149, 2400);

    /* renamed from: V1 */
    public static final EnumC3544O5 f29245V1 = new EnumC3544O5("IS_CAP_SESSION", FTPReply.FILE_STATUS_OK, 2401);

    /* renamed from: W1 */
    public static final EnumC3544O5 f29253W1 = new EnumC3544O5("IS_DO_INSTANCE_NOT_FOUND_IN_AVAILABILITY_CHECK", 151, UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);

    /* renamed from: X1 */
    public static final EnumC3544O5 f29261X1 = new EnumC3544O5("IS_DO_INSTANCE_NOT_FOUND_IN_LOAD", 152, InterfaceC3727Y9.b.f30251e);

    /* renamed from: Y1 */
    public static final EnumC3544O5 f29269Y1 = new EnumC3544O5("IS_DO_INSTANCE_NOT_FOUND_IN_SHOW", 153, InterfaceC3727Y9.a.f30244h);

    /* renamed from: Z1 */
    public static final EnumC3544O5 f29277Z1 = new EnumC3544O5("IS_OPERATIONAL_LOAD_AD", 154, 2600);

    /* renamed from: a2 */
    public static final EnumC3544O5 f29285a2 = new EnumC3544O5("IS_OPERATIONAL_LOAD_SUCCESS", 155, 2601);

    /* renamed from: b2 */
    public static final EnumC3544O5 f29294b2 = new EnumC3544O5("IS_OPERATIONAL_LOAD_FAILED", 156, 2602);

    /* renamed from: c2 */
    public static final EnumC3544O5 f29303c2 = new EnumC3544O5("IS_PRELOAD_ADUNIT_INITIATED", 157, 2604);

    /* renamed from: d2 */
    public static final EnumC3544O5 f29312d2 = new EnumC3544O5("IS_PRELOAD_ADUNIT_FAILED", 158, 2605);

    /* renamed from: e2 */
    public static final EnumC3544O5 f29321e2 = new EnumC3544O5("IS_PRELOAD_ADUNIT_LOAD_SUCCESS", 159, 2606);

    /* renamed from: f2 */
    public static final EnumC3544O5 f29330f2 = new EnumC3544O5("BN_LOAD", 160, 3001);

    /* renamed from: g2 */
    public static final EnumC3544O5 f29339g2 = new EnumC3544O5("BN_INSTANCE_LOAD", 161, 3002);

    /* renamed from: h2 */
    public static final EnumC3544O5 f29348h2 = new EnumC3544O5("BN_INSTANCE_LOAD_SUCCESS", 162, 3005);

    /* renamed from: i2 */
    public static final EnumC3544O5 f29357i2 = new EnumC3544O5("BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS", 163, 3007);

    /* renamed from: j2 */
    public static final EnumC3544O5 f29366j2 = new EnumC3544O5("BN_INSTANCE_CLICK", 164, 3008);

    /* renamed from: k2 */
    public static final EnumC3544O5 f29375k2 = new EnumC3544O5("BN_INSTANCE_SHOW", 165, 3009);

    /* renamed from: l2 */
    public static final EnumC3544O5 f29384l2 = new EnumC3544O5("BN_INSTANCE_SHOW_FAILED", 166, 3010);

    /* renamed from: m2 */
    public static final EnumC3544O5 f29393m2 = new EnumC3544O5("BN_RELOAD", 167, 3011);

    /* renamed from: n2 */
    public static final EnumC3544O5 f29402n2 = new EnumC3544O5("BN_INSTANCE_RELOAD", 168, 3012);

    /* renamed from: o2 */
    public static final EnumC3544O5 f29411o2 = new EnumC3544O5("BN_INSTANCE_RELOAD_SUCCESS", 169, 3015);

    /* renamed from: p2 */
    public static final EnumC3544O5 f29420p2 = new EnumC3544O5("BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS", 170, 3017);

    /* renamed from: q2 */
    public static final EnumC3544O5 f29429q2 = new EnumC3544O5("BN_INSTANCE_COLLECT_TOKEN", 171, 3020);

    /* renamed from: r2 */
    public static final EnumC3544O5 f29437r2 = new EnumC3544O5("BN_INSTANCE_COLLECT_TOKEN_SUCCESS", 172, 3021);

    /* renamed from: s2 */
    public static final EnumC3544O5 f29445s2 = new EnumC3544O5("BN_INSTANCE_COLLECT_TOKEN_FAILED", 173, 3022);

    /* renamed from: t2 */
    public static final EnumC3544O5 f29453t2 = new EnumC3544O5("BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT", 174, 3023);

    /* renamed from: u2 */
    public static final EnumC3544O5 f29461u2 = new EnumC3544O5("BN_SET_CONFIGURATION", 175, 3053);

    /* renamed from: v2 */
    public static final EnumC3544O5 f29469v2 = new EnumC3544O5("BN_REFRESH_PAUSE", 176, 3078);

    /* renamed from: w2 */
    public static final EnumC3544O5 f29477w2 = new EnumC3544O5("BN_REFRESH_RESUME", 177, 3079);

    /* renamed from: x2 */
    public static final EnumC3544O5 f29485x2 = new EnumC3544O5("BN_DESTROY", 178, 3100);

    /* renamed from: y2 */
    public static final EnumC3544O5 f29493y2 = new EnumC3544O5("BN_GET_MAXIMAL_ADAPTIVE_HEIGHT", 179, 3101);

    /* renamed from: z2 */
    public static final EnumC3544O5 f29501z2 = new EnumC3544O5("BN_CALLBACK_LOAD_SUCCESS", 180, 3110);

    /* renamed from: A2 */
    public static final EnumC3544O5 f29078A2 = new EnumC3544O5("BN_CALLBACK_LOAD_ERROR", 181, 3111);

    /* renamed from: B2 */
    public static final EnumC3544O5 f29086B2 = new EnumC3544O5("BN_CALLBACK_CLICK", 182, 3112);

    /* renamed from: C2 */
    public static final EnumC3544O5 f29094C2 = new EnumC3544O5("BN_CALLBACK_PRESENT_SCREEN", 183, 3113);

    /* renamed from: D2 */
    public static final EnumC3544O5 f29102D2 = new EnumC3544O5("BN_CALLBACK_DISMISS_SCREEN", 184, 3114);

    /* renamed from: E2 */
    public static final EnumC3544O5 f29110E2 = new EnumC3544O5("BN_CALLBACK_LEAVE_APP", ModuleDescriptor.MODULE_VERSION, 3115);

    /* renamed from: F2 */
    public static final EnumC3544O5 f29118F2 = new EnumC3544O5("BN_CALLBACK_RELOAD_SUCCESS", 186, 3116);

    /* renamed from: G2 */
    public static final EnumC3544O5 f29126G2 = new EnumC3544O5("BN_CALLBACK_SHOW", 187, 3119);

    /* renamed from: H2 */
    public static final EnumC3544O5 f29134H2 = new EnumC3544O5("BN_CALLBACK_SHOW_FAILED", 188, 3120);

    /* renamed from: I2 */
    public static final EnumC3544O5 f29142I2 = new EnumC3544O5("BN_SKIP_RELOAD", 189, 3200);

    /* renamed from: J2 */
    public static final EnumC3544O5 f29150J2 = new EnumC3544O5("BN_CALLBACK_RELOAD_ERROR", 190, 3201);

    /* renamed from: K2 */
    public static final EnumC3544O5 f29158K2 = new EnumC3544O5("BN_BOUND", 191, 3204);

    /* renamed from: L2 */
    public static final EnumC3544O5 f29166L2 = new EnumC3544O5("BN_INSTANCE_LOAD_ERROR", 192, 3300);

    /* renamed from: M2 */
    public static final EnumC3544O5 f29174M2 = new EnumC3544O5("BN_INSTANCE_RELOAD_ERROR", 193, 3301);

    /* renamed from: N2 */
    public static final EnumC3544O5 f29182N2 = new EnumC3544O5("BN_INSTANCE_PRESENT_SCREEN", 194, 3302);

    /* renamed from: O2 */
    public static final EnumC3544O5 f29190O2 = new EnumC3544O5("BN_INSTANCE_DISMISS_SCREEN", 195, 3303);

    /* renamed from: P2 */
    public static final EnumC3544O5 f29198P2 = new EnumC3544O5("BN_INSTANCE_LEAVE_APP", 196, InterfaceC5145b.b.f36250g);

    /* renamed from: Q2 */
    public static final EnumC3544O5 f29206Q2 = new EnumC3544O5("BN_INSTANCE_DESTROY", 197, 3305);

    /* renamed from: R2 */
    public static final EnumC3544O5 f29214R2 = new EnumC3544O5("BN_INSTANCE_LOAD_NO_FILL", 198, 3306);

    /* renamed from: S2 */
    public static final EnumC3544O5 f29222S2 = new EnumC3544O5("BN_INSTANCE_RELOAD_NO_FILL", NNTPReply.DEBUG_OUTPUT, 3307);

    /* renamed from: T2 */
    public static final EnumC3544O5 f29230T2 = new EnumC3544O5("BN_INSTANCE_BOUND", 200, 3308);

    /* renamed from: U2 */
    public static final EnumC3544O5 f29238U2 = new EnumC3544O5("BN_PLACEMENT_CAPPED", 201, 3400);

    /* renamed from: V2 */
    public static final EnumC3544O5 f29246V2 = new EnumC3544O5("BN_AUCTION_REQUEST", 202, 3500);

    /* renamed from: W2 */
    public static final EnumC3544O5 f29254W2 = new EnumC3544O5("BN_AUCTION_FAILED", 203, 3501);

    /* renamed from: X2 */
    public static final EnumC3544O5 f29262X2 = new EnumC3544O5("BN_AUCTION_SUCCESS", 204, 3502);

    /* renamed from: Y2 */
    public static final EnumC3544O5 f29270Y2 = new EnumC3544O5("BN_DO_INSTANCE_NOT_FOUND_IN_LOAD", 205, InterfaceC5210o3.b.f36817e);

    /* renamed from: Z2 */
    public static final EnumC3544O5 f29278Z2 = new EnumC3544O5("BN_AD_UNIT_CAPPED", 206, 3506);

    /* renamed from: a3 */
    public static final EnumC3544O5 f29286a3 = new EnumC3544O5("BN_DO_INSTANCE_NOT_FOUND_IN_DESTROY", 207, 3507);

    /* renamed from: b3 */
    public static final EnumC3544O5 f29295b3 = new EnumC3544O5("BN_AUCTION_REQUEST_WATERFALL", Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 3510);

    /* renamed from: c3 */
    public static final EnumC3544O5 f29304c3 = new EnumC3544O5("BN_AUCTION_RESPONSE_WATERFALL", Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 3511);

    /* renamed from: d3 */
    public static final EnumC3544O5 f29313d3 = new EnumC3544O5("BN_COLLECT_TOKENS", Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 3520);

    /* renamed from: e3 */
    public static final EnumC3544O5 f29322e3 = new EnumC3544O5("BN_COLLECT_TOKENS_COMPLETED", 211, 3521);

    /* renamed from: f3 */
    public static final EnumC3544O5 f29331f3 = new EnumC3544O5("BN_COLLECT_TOKENS_FAILED", 212, 3522);

    /* renamed from: g3 */
    public static final EnumC3544O5 f29340g3 = new EnumC3544O5("NT_LOAD", 213, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);

    /* renamed from: h3 */
    public static final EnumC3544O5 f29349h3 = new EnumC3544O5("NT_INSTANCE_LOAD", 214, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);

    /* renamed from: i3 */
    public static final EnumC3544O5 f29358i3 = new EnumC3544O5("NT_INSTANCE_LOAD_SUCCESS", 215, PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);

    /* renamed from: j3 */
    public static final EnumC3544O5 f29367j3 = new EnumC3544O5("NT_INSTANCE_UNEXPECTED_LOAD_SUCCESS", Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 4007);

    /* renamed from: k3 */
    public static final EnumC3544O5 f29376k3 = new EnumC3544O5("NT_INSTANCE_CLICK", Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 4008);

    /* renamed from: l3 */
    public static final EnumC3544O5 f29385l3 = new EnumC3544O5("NT_INSTANCE_SHOW", Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 4009);

    /* renamed from: m3 */
    public static final EnumC3544O5 f29394m3 = new EnumC3544O5("NT_INSTANCE_COLLECT_TOKEN", Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 4020);

    /* renamed from: n3 */
    public static final EnumC3544O5 f29403n3 = new EnumC3544O5("NT_INSTANCE_COLLECT_TOKEN_SUCCESS", 220, 4021);

    /* renamed from: o3 */
    public static final EnumC3544O5 f29412o3 = new EnumC3544O5("NT_INSTANCE_COLLECT_TOKEN_FAILED", 221, 4022);

    /* renamed from: p3 */
    public static final EnumC3544O5 f29421p3 = new EnumC3544O5("NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT", 222, 4023);

    /* renamed from: q3 */
    public static final EnumC3544O5 f29430q3 = new EnumC3544O5("NT_DESTROY", 223, 4100);

    /* renamed from: r3 */
    public static final EnumC3544O5 f29438r3 = new EnumC3544O5("NT_CALLBACK_LOAD_SUCCESS", Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 4110);

    /* renamed from: s3 */
    public static final EnumC3544O5 f29446s3 = new EnumC3544O5("NT_CALLBACK_LOAD_ERROR", 225, 4111);

    /* renamed from: t3 */
    public static final EnumC3544O5 f29454t3 = new EnumC3544O5("NT_CALLBACK_CLICK", 226, 4112);

    /* renamed from: u3 */
    public static final EnumC3544O5 f29462u3 = new EnumC3544O5("NT_CALLBACK_SHOW", 227, 4119);

    /* renamed from: v3 */
    public static final EnumC3544O5 f29470v3 = new EnumC3544O5("NT_INSTANCE_LOAD_ERROR", 228, 4300);

    /* renamed from: w3 */
    public static final EnumC3544O5 f29478w3 = new EnumC3544O5("NT_INSTANCE_DESTROY", FTPReply.ENTERING_EPSV_MODE, 4305);

    /* renamed from: x3 */
    public static final EnumC3544O5 f29486x3 = new EnumC3544O5("NT_INSTANCE_LOAD_NO_FILL", 230, 4306);

    /* renamed from: y3 */
    public static final EnumC3544O5 f29494y3 = new EnumC3544O5("NT_PLACEMENT_CAPPED", NNTPReply.NEW_NEWSGROUP_LIST_FOLLOWS, 4400);

    /* renamed from: z3 */
    public static final EnumC3544O5 f29502z3 = new EnumC3544O5("NT_AUCTION_REQUEST", 232, 4500);

    /* renamed from: A3 */
    public static final EnumC3544O5 f29079A3 = new EnumC3544O5("NT_AUCTION_FAILED", 233, 4501);

    /* renamed from: B3 */
    public static final EnumC3544O5 f29087B3 = new EnumC3544O5("NT_AUCTION_SUCCESS", FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE, 4502);

    /* renamed from: C3 */
    public static final EnumC3544O5 f29095C3 = new EnumC3544O5("NT_AD_UNIT_CAPPED", 235, 4506);

    /* renamed from: D3 */
    public static final EnumC3544O5 f29103D3 = new EnumC3544O5("NT_AUCTION_REQUEST_WATERFALL", TelnetCommand.EOF, 4510);

    /* renamed from: E3 */
    public static final EnumC3544O5 f29111E3 = new EnumC3544O5("NT_AUCTION_RESPONSE_WATERFALL", TelnetCommand.SUSP, 4511);

    /* renamed from: F3 */
    public static final EnumC3544O5 f29119F3 = new EnumC3544O5("NT_COLLECT_TOKENS", TelnetCommand.ABORT, 4520);

    /* renamed from: G3 */
    public static final EnumC3544O5 f29127G3 = new EnumC3544O5("NT_COLLECT_TOKENS_COMPLETED", TelnetCommand.EOR, 4521);

    /* renamed from: H3 */
    public static final EnumC3544O5 f29135H3 = new EnumC3544O5("NT_COLLECT_TOKENS_FAILED", 240, 4522);

    /* renamed from: I3 */
    public static final EnumC3544O5 f29143I3 = new EnumC3544O5("TROUBLESHOOTING_MEDIATION_TCS_CALCULATED", TelnetCommand.NOP, 80001);

    /* renamed from: J3 */
    public static final EnumC3544O5 f29151J3 = new EnumC3544O5("TROUBLESHOOTING_ANDROIDX_PROCESS_LIFECYCLE_OWNER_AVAILABLE", 242, 80002);

    /* renamed from: K3 */
    public static final EnumC3544O5 f29159K3 = new EnumC3544O5("TROUBLESHOOTING_ILR_SUBSCRIPTION_LEGACY", TelnetCommand.BREAK, 80003);

    /* renamed from: L3 */
    public static final EnumC3544O5 f29167L3 = new EnumC3544O5("TROUBLESHOOTING_ILR_THIRD_PARTY_SUBSCRIBE", TelnetCommand.f54358IP, 80004);

    /* renamed from: M3 */
    public static final EnumC3544O5 f29175M3 = new EnumC3544O5("TROUBLESHOOTING_ILR_THIRD_PARTY_SUBSCRIBE_FAILED", TelnetCommand.f54352AO, 80005);

    /* renamed from: N3 */
    public static final EnumC3544O5 f29183N3 = new EnumC3544O5("TROUBLESHOOTING_ILR_THIRD_PARTY_UNSUBSCRIBE", TelnetCommand.AYT, 80006);

    /* renamed from: O3 */
    public static final EnumC3544O5 f29191O3 = new EnumC3544O5("TROUBLESHOOTING_ANR_DETECTED", TelnetCommand.f54355EC, 80007);

    /* renamed from: P3 */
    public static final EnumC3544O5 f29199P3 = new EnumC3544O5("TROUBLESHOOTING_ANR_SCAN", TelnetCommand.f54356EL, 80008);

    /* renamed from: Q3 */
    public static final EnumC3544O5 f29207Q3 = new EnumC3544O5("TROUBLESHOOTING_AD_SIGNALS", TelnetCommand.f54357GA, 80009);

    /* renamed from: R3 */
    public static final EnumC3544O5 f29215R3 = new EnumC3544O5("TROUBLESHOOTING_SDK_INTERNAL_ERROR", 250, 80072);

    /* renamed from: S3 */
    public static final EnumC3544O5 f29223S3 = new EnumC3544O5("TROUBLESHOOTING_LOAD_ARM_DATA_PARSE_ERROR", 251, 80073);

    /* renamed from: T3 */
    public static final EnumC3544O5 f29231T3 = new EnumC3544O5("TROUBLESHOOTING_MERGE_LOCAL_SETTINGS", TelnetCommand.WONT, 80074);

    /* renamed from: U3 */
    public static final EnumC3544O5 f29239U3 = new EnumC3544O5("TROUBLESHOOTING_INIT_COMPLETED", TelnetCommand.f54354DO, 80514);

    /* renamed from: V3 */
    public static final EnumC3544O5 f29247V3 = new EnumC3544O5("TROUBLESHOOTING_SERVER_INIT_FAILED", TelnetCommand.DONT, 80515);

    /* renamed from: W3 */
    public static final EnumC3544O5 f29255W3 = new EnumC3544O5("TROUBLESHOOTING_INIT_SUCCESS", 255, 80516);

    /* renamed from: X3 */
    public static final EnumC3544O5 f29263X3 = new EnumC3544O5("TROUBLESHOOTING_UADS_MISSING_CALLBACK", 256, 80600);

    /* renamed from: Y3 */
    public static final EnumC3544O5 f29271Y3 = new EnumC3544O5("TROUBLESHOOTING_RV_LOAD", FTPReply.PATHNAME_CREATED, 81000);

    /* renamed from: Z3 */
    public static final EnumC3544O5 f29279Z3 = new EnumC3544O5("TROUBLESHOOTING_RV_LOAD_FAILED", 258, 81001);

    /* renamed from: a4 */
    public static final EnumC3544O5 f29287a4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_LOAD_WITH_ADM", 259, InterfaceC5463ze.e.f38411f);

    /* renamed from: b4 */
    public static final EnumC3544O5 f29296b4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_LOAD_SUCCESS", 260, 81003);

    /* renamed from: c4 */
    public static final EnumC3544O5 f29305c4 = new EnumC3544O5("TROUBLESHOOTING_RV_ILLEGAL_STATE", 261, 81004);

    /* renamed from: d4 */
    public static final EnumC3544O5 f29314d4 = new EnumC3544O5("TROUBLESHOOTING_RV_SHOW_SUCCESS", 262, 81005);

    /* renamed from: e4 */
    public static final EnumC3544O5 f29323e4 = new EnumC3544O5("TROUBLESHOOTING_RV_DESTROY_READY_TO_SHOW_INSTANCES", 263, 81006);

    /* renamed from: f4 */
    public static final EnumC3544O5 f29332f4 = new EnumC3544O5("TROUBLESHOOT_RV_SHOW_RECOVERY_INITIATED", 264, 81007);

    /* renamed from: g4 */
    public static final EnumC3544O5 f29341g4 = new EnumC3544O5("TROUBLESHOOTING_RV_ILR_REVENUE", 265, 81009);

    /* renamed from: h4 */
    public static final EnumC3544O5 f29350h4 = new EnumC3544O5("TROUBLESHOOTING_RV_ILR_SUBSCRIBE", 266, 81012);

    /* renamed from: i4 */
    public static final EnumC3544O5 f29359i4 = new EnumC3544O5("TROUBLESHOOTING_RV_ILR_UNSUBSCRIBE", 267, 81013);

    /* renamed from: j4 */
    public static final EnumC3544O5 f29368j4 = new EnumC3544O5("TROUBLESHOOTING_RV_ILR_REVENUE_INSTANCE", 268, 81014);

    /* renamed from: k4 */
    public static final EnumC3544O5 f29377k4 = new EnumC3544O5("TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING", 269, 81040);

    /* renamed from: l4 */
    public static final EnumC3544O5 f29386l4 = new EnumC3544O5("TROUBLESHOOTING_RV_BIDDING_DATA_MISSING", 270, 81041);

    /* renamed from: m4 */
    public static final EnumC3544O5 f29395m4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS", 271, 81050);

    /* renamed from: n4 */
    public static final EnumC3544O5 f29404n4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED", 272, 81051);

    /* renamed from: o4 */
    public static final EnumC3544O5 f29413o4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS", 273, 81060);

    /* renamed from: p4 */
    public static final EnumC3544O5 f29422p4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED", 274, 81061);

    /* renamed from: q4 */
    public static final EnumC3544O5 f29431q4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS", 275, 81070);

    /* renamed from: r4 */
    public static final EnumC3544O5 f29439r4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED", 276, 81071);

    /* renamed from: s4 */
    public static final EnumC3544O5 f29447s4 = new EnumC3544O5("TROUBLESHOOTING_RV_INTERNAL_ERROR", 277, 81072);

    /* renamed from: t4 */
    public static final EnumC3544O5 f29455t4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT", 278, 81073);

    /* renamed from: u4 */
    public static final EnumC3544O5 f29463u4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED", 279, 81074);

    /* renamed from: v4 */
    public static final EnumC3544O5 f29471v4 = new EnumC3544O5("TROUBLESHOOTING_RV_UNEXPECTED_CLOSED", 280, 81075);

    /* renamed from: w4 */
    public static final EnumC3544O5 f29479w4 = new EnumC3544O5("TROUBLESHOOTING_RV_LOAD_SUCCESS", NNTPReply.AUTHENTICATION_ACCEPTED, 81102);

    /* renamed from: x4 */
    public static final EnumC3544O5 f29487x4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_LOAD_FAILED", 282, 81110);

    /* renamed from: y4 */
    public static final EnumC3544O5 f29495y4 = new EnumC3544O5("TROUBLESHOOTING_RV_LOAD_WHILE_LOADED", 283, 81112);

    /* renamed from: z4 */
    public static final EnumC3544O5 f29503z4 = new EnumC3544O5("TROUBLESHOOTING_RV_SHOW_FAILED", 284, 81113);

    /* renamed from: A4 */
    public static final EnumC3544O5 f29080A4 = new EnumC3544O5("TROUBLESHOOT_RV_AD_INFO_CHANGED", 285, 81115);

    /* renamed from: B4 */
    public static final EnumC3544O5 f29088B4 = new EnumC3544O5("TROUBLESHOOTING_RV_SHOW", 286, 81201);

    /* renamed from: C4 */
    public static final EnumC3544O5 f29096C4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_AUCTION_FAILED", C5609l.f39862e, InterfaceC5463ze.e.f38410e);

    /* renamed from: D4 */
    public static final EnumC3544O5 f29104D4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_AUCTION_SUCCESS", 288, InterfaceC5463ze.e.f38409d);

    /* renamed from: E4 */
    public static final EnumC3544O5 f29112E4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_AUCTION_RESPONSE_WATERFALL", 289, InterfaceC5463ze.e.f38414i);

    /* renamed from: F4 */
    public static final EnumC3544O5 f29120F4 = new EnumC3544O5("RV_MANAGER_INIT_STARTED", 290, 81312);

    /* renamed from: G4 */
    public static final EnumC3544O5 f29128G4 = new EnumC3544O5("RV_MANAGER_INIT_ENDED", 291, 81313);

    /* renamed from: H4 */
    public static final EnumC3544O5 f29136H4 = new EnumC3544O5("TROUBLESHOOTING_RV_INIT_FAILED", 292, 81314);

    /* renamed from: I4 */
    public static final EnumC3544O5 f29144I4 = new EnumC3544O5("RV_MANAGER_UNEXPECTED_STATE", 293, 81315);

    /* renamed from: J4 */
    public static final EnumC3544O5 f29152J4 = new EnumC3544O5("RV_SMASH_UNEXPECTED_STATE", 294, 81316);

    /* renamed from: K4 */
    public static final EnumC3544O5 f29160K4 = new EnumC3544O5("TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR", C5609l.f39866i, 81317);

    /* renamed from: L4 */
    public static final EnumC3544O5 f29168L4 = new EnumC3544O5("TROUBLESHOOTING_RV_WATERFALL_OVERHEAD", C5609l.f39864g, 81318);

    /* renamed from: M4 */
    public static final EnumC3544O5 f29176M4 = new EnumC3544O5("TROUBLESHOOTING_RV_TRADITIONAL_RELOAD_FAILED_INTERNET_LOSS", 297, 81319);

    /* renamed from: N4 */
    public static final EnumC3544O5 f29184N4 = new EnumC3544O5("TROUBLESHOOTING_FAILED_TO_SEND_AUCTION_URL", 298, 81320);

    /* renamed from: O4 */
    public static final EnumC3544O5 f29192O4 = new EnumC3544O5("TROUBLESHOOTING_FAILED_TO_GZIP", 299, 81321);

    /* renamed from: P4 */
    public static final EnumC3544O5 f29200P4 = new EnumC3544O5("TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION", C5651d.f40912a, 81322);

    /* renamed from: Q4 */
    public static final EnumC3544O5 f29208Q4 = new EnumC3544O5("TROUBLESHOOTING_RV_AD_EXPIRED", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 81323);

    /* renamed from: R4 */
    public static final EnumC3544O5 f29216R4 = new EnumC3544O5("TROUBLESHOOTING_DO_CALLED_RV_LOAD_WITH_NO_ACTIVITY", Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, 81324);

    /* renamed from: S4 */
    public static final EnumC3544O5 f29224S4 = new EnumC3544O5("TROUBLESHOOTING_SEND_AUCTION_URL_SUCCESS", 303, 81325);

    /* renamed from: T4 */
    public static final EnumC3544O5 f29232T4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_AUCTION_REQUEST", Sdk.SDKError.Reason.AD_EXPIRED_VALUE, InterfaceC5463ze.e.f38407b);

    /* renamed from: U4 */
    public static final EnumC3544O5 f29240U4 = new EnumC3544O5("TROUBLESHOOT_RV_INSTANCE_AUCTION_REQUEST_WATERFALL", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, InterfaceC5463ze.e.f38408c);

    /* renamed from: V4 */
    public static final EnumC3544O5 f29248V4 = new EnumC3544O5("TROUBLESHOOTING_RV_AUCTION_ROUND_ENDED", 306, 81514);

    /* renamed from: W4 */
    public static final EnumC3544O5 f29256W4 = new EnumC3544O5("TROUBLESHOOTING_RV_AUCTION_ROUND_INVALID", 307, 81515);

    /* renamed from: X4 */
    public static final EnumC3544O5 f29264X4 = new EnumC3544O5("TROUBLESHOOTING_IS_LOAD", 308, 82001);

    /* renamed from: Y4 */
    public static final EnumC3544O5 f29272Y4 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_LOAD_WITH_ADM", Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE, InterfaceC3727Y9.d.f30258e);

    /* renamed from: Z4 */
    public static final EnumC3544O5 f29280Z4 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_LOAD_SUCCESS", Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, 82003);

    /* renamed from: a5 */
    public static final EnumC3544O5 f29288a5 = new EnumC3544O5("TROUBLESHOOTING_IS_LOAD_SUCCESS", Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, 82004);

    /* renamed from: b5 */
    public static final EnumC3544O5 f29297b5 = new EnumC3544O5("TROUBLESHOOTING_IS_DESTROY_READY_TO_SHOW_INSTANCES", Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, 82006);

    /* renamed from: c5 */
    public static final EnumC3544O5 f29306c5 = new EnumC3544O5("TROUBLESHOOT_IS_SHOW_RECOVERY_INITIATED", Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE, 82007);

    /* renamed from: d5 */
    public static final EnumC3544O5 f29315d5 = new EnumC3544O5("TROUBLESHOOTING_IS_ILR_REVENUE", Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED_VALUE, 82009);

    /* renamed from: e5 */
    public static final EnumC3544O5 f29324e5 = new EnumC3544O5("TROUBLESHOOTING_IS_ILR_SUBSCRIBE", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 82012);

    /* renamed from: f5 */
    public static final EnumC3544O5 f29333f5 = new EnumC3544O5("TROUBLESHOOTING_IS_ILR_UNSUBSCRIBE", Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE, 82013);

    /* renamed from: g5 */
    public static final EnumC3544O5 f29342g5 = new EnumC3544O5("TROUBLESHOOTING_IS_ILR_REVENUE_INSTANCE", Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR_VALUE, 82014);

    /* renamed from: h5 */
    public static final EnumC3544O5 f29351h5 = new EnumC3544O5("TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 82040);

    /* renamed from: i5 */
    public static final EnumC3544O5 f29360i5 = new EnumC3544O5("TROUBLESHOOTING_IS_BIDDING_DATA_MISSING", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 82041);

    /* renamed from: j5 */
    public static final EnumC3544O5 f29369j5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS", Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 82050);

    /* renamed from: k5 */
    public static final EnumC3544O5 f29378k5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED", Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, 82051);

    /* renamed from: l5 */
    public static final EnumC3544O5 f29387l5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS", Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, 82060);

    /* renamed from: m5 */
    public static final EnumC3544O5 f29396m5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED", Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_INDEX_VALUE, 82061);

    /* renamed from: n5 */
    public static final EnumC3544O5 f29405n5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS", Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_LANDING_URL_VALUE, 82070);

    /* renamed from: o5 */
    public static final EnumC3544O5 f29414o5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED", Sdk.SDKError.Reason.EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE, 82071);

    /* renamed from: p5 */
    public static final EnumC3544O5 f29423p5 = new EnumC3544O5("TROUBLESHOOTING_IS_INTERNAL_ERROR", Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_STORE_RULE_VALUE, 82072);

    /* renamed from: q5 */
    public static final EnumC3544O5 f29432q5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT", Sdk.SDKError.Reason.EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE, 82073);

    /* renamed from: r5 */
    public static final EnumC3544O5 f29440r5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED", Sdk.SDKError.Reason.EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE, 82074);

    /* renamed from: s5 */
    public static final EnumC3544O5 f29448s5 = new EnumC3544O5("TROUBLESHOOTING_IS_UNEXPECTED_CLOSED", 329, 82075);

    /* renamed from: t5 */
    public static final EnumC3544O5 f29456t5 = new EnumC3544O5("TROUBLESHOOTING_IS_SHOW", 330, 82100);

    /* renamed from: u5 */
    public static final EnumC3544O5 f29464u5 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_LOAD_FAILED", FTPReply.NEED_PASSWORD, 82110);

    /* renamed from: v5 */
    public static final EnumC3544O5 f29472v5 = new EnumC3544O5("TROUBLESHOOTING_IS_LOAD_WHILE_LOADED", FTPReply.NEED_ACCOUNT, 82112);

    /* renamed from: w5 */
    public static final EnumC3544O5 f29480w5 = new EnumC3544O5("TROUBLESHOOT_IS_AD_INFO_CHANGED", 333, 82115);

    /* renamed from: x5 */
    public static final EnumC3544O5 f29488x5 = new EnumC3544O5("TROUBLESHOOTING_IS_LOAD_FAILED", FTPReply.SECURITY_MECHANISM_IS_OK, 82200);

    /* renamed from: y5 */
    public static final EnumC3544O5 f29496y5 = new EnumC3544O5("TROUBLESHOOTING_IS_ILLEGAL_STATE", 335, 82201);

    /* renamed from: z5 */
    public static final EnumC3544O5 f29504z5 = new EnumC3544O5("TROUBLESHOOTING_IS_SHOW_SUCCESS", 336, 82214);

    /* renamed from: A5 */
    public static final EnumC3544O5 f29081A5 = new EnumC3544O5("TROUBLESHOOTING_IS_SHOW_FAILED", 337, 82215);

    /* renamed from: B5 */
    public static final EnumC3544O5 f29089B5 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_AUCTION_FAILED", 338, InterfaceC3727Y9.d.f30257d);

    /* renamed from: C5 */
    public static final EnumC3544O5 f29097C5 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_AUCTION_SUCCESS", 339, InterfaceC3727Y9.d.f30261h);

    /* renamed from: D5 */
    public static final EnumC3544O5 f29105D5 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_AUCTION_RESPONSE_WATERFALL", NNTPReply.SEND_ARTICLE_TO_POST, InterfaceC3727Y9.d.f30262i);

    /* renamed from: E5 */
    public static final EnumC3544O5 f29113E5 = new EnumC3544O5("IS_MANAGER_INIT_STARTED", 341, 82312);

    /* renamed from: F5 */
    public static final EnumC3544O5 f29121F5 = new EnumC3544O5("IS_MANAGER_INIT_ENDED", 342, 82313);

    /* renamed from: G5 */
    public static final EnumC3544O5 f29129G5 = new EnumC3544O5("TROUBLESHOOTING_IS_INIT_FAILED", 343, 82314);

    /* renamed from: H5 */
    public static final EnumC3544O5 f29137H5 = new EnumC3544O5("TROUBLESHOOTING_IS_NOTIFICATIONS_ERROR", 344, 82317);

    /* renamed from: I5 */
    public static final EnumC3544O5 f29145I5 = new EnumC3544O5("TROUBLESHOOTING_DO_CALLED_IS_LOAD_WITH_NO_ACTIVITY", 345, 82321);

    /* renamed from: J5 */
    public static final EnumC3544O5 f29153J5 = new EnumC3544O5("TROUBLESHOOTING_IS_SMASH_UNEXPECTED_EXCEPTION", 346, 82322);

    /* renamed from: K5 */
    public static final EnumC3544O5 f29161K5 = new EnumC3544O5("TROUBLESHOOTING_IS_AD_EXPIRED", 347, 82323);

    /* renamed from: L5 */
    public static final EnumC3544O5 f29169L5 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_AUCTION_REQUEST", 348, InterfaceC3727Y9.d.f30255b);

    /* renamed from: M5 */
    public static final EnumC3544O5 f29177M5 = new EnumC3544O5("TROUBLESHOOTING_IS_INSTANCE_AUCTION_REQUEST_WATERFALL", 349, InterfaceC3727Y9.d.f30256c);

    /* renamed from: N5 */
    public static final EnumC3544O5 f29185N5 = new EnumC3544O5("TROUBLESHOOTING_IS_AUCTION_ROUND_ENDED", FTPReply.FILE_ACTION_PENDING, 82514);

    /* renamed from: O5 */
    public static final EnumC3544O5 f29193O5 = new EnumC3544O5("TROUBLESHOOTING_IS_AUCTION_ROUND_INVALID", 351, 82515);

    /* renamed from: P5 */
    public static final EnumC3544O5 f29201P5 = new EnumC3544O5("TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS", 352, 83002);

    /* renamed from: Q5 */
    public static final EnumC3544O5 f29209Q5 = new EnumC3544O5("TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS", 353, InterfaceC5463ze.e.f38413h);

    /* renamed from: R5 */
    public static final EnumC3544O5 f29217R5 = new EnumC3544O5("TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_IN_INIT_STATUS", SMTPReply.START_MAIL_INPUT, 83005);

    /* renamed from: S5 */
    public static final EnumC3544O5 f29225S5 = new EnumC3544O5("TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL", 355, 83006);

    /* renamed from: T5 */
    public static final EnumC3544O5 f29233T5 = new EnumC3544O5("TROUBLESHOOTING_DO_GET_BIDDING_DATA_ENRICH_TOKEN_ERROR", 356, 83007);

    /* renamed from: U5 */
    public static final EnumC3544O5 f29241U5 = new EnumC3544O5("TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_WITHOUT_CONTEXT", 357, 83008);

    /* renamed from: V5 */
    public static final EnumC3544O5 f29249V5 = new EnumC3544O5("TROUBLESHOOTING_BN_ILR_REVENUE", 358, 83009);

    /* renamed from: W5 */
    public static final EnumC3544O5 f29257W5 = new EnumC3544O5("TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_TOKEN_RETURNED", 359, 83010);

    /* renamed from: X5 */
    public static final EnumC3544O5 f29265X5 = new EnumC3544O5("TROUBLESHOOTING_DO_GET_BIDDING_DATA_NO_INIT_RETURNED_NULL", 360, 83011);

    /* renamed from: Y5 */
    public static final EnumC3544O5 f29273Y5 = new EnumC3544O5("TROUBLESHOOTING_BN_ILR_SUBSCRIBE", 361, 83012);

    /* renamed from: Z5 */
    public static final EnumC3544O5 f29281Z5 = new EnumC3544O5("TROUBLESHOOTING_BN_ILR_UNSUBSCRIBE", 362, 83013);

    /* renamed from: a6 */
    public static final EnumC3544O5 f29289a6 = new EnumC3544O5("TROUBLESHOOTING_BN_ILR_REVENUE_INSTANCE", 363, 83014);

    /* renamed from: b6 */
    public static final EnumC3544O5 f29298b6 = new EnumC3544O5("TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING", 364, 83040);

    /* renamed from: c6 */
    public static final EnumC3544O5 f29307c6 = new EnumC3544O5("TROUBLESHOOTING_BN_BIDDING_DATA_MISSING", 365, 83041);

    /* renamed from: d6 */
    public static final EnumC3544O5 f29316d6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS", 366, 83050);

    /* renamed from: e6 */
    public static final EnumC3544O5 f29325e6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED", 367, 83051);

    /* renamed from: f6 */
    public static final EnumC3544O5 f29334f6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS", 368, 83060);

    /* renamed from: g6 */
    public static final EnumC3544O5 f29343g6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED", 369, 83061);

    /* renamed from: h6 */
    public static final EnumC3544O5 f29352h6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS", 370, 83070);

    /* renamed from: i6 */
    public static final EnumC3544O5 f29361i6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED", 371, 83071);

    /* renamed from: j6 */
    public static final EnumC3544O5 f29370j6 = new EnumC3544O5("TROUBLESHOOTING_BN_INTERNAL_ERROR", 372, 83072);

    /* renamed from: k6 */
    public static final EnumC3544O5 f29379k6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT", 373, 83073);

    /* renamed from: l6 */
    public static final EnumC3544O5 f29388l6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS", 374, 83074);

    /* renamed from: m6 */
    public static final EnumC3544O5 f29397m6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED", 375, 83075);

    /* renamed from: n6 */
    public static final EnumC3544O5 f29406n6 = new EnumC3544O5("TROUBLESHOOTING_BN_UNEXPECTED_OPENED", 376, 83076);

    /* renamed from: o6 */
    public static final EnumC3544O5 f29415o6 = new EnumC3544O5("TROUBLESHOOTING_BN_IMPRESSION_TIMEOUT_REACHED", 377, 83077);

    /* renamed from: p6 */
    public static final EnumC3544O5 f29424p6 = new EnumC3544O5("TROUBLESHOOT_BN_BANNER_REFRESH_TRIGGER_PAUSE", 378, 83080);

    /* renamed from: q6 */
    public static final EnumC3544O5 f29433q6 = new EnumC3544O5("TROUBLESHOOT_BN_BANNER_REFRESH_TRIGGER_RESUME", 379, 83081);

    /* renamed from: r6 */
    public static final EnumC3544O5 f29441r6 = new EnumC3544O5("TROUBLESHOOT_BN_BANNER_REFRESH_TRANSITION", 380, 83082);

    /* renamed from: s6 */
    public static final EnumC3544O5 f29449s6 = new EnumC3544O5("TROUBLESHOOT_BN_BANNER_REFRESH_ANIMATED", NNTPReply.MORE_AUTH_INFO_REQUIRED, 83083);

    /* renamed from: t6 */
    public static final EnumC3544O5 f29457t6 = new EnumC3544O5("TROUBLESHOOTING_BN_LOAD_SKIPPED", 382, 83303);

    /* renamed from: u6 */
    public static final EnumC3544O5 f29465u6 = new EnumC3544O5("TROUBLESHOOTING_BN_RELOAD", 383, 83306);

    /* renamed from: v6 */
    public static final EnumC3544O5 f29473v6 = new EnumC3544O5("BN_MANAGER_INIT_STARTED", 384, 83312);

    /* renamed from: w6 */
    public static final EnumC3544O5 f29481w6 = new EnumC3544O5("BN_MANAGER_INIT_ENDED", 385, 83313);

    /* renamed from: x6 */
    public static final EnumC3544O5 f29489x6 = new EnumC3544O5("TROUBLESHOOTING_BN_INIT_FAILED", 386, 83314);

    /* renamed from: y6 */
    public static final EnumC3544O5 f29497y6 = new EnumC3544O5("TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE", 387, 83315);

    /* renamed from: z6 */
    public static final EnumC3544O5 f29505z6 = new EnumC3544O5("TROUBLESHOOTING_BN_SMASH_UNEXPECTED_STATE", 388, 83316);

    /* renamed from: A6 */
    public static final EnumC3544O5 f29082A6 = new EnumC3544O5("TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR", 389, 83317);

    /* renamed from: B6 */
    public static final EnumC3544O5 f29090B6 = new EnumC3544O5("TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION", 390, 83322);

    /* renamed from: C6 */
    public static final EnumC3544O5 f29098C6 = new EnumC3544O5("TROUBLESHOOTING_BN_ILLEGAL_STATE", 391, 83331);

    /* renamed from: D6 */
    public static final EnumC3544O5 f29106D6 = new EnumC3544O5("TROUBLESHOOTING_BN_LAYOUT_VISIBLE_LISTENER", 392, 83512);

    /* renamed from: E6 */
    public static final EnumC3544O5 f29114E6 = new EnumC3544O5("TROUBLESHOOTING_BN_RELOAD_EXCEPTION", 393, 83513);

    /* renamed from: F6 */
    public static final EnumC3544O5 f29122F6 = new EnumC3544O5("TROUBLESHOOTING_NT_ILR_REVENUE", 394, 84009);

    /* renamed from: G6 */
    public static final EnumC3544O5 f29130G6 = new EnumC3544O5("TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING", 395, 84040);

    /* renamed from: H6 */
    public static final EnumC3544O5 f29138H6 = new EnumC3544O5("TROUBLESHOOTING_NT_BIDDING_DATA_MISSING", 396, 84041);

    /* renamed from: I6 */
    public static final EnumC3544O5 f29146I6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS", 397, 84050);

    /* renamed from: J6 */
    public static final EnumC3544O5 f29154J6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED", 398, 84051);

    /* renamed from: K6 */
    public static final EnumC3544O5 f29162K6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS", 399, 84060);

    /* renamed from: L6 */
    public static final EnumC3544O5 f29170L6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED", 400, 84061);

    /* renamed from: M6 */
    public static final EnumC3544O5 f29178M6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS", InterfaceC5284s1.a.b.f37197b, 84070);

    /* renamed from: N6 */
    public static final EnumC3544O5 f29186N6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED", 402, 84071);

    /* renamed from: O6 */
    public static final EnumC3544O5 f29194O6 = new EnumC3544O5("TROUBLESHOOTING_NT_INTERNAL_ERROR", InterfaceC5284s1.a.b.f37198c, 84072);

    /* renamed from: P6 */
    public static final EnumC3544O5 f29202P6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT", InterfaceC5284s1.a.b.f37199d, 84073);

    /* renamed from: Q6 */
    public static final EnumC3544O5 f29210Q6 = new EnumC3544O5("TROUBLESHOOTING_NT_UNEXPECTED_OPENED", InterfaceC5284s1.a.b.f37200e, 84076);

    /* renamed from: R6 */
    public static final EnumC3544O5 f29218R6 = new EnumC3544O5("NT_MANAGER_INIT_STARTED", InterfaceC5284s1.a.b.f37201f, 84312);

    /* renamed from: S6 */
    public static final EnumC3544O5 f29226S6 = new EnumC3544O5("NT_MANAGER_INIT_ENDED", InterfaceC5284s1.a.b.f37202g, 84313);

    /* renamed from: T6 */
    public static final EnumC3544O5 f29234T6 = new EnumC3544O5("TROUBLESHOOTING_NT_INIT_FAILED", InterfaceC5284s1.a.b.f37203h, 84314);

    /* renamed from: U6 */
    public static final EnumC3544O5 f29242U6 = new EnumC3544O5("TROUBLESHOOTING_NT_NOTIFICATIONS_ERROR", InterfaceC5284s1.a.b.f37204i, 84317);

    /* renamed from: V6 */
    public static final EnumC3544O5 f29250V6 = new EnumC3544O5("TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR", InterfaceC5284s1.a.b.f37205j, 88001);

    /* renamed from: W6 */
    public static final EnumC3544O5 f29258W6 = new EnumC3544O5("TROUBLESHOOTING_AUCTION_SUCCESSFUL_RECOVERY_ERROR", 411, 88002);

    /* renamed from: X6 */
    public static final EnumC3544O5 f29266X6 = new EnumC3544O5("TROUBLESHOOTING_ADAPTER_REPOSITORY_SET_NETWORK_DATA_INTERNAL_ERROR", NNTPReply.NO_NEWSGROUP_SELECTED, 88003);

    /* renamed from: Y6 */
    public static final EnumC3544O5 f29274Y6 = new EnumC3544O5("TROUBLESHOOTING_CONSENT_INTERNAL_ERROR", 413, 88004);

    /* renamed from: Z6 */
    public static final EnumC3544O5 f29282Z6 = new EnumC3544O5("TROUBLESHOOTING_PLACEMENT_CAPPING_PARSE_ERROR", 414, 88006);

    /* renamed from: a7 */
    public static final EnumC3544O5 f29290a7 = new EnumC3544O5("TROUBLESHOOTING_AD_UNIT_CAPPING_PARSE_ERROR", 415, 88007);

    /* renamed from: b7 */
    public static final EnumC3544O5 f29299b7 = new EnumC3544O5("TROUBLESHOOTING_AD_UNIT_REWARD_PARSE_ERROR", 416, 88008);

    /* renamed from: c7 */
    public static final EnumC3544O5 f29308c7 = new EnumC3544O5("INLINE_STORE_REQUESTED", 417, 88009);

    /* renamed from: d7 */
    public static final EnumC3544O5 f29317d7 = new EnumC3544O5("INLINE_STORE_LAUNCHED", 418, 88010);

    /* renamed from: e7 */
    public static final EnumC3544O5 f29326e7 = new EnumC3544O5("INLINE_STORE_FAILED", 419, 88011);

    /* renamed from: f7 */
    public static final EnumC3544O5 f29335f7 = new EnumC3544O5("INLINE_STORE_ACTIVITY_LAUNCHED", NNTPReply.NO_CURRENT_ARTICLE_SELECTED, 88012);

    /* renamed from: g7 */
    public static final EnumC3544O5 f29344g7 = new EnumC3544O5("INLINE_STORE_ACTIVITY_FAILED", 421, 88013);

    /* renamed from: h7 */
    public static final EnumC3544O5 f29353h7 = new EnumC3544O5("INLINE_STORE_CLOSED", NNTPReply.NO_PREVIOUS_ARTICLE, 88014);

    /* renamed from: i7 */
    public static final EnumC3544O5 f29362i7 = new EnumC3544O5("INLINE_STORE_DESTROY_REQUESTED", NNTPReply.NO_SUCH_ARTICLE_NUMBER, 88015);

    /* renamed from: j7 */
    public static final EnumC3544O5 f29371j7 = new EnumC3544O5("INLINE_STORE_DESTROY_LAUNCHED", 424, 88016);

    /* renamed from: k7 */
    public static final EnumC3544O5 f29380k7 = new EnumC3544O5("INLINE_STORE_DESTROY_FAILED", FTPReply.CANNOT_OPEN_DATA_CONNECTION, 88017);

    /* renamed from: l7 */
    public static final EnumC3544O5 f29389l7 = new EnumC3544O5("TROUBLESHOOTING_LOAD_GRACE_RESOLVED", FTPReply.TRANSFER_ABORTED, 88018);

    /* renamed from: m7 */
    public static final EnumC3544O5 f29398m7 = new EnumC3544O5("TROUBLESHOOTING_SET_COPPA_AFTER_INIT", 427, 88092);

    /* renamed from: n7 */
    public static final EnumC3544O5 f29407n7 = new EnumC3544O5("REWARDED_VIDEO_SHOW_CHECK_AVAILABILITY_NO_CONNECTIVITY", 428, 90019);

    static {
        EnumC3544O5[] m19230a = m19230a();
        f29416o7 = m19230a;
        f29425p7 = LV1.m4405s(m19230a);
    }

    private EnumC3544O5(String str, int i, int i2) {
        this.f29506a = i2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC3544O5[] m19230a() {
        return new EnumC3544O5[]{f29291b, f29300c, f29309d, f29318e, f29327f, f29336g, f29345h, f29354i, f29363j, f29372k, f29381l, f29390m, f29399n, f29408o, f29417p, f29426q, f29434r, f29442s, f29450t, f29458u, f29466v, f29474w, f29482x, f29490y, f29498z, f29075A, f29083B, f29091C, f29099D, f29107E, f29115F, f29123G, f29131H, f29139I, f29147J, f29155K, f29163L, f29171M, f29179N, f29187O, f29195P, f29203Q, f29211R, f29219S, f29227T, f29235U, f29243V, f29251W, f29259X, f29267Y, f29275Z, f29283a0, f29292b0, f29301c0, f29310d0, f29319e0, f29328f0, f29337g0, f29346h0, f29355i0, f29364j0, f29373k0, f29382l0, f29391m0, f29400n0, f29409o0, f29418p0, f29427q0, f29435r0, f29443s0, f29451t0, f29459u0, f29467v0, f29475w0, f29483x0, f29491y0, f29499z0, f29076A0, f29084B0, f29092C0, f29100D0, f29108E0, f29116F0, f29124G0, f29132H0, f29140I0, f29148J0, f29156K0, f29164L0, f29172M0, f29180N0, f29188O0, f29196P0, f29204Q0, f29212R0, f29220S0, f29228T0, f29236U0, f29244V0, f29252W0, f29260X0, f29268Y0, f29276Z0, f29284a1, f29293b1, f29302c1, f29311d1, f29320e1, f29329f1, f29338g1, f29347h1, f29356i1, f29365j1, f29374k1, f29383l1, f29392m1, f29401n1, f29410o1, f29419p1, f29428q1, f29436r1, f29444s1, f29452t1, f29460u1, f29468v1, f29476w1, f29484x1, f29492y1, f29500z1, f29077A1, f29085B1, f29093C1, f29101D1, f29109E1, f29117F1, f29125G1, f29133H1, f29141I1, f29149J1, f29157K1, f29165L1, f29173M1, f29181N1, f29189O1, f29197P1, f29205Q1, f29213R1, f29221S1, f29229T1, f29237U1, f29245V1, f29253W1, f29261X1, f29269Y1, f29277Z1, f29285a2, f29294b2, f29303c2, f29312d2, f29321e2, f29330f2, f29339g2, f29348h2, f29357i2, f29366j2, f29375k2, f29384l2, f29393m2, f29402n2, f29411o2, f29420p2, f29429q2, f29437r2, f29445s2, f29453t2, f29461u2, f29469v2, f29477w2, f29485x2, f29493y2, f29501z2, f29078A2, f29086B2, f29094C2, f29102D2, f29110E2, f29118F2, f29126G2, f29134H2, f29142I2, f29150J2, f29158K2, f29166L2, f29174M2, f29182N2, f29190O2, f29198P2, f29206Q2, f29214R2, f29222S2, f29230T2, f29238U2, f29246V2, f29254W2, f29262X2, f29270Y2, f29278Z2, f29286a3, f29295b3, f29304c3, f29313d3, f29322e3, f29331f3, f29340g3, f29349h3, f29358i3, f29367j3, f29376k3, f29385l3, f29394m3, f29403n3, f29412o3, f29421p3, f29430q3, f29438r3, f29446s3, f29454t3, f29462u3, f29470v3, f29478w3, f29486x3, f29494y3, f29502z3, f29079A3, f29087B3, f29095C3, f29103D3, f29111E3, f29119F3, f29127G3, f29135H3, f29143I3, f29151J3, f29159K3, f29167L3, f29175M3, f29183N3, f29191O3, f29199P3, f29207Q3, f29215R3, f29223S3, f29231T3, f29239U3, f29247V3, f29255W3, f29263X3, f29271Y3, f29279Z3, f29287a4, f29296b4, f29305c4, f29314d4, f29323e4, f29332f4, f29341g4, f29350h4, f29359i4, f29368j4, f29377k4, f29386l4, f29395m4, f29404n4, f29413o4, f29422p4, f29431q4, f29439r4, f29447s4, f29455t4, f29463u4, f29471v4, f29479w4, f29487x4, f29495y4, f29503z4, f29080A4, f29088B4, f29096C4, f29104D4, f29112E4, f29120F4, f29128G4, f29136H4, f29144I4, f29152J4, f29160K4, f29168L4, f29176M4, f29184N4, f29192O4, f29200P4, f29208Q4, f29216R4, f29224S4, f29232T4, f29240U4, f29248V4, f29256W4, f29264X4, f29272Y4, f29280Z4, f29288a5, f29297b5, f29306c5, f29315d5, f29324e5, f29333f5, f29342g5, f29351h5, f29360i5, f29369j5, f29378k5, f29387l5, f29396m5, f29405n5, f29414o5, f29423p5, f29432q5, f29440r5, f29448s5, f29456t5, f29464u5, f29472v5, f29480w5, f29488x5, f29496y5, f29504z5, f29081A5, f29089B5, f29097C5, f29105D5, f29113E5, f29121F5, f29129G5, f29137H5, f29145I5, f29153J5, f29161K5, f29169L5, f29177M5, f29185N5, f29193O5, f29201P5, f29209Q5, f29217R5, f29225S5, f29233T5, f29241U5, f29249V5, f29257W5, f29265X5, f29273Y5, f29281Z5, f29289a6, f29298b6, f29307c6, f29316d6, f29325e6, f29334f6, f29343g6, f29352h6, f29361i6, f29370j6, f29379k6, f29388l6, f29397m6, f29406n6, f29415o6, f29424p6, f29433q6, f29441r6, f29449s6, f29457t6, f29465u6, f29473v6, f29481w6, f29489x6, f29497y6, f29505z6, f29082A6, f29090B6, f29098C6, f29106D6, f29114E6, f29122F6, f29130G6, f29138H6, f29146I6, f29154J6, f29162K6, f29170L6, f29178M6, f29186N6, f29194O6, f29202P6, f29210Q6, f29218R6, f29226S6, f29234T6, f29242U6, f29250V6, f29258W6, f29266X6, f29274Y6, f29282Z6, f29290a7, f29299b7, f29308c7, f29317d7, f29326e7, f29335f7, f29344g7, f29353h7, f29362i7, f29371j7, f29380k7, f29389l7, f29398m7, f29407n7};
    }

    /* renamed from: b */
    public static EnumEntries m19231b() {
        return f29425p7;
    }

    public static EnumC3544O5 valueOf(String str) {
        return (EnumC3544O5) Enum.valueOf(EnumC3544O5.class, str);
    }

    public static EnumC3544O5[] values() {
        return (EnumC3544O5[]) f29416o7.clone();
    }

    /* renamed from: c */
    public final int m19232c() {
        return this.f29506a;
    }
}
