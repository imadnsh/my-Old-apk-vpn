package p000;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import com.speedchecker.android.sdk.Public.EDebug;
import com.vungle.ads.internal.protos.Sdk;

/* renamed from: dr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10684dr2 {

    /* renamed from: a */
    public static int f43665a = 0;

    /* renamed from: b */
    public static String f43666b = "";

    /* renamed from: a */
    public static C13962xw2 m28923a(Context context) {
        C13962xw2 c13962xw2 = new C13962xw2();
        c13962xw2.f60820a = false;
        c13962xw2.f60821b = false;
        c13962xw2.f60822c = false;
        c13962xw2.f60823d = false;
        c13962xw2.f60824e = false;
        c13962xw2.f60825f = false;
        c13962xw2.f60826g = false;
        c13962xw2.f60827h = false;
        c13962xw2.f60828i = false;
        c13962xw2.f60829j = false;
        c13962xw2.f60830k = true;
        c13962xw2.f60831l = true;
        c13962xw2.f60832m = "https://app-api.speedchecker.com/GetServers";
        c13962xw2.f60833n = "https://probeapilogger.speedcheckerapi.com";
        c13962xw2.f60834o = "https://sdkconfig.speedcheckerapi.com/config-global.json";
        c13962xw2.f60835p = "https://probeapilogger.speedcheckerapi.com";
        String packageName = context.getApplicationContext().getPackageName();
        String m6861z = Sw2.m6861z(packageName);
        f43666b = m6861z;
        if (!m6861z.isEmpty()) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("App hash -> ", packageName, " : ");
            m4597n.append(f43666b);
            EDebug.m27038l(m4597n.toString());
            if (f43666b.equalsIgnoreCase("795237e872d31ed30e182273a1cd10bc")) {
                f43665a = Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                c13962xw2.m35937a();
                c13962xw2.f60826g = true;
                c13962xw2.f60834o = "https://sdkconfig.speedcheckerapi.com/TEST/config-global.json";
            } else if (f43666b.equalsIgnoreCase("61fae1f3f4ee1e0f01f2a9845c987f33")) {
                f43665a = 202;
                c13962xw2.m35937a();
            } else if (f43666b.equalsIgnoreCase("1f4060c184121ce0c800344a9f78c31f") || f43666b.equalsIgnoreCase("da7851fdc255389ee46a07a7c3b55445")) {
                f43665a = Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
                c13962xw2.m35942f("https://sdkconfig.speedcheckerapi.com/config-wapoapp.json");
                c13962xw2.m35937a();
            } else if (f43666b.equalsIgnoreCase("e524a28b1cec93e546a4aabba177ba01")) {
                f43665a = Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                c13962xw2.f60821b = true;
                c13962xw2.f60822c = true;
            } else if (f43666b.equalsIgnoreCase("f99578caa93a6c2a29ed2faa0cc2adc0") || f43666b.equalsIgnoreCase("460a087581f4330de7e8a7b39c4e6a15") || f43666b.equalsIgnoreCase("42b3309a518c4bde79254978fcd092d1") || f43666b.equalsIgnoreCase("27ca92eb720eaf5fb4ff9ad5b2d1abe6") || f43666b.equalsIgnoreCase("2c010ec869d8e2c8e06f17294e96a4a4") || f43666b.equalsIgnoreCase("cd1cf141a9850216c33210a0ee21c6e4") || f43666b.equalsIgnoreCase("073f799f3c3ffd24d382cc939200b3ea") || f43666b.equalsIgnoreCase("4748078b3f6c34007ab7155bdeebf70f") || f43666b.equalsIgnoreCase("9ad1f82981faa290688daec126cf0733") || f43666b.equalsIgnoreCase("50f56c2c780db30ff8f0aecda096e566") || f43666b.equalsIgnoreCase("798e6b446b95a11936b4191ebeaab144") || f43666b.equalsIgnoreCase("82be2bd809fdaa9bf604597a4675ddba") || f43666b.equalsIgnoreCase("dd0d3f699605b216ff5d2f7e63f19194") || f43666b.equalsIgnoreCase("b6754b5b66051bb5f35b3806fdc0b1a4") || f43666b.equalsIgnoreCase("6aa3ba430855b210c92028a0e1bd1686") || f43666b.equalsIgnoreCase("835122d6d7f5386ce8a7c7c225a4650c") || f43666b.equalsIgnoreCase("a58858302f619dbd1b1825103f001ab6") || f43666b.equalsIgnoreCase("52035b3aac4575ea9ea83a3d70c48416") || f43666b.equalsIgnoreCase("e9b52b1624aff9d1740412fe7dc2cbfd") || f43666b.equalsIgnoreCase("10351804fbc6f67123717d90471cf159") || f43666b.equalsIgnoreCase("769ff52c5a7ceb28cb04a29cb6ee38d8") || f43666b.equalsIgnoreCase("a4c66208dc40ab0d3bd6e9fb0690596d") || f43666b.equalsIgnoreCase("102db631a686a312e68249844d605a99") || f43666b.equalsIgnoreCase("69ca0d80f0457570fd4ba538d273b42f") || f43666b.equalsIgnoreCase("32ffb89b119ccfce0dafcdf5b26c5921") || f43666b.equalsIgnoreCase("8036044f23dfb9e3f8253a64dc870289") || f43666b.equalsIgnoreCase("8375dbffe12aa4a96e663e885a99ad07") || f43666b.equalsIgnoreCase("fda639f77acb95e16deb585ae7ffea3e") || f43666b.equalsIgnoreCase("d43051afea79bd2bedcf839bf7610d40") || f43666b.equalsIgnoreCase("84b98d0c00fa87cb86b3637522fbaa15") || f43666b.equalsIgnoreCase("db7519ea77ae18375fef5db36b40020e") || f43666b.equalsIgnoreCase("c2da8a41c4a238a5ebae741ab7ba9efd") || f43666b.equalsIgnoreCase("7449d12527e61843e9ef81439f88ccfb") || f43666b.equalsIgnoreCase("e65c3be804e89e9dde38df4db0da9a07")) {
                f43665a = Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
            } else if (f43666b.equalsIgnoreCase("afc3b99ae49043b6b1f89e1d46c3caab") || f43666b.equalsIgnoreCase("e6260f184cc7cf2ba5e923ced34249ea") || f43666b.equalsIgnoreCase("2d7f3a7880be4c1c6bc36dfe85c9373e") || f43666b.equalsIgnoreCase("f7fa17c724db71d8ead5fea0d2dafedb") || f43666b.equalsIgnoreCase("46d37ea8d3364a072cb1e606d7a5b3ff") || f43666b.equalsIgnoreCase("88fc432f099b0641cba257ee050f3dc1") || f43666b.equalsIgnoreCase("9d38394e393c1209781c0074b21ab09d") || f43666b.equalsIgnoreCase("1a1c83f1a37f508339114db8448fc8e5") || f43666b.equalsIgnoreCase("b1ac9c6e6e4d544ebfc1d147969bcd5e") || f43666b.equalsIgnoreCase("fd35f0d5e77dca056ac99129387975d5") || f43666b.equalsIgnoreCase("bca97a0090a1b67c5a6a0511bff42e39") || f43666b.equalsIgnoreCase("5db0b24039381fab3e92f5f394a35465") || f43666b.equalsIgnoreCase("546ace1888da22132be119fc89641503") || f43666b.equalsIgnoreCase("f59abdab79d016e5e974188086e213d6") || f43666b.equalsIgnoreCase("f1b077697ba260a18ad434aa12773b07") || f43666b.equalsIgnoreCase("0721aca14803013cf0c3580fc38fe6f8") || f43666b.equalsIgnoreCase("c3ea1e1fa700d792538f3d1bdd905acd") || f43666b.equalsIgnoreCase("8cb8d218d5d51032b7d54ade51306149") || f43666b.equalsIgnoreCase("1d18e2fd0231a37bc817ce2229513879") || f43666b.equalsIgnoreCase("86a90bc0ee6d730fdea518ef6f1b669d") || f43666b.equalsIgnoreCase("c11753bec26189a53523757c18135ed7") || f43666b.equalsIgnoreCase("f3c9dd0b1a4b411fbebf54846ebc34c2") || f43666b.equalsIgnoreCase("4b93cf906e16b2c548f25e9584b6afc3") || f43666b.equalsIgnoreCase("b33b27ffd05b6bb38085271eb99d0255") || f43666b.equalsIgnoreCase("2de5cdcb9c0890c139c437dace3eb117") || f43666b.equalsIgnoreCase("2c16fa7faa5b544bde7d341e9d767115") || f43666b.equalsIgnoreCase("d9c880ce1d99b511f38a1b136c0a9c97") || f43666b.equalsIgnoreCase("d33c99099f13829e87f7b6b78c57b46f") || f43666b.equalsIgnoreCase("db05c0c746333804d9a33f97cf18c07f") || f43666b.equalsIgnoreCase("454d774b062122c7732b5d07a722f6cb") || f43666b.equalsIgnoreCase("cfc19435180eb7e2852e241c15cb8246") || f43666b.equalsIgnoreCase("8c52f5285a06aafa83c5efaeaca97cd0") || f43666b.equalsIgnoreCase("7b14ac94e89d9c204c32dd387b06ea1d") || f43666b.equalsIgnoreCase("a47961a5753b7b01589f19dbc662ebbd") || f43666b.equalsIgnoreCase("c4742c26a495f89cb775a60b5588764a") || f43666b.equalsIgnoreCase("c19058316f29517ee425262a8ab6f68d") || f43666b.equalsIgnoreCase("3052b8d585ef8bec3a76c3d7e70a3137") || f43666b.equalsIgnoreCase("3f8baddce0bca22b7a22273953c6267f") || f43666b.equalsIgnoreCase("29fb9ea97bb81b9836b95162c72436ce") || f43666b.equalsIgnoreCase("5b3a1eca03e61a5ed801fb0e24eb53ef") || f43666b.equalsIgnoreCase("e3d55e3930cda239ae54e9f117b94338") || f43666b.equalsIgnoreCase("aea1105be5a2f92b17190be0bfc5db49") || f43666b.equalsIgnoreCase("1c4533b08d291aa592d735466e756b3c") || f43666b.equalsIgnoreCase("64a717a537d37c7943cc9ef69ad8922d") || f43666b.equalsIgnoreCase("685ef50ef39ca95bd7e2d6d3d7d66043") || f43666b.equalsIgnoreCase("61fb41bd8149b0eacc7fb4b490649d0a") || f43666b.equalsIgnoreCase("618d05ca964b43cbecb331f5633bce7d") || f43666b.equalsIgnoreCase("b63c435ab6897df63b60c53612111fbf") || f43666b.equalsIgnoreCase("5d6563636f82081a7d60dd03586389bd") || f43666b.equalsIgnoreCase("b1de9216101ec220effd54f69c6a5328") || f43666b.equalsIgnoreCase("5b6f8938c1934510ba893e3a04b972b6") || f43666b.equalsIgnoreCase("0e20ab6a46dc3e65dc972ff993fc9654") || f43666b.equalsIgnoreCase("5676616ad62ecbf0f43685a4065fea85") || f43666b.equalsIgnoreCase("914d856ab6adf74039aa8a59205b1ac3") || f43666b.equalsIgnoreCase("3bd592588c845b639978c9e3b17a0cfd") || f43666b.equalsIgnoreCase("5b81089d9d6505f767552b8c2832a8a4") || f43666b.equalsIgnoreCase("65b237981f63bc91afeb65616276bcad") || f43666b.equalsIgnoreCase("a49db7d24f6d68a03385b953adeafc11") || f43666b.equalsIgnoreCase("81b4be9382d97ac0895c2e4f094368b7") || f43666b.equalsIgnoreCase("96fbc6629d173660a56fc05cc99fb27e") || f43666b.equalsIgnoreCase("3c335480491cce28077980c52ffe0730") || f43666b.equalsIgnoreCase("777b1272bf8c8b41e293d44bed4164ee") || f43666b.equalsIgnoreCase("40d89aa9f9406d06f4d58a430e1876aa") || f43666b.equalsIgnoreCase("3500e46fb02822c5beca726ab1715825") || f43666b.equalsIgnoreCase("26101bc0bc693ec7e7a48617767de531") || f43666b.equalsIgnoreCase("7ac698f4c4aae25ff5e21505367e4130") || f43666b.equalsIgnoreCase("6ea2271ad50bc86308df0ffb85eca4a7") || f43666b.equalsIgnoreCase("7c442822d6b942acca18800d6cf84f0a")) {
                f43665a = Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
                c13962xw2.m35942f("https://sdkconfig.speedcheckerapi.com/config-pe.json");
                c13962xw2.m35939c("https://col.speedcheckerapi.com");
            } else if (f43666b.equalsIgnoreCase("451202e6f56d74726d42d7fcc4a3900b") || f43666b.equalsIgnoreCase("3822a9c424b4dde9007c695dc8db27b0") || f43666b.equalsIgnoreCase("ec57cdeb8eb1971d4aa7bcc3091f1277") || f43666b.equalsIgnoreCase("357e7222c483014916a8166cb4806ff8") || f43666b.equalsIgnoreCase("7c1d3e8995317dabefd7afd446d375ac") || f43666b.equalsIgnoreCase("27c8c94812695d6fa96d48bf7a52d0e3") || f43666b.equalsIgnoreCase("104ea92464646fa82f3cd2f07b9b54f1") || f43666b.equalsIgnoreCase("6292a55fb5fb114ff087294917e22207") || f43666b.equalsIgnoreCase("7e3e7caa783f60015182683de2ee512b") || f43666b.equalsIgnoreCase("a5f0dc2702a7a525349ebc360732eb1b") || f43666b.equalsIgnoreCase("856259f07467da0f37dd11417b10d064")) {
                f43665a = Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
                c13962xw2.m35942f("https://sdkconfig.speedcheckerapi.com/config-pe.json");
            } else if (f43666b.equalsIgnoreCase("f9b48b6eaa580615fc8654dc87920948") || f43666b.equalsIgnoreCase("1c233cb435daa3c635bf1e11af18f9f2")) {
                f43665a = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
            } else if (f43666b.equalsIgnoreCase("67097194aad3a715bd51f8fc59766e64")) {
                f43665a = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                c13962xw2.m35937a();
                c13962xw2.f60826g = true;
            } else if (f43666b.equalsIgnoreCase("d602f5d80d2e8a07f057e1e12cd95b42")) {
                f43665a = Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE;
                c13962xw2.m35937a();
                c13962xw2.f60826g = true;
                c13962xw2.f60834o = "https://sdkconfig.speedcheckerapi.com/config-br.json";
            } else if (f43666b.equalsIgnoreCase("477fe3bd44dd1b3c654b1e188ae329b6")) {
                f43665a = Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                c13962xw2.m35937a();
                c13962xw2.f60823d = true;
                c13962xw2.f60820a = true;
            } else if (f43666b.equalsIgnoreCase("37b11891726cdf755f8c2fed9ed08281")) {
                f43665a = 127;
                c13962xw2.f60821b = true;
            } else if (f43666b.equalsIgnoreCase("ff94500aa3176073158136a75065151b")) {
                f43665a = Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                c13962xw2.m35937a();
                c13962xw2.f60823d = false;
            } else if (f43666b.equalsIgnoreCase("4af96c4a4617b1243e3e326b367ade34")) {
                f43665a = Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                c13962xw2.m35937a();
                c13962xw2.f60832m = "https://maps.tra.bh.speedchecker.com/Map/GetServers";
                c13962xw2.f60833n = "https://tra.bh.speedchecker.com";
            } else if (f43666b.equalsIgnoreCase("fdd32250709c59623172cd27d73b78c2")) {
                f43665a = Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE;
                c13962xw2.m35937a();
            } else if (f43666b.equalsIgnoreCase("9d71db7c8b51bcdb5be704799a9731f8") || f43666b.equalsIgnoreCase("4c82a2316418be8d3dee6e278f5b527a")) {
                f43665a = 79;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
            } else if (f43666b.equalsIgnoreCase("9cd999e30b8042de68593d1bd2949dd1")) {
                f43665a = 73;
                c13962xw2.f60820a = true;
            } else if (f43666b.equalsIgnoreCase("2596e31123b24b569313763b98c8c532")) {
                f43665a = 125;
                c13962xw2.m35937a();
            } else if (f43666b.equalsIgnoreCase("3e6b7f7ff57ca6b81bf8464c4a8465d2")) {
                f43665a = 54;
                c13962xw2.f60821b = true;
            } else if (f43666b.equalsIgnoreCase("4fadf051f3215d4b16724567431555c2")) {
                f43665a = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                c13962xw2.f60821b = true;
            } else if (f43666b.equalsIgnoreCase("aafd98d4ea545befbb2ed1889d03ff45")) {
                f43665a = 71;
                c13962xw2.f60821b = true;
            } else if (f43666b.equalsIgnoreCase("e8c18ff45d8597d8b18dded1533c2d92")) {
                f43665a = 69;
                c13962xw2.f60826g = true;
                c13962xw2.m35937a();
            } else if (f43666b.equalsIgnoreCase("3b5517e7618fee600c1a254f4c0a8c0b")) {
                f43665a = 74;
                c13962xw2.m35937a();
            } else if (f43666b.equalsIgnoreCase("45ff1e328301c0626fffa5e0ecec3cf9") || f43666b.equalsIgnoreCase("435076e408998027bb079c7592e9acd4")) {
                f43665a = 75;
                c13962xw2.m35937a();
                c13962xw2.m35940d(false);
                c13962xw2.f60827h = true;
            } else if (f43666b.equalsIgnoreCase("2a7bdd9dbde2545f6434621721d3bbb9")) {
                f43665a = 76;
                c13962xw2.m35937a();
                c13962xw2.f60828i = true;
            } else if (f43666b.equalsIgnoreCase("09181f8020818ffae9e54237fc4836a8") || f43666b.equalsIgnoreCase("7a62c7bd012c92805013106d7a86c54f") || f43666b.equalsIgnoreCase("7419d8302784841143d80e543a92cc64")) {
                f43665a = 73;
                c13962xw2.m35937a();
                c13962xw2.m35942f("https://sdkconfig.speedcheckerapi.com/config-je.json");
            } else if (f43666b.equalsIgnoreCase("ef5ef8a602c009a2eb24337da3cad75b") || f43666b.equalsIgnoreCase("7cf5ff871de130d82d990135570084f1") || f43666b.equalsIgnoreCase("1e3d49c9b862036a62995098884dba27")) {
                f43665a = 128;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
                c13962xw2.m35942f("https://app.kcell.dev/config/config.json");
                c13962xw2.m35938b("https://app.kcell.dev/Servers/GetServers");
                c13962xw2.m35939c("https://col.kcell.dev");
            } else if (f43666b.equalsIgnoreCase("4502c0b6fcb69b6ad6db0e922c9f8066") || f43666b.equalsIgnoreCase("0dcd05003547854c0080d700f1972b59") || f43666b.equalsIgnoreCase("1cf17045433c87865288e261c06c7338") || f43666b.equalsIgnoreCase("ba41dacc16e603e5afe4b4bf5ead4eab") || f43666b.equalsIgnoreCase("a73784817d4139b074047e5714e81fb1") || f43666b.equalsIgnoreCase("f3eb5d1340f633dae0c12b00212b434e")) {
                f43665a = 202;
                c13962xw2.m35937a();
                c13962xw2.m35944h();
                c13962xw2.m35942f("https://sdk-config.ucell.uz/config.json");
                c13962xw2.m35938b("https://sdk-app.ucell.uz/Servers/GetServers");
                c13962xw2.m35939c("https://col.ucell.uz");
            } else if (f43666b.equalsIgnoreCase("f88fd1ce6ff238e9087c705217318fee") || f43666b.equalsIgnoreCase("ae40b2900c1eeb3d69662fe5f05630a3") || m28925c("a69b4630fd5b4debf8172903f2e5c36e") || m28925c("21674b9ad590b6e62adc51c87d49b7b9") || m28925c("cd115332902f164e42c12b29171adcea") || m28925c("672db979a12e23890922f0b98fbe6b73") || m28925c("401ca43725f62a0dc5c9730e2d4996c1") || m28925c("3922b33a28afe5bed0b3e3dba4b86e8c") || m28925c("e01cbdde3d52f9f65b9a5eeee3985023")) {
                f43665a = 202;
                c13962xw2.m35937a();
                c13962xw2.m35942f("https://sdk-config.tele2.kz/config.json");
                c13962xw2.m35938b("https://sdk-app.tele2.kz/Servers/GetServers");
                c13962xw2.m35939c("https://col.tele2.kz");
            } else if (m28925c("ac22f2ad5605c86cd996361182831d22") || m28925c("f21e04cff50e7e6f3ec3e592dc20c8e9") || m28925c("24be33e3c588ca2260c6521d288d68ad") || m28925c("a4512226e779db5fcb16e467b027d95c") || m28925c("950b05e3fc689e7d8b0628f080844b49") || m28925c("2576ff58d82592e20f387e167d2440de") || m28925c("4266f805d72426dac80572d446487ff1") || m28925c("57e79de394eb034f05ebf6dac9a125f6") || m28925c("73641b211f17f6a08d35a18a9c88aabb") || m28925c("207ede38db90fdc72b3fda2967f22c7f") || m28925c("7c7e817cc3c73eccb07d3269f5a62ed1")) {
                f43665a = 57;
                c13962xw2.m35937a();
                c13962xw2.m35945i(false);
                c13962xw2.m35942f("https://app-co.medux.app/config/config.json");
                c13962xw2.m35938b("https://app-co.medux.app/Servers/GetServers");
                c13962xw2.m35939c("https://col-co.medux.app");
            } else if (m28925c("76cd22ef2a976d1fc1ae4d28441a636e")) {
                f43665a = 78;
                c13962xw2.f60820a = true;
                c13962xw2.m35941e();
                c13962xw2.f60822c = true;
            } else if (m28925c("add5b48e0cc3cfb4da45959f95876a0b")) {
                f43665a = 80;
                c13962xw2.m35937a();
                c13962xw2.m35938b("https://maps.tra.bh.speedchecker.com/Map/GetServers");
                c13962xw2.f60833n = "https://tra.bh.speedchecker.com";
            } else if (m28925c("8ca017ccbefd04b78c9889a47b5a2767")) {
                f43665a = 47;
                c13962xw2.m35941e();
            } else if (m28925c("284581ba55bcab7205daa141df1c326e")) {
                f43665a = 88;
                c13962xw2.m35937a();
                c13962xw2.m35938b("https://maps-artp-sn.speedchecker.com/Map/GetServers");
            } else if (m28925c("6b265b8c2d9eda4dc58ba71bf3ec0190") || m28925c("a983d95215eabe579c1665fe853fbbbd")) {
                f43665a = 93;
                c13962xw2.m35941e();
            } else if (m28925c("d11e09211b1f764969a28feffac26cb7")) {
                f43665a = 94;
                c13962xw2.m35941e();
            } else if (m28925c("dbe2d81404b7100e87baadd674ebda8a")) {
                f43665a = 201;
                c13962xw2.m35937a();
            } else if (m28925c("fac98b2b0e1d0b3cdf320df594645069")) {
                f43665a = 201;
                c13962xw2.m35942f("https://sdkconfig.speedcheckerapi.com/config-telefonica.json");
                c13962xw2.m35937a();
            } else if (m28925c("87cea0f6348c2a50d565ab907f751941")) {
                f43665a = 97;
                c13962xw2.m35941e();
                c13962xw2.m35940d(true);
                c13962xw2.m35939c("https://app.commsq.jtglobal.com");
                c13962xw2.m35938b("https://app.commsq.jtglobal.com/Servers/GetServers");
                c13962xw2.m35942f("https://app.commsq.jtglobal.com/Configuration/config.json?d=%s");
            } else if (m28925c("628ff3c09d75d60f9c67c004f3292f75")) {
                f43665a = 98;
                c13962xw2.m35941e();
                c13962xw2.m35940d(true);
                c13962xw2.m35939c("https://app.commsq.jtglobal.com");
                c13962xw2.m35938b("https://app.commsq.jtglobal.com/Servers/GetServers");
                c13962xw2.m35942f("https://app.commsq.jtglobal.com/Configuration/config.json?d=%s");
            } else if (m28925c("b02b0e4d711a3532569cab5d240ab09b")) {
                f43665a = 100;
                c13962xw2.m35940d(true);
                c13962xw2.m35941e();
                c13962xw2.m35945i(true);
                c13962xw2.f60829j = true;
                c13962xw2.m35939c("https://app-v01-speedchecker.invia.com.au");
                c13962xw2.m35938b("https://app-v01-speedchecker.invia.com.au/Servers/GetServers");
                c13962xw2.m35942f("https://app-v01-speedchecker.invia.com.au/Configuration/config.json?d=%s");
            } else if (m28925c("c9573d23c03865933eb229a173ff1fa8") || m28925c("de870c2d1a5f9f9439cd8fc6e4fdf81d") || m28925c("e69b955d74ddcc433eb99a181558cfdb") || m28925c("5bbb352def40f4750ac4fe0a02b2af89") || m28925c("35de265ec2ed2045831a818fd494800b")) {
                f43665a = 101;
                c13962xw2.m35941e();
            } else if (m28925c("0dd9bd0026b1abebe4db531549a325df") || m28925c("92d944ca6591e116e24bb0d399ce5255") || m28925c("35574949722e8e9a1a5b0ed189a16981") || m28925c("3b20b33f0d222644be7613cb7189e45d") || m28925c("61006862b238cfaf07697c81a030468a")) {
                f43665a = 101;
                c13962xw2.m35941e();
            } else if (m28925c("62d157d0fe2129285f004d6d3ea4be5c") || m28925c("cebe7df11bd0deafcf8b6277f4788775") || m28925c("90fad2c3b059a90594b65e7f4723be21") || m28925c("2dfe8c11eba7da85d21f79e33c8c4f23") || m28925c("a10dc13271c413f5eb55771298dde2e1")) {
                f43665a = 101;
                c13962xw2.m35941e();
            } else if (m28925c("9ac9a30c0cf60a093684ffdbaddaabe6") || m28925c("bd4670bf1c07b5e9152f6eaa4c1a1e0c") || m28925c("e962f923608faea6d06a551f907be960") || m28925c("7fecf5e986f092de663a9cb4d3bf263b") || m28925c("e02945148f335e0f5714e658d642aa53")) {
                f43665a = 101;
                c13962xw2.m35941e();
            } else if (m28925c("7633e8a4d413f9b301755ddcbfefff91") || m28925c("572a7510510e493239d526d6a5dd21c4")) {
                c13962xw2.m35941e();
                c13962xw2.f60824e = true;
                c13962xw2.f60830k = false;
                f43665a = 105;
            } else if (m28925c("6d24a5cb1d344c927b9737f8b873491f") || m28925c("0fd8f4bfbfbb6027cee4ca3c34da6bd5")) {
                c13962xw2.m35941e();
                c13962xw2.f60824e = true;
                c13962xw2.f60830k = false;
                f43665a = Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE;
            } else if (m28925c("87a3fb5c9c85803155dc5c3f59b8228a")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 107;
            } else if (m28925c("ca83e5b64afdd407c877722ddad38b1f")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 108;
            } else if (m28925c("f2eeb0dac4c45d4d67060f7bfda45d11")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 109;
            } else if (m28925c("dbb341bbcb7d54b29df15e9ac8876b1c")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 110;
            } else if (m28925c("56562bbc735a89be4de0572acab215af")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 111;
            } else if (m28925c("4e5d1c775635047ff44e32f1399a8f31")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 112;
            } else if (m28925c("ec92a6a11b27a2ac8a01823ee688bf86")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = 113;
            } else if (m28925c("b1635071a49b5dddf1176452b97639b0")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE;
            } else if (m28925c("9b810650eb351f768da10cfe446c07f9")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
            } else if (m28925c("c2f3024fe5fa9ebe45220447b0c69ff1")) {
                c13962xw2.m35941e();
                c13962xw2.m35946j();
                f43665a = Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE;
            } else if (m28925c("fce750d9ff7122dad0ef59783864a473")) {
                c13962xw2.m35941e();
                f43665a = 119;
            } else if (m28925c("d83027babb0a9045bb01fae837173a87")) {
                c13962xw2.m35941e();
                c13962xw2.m35945i(true);
                c13962xw2.m35940d(true);
                c13962xw2.f60829j = true;
                f43665a = 123;
            } else if (m28925c("283cfe9006a20c71fe5920ad4adfe9b0") || m28925c("4f99b5a66045ffcc83e63f8c11039a5e")) {
                c13962xw2.m35939c("https://col.speedcheckerapi.com");
                c13962xw2.m35937a();
                f43665a = 125;
            } else {
                if (Sw2.m6821F("android.speedchecker." + packageName).equalsIgnoreCase(Dz2.m1692h(context).m1701i("key_license_key", ""))) {
                    c13962xw2.m35941e();
                    c13962xw2.m35946j();
                    f43665a = 1000;
                } else {
                    f43665a = 85;
                    c13962xw2.m35937a();
                    c13962xw2.f60822c = false;
                }
            }
            if (!PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context).f3088b).getBoolean("key_disable_passive_measurements", true)) {
                c13962xw2.m35945i(false);
            }
            if (!PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context).f3088b).getBoolean("key_disable_send_results", true)) {
                c13962xw2.f60830k = false;
            }
        }
        return c13962xw2;
    }

    /* renamed from: b */
    public static boolean m28924b() {
        return f43665a == 85;
    }

    /* renamed from: c */
    public static boolean m28925c(String str) {
        return f43666b.equalsIgnoreCase(str);
    }

    /* renamed from: d */
    public static boolean m28926d(InterfaceC12520p50 interfaceC12520p50) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        int i = XP0.m8210a(interfaceC12520p50, parsableByteArray).f17643a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), 4);
        parsableByteArray.setPosition(0);
        int readInt = parsableByteArray.readInt();
        if (readInt == 1463899717) {
            return true;
        }
        Log.m10128e("WavHeaderReader", "Unsupported form type: " + readInt);
        return false;
    }

    /* renamed from: e */
    public static XP0 m28927e(int i, InterfaceC12520p50 interfaceC12520p50, ParsableByteArray parsableByteArray) {
        XP0 m8210a = XP0.m8210a(interfaceC12520p50, parsableByteArray);
        while (true) {
            int i2 = m8210a.f17643a;
            if (i2 == i) {
                return m8210a;
            }
            GD0.m2535q(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = m8210a.f17644b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            interfaceC12520p50.mo5279i((int) j2);
            m8210a = XP0.m8210a(interfaceC12520p50, parsableByteArray);
        }
    }
}
