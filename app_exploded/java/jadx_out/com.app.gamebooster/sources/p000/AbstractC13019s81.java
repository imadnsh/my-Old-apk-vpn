package p000;

import android.R;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.ReadableArray;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.internal.C5651d;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.internal.JsonEncodingException;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: s81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC13019s81 {

    /* renamed from: a */
    public static String f56719a;

    /* renamed from: b */
    public static String f56720b;

    /* renamed from: c */
    public static String f56721c;

    /* renamed from: d */
    public static final float[] f56722d = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    /* renamed from: e */
    public static final long[] f56723e = {-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};

    /* renamed from: f */
    public static final CU1 f56724f = new CU1();

    /* renamed from: g */
    public static final C13561vW1 f56725g = new C13561vW1(2);

    /* renamed from: h */
    public static final C12746qW1 f56726h = new C12746qW1(1);

    /* JADX WARN: Removed duplicated region for block: B:125:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0242 A[LOOP:1: B:43:0x00f4->B:54:0x0242, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0140 A[SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] m34058A(p000.InterfaceC8032rZ r37) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13019s81.m34058A(rZ):java.lang.String[]");
    }

    /* renamed from: B */
    public static final XD0 m34059B(Annotation annotation) {
        AbstractC10379bz0.m10865q(annotation, "<this>");
        Class<? extends Annotation> annotationType = annotation.annotationType();
        AbstractC10379bz0.m10864p(annotationType, "annotationType(...)");
        return m34068K(annotationType);
    }

    /* renamed from: C */
    public static final String[] m34060C(InterfaceC6747iF interfaceC6747iF) {
        AbstractC10379bz0.m10863o(interfaceC6747iF, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return (String[]) ((C1337U8) interfaceC6747iF).f15228b.toArray(new String[0]);
    }

    /* renamed from: D */
    public static final int m34061D(Context context) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHighlight});
        AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    /* renamed from: E */
    public static float m34062E(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC1171RY.m6429b(edgeEffect) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: F */
    public static final AbstractC13206tI0 m34063F(InterfaceC7703mt interfaceC7703mt) {
        C11251hK0 mo899I = interfaceC7703mt.mo899I();
        C11251hK0 mo896E = interfaceC7703mt.mo896E();
        if (mo899I != null) {
            return mo899I.getType();
        }
        if (mo896E != null) {
            if (interfaceC7703mt instanceof InterfaceC8556zE) {
                return mo896E.getType();
            }
            InterfaceC7602lM mo521f = interfaceC7703mt.mo521f();
            InterfaceC6464dx interfaceC6464dx = mo521f instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo521f : null;
            if (interfaceC6464dx != null) {
                return interfaceC6464dx.mo2810h();
            }
        }
        return null;
    }

    /* renamed from: G */
    public static final Method m34064G(Class cls, InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            AbstractC10379bz0.m10862n(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new C12554pI0("No unbox method found in inline class: " + cls + " (calling " + interfaceC7703mt + ')');
        }
    }

    /* renamed from: H */
    public static final Class m34065H(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        Class mo6978a = ((InterfaceC1387Uw) xd0).mo6978a();
        AbstractC10379bz0.m10863o(mo6978a, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return mo6978a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: I */
    public static final Class m34066I(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        Class mo6978a = ((InterfaceC1387Uw) xd0).mo6978a();
        if (!mo6978a.isPrimitive()) {
            return mo6978a;
        }
        String name = mo6978a.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals(C5626m.f40487w)) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals(Constants.LONG)) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return mo6978a;
    }

    /* renamed from: J */
    public static final Class m34067J(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        Class mo6978a = ((InterfaceC1387Uw) xd0).mo6978a();
        if (mo6978a.isPrimitive()) {
            return mo6978a;
        }
        String name = mo6978a.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    /* renamed from: K */
    public static final XD0 m34068K(Class cls) {
        AbstractC10379bz0.m10865q(cls, "<this>");
        return IF1.f6249a.mo3768b(cls);
    }

    /* renamed from: L */
    public static final ArrayList m34069L(KU1 ku1) {
        ArrayList m34070M = m34070M(AbstractC12776qh2.m33645k(ku1));
        if (m34070M == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34070M, 10));
        Iterator it = m34070M.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC8602zx mo1043c = ku1.mo362r0().mo1043c();
        AbstractC10379bz0.m10863o(mo1043c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class m30382k = AbstractC11481il2.m30382k((InterfaceC6464dx) mo1043c);
        AbstractC10379bz0.m10862n(m30382k);
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(m30382k.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* renamed from: M */
    public static final ArrayList m34070M(KU1 ku1) {
        ?? m7483R;
        if (!AbstractC13960xw0.m35935h(ku1)) {
            return null;
        }
        InterfaceC8602zx mo1043c = ku1.mo362r0().mo1043c();
        AbstractC10379bz0.m10863o(mo1043c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i = AbstractC0557IR.f6359a;
        Al2 mo4950N = ((InterfaceC6464dx) mo1043c).mo4950N();
        I21 i21 = mo4950N instanceof I21 ? (I21) mo4950N : null;
        AbstractC10379bz0.m10862n(i21);
        ArrayList<Pair> arrayList = i21.f6162a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            C12352o41 c12352o41 = (C12352o41) pair.f51157a;
            ArrayList m34070M = m34070M((KU1) pair.f51158b);
            if (m34070M != null) {
                m7483R = new ArrayList(AbstractC8272uz.m35021t0(m34070M, 10));
                Iterator it = m34070M.iterator();
                while (it.hasNext()) {
                    m7483R.add(c12352o41.m32912c() + '-' + ((String) it.next()));
                }
            } else {
                m7483R = Uv2.m7483R(c12352o41.m32912c());
            }
            AbstractC8539yz.m36252x0((Iterable) m7483R, arrayList2);
        }
        return arrayList2;
    }

    /* renamed from: N */
    public static final C8380wd m34071N(B82 b82) {
        C8380wd c8380wd = b82.f882a;
        long j = b82.f883b;
        c8380wd.getClass();
        return c8380wd.subSequence(C13512v92.m35091f(j), C13512v92.m35090e(j));
    }

    /* renamed from: O */
    public static EF1 m34072O(AbstractC0392G abstractC0392G, boolean z, boolean z2, Boolean bool, boolean z3, C13316ty2 c13316ty2, C12340o01 c12340o01) {
        C9613Ru1 c9613Ru1;
        EnumC9719Tt1 enumC9719Tt1;
        AbstractC10379bz0.m10865q(abstractC0392G, "container");
        IX1 ix1 = (IX1) abstractC0392G.f4719d;
        AbstractC10379bz0.m10865q(c12340o01, "metadataVersion");
        EnumC9719Tt1 enumC9719Tt12 = EnumC9719Tt1.INTERFACE;
        if (z) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + abstractC0392G + ')').toString());
            }
            if (abstractC0392G instanceof C9613Ru1) {
                C9613Ru1 c9613Ru12 = (C9613Ru1) abstractC0392G;
                if (c9613Ru12.f13454h == enumC9719Tt12) {
                    return C90.m1050B(c13316ty2, c9613Ru12.f13453g.m32097d(C12352o41.m32908e("DefaultImpls")), c12340o01);
                }
            }
            if (bool.booleanValue() && (abstractC0392G instanceof C9667Su1)) {
                C11889lD0 c11889lD0 = ix1 instanceof C11889lD0 ? (C11889lD0) ix1 : null;
                YC0 yc0 = c11889lD0 != null ? c11889lD0.f51412b : null;
                if (yc0 != null) {
                    String m8478d = yc0.m8478d();
                    AbstractC10379bz0.m10864p(m8478d, "getInternalName(...)");
                    C9576Rc0 c9576Rc0 = new C9576Rc0(E12.m1731r0(m8478d, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR));
                    return C90.m1050B(c13316ty2, new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()), c12340o01);
                }
            }
        }
        if (z2 && (abstractC0392G instanceof C9613Ru1)) {
            C9613Ru1 c9613Ru13 = (C9613Ru1) abstractC0392G;
            if (c9613Ru13.f13454h == EnumC9719Tt1.COMPANION_OBJECT && (c9613Ru1 = c9613Ru13.f13452f) != null && ((enumC9719Tt1 = c9613Ru1.f13454h) == EnumC9719Tt1.CLASS || enumC9719Tt1 == EnumC9719Tt1.ENUM_CLASS || (z3 && (enumC9719Tt1 == enumC9719Tt12 || enumC9719Tt1 == EnumC9719Tt1.ANNOTATION_CLASS)))) {
                IX1 ix12 = (IX1) c9613Ru1.f4719d;
                C12390oI0 c12390oI0 = ix12 instanceof C12390oI0 ? (C12390oI0) ix12 : null;
                if (c12390oI0 != null) {
                    return c12390oI0.f53900a;
                }
                return null;
            }
        }
        if ((abstractC0392G instanceof C9667Su1) && (ix1 instanceof C11889lD0)) {
            AbstractC10379bz0.m10863o(ix1, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            C11889lD0 c11889lD02 = (C11889lD0) ix1;
            EF1 ef1 = c11889lD02.f51413c;
            return ef1 == null ? C90.m1050B(c13316ty2, c11889lD02.m32164a(), c12340o01) : ef1;
        }
        return null;
    }

    /* renamed from: P */
    public static final C8380wd m34073P(B82 b82, int i) {
        C8380wd c8380wd = b82.f882a;
        C8380wd c8380wd2 = b82.f882a;
        long j = b82.f883b;
        int m35090e = C13512v92.m35090e(j);
        int m35090e2 = C13512v92.m35090e(j);
        int i2 = m35090e2 + i;
        if (((i ^ i2) & (m35090e2 ^ i2)) < 0) {
            i2 = c8380wd2.f59823b.length();
        }
        return c8380wd.subSequence(m35090e, Math.min(i2, c8380wd2.f59823b.length()));
    }

    /* renamed from: Q */
    public static final C8380wd m34074Q(B82 b82, int i) {
        C8380wd c8380wd = b82.f882a;
        long j = b82.f883b;
        int m35091f = C13512v92.m35091f(j);
        int i2 = m35091f - i;
        if (((m35091f ^ i2) & (i ^ m35091f)) < 0) {
            i2 = 0;
        }
        return c8380wd.subSequence(Math.max(0, i2), C13512v92.m35091f(j));
    }

    /* renamed from: R */
    public static long m34075R(InterfaceC8032rZ interfaceC8032rZ, ByteBuffer byteBuffer, long j) {
        m34085a0(interfaceC8032rZ, byteBuffer, 4, j);
        return byteBuffer.getInt() & 4294967295L;
    }

    /* renamed from: S */
    public static synchronized String m34076S() {
        synchronized (AbstractC13019s81.class) {
            String str = f56719a;
            if (str != null) {
                return str;
            }
            String str2 = System.getenv("HOSTNAME");
            f56719a = str2;
            if (str2 != null && !str2.isEmpty()) {
                return f56719a;
            }
            String str3 = System.getenv("COMPUTERNAME");
            f56719a = str3;
            if (str3 != null && !str3.isEmpty()) {
                return f56719a;
            }
            try {
                String hostName = InetAddress.getLocalHost().getHostName();
                f56719a = hostName;
                if (hostName == null || hostName.isEmpty()) {
                    return null;
                }
                return f56719a;
            } catch (UnknownHostException unused) {
                return null;
            }
        }
    }

    /* renamed from: T */
    public static final boolean m34077T(KeyEvent keyEvent) {
        long m5950D = QF0.m5950D(keyEvent);
        int i = LF0.f8533F;
        return LF0.m4323a(m5950D, LF0.f8541h) || LF0.m4323a(m5950D, LF0.f8551r) || LF0.m4323a(m5950D, LF0.f8532E) || LF0.m4323a(m5950D, LF0.f8550q);
    }

    /* renamed from: U */
    public static C13497v42 m34078U(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "initializer");
        return new C13497v42(interfaceC13254te0);
    }

    /* renamed from: V */
    public static Lazy m34079V(OM0 om0, InterfaceC13254te0 interfaceC13254te0) {
        V81 v81 = V81.f16072m;
        AbstractC10379bz0.m10865q(interfaceC13254te0, "initializer");
        int ordinal = om0.ordinal();
        if (ordinal == 0) {
            return new C13497v42(interfaceC13254te0);
        }
        if (ordinal == 1) {
            C11417iL1 c11417iL1 = new C11417iL1();
            c11417iL1.f47073a = interfaceC13254te0;
            c11417iL1.f47074b = v81;
            return c11417iL1;
        }
        if (ordinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Rj2 rj2 = new Rj2();
        rj2.f13309a = interfaceC13254te0;
        rj2.f13310b = v81;
        return rj2;
    }

    /* renamed from: W */
    public static synchronized String m34080W(NetworkInterface networkInterface) {
        synchronized (AbstractC13019s81.class) {
            try {
                String str = f56720b;
                if (str != null) {
                    return str;
                }
                if (networkInterface != null) {
                    try {
                        if (networkInterface.getHardwareAddress() != null) {
                            byte[] hardwareAddress = networkInterface.getHardwareAddress();
                            String[] strArr = new String[hardwareAddress.length];
                            for (int i = 0; i < hardwareAddress.length; i++) {
                                strArr[i] = String.format("%02X", Byte.valueOf(hardwareAddress[i]));
                            }
                            String join = String.join("-", strArr);
                            f56720b = join;
                            return join;
                        }
                    } catch (SocketException unused) {
                        return null;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0260  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m34081X(int r32, int r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13019s81.m34081X(int, int, java.lang.String):long");
    }

    /* renamed from: Y */
    public static synchronized NetworkInterface m34082Y() {
        synchronized (AbstractC13019s81.class) {
            try {
                NetworkInterface byInetAddress = NetworkInterface.getByInetAddress(InetAddress.getByName(m34076S()));
                if (m34098h(byInetAddress)) {
                    return byInetAddress;
                }
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface nextElement = networkInterfaces.nextElement();
                    if (m34098h(nextElement)) {
                        return nextElement;
                    }
                }
                return null;
            } catch (SocketException | UnknownHostException unused) {
                return null;
            }
        }
    }

    /* renamed from: Z */
    public static float m34083Z(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC1171RY.m6430c(edgeEffect, f, f2);
        }
        AbstractC1103QY.m6061a(edgeEffect, f, f2);
        return f;
    }

    /* renamed from: a */
    public static final C1337U8 m34084a(String str) {
        return new C1337U8(m34095f0(str));
    }

    /* renamed from: a0 */
    public static void m34085a0(InterfaceC8032rZ interfaceC8032rZ, ByteBuffer byteBuffer, int i, long j) {
        int mo33838s;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (mo33838s = interfaceC8032rZ.mo33838s(byteBuffer, j)) != -1) {
            j += mo33838s;
        }
        if (byteBuffer.remaining() > 0) {
            throw new C13158t01("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    /* renamed from: b */
    public static final void m34086b(String str, EnumC13006s40 enumC13006s40, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC13254te0 interfaceC13254te03, InterfaceC13254te0 interfaceC13254te04, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-623516047);
        int i2 = i | (c6548fC.m29349f(str) ? 4 : 2) | (c6548fC.m29345d(enumC13006s40.ordinal()) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te02) ? 2048 : 1024);
        if (c6548fC.m29327O(i2 & 1, (74899 & i2) != 74898)) {
            InterfaceC11202h11 m9424c = AbstractC1783b.m9424c(AbstractC1783b.m9437p(C10713e11.f43760a, 64), 1.0f);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61204o, c6548fC, 48);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9424c);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m8779a, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            m34096g(enumC13006s40 == EnumC13006s40.f56687a, interfaceC13254te0, true, str, null, c6548fC, 432 | ((i2 << 9) & 7168), 16);
            m34096g(enumC13006s40 == EnumC13006s40.f56688b, interfaceC13254te02, false, null, 2131231079, c6548fC, ((i2 >> 6) & 112) | 384, 8);
            m34096g(enumC13006s40 == EnumC13006s40.f56689c, interfaceC13254te03, false, null, 2131231091, c6548fC, 432, 8);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            AbstractC9028Gz0.m2892q(c6548fC, new C10762eK0(1.0f, true));
            m34096g(false, interfaceC13254te04, false, null, 2131231138, c6548fC, 438, 8);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12680q40(str, enumC13006s40, interfaceC13254te0, interfaceC13254te02, interfaceC13254te03, interfaceC13254te04, i);
        }
    }

    /* renamed from: b0 */
    public static void m34087b0(MB1 mb1, FrameLayout frameLayout, int i, ReadableArray readableArray) {
        if (frameLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (i == 1) {
            if (readableArray == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m34093e0(mb1, frameLayout, readableArray);
        } else if (i == 2) {
            if (readableArray == null) {
                throw new IllegalStateException("Required value was null.");
            }
            mb1.scrollToEnd(frameLayout, new OB1(readableArray.getBoolean(0)));
        } else {
            if (i == 3) {
                mb1.flashScrollIndicators(frameLayout);
                return;
            }
            throw new IllegalArgumentException("Unsupported command " + i + " received by " + mb1.getClass().getSimpleName() + ".");
        }
    }

    /* renamed from: c */
    public static final void m34088c(String str, Integer num, String str2, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC13254te0 interfaceC13254te02;
        long j;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1010177235);
        int i2 = i | (c6548fC.m29349f(str) ? 4 : 2) | (c6548fC.m29349f(num) ? 32 : 16) | (c6548fC.m29349f(str2) ? 256 : 128) | (c6548fC.m29353h(interfaceC13254te0) ? 2048 : 1024);
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            C13870xO0 m5714c = C1056Pq.m5714c(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36028e(231525580)), new C8604zz(AbstractC14007yB2.m36028e(1305267404))));
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            float f = AbstractC13492v30.f58823f;
            InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(H02.m2913L(m9425d, f, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC13492v30.f58824g, 4), 32);
            C0510Hh c0510Hh = AbstractC0785Lh.f8816f;
            C0184Cn c0184Cn = C14046yV0.f61201l;
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(c0510Hh, c0184Cn, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9426e);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            float f2 = 16;
            C90.m1081d(AbstractC1609YI.m8497F(2131231163, c6548fC, 0), null, AbstractC1783b.m9434m(c10713e11, 86, f2), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, c6548fC, NNTPReply.POSTING_NOT_ALLOWED, 120);
            C11578jK1 m30281a2 = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(AbstractC13492v30.f58822e), c0184Cn, c6548fC, 54);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            C11578jK1 m30281a3 = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(AbstractC13492v30.f58819b), c0184Cn, c6548fC, 54);
            int hashCode3 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a3, c0039Ab);
            C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode3, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
            F92 f92 = m10839V.f9853h;
            long j2 = AbstractC11370i30.f46824g;
            V82.m7584b(str, null, j2, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, f92, c6548fC, (i2 & 14) | 384, 0, 65530);
            if (num == null) {
                c6548fC.m29337Y(1501373545);
                c6548fC.m29367p(false);
                j = j2;
            } else {
                c6548fC.m29337Y(1501373546);
                j = j2;
                C90.m1081d(AbstractC1609YI.m8497F(num.intValue(), c6548fC, 0), null, AbstractC1783b.m9433l(c10713e11, f2), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, c6548fC, NNTPReply.POSTING_NOT_ALLOWED, 120);
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(true);
            long j3 = j;
            V82.m7584b(str2, null, j3, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9853h, c6548fC, ((i2 >> 6) & 14) | 384, 0, 65530);
            c6548fC = c6548fC;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(c10713e11, 30);
            C0250Dn c0250Dn = C14046yV0.f61195f;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode4 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l4 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(c6548fC, m9433l);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C90.m1074Z(c6548fC, m29361l4, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode4, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E4, c0039Ab4);
            FillElement fillElement = AbstractC1783b.f20567c;
            SJ1 sj1 = AbstractC12840r30.f55922g;
            float f3 = 1;
            InterfaceC11202h11 m2909H = H02.m2909H(AbstractC9028Gz0.m2900y(fillElement, m5714c, sj1, 4), f3);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode5 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l5 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E5 = AbstractC13426uh0.m34941E(c6548fC, m2909H);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l5, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode5, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E5, c0039Ab4);
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(fillElement, AbstractC11370i30.f46819b, sj1);
            boolean z = (i2 & 7168) == 2048;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                interfaceC13254te02 = interfaceC13254te0;
                m29325L = new C6730i(interfaceC13254te02, 3);
                c6548fC.m29358j0(m29325L);
            } else {
                interfaceC13254te02 = interfaceC13254te0;
            }
            InterfaceC11202h11 m34117r = m34117r(m2901z, false, null, null, (InterfaceC13254te0) m29325L, 15);
            InterfaceC12255nX0 m10735d3 = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode6 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l6 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E6 = AbstractC13426uh0.m34941E(c6548fC, m34117r);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d3, c0039Ab);
            C90.m1074Z(c6548fC, m29361l6, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode6, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E6, c0039Ab4);
            AbstractC13453uq0.m34996b(AbstractC1609YI.m8497F(2131231090, c6548fC, 0), Uv2.m7515l0(c6548fC, 2131951793), H02.m2909H(AbstractC1783b.m9433l(c10713e11, 14), f3), j3, c6548fC, 3464);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        } else {
            interfaceC13254te02 = interfaceC13254te0;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2041cn(str, num, str2, interfaceC13254te02, i, 3);
        }
    }

    /* renamed from: c0 */
    public static void m34089c0(MB1 mb1, FrameLayout frameLayout, String str, ReadableArray readableArray) {
        if (frameLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int hashCode = str.hashCode();
        if (hashCode != -402165208) {
            if (hashCode != 28425985) {
                if (hashCode == 2055114131 && str.equals("scrollToEnd")) {
                    if (readableArray == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    mb1.scrollToEnd(frameLayout, new OB1(readableArray.getBoolean(0)));
                    return;
                }
            } else if (str.equals("flashScrollIndicators")) {
                mb1.flashScrollIndicators(frameLayout);
                return;
            }
        } else if (str.equals("scrollTo")) {
            if (readableArray == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m34093e0(mb1, frameLayout, readableArray);
            return;
        }
        throw new IllegalArgumentException(AbstractC0804Lz.m4594k("Unsupported command ", str, " received by ", mb1.getClass().getSimpleName(), "."));
    }

    /* renamed from: d */
    public static final void m34090d(final C11637jj1 c11637jj1, final C11197gz2 c11197gz2, final String str, final String str2, final InterfaceC13254te0 interfaceC13254te0, final InterfaceC13254te0 interfaceC13254te02, final InterfaceC13254te0 interfaceC13254te03, final Function2 function2, final InterfaceC13254te0 interfaceC13254te04, final Function1 function1, final InterfaceC13254te0 interfaceC13254te05, InterfaceC1537XB interfaceC1537XB, final int i) {
        C6548fC c6548fC;
        InterfaceC8489yF interfaceC8489yF;
        InterfaceC11202h11 m9439r;
        String m35198i;
        AbstractC10379bz0.m10865q(c11637jj1, "overlayMetricsManager");
        AbstractC10379bz0.m10865q(c11197gz2, "idleController");
        AbstractC10379bz0.m10865q(str, "gameName");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onCloseExpanded");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "onHideOverlay");
        AbstractC10379bz0.m10865q(interfaceC13254te03, "onOpenApp");
        AbstractC10379bz0.m10865q(function2, "onEndConnection");
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1812896907);
        int i2 = i | (c6548fC2.m29353h(c11637jj1) ? 4 : 2) | (c6548fC2.m29353h(c11197gz2) ? 32 : 16) | (c6548fC2.m29349f(str) ? 256 : 128) | (c6548fC2.m29349f(str2) ? 2048 : 1024) | (c6548fC2.m29353h(interfaceC13254te0) ? 16384 : 8192) | (c6548fC2.m29353h(interfaceC13254te02) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC2.m29353h(interfaceC13254te03) ? 1048576 : 524288) | (c6548fC2.m29353h(function2) ? 8388608 : 4194304) | (c6548fC2.m29353h(function1) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        if (c6548fC2.m29327O(i2 & 1, ((306783379 & i2) == 306783378 && ((c6548fC2.m29353h(interfaceC13254te05) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            final V31 m31687n = AbstractC11621je0.m31687n((C13360uD1) c11197gz2.f45980c, c6548fC2);
            final V31 m31687n2 = AbstractC11621je0.m31687n(c11637jj1.f50285c, c6548fC2);
            final String str3 = ((C9911Xh1) m31687n2.getValue()).f17904o;
            final String str4 = ((C9911Xh1) m31687n2.getValue()).f17903n;
            Integer num = ((C9911Xh1) m31687n2.getValue()).f17905p;
            final String str5 = (num == null || (m35198i = AbstractC8323vk.m35198i(num.intValue(), "%")) == null) ? "--" : m35198i;
            Object m29325L = c6548fC2.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = AbstractC11621je0.m31648I(null);
                c6548fC2.m29358j0(m29325L);
            }
            final V31 v31 = (V31) m29325L;
            Object m29325L2 = c6548fC2.m29325L();
            if (m29325L2 == z81) {
                m29325L2 = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC2.m29358j0(m29325L2);
            }
            final V31 v312 = (V31) m29325L2;
            Object m29325L3 = c6548fC2.m29325L();
            if (m29325L3 == z81) {
                m29325L3 = AbstractC11621je0.m31648I(null);
                c6548fC2.m29358j0(m29325L3);
            }
            final V31 v313 = (V31) m29325L3;
            Object m29325L4 = c6548fC2.m29325L();
            if (m29325L4 == z81) {
                m29325L4 = AbstractC11621je0.m31648I(EnumC13006s40.f56687a);
                c6548fC2.m29358j0(m29325L4);
            }
            final V31 v314 = (V31) m29325L4;
            Object m29325L5 = c6548fC2.m29325L();
            if (m29325L5 == z81) {
                m29325L5 = AbstractC11621je0.m31648I(null);
                c6548fC2.m29358j0(m29325L5);
            }
            V31 v315 = (V31) m29325L5;
            boolean z = (i2 & 1879048192) == 536870912;
            Object m29325L6 = c6548fC2.m29325L();
            if (z || m29325L6 == z81) {
                m29325L6 = new C12188n40(function1, 4);
                c6548fC2.m29358j0(m29325L6);
            }
            AbstractC9028Gz0.m2877e(Ti2.f14964a, (Function1) m29325L6, c6548fC2);
            boolean z2 = ((EnumC10884f40) v31.getValue()) != null;
            Object m29325L7 = c6548fC2.m29325L();
            if (m29325L7 == z81) {
                m29325L7 = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC2.m29358j0(m29325L7);
            }
            V31 v316 = (V31) m29325L7;
            Boolean valueOf = Boolean.valueOf(z2);
            boolean m29351g = c6548fC2.m29351g(z2);
            Object m29325L8 = c6548fC2.m29325L();
            if (m29351g || m29325L8 == z81) {
                interfaceC8489yF = null;
                m29325L8 = new C10656di1(z2, v316, null);
                c6548fC2.m29358j0(m29325L8);
            } else {
                interfaceC8489yF = null;
            }
            AbstractC9028Gz0.m2883h(c6548fC2, valueOf, (Function2) m29325L8);
            EnumC10884f40 enumC10884f40 = (EnumC10884f40) v31.getValue();
            Object m29325L9 = c6548fC2.m29325L();
            if (m29325L9 == z81) {
                m29325L9 = new C10819ei1(v31, v315, interfaceC8489yF);
                c6548fC2.m29358j0(m29325L9);
            }
            AbstractC9028Gz0.m2883h(c6548fC2, enumC10884f40, (Function2) m29325L9);
            boolean z3 = z2;
            final InterfaceC10548d02 m8641a = AbstractC1628Yb.m8641a(z2 ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC0677K8.m4002A0(C5651d.f40912a, 0, AbstractC1037PY.f11647a, 2), "sessionEndDialog", c6548fC2, 3072);
            final boolean z4 = z3 || ((Number) m8641a.getValue()).floatValue() > 1.0E-4f;
            EnumC10884f40 enumC10884f402 = (EnumC10884f40) v31.getValue();
            if (enumC10884f402 == null) {
                enumC10884f402 = (EnumC10884f40) v315.getValue();
            }
            Boolean valueOf2 = Boolean.valueOf(z4);
            boolean m29351g2 = c6548fC2.m29351g(z4);
            Object m29325L10 = c6548fC2.m29325L();
            if (m29351g2 || m29325L10 == z81) {
                m29325L10 = new C10982fi1(z4, v315, null);
                c6548fC2.m29358j0(m29325L10);
            }
            AbstractC9028Gz0.m2883h(c6548fC2, valueOf2, (Function2) m29325L10);
            final int i3 = ((C9911Xh1) m31687n2.getValue()).f17901l;
            final int i4 = ((C9911Xh1) m31687n2.getValue()).f17902m;
            final boolean m10859k = AbstractC10379bz0.m10859k(((C9911Xh1) m31687n2.getValue()).f17890a.f59299e, Uv2.m7515l0(c6548fC2, 2131951932));
            String str6 = ((C9911Xh1) m31687n2.getValue()).f17892c.f59299e;
            if (str6 == null) {
                str6 = "--%";
            }
            final Integer num2 = ((C9911Xh1) m31687n2.getValue()).f17892c.f59295a;
            String str7 = ((C9911Xh1) m31687n2.getValue()).f17890a.f59299e;
            final String str8 = str7 == null ? "--" : str7;
            String str9 = ((C9911Xh1) m31687n2.getValue()).f17891b.f59299e;
            final String str10 = str9 == null ? "--" : str9;
            String str11 = ((C9911Xh1) m31687n2.getValue()).f17895f.f59299e;
            final String str12 = str11 == null ? "--" : str11;
            String str13 = ((C9911Xh1) m31687n2.getValue()).f17896g.f59299e;
            final String str14 = str13 == null ? "--" : str13;
            String str15 = ((C9911Xh1) m31687n2.getValue()).f17894e.f59299e;
            final String str16 = str15 == null ? "--" : str15;
            m9439r = AbstractC1783b.m9439r(AbstractC1783b.m9425d(C10713e11.f43760a, 1.0f), C14046yV0.f61201l, false);
            final EnumC10884f40 enumC10884f403 = enumC10884f402;
            final String str17 = str6;
            InterfaceC9040He0 interfaceC9040He0 = new InterfaceC9040He0() { // from class: ai1
                @Override // p000.InterfaceC9040He0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    C10713e11 c10713e11;
                    InterfaceC13254te0 interfaceC13254te06;
                    V31 v317;
                    V31 v318;
                    String str18;
                    String str19;
                    C10721e40 c10721e40;
                    InterfaceC7495jq interfaceC7495jq = (InterfaceC7495jq) obj;
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
                    if ((intValue & 6) == 0) {
                        intValue |= ((C6548fC) interfaceC1537XB2).m29349f(interfaceC7495jq) ? 4 : 2;
                    }
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC3.m29327O(intValue & 1, (intValue & 19) != 18)) {
                        C0432GV c0432gv = new C0432GV(((C7560kq) interfaceC7495jq).m32064b());
                        C0432GV c0432gv2 = new C0432GV(399);
                        if (c0432gv.compareTo(c0432gv2) > 0) {
                            c0432gv = c0432gv2;
                        }
                        C0250Dn c0250Dn = C14046yV0.f61193d;
                        TA1 ta1 = TA1.f14520b;
                        InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(AbstractC1783b.m9437p(ta1.m6959e(c0250Dn), c0432gv.f5027a), NNTPReply.NO_CURRENT_ARTICLE_SELECTED);
                        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                        int hashCode = Long.hashCode(c6548fC3.f44763T);
                        InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
                        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, m9426e);
                        InterfaceC1340UB.f15274S8.getClass();
                        C1081QC c1081qc = C1276TB.f14533b;
                        c6548fC3.m29344c0();
                        if (c6548fC3.f44762S) {
                            c6548fC3.m29359k(c1081qc);
                        } else {
                            c6548fC3.m29364m0();
                        }
                        C0039Ab c0039Ab = C1276TB.f14537f;
                        C90.m1074Z(c6548fC3, m10735d, c0039Ab);
                        C0039Ab c0039Ab2 = C1276TB.f14536e;
                        C90.m1074Z(c6548fC3, m29361l, c0039Ab2);
                        Integer valueOf3 = Integer.valueOf(hashCode);
                        C0039Ab c0039Ab3 = C1276TB.f14538g;
                        C90.m1064P(c6548fC3, valueOf3, c0039Ab3);
                        C6734i3 c6734i3 = C1276TB.f14539h;
                        C90.m1070V(c6548fC3, c6734i3);
                        C0039Ab c0039Ab4 = C1276TB.f14535d;
                        C90.m1074Z(c6548fC3, m34941E, c0039Ab4);
                        InterfaceC11202h11 m6960o = ta1.m6960o();
                        C13870xO0 m5715d = C1056Pq.m5715d(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(AbstractC11370i30.f46818a), new C8604zz(AbstractC11370i30.f46835r)));
                        float f = AbstractC12840r30.f55917b;
                        float f2 = AbstractC12840r30.f55916a;
                        InterfaceC11202h11 m2900y = AbstractC9028Gz0.m2900y(m6960o, m5715d, TJ1.m6992b(f, f2, f2, f), 4);
                        float f3 = 14;
                        InterfaceC11202h11 m2913L = H02.m2913L(m2900y, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11);
                        W81 w81 = AbstractC0785Lh.f8813c;
                        C0117Bn c0117Bn = C14046yV0.f61203n;
                        C1734aA m8779a = AbstractC1655Yz.m8779a(w81, c0117Bn, c6548fC3, 0);
                        int hashCode2 = Long.hashCode(c6548fC3.f44763T);
                        InterfaceC13119sn1 m29361l2 = c6548fC3.m29361l();
                        InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC3, m2913L);
                        c6548fC3.m29344c0();
                        if (c6548fC3.f44762S) {
                            c6548fC3.m29359k(c1081qc);
                        } else {
                            c6548fC3.m29364m0();
                        }
                        C90.m1074Z(c6548fC3, m8779a, c0039Ab);
                        C90.m1074Z(c6548fC3, m29361l2, c0039Ab2);
                        AbstractC8323vk.m35207r(hashCode2, c6548fC3, c0039Ab3, c6548fC3, c6734i3);
                        C90.m1074Z(c6548fC3, m34941E2, c0039Ab4);
                        AbstractC13019s81.m34088c(str17, num2, str3, interfaceC13254te0, c6548fC3, 0);
                        C10713e11 c10713e112 = C10713e11.f43760a;
                        InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e112, 1.0f);
                        C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8811a, C14046yV0.f61200k, c6548fC3, 0);
                        int hashCode3 = Long.hashCode(c6548fC3.f44763T);
                        InterfaceC13119sn1 m29361l3 = c6548fC3.m29361l();
                        InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC3, m9425d);
                        c6548fC3.m29344c0();
                        if (c6548fC3.f44762S) {
                            c6548fC3.m29359k(c1081qc);
                        } else {
                            c6548fC3.m29364m0();
                        }
                        C90.m1074Z(c6548fC3, m30281a, c0039Ab);
                        C90.m1074Z(c6548fC3, m29361l3, c0039Ab2);
                        AbstractC8323vk.m35207r(hashCode3, c6548fC3, c0039Ab3, c6548fC3, c6734i3);
                        C90.m1074Z(c6548fC3, m34941E3, c0039Ab4);
                        V31 v319 = v314;
                        EnumC13006s40 enumC13006s40 = (EnumC13006s40) v319.getValue();
                        Object m29325L11 = c6548fC3.m29325L();
                        Z81 z812 = C1472WB.f16785a;
                        if (m29325L11 == z812) {
                            m29325L11 = new C1761ab(v319, 10);
                            c6548fC3.m29358j0(m29325L11);
                        }
                        InterfaceC13254te0 interfaceC13254te07 = (InterfaceC13254te0) m29325L11;
                        InterfaceC13254te0 interfaceC13254te08 = interfaceC13254te04;
                        boolean m29349f = c6548fC3.m29349f(interfaceC13254te08);
                        Object m29325L12 = c6548fC3.m29325L();
                        if (m29349f || m29325L12 == z812) {
                            c10713e11 = c10713e112;
                            m29325L12 = new C1401V9(26, interfaceC13254te08, v319);
                            c6548fC3.m29358j0(m29325L12);
                        } else {
                            c10713e11 = c10713e112;
                        }
                        InterfaceC13254te0 interfaceC13254te09 = (InterfaceC13254te0) m29325L12;
                        Object m29325L13 = c6548fC3.m29325L();
                        if (m29325L13 == z812) {
                            m29325L13 = new C1761ab(v319, 11);
                            c6548fC3.m29358j0(m29325L13);
                        }
                        InterfaceC13254te0 interfaceC13254te010 = (InterfaceC13254te0) m29325L13;
                        Object m29325L14 = c6548fC3.m29325L();
                        V31 v3110 = v313;
                        V31 v3111 = v312;
                        V31 v3112 = v31;
                        if (m29325L14 == z812) {
                            interfaceC13254te06 = interfaceC13254te010;
                            m29325L14 = new C9965Yh1(v3110, v3111, v3112, 2);
                            c6548fC3.m29358j0(m29325L14);
                        } else {
                            interfaceC13254te06 = interfaceC13254te010;
                        }
                        C10713e11 c10713e113 = c10713e11;
                        AbstractC13019s81.m34086b(str2, enumC13006s40, interfaceC13254te07, interfaceC13254te09, interfaceC13254te06, (InterfaceC13254te0) m29325L14, c6548fC3, 221568);
                        C6548fC c6548fC4 = c6548fC3;
                        AbstractC9028Gz0.m2892q(c6548fC4, AbstractC1783b.m9433l(c10713e113, 12));
                        InterfaceC11202h11 m34957V = AbstractC13426uh0.m34957V(AbstractC1783b.m9424c(AbstractC1783b.m9425d(c10713e113, 1.0f), 1.0f), AbstractC13426uh0.m34950N(c6548fC4), 14);
                        C1734aA m8779a2 = AbstractC1655Yz.m8779a(AbstractC0785Lh.m4472g(f3), c0117Bn, c6548fC4, 6);
                        int hashCode4 = Long.hashCode(c6548fC4.f44763T);
                        InterfaceC13119sn1 m29361l4 = c6548fC4.m29361l();
                        InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(c6548fC4, m34957V);
                        c6548fC4.m29344c0();
                        if (c6548fC4.f44762S) {
                            c6548fC4.m29359k(c1081qc);
                        } else {
                            c6548fC4.m29364m0();
                        }
                        C90.m1074Z(c6548fC4, m8779a2, c0039Ab);
                        C90.m1074Z(c6548fC4, m29361l4, c0039Ab2);
                        AbstractC8323vk.m35207r(hashCode4, c6548fC4, c0039Ab3, c6548fC4, c6734i3);
                        C90.m1074Z(c6548fC4, m34941E4, c0039Ab4);
                        int ordinal = ((EnumC13006s40) v319.getValue()).ordinal();
                        String str20 = str;
                        C11197gz2 c11197gz22 = c11197gz2;
                        String str21 = str8;
                        if (ordinal == 0) {
                            v317 = v3111;
                            v318 = v3110;
                            c6548fC4.m29337Y(1696397036);
                            c6548fC4.m29337Y(1163103987);
                            String m7515l0 = AbstractC13814x12.m35599K0(str20) ? Uv2.m7515l0(c6548fC4, 2131952169) : str20;
                            c6548fC4.m29367p(false);
                            V31 v3113 = m31687n2;
                            R81.m6226b(m7515l0, str4, interfaceC13254te03, str21, str5, m10859k, i3, i4, str16, ((C9911Xh1) v3113.getValue()).f17894e.f59299e, str12, str10, str14, ((C9911Xh1) v3113.getValue()).f17900k, c6548fC4, 0);
                            c6548fC4 = c6548fC4;
                            c6548fC4.m29367p(false);
                        } else if (ordinal == 1) {
                            v317 = v3111;
                            v318 = v3110;
                            c6548fC4.m29337Y(1697560373);
                            AbstractC9028Gz0.m2881g(AbstractC1783b.m9424c(c10713e113, 1.0f), c11637jj1, c6548fC4, 6);
                            c6548fC4.m29367p(false);
                        } else {
                            if (ordinal != 2) {
                                c6548fC4.m29337Y(1163100051);
                                c6548fC4.m29367p(false);
                                throw new NoWhenBranchMatchedException();
                            }
                            c6548fC4.m29337Y(1697934605);
                            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
                            }
                            InterfaceC11202h11 m2913L2 = H02.m2913L(AbstractC1783b.m9424c(new C10762eK0(1.0f, true), 1.0f), 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                            InterfaceC10548d02 interfaceC10548d02 = m31687n;
                            C9913Xi1 c9913Xi1 = (C9913Xi1) interfaceC10548d02.getValue();
                            boolean m29353h = c6548fC4.m29353h(c11197gz22);
                            InterfaceC13254te0 interfaceC13254te011 = interfaceC13254te05;
                            boolean m29349f2 = m29353h | c6548fC4.m29349f(interfaceC13254te011);
                            Object m29325L15 = c6548fC4.m29325L();
                            if (m29349f2 || m29325L15 == z812) {
                                m29325L15 = new C1201S(23, c11197gz22, interfaceC13254te011);
                                c6548fC4.m29358j0(m29325L15);
                            }
                            Function1 function12 = (Function1) m29325L15;
                            Object m29325L16 = c6548fC4.m29325L();
                            if (m29325L16 == z812) {
                                v317 = v3111;
                                v318 = v3110;
                                m29325L16 = new C9965Yh1(v318, v317, v3112, 3);
                                c6548fC4.m29358j0(m29325L16);
                            } else {
                                v317 = v3111;
                                v318 = v3110;
                            }
                            AbstractC12843r40.m33750b(m2913L2, c9913Xi1, function12, (InterfaceC13254te0) m29325L16, str21, ((C9913Xi1) interfaceC10548d02.getValue()).f17929l, c6548fC4, 3072);
                            c6548fC4 = c6548fC4;
                            c6548fC4.m29367p(false);
                        }
                        c6548fC4.m29367p(true);
                        c6548fC4.m29367p(true);
                        c6548fC4.m29367p(true);
                        c6548fC4.m29367p(true);
                        EnumC10884f40 enumC10884f404 = EnumC10884f40.this;
                        int i5 = enumC10884f404 == null ? -1 : AbstractC11145gi1.f45775a[enumC10884f404.ordinal()];
                        String str22 = "";
                        if (i5 == -1) {
                            c6548fC4.m29337Y(2055580895);
                            c6548fC4.m29367p(false);
                            str18 = "";
                        } else if (i5 == 1) {
                            c6548fC4.m29337Y(-72243826);
                            str18 = Uv2.m7515l0(c6548fC4, 2131952191);
                            c6548fC4.m29367p(false);
                        } else {
                            if (i5 != 2) {
                                c6548fC4.m29337Y(-72246600);
                                c6548fC4.m29367p(false);
                                throw new NoWhenBranchMatchedException();
                            }
                            c6548fC4.m29337Y(-72240278);
                            str18 = Uv2.m7515l0(c6548fC4, 2131952175);
                            c6548fC4.m29367p(false);
                        }
                        int i6 = enumC10884f404 == null ? -1 : AbstractC11145gi1.f45775a[enumC10884f404.ordinal()];
                        if (i6 == -1) {
                            c6548fC4.m29337Y(2055947935);
                            c6548fC4.m29367p(false);
                            str19 = "";
                        } else if (i6 == 1) {
                            c6548fC4.m29337Y(-72233848);
                            c6548fC4.m29337Y(-72232020);
                            if (AbstractC13814x12.m35599K0(str20)) {
                                str20 = Uv2.m7515l0(c6548fC4, 2131951684);
                            }
                            c6548fC4.m29367p(false);
                            str19 = ((Resources) c6548fC4.m29357j(AbstractC1010P8.f11358c)).getString(2131952190, Arrays.copyOf(new Object[]{str20}, 1));
                            c6548fC4.m29367p(false);
                        } else {
                            if (i6 != 2) {
                                c6548fC4.m29337Y(-72236620);
                                c6548fC4.m29367p(false);
                                throw new NoWhenBranchMatchedException();
                            }
                            c6548fC4.m29337Y(-72228500);
                            str19 = Uv2.m7515l0(c6548fC4, 2131952174);
                            c6548fC4.m29367p(false);
                        }
                        int i7 = enumC10884f404 == null ? -1 : AbstractC11145gi1.f45775a[enumC10884f404.ordinal()];
                        if (i7 == -1) {
                            c6548fC4.m29337Y(2056264383);
                            c6548fC4.m29367p(false);
                        } else if (i7 == 1) {
                            c6548fC4.m29337Y(-72222121);
                            str22 = Uv2.m7515l0(c6548fC4, 2131952188);
                            c6548fC4.m29367p(false);
                        } else {
                            if (i7 != 2) {
                                c6548fC4.m29337Y(-72224893);
                                c6548fC4.m29367p(false);
                                throw new NoWhenBranchMatchedException();
                            }
                            c6548fC4.m29337Y(-72218292);
                            str22 = Uv2.m7515l0(c6548fC4, 2131952173);
                            c6548fC4.m29367p(false);
                        }
                        if (!z4 || enumC10884f404 == null) {
                            c6548fC4.m29337Y(2058619207);
                            c6548fC4.m29367p(false);
                            c10721e40 = null;
                        } else {
                            c6548fC4.m29337Y(2056437644);
                            float floatValue = ((Number) m8641a.getValue()).floatValue();
                            String m7515l02 = Uv2.m7515l0(c6548fC4, 2131952187);
                            String m7515l03 = Uv2.m7515l0(c6548fC4, 2131952189);
                            boolean booleanValue = ((Boolean) v317.getValue()).booleanValue();
                            EnumC10884f40 enumC10884f405 = EnumC10884f40.f44632b;
                            long m36001E = AbstractC14007yB2.m36001E(enumC10884f404 == enumC10884f405 ? 24 : 20);
                            int i8 = enumC10884f404 == enumC10884f405 ? 5 : 3;
                            String str23 = (String) v318.getValue();
                            Object m29325L17 = c6548fC4.m29325L();
                            if (m29325L17 == z812) {
                                m29325L17 = new C9965Yh1(v317, v3112, v318, 4);
                                c6548fC4.m29358j0(m29325L17);
                            }
                            InterfaceC13254te0 interfaceC13254te012 = (InterfaceC13254te0) m29325L17;
                            Object m29325L18 = c6548fC4.m29325L();
                            if (m29325L18 == z812) {
                                m29325L18 = new C9965Yh1(v317, v3112, v318, 0);
                                c6548fC4.m29358j0(m29325L18);
                            }
                            InterfaceC13254te0 interfaceC13254te013 = (InterfaceC13254te0) m29325L18;
                            Function2 function22 = function2;
                            boolean m29349f3 = c6548fC4.m29349f(function22) | c6548fC4.m29353h(c11197gz22);
                            InterfaceC13254te0 interfaceC13254te014 = interfaceC13254te02;
                            boolean m29349f4 = m29349f3 | c6548fC4.m29349f(interfaceC13254te014);
                            Object m29325L19 = c6548fC4.m29325L();
                            if (m29349f4 || m29325L19 == z812) {
                                m29325L19 = new C10019Zh1(function22, c11197gz22, interfaceC13254te014, v3112, v317, v318, 0);
                                c6548fC4.m29358j0(m29325L19);
                            }
                            c10721e40 = new C10721e40(floatValue, str18, str19, str22, m7515l02, m7515l03, booleanValue, m36001E, i8, str23, interfaceC13254te012, interfaceC13254te013, (InterfaceC13254te0) m29325L19);
                            c6548fC4.m29367p(false);
                        }
                        C10721e40 c10721e402 = c10721e40;
                        Function1 function13 = function1;
                        boolean m29349f5 = c6548fC4.m29349f(function13) | c6548fC4.m29349f(c10721e402);
                        Object m29325L20 = c6548fC4.m29325L();
                        if (m29349f5 || m29325L20 == z812) {
                            m29325L20 = new C1401V9(25, function13, c10721e402);
                            c6548fC4.m29358j0(m29325L20);
                        }
                        AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L20, c6548fC4);
                    } else {
                        c6548fC3.m29330R();
                    }
                    return Ti2.f14964a;
                }
            };
            c6548fC = c6548fC2;
            AbstractC12602pe0.m33355c(m9439r, null, FB1.m2174x0(-648119329, interfaceC9040He0, c6548fC), c6548fC, 3078, 6);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(c11197gz2, str, str2, interfaceC13254te0, interfaceC13254te02, interfaceC13254te03, function2, interfaceC13254te04, function1, interfaceC13254te05, i) { // from class: ci1

                /* renamed from: b */
                public final /* synthetic */ C11197gz2 f22721b;

                /* renamed from: c */
                public final /* synthetic */ String f22722c;

                /* renamed from: d */
                public final /* synthetic */ String f22723d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC13254te0 f22724e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC13254te0 f22725f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC13254te0 f22726g;

                /* renamed from: h */
                public final /* synthetic */ Function2 f22727h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC13254te0 f22728i;

                /* renamed from: j */
                public final /* synthetic */ Function1 f22729j;

                /* renamed from: k */
                public final /* synthetic */ InterfaceC13254te0 f22730k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(100663297);
                    AbstractC13019s81.m34090d(C11637jj1.this, this.f22721b, this.f22722c, this.f22723d, this.f22724e, this.f22725f, this.f22726g, this.f22727h, this.f22728i, this.f22729j, this.f22730k, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C10651dg2 m34091d0(p000.C10651dg2 r5, p000.InterfaceC1368Ud r6) {
        /*
            java.lang.String r0 = "<this>"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            Ud r0 = p000.AbstractC1630Yd.m8644a(r5)
            if (r0 != r6) goto Lc
            return r5
        Lc:
            y80 r0 = p000.AbstractC1630Yd.f18702b
            qF0[] r1 = p000.AbstractC1630Yd.f18701a
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r0 = r0.getValue(r5, r1)
            Xd r0 = (p000.C1565Xd) r0
            if (r0 == 0) goto L5f
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L22
            goto L50
        L22:
            ai r1 = r5.f44338a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r1.next()
            r4 = r3
            Xd r4 = (p000.C1565Xd) r4
            boolean r4 = p000.AbstractC10379bz0.m10859k(r4, r0)
            if (r4 != 0) goto L2d
            r2.add(r3)
            goto L2d
        L44:
            int r0 = r2.size()
            ai r1 = r5.f44338a
            int r1 = r1.mo9311a()
            if (r0 != r1) goto L52
        L50:
            r0 = r5
            goto L5b
        L52:
            hJ1 r0 = p000.C10651dg2.f43522b
            r0.getClass()
            dg2 r0 = p000.C11250hJ1.m30025c(r2)
        L5b:
            if (r0 != 0) goto L5e
            goto L5f
        L5e:
            r5 = r0
        L5f:
            java.util.Iterator r0 = r6.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L70
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L70
            goto L95
        L70:
            Xd r0 = new Xd
            r0.<init>(r6)
            hJ1 r6 = p000.C10651dg2.f43522b
            java.lang.Class<Xd> r1 = p000.C1565Xd.class
            JF1 r2 = p000.IF1.f6249a
            XD0 r1 = r2.mo3768b(r1)
            r6.getClass()
            java.lang.String r1 = r1.mo8167h()
            p000.AbstractC10379bz0.m10862n(r1)
            int r6 = r6.m30028h(r1)
            ai r1 = r5.f44338a
            java.lang.Object r6 = r1.get(r6)
            if (r6 == 0) goto L96
        L95:
            return r5
        L96:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto La6
            dg2 r5 = new dg2
            java.util.List r6 = p000.Uv2.m7483R(r0)
            r5.<init>(r6)
            return r5
        La6:
            java.util.List r5 = p000.AbstractC8207tz.m34825u1(r5)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.ArrayList r5 = p000.AbstractC8207tz.m34811g1(r5, r0)
            dg2 r5 = p000.C11250hJ1.m30025c(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13019s81.m34091d0(dg2, Ud):dg2");
    }

    /* renamed from: e */
    public static final void m34092e(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    /* renamed from: e0 */
    public static void m34093e0(MB1 mb1, Object obj, ReadableArray readableArray) {
        mb1.scrollTo(obj, new NB1(Math.round(AbstractC13263th0.m34703X((float) readableArray.getDouble(0))), Math.round(AbstractC13263th0.m34703X((float) readableArray.getDouble(1))), readableArray.getBoolean(2)));
    }

    /* renamed from: f */
    public static final void m34094f(InterfaceC10978fh0 interfaceC10978fh0, int i, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i2, int i3) {
        int i4;
        int i5;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1618370649);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (c6548fC.m29349f(interfaceC10978fh0) ? 4 : 2) | i2;
        }
        int i7 = i4 | 48;
        int i8 = i3 & 4;
        if (i8 != 0) {
            i5 = i4 | 432;
        } else {
            i5 = (c6548fC.m29345d(i) ? 256 : 128) | i7;
        }
        if ((i5 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            if (i6 != 0) {
                interfaceC10978fh0 = C10652dh0.f43526a;
            }
            if (i8 != 0) {
                i = 0;
            }
            C10926fK1 c10926fK1 = C10926fK1.f44896b;
            c6548fC.m29338Z(578571862);
            c6548fC.m29338Z(-548224868);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c10926fK1);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC10978fh0, C12312nr0.f53563M);
            C90.m1074Z(c6548fC, new C7655m7(i), C11089gK1.f45526j);
            C90.m1074Z(c6548fC, new C7514k7(0), C11089gK1.f45527k);
            c8352wB.invoke(C11904lK1.f51477a, c6548fC, 54);
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        InterfaceC10978fh0 interfaceC10978fh02 = interfaceC10978fh0;
        int i9 = i;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11252hK1(interfaceC10978fh02, i9, c8352wB, i2, i3);
        }
    }

    /* renamed from: f0 */
    public static Set m34095f0(Object obj) {
        Set singleton = Collections.singleton(obj);
        AbstractC10379bz0.m10864p(singleton, "singleton(...)");
        return singleton;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0066  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34096g(final boolean r21, final p000.InterfaceC13254te0 r22, final boolean r23, java.lang.String r24, java.lang.Integer r25, p000.InterfaceC1537XB r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13019s81.m34096g(boolean, te0, boolean, java.lang.String, java.lang.Integer, XB, int, int):void");
    }

    /* renamed from: g0 */
    public static final AbstractC13206tI0 m34097g0(Eg2 eg2) {
        AbstractC10379bz0.m10865q(eg2, "<this>");
        InterfaceC7602lM mo521f = eg2.mo521f();
        AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
        if (mo521f instanceof InterfaceC0063Ax) {
            List parameters = ((InterfaceC0063Ax) mo521f).mo2811o().getParameters();
            AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
            List list = parameters;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC11466ig2 mo2811o = ((Eg2) it.next()).mo2811o();
                AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
                arrayList.add(mo2811o);
            }
            List upperBounds = eg2.getUpperBounds();
            AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
            return m34106l(arrayList, upperBounds, AbstractC0557IR.m3544e(eg2));
        }
        if (!(mo521f instanceof InterfaceC9850We0)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC9850We0) mo521f).getTypeParameters();
        AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
        List list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC11466ig2 mo2811o2 = ((Eg2) it2.next()).mo2811o();
            AbstractC10379bz0.m10864p(mo2811o2, "getTypeConstructor(...)");
            arrayList2.add(mo2811o2);
        }
        List upperBounds2 = eg2.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds2, "getUpperBounds(...)");
        return m34106l(arrayList2, upperBounds2, AbstractC0557IR.m3544e(eg2));
    }

    /* renamed from: h */
    public static synchronized boolean m34098h(NetworkInterface networkInterface) {
        byte[] hardwareAddress;
        synchronized (AbstractC13019s81.class) {
            if (networkInterface != null) {
                try {
                    if (networkInterface.isUp() && !networkInterface.isLoopback() && !networkInterface.isVirtual() && (hardwareAddress = networkInterface.getHardwareAddress()) != null) {
                        if (hardwareAddress.length == 6) {
                            return true;
                        }
                    }
                } catch (SocketException unused) {
                    return false;
                }
            }
            return false;
        }
    }

    /* renamed from: h0 */
    public static final C9576Rc0 m34099h0(C9576Rc0 c9576Rc0, C9576Rc0 c9576Rc02) {
        AbstractC10379bz0.m10865q(c9576Rc0, "<this>");
        C9630Sc0 c9630Sc0 = c9576Rc0.f13237a;
        AbstractC10379bz0.m10865q(c9576Rc02, "prefix");
        C9630Sc0 c9630Sc02 = c9576Rc02.f13237a;
        if (!c9576Rc0.equals(c9576Rc02) && !c9630Sc02.m6760c()) {
            String str = c9630Sc0.f14001a;
            String str2 = c9630Sc02.f14001a;
            if (!E12.m1735v0(str, str2, false) || str.charAt(str2.length()) != '.') {
                return c9576Rc0;
            }
        }
        if (c9630Sc02.m6760c()) {
            return c9576Rc0;
        }
        if (c9576Rc0.equals(c9576Rc02)) {
            return C9576Rc0.f13236c;
        }
        String substring = c9630Sc0.f14001a.substring(c9630Sc02.f14001a.length() + 1);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return new C9576Rc0(substring);
    }

    /* renamed from: i */
    public static final C7485jg m34100i(Context context, int i, String str) {
        Bitmap createBitmap;
        int[] iArr;
        Bitmap createBitmap2;
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, i);
            AbstractC10379bz0.m10862n(applicationInfo);
            String obj = applicationInfo.loadLabel(packageManager).toString();
            Drawable loadIcon = applicationInfo.loadIcon(packageManager);
            String str2 = "";
            if (loadIcon != null) {
                boolean z = true;
                if (!(loadIcon instanceof BitmapDrawable) || (createBitmap = ((BitmapDrawable) loadIcon).getBitmap()) == null) {
                    createBitmap = (loadIcon.getIntrinsicWidth() <= 0 || loadIcon.getIntrinsicHeight() <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(loadIcon.getIntrinsicWidth(), loadIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    AbstractC10379bz0.m10862n(createBitmap);
                    Canvas canvas = new Canvas(createBitmap);
                    loadIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    loadIcon.draw(canvas);
                }
                Bitmap bitmap = createBitmap;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int[] iArr2 = new int[width * height];
                bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
                int i2 = -1;
                int i3 = height;
                int i4 = -1;
                int i5 = width;
                for (int i6 = 0; i6 < height; i6++) {
                    int i7 = 0;
                    while (i7 < width) {
                        boolean z2 = z;
                        if (((iArr2[(i6 * width) + i7] >>> 24) & 255) > 0) {
                            if (i7 < i5) {
                                i5 = i7;
                            }
                            if (i7 > i2) {
                                i2 = i7;
                            }
                            if (i6 < i3) {
                                i3 = i6;
                            }
                            if (i6 > i4) {
                                i4 = i6;
                            }
                        }
                        i7++;
                        z = z2;
                    }
                }
                boolean z3 = z;
                if (i2 < i5 || i4 < i3) {
                    iArr = null;
                } else {
                    iArr = new int[4];
                    iArr[0] = i5;
                    iArr[z3 ? 1 : 0] = i3;
                    iArr[2] = i2;
                    iArr[3] = i4;
                }
                if (iArr == null) {
                    createBitmap2 = null;
                } else {
                    int i8 = iArr[0];
                    int i9 = iArr[z3 ? 1 : 0];
                    createBitmap2 = Bitmap.createBitmap(bitmap, i8, i9, (iArr[2] - i8) + 1, (iArr[3] - i9) + 1);
                }
                if (createBitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createBitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byte[] encode = Base64.encode(byteArrayOutputStream.toByteArray(), 0);
                    AbstractC10379bz0.m10864p(encode, "encode(...)");
                    str2 = "data:image/png;base64,".concat(new String(encode, AbstractC6595fw.f45310a));
                }
            }
            String str3 = applicationInfo.packageName;
            AbstractC10379bz0.m10864p(str3, "packageName");
            return new C7485jg(obj, str2, str3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: i0 */
    public static final void m34101i0(OB0 ob0, String str) {
        AbstractC10379bz0.m10865q(ob0, "element");
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        m4597n.append(IF1.f6249a.mo3768b(ob0.getClass()).mo8168i());
        m4597n.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new JsonEncodingException(m4597n.toString());
    }

    /* renamed from: j */
    public static final Bitmap m34102j(InterfaceC9928Xq0 interfaceC9928Xq0) {
        if (interfaceC9928Xq0 instanceof C0402G9) {
            return ((C0402G9) interfaceC9928Xq0).f4794a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    /* renamed from: j0 */
    public static final Bitmap.Config m34103j0(int i) {
        return i == 0 ? Bitmap.Config.ARGB_8888 : i == 1 ? Bitmap.Config.ALPHA_8 : i == 2 ? Bitmap.Config.RGB_565 : i == 3 ? Bitmap.Config.RGBA_F16 : i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: k */
    public static C10126aS1 m34104k(C10126aS1 c10126aS1) {
        GV0 gv0 = c10126aS1.f20063a;
        gv0.m2639b();
        return gv0.f5037i > 0 ? c10126aS1 : C10126aS1.f20062b;
    }

    /* renamed from: k0 */
    public static final C10651dg2 m34105k0(InterfaceC1368Ud interfaceC1368Ud) {
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "<this>");
        if (interfaceC1368Ud.isEmpty()) {
            C10651dg2.f43522b.getClass();
            return C10651dg2.f43523c;
        }
        C11250hJ1 c11250hJ1 = C10651dg2.f43522b;
        List m7483R = Uv2.m7483R(new C1565Xd(interfaceC1368Ud));
        c11250hJ1.getClass();
        return C11250hJ1.m30025c(m7483R);
    }

    /* renamed from: l */
    public static final AbstractC13206tI0 m34106l(ArrayList arrayList, List list, AbstractC11247hI0 abstractC11247hI0) {
        AbstractC13206tI0 m6080i = new Qg2(new JZ1(arrayList, 0)).m6080i((AbstractC13206tI0) AbstractC8207tz.m34795Q0(list), Rl2.f13335e);
        return m6080i == null ? abstractC11247hI0.m30017n() : m6080i;
    }

    /* renamed from: l0 */
    public static final Class m34107l0(InterfaceC7602lM interfaceC7602lM) {
        if (!(interfaceC7602lM instanceof InterfaceC6464dx) || !AbstractC13960xw0.m35929b(interfaceC7602lM)) {
            return null;
        }
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) interfaceC7602lM;
        Class m30382k = AbstractC11481il2.m30382k(interfaceC6464dx);
        if (m30382k != null) {
            return m30382k;
        }
        throw new C12554pI0("Class object for the class " + interfaceC6464dx.getName() + " cannot be found (classId=" + AbstractC0557IR.m3545f((InterfaceC8602zx) interfaceC7602lM) + ')');
    }

    /* renamed from: m */
    public static final String m34108m(String str) {
        AbstractC10379bz0.m10865q(str, "raw");
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            sb.append(Character.toLowerCase(str.charAt(i)));
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: m0 */
    public static final Class m34109m0(AbstractC13206tI0 abstractC13206tI0) {
        KU1 m35936i;
        Class m34107l0 = m34107l0(abstractC13206tI0.mo362r0().mo1043c());
        if (m34107l0 == null) {
            return null;
        }
        if (Ug2.m7392e(abstractC13206tI0) && ((m35936i = AbstractC13960xw0.m35936i(abstractC13206tI0)) == null || Ug2.m7392e(m35936i) || AbstractC11247hI0.m29998G(m35936i))) {
            return null;
        }
        return m34107l0;
    }

    /* renamed from: n */
    public static final String m34110n(AbstractC13190tB0 abstractC13190tB0, AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        for (Annotation annotation : aq1.getAnnotations()) {
            if (annotation instanceof DB0) {
                return ((DB0) annotation).discriminator();
            }
        }
        return abstractC13190tB0.f57601a.f3197g;
    }

    /* renamed from: n0 */
    public static String m34111n0(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: o */
    public static final InterfaceC11202h11 m34112o(InterfaceC11202h11 interfaceC11202h11, InterfaceC13004s31 interfaceC13004s31, InterfaceC9072Hu0 interfaceC9072Hu0, boolean z, C12720qJ1 c12720qJ1, InterfaceC13254te0 interfaceC13254te0) {
        InterfaceC11202h11 then;
        if (interfaceC9072Hu0 instanceof InterfaceC9396Nu0) {
            then = new C0735Kx(interfaceC13004s31, (InterfaceC9396Nu0) interfaceC9072Hu0, false, z, null, c12720qJ1, interfaceC13254te0);
        } else if (interfaceC9072Hu0 == null) {
            then = new C0735Kx(interfaceC13004s31, null, false, z, null, c12720qJ1, interfaceC13254te0);
        } else {
            C10713e11 c10713e11 = C10713e11.f43760a;
            then = interfaceC13004s31 != null ? AbstractC9180Ju0.m3926a(c10713e11, interfaceC13004s31, interfaceC9072Hu0).then(new C0735Kx(interfaceC13004s31, null, false, z, null, c12720qJ1, interfaceC13254te0)) : AbstractC13426uh0.m34970m(c10713e11, new C0802Lx(interfaceC9072Hu0, z, c12720qJ1, interfaceC13254te0));
        }
        return interfaceC11202h11.then(then);
    }

    /* renamed from: o0 */
    public static String m34113o0(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: p */
    public static /* synthetic */ InterfaceC11202h11 m34114p(InterfaceC11202h11 interfaceC11202h11, InterfaceC13004s31 interfaceC13004s31, InterfaceC9072Hu0 interfaceC9072Hu0, boolean z, C12720qJ1 c12720qJ1, InterfaceC13254te0 interfaceC13254te0, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            c12720qJ1 = null;
        }
        return m34112o(interfaceC11202h11, interfaceC13004s31, interfaceC9072Hu0, z2, c12720qJ1, interfaceC13254te0);
    }

    /* renamed from: q */
    public static InterfaceC11202h11 m34115q(InterfaceC11202h11 interfaceC11202h11, InterfaceC13254te0 interfaceC13254te0, int i) {
        return interfaceC11202h11.then(new C1403VB(new C0503Ha((i & 1) != 0, interfaceC13254te0)));
    }

    /* renamed from: q0 */
    public static void m34116q0(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* renamed from: r */
    public static InterfaceC11202h11 m34117r(InterfaceC11202h11 interfaceC11202h11, boolean z, String str, C12720qJ1 c12720qJ1, InterfaceC13254te0 interfaceC13254te0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return interfaceC11202h11.then(new C0735Kx(null, null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : c12720qJ1, interfaceC13254te0));
    }

    /* renamed from: s */
    public static final Object m34118s(Object obj, InterfaceC7703mt interfaceC7703mt) {
        AbstractC13206tI0 m34063F;
        Class m34109m0;
        return (((interfaceC7703mt instanceof InterfaceC14276zt1) && AbstractC13960xw0.m35932e((Pl2) interfaceC7703mt)) || (m34063F = m34063F(interfaceC7703mt)) == null || (m34109m0 = m34109m0(m34063F)) == null) ? obj : m34064G(m34109m0, interfaceC7703mt).invoke(obj, null);
    }

    /* renamed from: t */
    public static InterfaceC11202h11 m34119t(InterfaceC11202h11 interfaceC11202h11, InterfaceC13004s31 interfaceC13004s31, InterfaceC13254te0 interfaceC13254te0) {
        return interfaceC11202h11.then(new C7941qA(interfaceC13254te0, interfaceC13004s31));
    }

    /* renamed from: u */
    public static final void m34120u(InterfaceC6464dx interfaceC6464dx, LinkedHashSet linkedHashSet, InterfaceC10139aZ0 interfaceC10139aZ0, boolean z) {
        for (InterfaceC7602lM interfaceC7602lM : AbstractC12937rh0.m33930x(interfaceC10139aZ0, C8501yR.f61132o, 2)) {
            if (interfaceC7602lM instanceof InterfaceC6464dx) {
                InterfaceC6464dx interfaceC6464dx2 = (InterfaceC6464dx) interfaceC7602lM;
                if (interfaceC6464dx2.mo907Z()) {
                    C12352o41 name = interfaceC6464dx2.getName();
                    AbstractC10379bz0.m10864p(name, "getName(...)");
                    InterfaceC8602zx mo388e = interfaceC10139aZ0.mo388e(name, T81.f14494d);
                    interfaceC6464dx2 = mo388e instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo388e : mo388e instanceof InterfaceC10161ag2 ? ((C7609lS) ((InterfaceC10161ag2) mo388e)).m32214H0() : null;
                }
                if (interfaceC6464dx2 != null) {
                    int i = AbstractC0420GR.f4973a;
                    Iterator it = interfaceC6464dx2.mo2811o().mo1042b().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC0420GR.m2613o((AbstractC13206tI0) it.next(), interfaceC6464dx.mo191a())) {
                                linkedHashSet.add(interfaceC6464dx2);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z) {
                        InterfaceC10139aZ0 mo4949M = interfaceC6464dx2.mo4949M();
                        AbstractC10379bz0.m10864p(mo4949M, "getUnsubstitutedInnerClassesScope(...)");
                        m34120u(interfaceC6464dx, linkedHashSet, mo4949M, z);
                    }
                }
            }
        }
    }

    /* renamed from: v */
    public static final InterfaceC0059At m34121v(InterfaceC7703mt interfaceC7703mt, InterfaceC0059At interfaceC0059At, boolean z) {
        AbstractC13206tI0 m34063F;
        AbstractC10379bz0.m10865q(interfaceC7703mt, "descriptor");
        if (!AbstractC13960xw0.m35928a(interfaceC7703mt)) {
            List mo912f0 = interfaceC7703mt.mo912f0();
            AbstractC10379bz0.m10864p(mo912f0, "getContextReceiverParameters(...)");
            List list = mo912f0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC13960xw0.m35934g(((C11251hK0) it.next()).getType())) {
                        break;
                    }
                }
            }
            List mo1413z = interfaceC7703mt.mo1413z();
            AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
            List list2 = mo1413z;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC13206tI0 type = ((Ml2) it2.next()).getType();
                    AbstractC10379bz0.m10864p(type, "getType(...)");
                    if (AbstractC13960xw0.m35934g(type)) {
                        break;
                    }
                }
            }
            AbstractC13206tI0 returnType = interfaceC7703mt.getReturnType();
            if ((returnType == null || !AbstractC13960xw0.m35930c(returnType)) && ((m34063F = m34063F(interfaceC7703mt)) == null || !AbstractC13960xw0.m35934g(m34063F))) {
                return interfaceC0059At;
            }
        }
        return new C14253zl2(interfaceC7703mt, interfaceC0059At, z);
    }

    /* renamed from: w */
    public static void m34122w(Object obj, String str, String str2) {
        String concat = "TRuntime.".concat(str);
        if (Log.isLoggable(concat, 3)) {
            Log.d(concat, String.format(str2, obj));
        }
    }

    /* renamed from: x */
    public static void m34123x(String str, String str2, Exception exc) {
        String concat = "TRuntime.".concat(str);
        if (Log.isLoggable(concat, 6)) {
            AbstractC6925S.m30752i(concat, str2, exc);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:92)
        	at jadx.core.dex.visitors.regions.TernaryMod.replaceWithTernary(TernaryMod.java:340)
        	at jadx.core.dex.visitors.regions.TernaryMod.processOneBranchTernary(TernaryMod.java:272)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:77)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:57)
        */
    /* renamed from: y */
    public static boolean m34124y(java.lang.String r6, java.lang.String r7) {
        /*
            int r0 = r6.length()
            if (r6 != r7) goto L7
            goto L31
        L7:
            int r1 = r7.length()
            r2 = 0
            if (r0 == r1) goto Lf
            goto L30
        Lf:
            r1 = r2
        L10:
            if (r1 >= r0) goto L31
            char r3 = r6.charAt(r1)
            char r4 = r7.charAt(r1)
            if (r3 != r4) goto L1d
            goto L2d
        L1d:
            r3 = r3 | 32
            int r3 = r3 + (-97)
            char r3 = (char) r3
            r5 = 26
            if (r3 >= r5) goto L30
            r4 = r4 | 32
            int r4 = r4 + (-97)
            char r4 = (char) r4
            if (r3 != r4) goto L30
        L2d:
            int r1 = r1 + 1
            goto L10
        L30:
            return r2
        L31:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13019s81.m34124y(java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: z */
    public static String[] m34125z(InterfaceC8032rZ interfaceC8032rZ) {
        if (!(interfaceC8032rZ instanceof C8109sZ)) {
            return m34058A(interfaceC8032rZ);
        }
        C8109sZ c8109sZ = (C8109sZ) interfaceC8032rZ;
        int i = 0;
        while (true) {
            try {
                return m34058A(c8109sZ);
            } catch (ClosedByInterruptException e) {
                i++;
                if (i > 4) {
                    throw e;
                }
                Thread.interrupted();
                AbstractC6925S.m30752i("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e);
                File file = c8109sZ.f57053a;
                FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file), file);
                c8109sZ.f57054b = m31037g;
                c8109sZ.f57055c = m31037g.getChannel();
            }
        }
    }

    /* renamed from: p0 */
    public abstract void mo31384p0(int i, byte[] bArr, int i2);
}
