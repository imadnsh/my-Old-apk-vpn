.class public abstract Ls81;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Ljava/lang/String;

.field public static b:Ljava/lang/String;

.field public static c:Ljava/lang/String;

.field public static final d:[F

.field public static final e:[J

.field public static final f:LCU1;

.field public static final g:LvW1;

.field public static final h:LqW1;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    const/16 v0, 0xb

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Ls81;->d:[F

    const/16 v0, 0x27a

    new-array v0, v0, [J

    fill-array-data v0, :array_1

    sput-object v0, Ls81;->e:[J

    new-instance v0, LCU1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ls81;->f:LCU1;

    new-instance v0, LvW1;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LvW1;-><init>(I)V

    sput-object v0, Ls81;->g:LvW1;

    new-instance v0, LqW1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LqW1;-><init>(I)V

    sput-object v0, Ls81;->h:LqW1;

    return-void

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x41200000    # 10.0f
        0x42c80000    # 100.0f
        0x447a0000    # 1000.0f
        0x461c4000    # 10000.0f
        0x47c35000    # 100000.0f
        0x49742400    # 1000000.0f
        0x4b189680    # 1.0E7f
        0x4cbebc20    # 1.0E8f
        0x4e6e6b28    # 1.0E9f
        0x501502f9    # 1.0E10f
    .end array-data

    :array_1
    .array-data 8
        -0x5a312bc481c16e78L
        -0x30bd76b5a231ca16L    # -6.550158266089568E73
        -0x7e766a31855f1e4eL
        -0x5e1404bde6b6e5e1L
        -0x359905ed60649f5aL    # -2.6864559224900076E50
        -0x2ff4768b87dc730L
        -0x61df8ca1734e9c7eL
        -0x3a576fc9d022439eL    # -3.800990722250794E27
        -0x8ed4bbc442ad485L    # -3.76941858799243E265
        -0x65944f55aa9ac4d3L
        -0x3ef9632b15417608L    # -185242.6146212367
        -0xeb7bbf5da91d38aL    # -4.937883607715002E237
        -0x6932d579a89b2436L    # -7.620639539201856E-199
        -0x437f8ad812c1ed44L    # -2.854945530596021E-17
        -0x145f6d8e17726895L    # -2.7241011983289217E210
        -0x6cbba478cea7815dL    # -7.381731355307118E-216
        -0x47ea8d97025161b4L    # -1.575670429881335E-38
        -0x19e530fcc2e5ba21L    # -7.119544461293868E183
        -0x702f3e9df9cf9455L    # -1.686313075766601E-232
        -0x4c3b0e457843796aL    # -2.60672806274187E-59
        -0x1f49d1d6d65457c4L    # -7.613168929569913E157
        -0x738e232645f4b6dbL    # -9.979542399900255E-249
        -0x5071abefd771e491L    # -1.2789107850368006E-79
        -0x248e16ebcd4e5db6L    # -3.178227326774846E132
        -0x76d8ce536050fa92L
        -0x548f01e838653936L    # -1.9422270795218533E-99
        -0x29b2c262467e8783L    # -5.3650781851078024E107
        -0x7a0fb97d6c0f14b2L    # -4.483080235225603E-280
        -0x5893a7dcc712d9dfL    # -8.781268673097446E-119
        -0x2eb891d3f8d79056L    # -3.556049232167782E83
        -0x7d335b247b86ba36L
        -0x5c8031ed9a6868c4L
        -0x33a03e69010282f4L    # -7.973478503041314E59
        -0x884e03414323b1L
        -0x605530c208c9f64fL    # -3.905364818946705E-156
        -0x386a7cf28afc73e3L    # -7.14856293551725E36
        -0x6851c2f2dbb90dbL    # -1.489585025886844E277
        -0x6413319d7c953a89L    # -3.639639340082388E-174
        -0x3d17fe04dbba892bL    # -2.1117429993771866E14
        -0xc5dfd8612a92b76L
        -0x67babe73cba9bb2aL
        -0x41a96e10be9429f4L    # -2.102000359445382E-8
        -0x1213c994ee393471L    # -3.1869078008413564E221
        -0x6b4c5dfd14e3c0c7L    # -5.971817427900987E-209
        -0x461f757c5a1cb0f9L    # -6.524302235205794E-30
        -0x17a752db70a3dd37L    # -4.50337327422868E194
        -0x6ec893c926666a42L    # -9.88736207076966E-226
        -0x4a7ab8bb700004d3L    # -7.109016211801429E-51
        -0x1d1966ea4c000607L    # -2.6651236054614092E168
        -0x722fe0526f8003c5L    # -3.778238235234072E-242
        -0x4ebbd8670b6004b6L    # -2.2814286610875905E-71
        -0x226ace80ce3805e3L    # -6.46096684901811E142
        -0x7582c11080e303aeL    # -3.804239558595141E-258
        -0x52e37154a11bc49aL    # -2.1904760412826566E-91
        -0x279c4da9c962b5c0L    # -6.208693271541643E117
        -0x78c1b08a1dddb198L    # -8.754584013410448E-274
        -0x56f21caca5551dfeL    # -6.213958194180737E-111
        -0x2caea3d7ceaa657dL    # -2.26322692478697E93
        -0x7bed2666e12a7f6fL    # -4.835655541864833E-289
        -0x5ae8700099751f4aL
        -0x31a28c00bfd2671dL    # -3.17621748374014E69
        -0x7f05978077e38072L    # -6.017043099994236E-304
        -0x5ec6fd6095dc608eL
        -0x3678bcb8bb5378b2L    # -1.6600893249760215E46
        -0x416ebe6ea2856deL    # -7.63743541162291E288
        -0x628e53705259364bL    # -7.493054934953073E-167
        -0x3b31e84c66ef83deL    # -2.8421642198582847E23
        -0x9fe625f80ab64d5L
        -0x663efd7bb06b1f05L
        -0x3fcebcda9c85e6c7L    # -17.262289254483424
        -0xfc26c1143a76078L    # -4.5920165216047716E232
        -0x69d9838aca489c4bL
        -0x444fe46d7cdac35eL
        -0x1563dd88dc117435L    # -3.528403750458361E205
        -0x6d5e6a75898ae8a1L    # -6.226649117394811E-219
        -0x48b60512ebeda2caL    # -2.3299831281950386E-42
        -0x1ae38657a6e90b7cL    # -1.1538905236060717E179
        -0x70ce33f6c851a72eL
        -0x4d01c0f47a6610f9L    # -4.595288026606448E-63
        -0x2042313198ff9537L    # -1.5611630962172094E153
        -0x74295ebeff9fbd43L
        -0x5133b66ebf87ac93L    # -2.9122175920280315E-83
        -0x2580a40a6f6997b8L    # -8.491088593826183E127
        -0x7770668685a1fed3L
        -0x554c8028270a7e88L
        -0x2a9fa03230cd1e2aL    # -1.8337052424303303E103
        -0x7aa3c41f5e8032daL    # -7.594774796140313E-283
        -0x594cb52736203f91L
        -0x2f9fe27103a84f75L    # -1.4928345074346874E79
        -0x7dc3ed86a24931a9L    # -6.706874809979197E-298
        -0x5d34e8e84adb7e13L    # -4.443082135532568E-141
        -0x348223225d925d98L    # -4.576454174715494E55
        -0x1a2abeaf4f6f4feL    # -4.910262878644799E300
        -0x6105ab72d91a591fL
        -0x3947164f8f60ef66L    # -5.0529259786604655E32
        -0x798dbe373392b40L    # -9.780236623380783E271
        -0x64bf896e2803bb08L    # -2.031355049506479E-177
        -0x3def6bc9b204a9caL    # -1.780151590283419E10
        -0xd6b46bc1e85d43cL    # -8.843896163049239E243
        -0x68630c359313a4a6L    # -6.197064286397692E-195
        -0x427bcf42f7d88dcfL    # -2.2953809544963204E-12
        -0x131ac313b5ceb143L    # -3.660666099653765E216
        -0x6bf0b9ec51a12ecaL    # -4.644862437315872E-212
        -0x46ece86766097a7cL    # -9.192546566103593E-34
        -0x18a822813f8bd91bL    # -6.645729233600471E189
        -0x6f691590c7b767b1L    # -9.446644264022058E-229
        -0x4b435af4f9a5419dL    # -1.1682211591970879E-54
        -0x1e1431b2380e9205L    # -5.0038492662752215E163
        -0x72cc9f0f63091b43L
        -0x4f7fc6d33bcb6214L    # -4.48343977578093E-75
        -0x235fb8880abe3a99L    # -1.51453877532187E138
        -0x761bd35506b6e4a0L    # -5.125499558861115E-261
        -0x53a2c82a48649dc7L    # -5.4715884178203894E-95
        -0x288b7a34da7dc539L    # -1.9742012563753734E113
        -0x79572c61088e9b44L
        -0x57acf7794ab24215L
        -0x2d9835579d5ed29aL    # -9.465705083016167E88
        -0x7c7f2156c25b43a0L    # -8.45246477335815E-292
        -0x5b9ee9ac72f21488L
        -0x3286a4178fae99aaL    # -1.6691350219066035E65
        -0x7f94268eb9cd200aL
        -0x5f7930326840680dL
        -0x37577c3f02508210L    # -1.0677641907072921E42
        -0x52d5b4ec2e4a294L    # -4.331710331152658E283
        -0x633c591139cee59dL    # -4.06818788285037E-170
        -0x3c0b6f5588429f04L    # -2.370994733855957E19
        -0xb0e4b2aea5346c5L    # -2.077045607892647E255
        -0x66e8eefad2740c3bL    # -8.283314264288417E-188
        -0x40a32ab987110f4aL    # -0.0017598331648818583
        -0x10cbf567e8d5531cL    # -4.747712713437415E227
        -0x6a7f7960f18553f2L    # -4.117912832786408E-205
        -0x451f57b92de6a8eeL    # -4.305819050228102E-25
        -0x16672da779605329L    # -4.749938752794946E200
        -0x6e007c88abdc33faL
        -0x49809baad6d340f8L    # -3.4366762129514057E-46
        -0x1be0c2958c881136L    # -1.931644596287607E174
        -0x716c799d77d50ac2L
        -0x4dc79804d5ca4d73L    # -9.052753895722613E-67
        -0x21397e060b3ce0cfL    # -3.5974882891272656E148
        -0x74c3eec3c7060c82L    # -1.495425228523602E-254
        -0x51f4ea74b8c78fa2L    # -6.807483162830053E-87
        -0x26722511e6f9738aL    # -2.4669944049789722E123
        -0x7807572b305be837L
        -0x56092cf5fc72e244L
        -0x2b8b78337b8f9ad5L    # -7.016448940601987E98
        -0x7b372b202d39c0c5L
        -0x5a04f5e8388830f7L    # -9.98617744056254E-126
        -0x3086336246aa3d34L    # -7.293341616621693E74
        -0x7e53e01d6c2a6641L    # -1.31238101398912E-300
        -0x5de8d824c734ffd1L
        -0x35630e2df9023fc5L    # -2.7073661687389562E51
        -0x2bbd1b97742cfb6L
        -0x61b56313ea89c1d2L
        -0x3a22bbd8e52c3246L    # -3.6229827630892155E28
        -0x8ab6acf1e773ed8L    # -6.636821646308846E266
        -0x656b22c1730a8747L
        -0x3ec5eb71cfcd2919L    # -1709198.1882757486
        -0xe77664e43c0735fL    # -8.00955130465908E238
        -0x690a9ff0ea58481bL    # -4.46800511641263E-198
        -0x434d47ed24ee5a22L
        -0x142099e86e29f0aaL    # -4.1290485031517307E211
        -0x6c94603144da366bL    # -4.006670021634427E-215
        -0x47b9783d9610c405L    # -1.3242126221898307E-37
        -0x19a7d64cfb94f506L    # -1.0267062196943764E185
        -0x7008e5f01d3d1924L
        -0x4c0b1f6c248c5f6dL    # -2.0787117409453698E-58
        -0x1f0de7472daf7748L    # -9.938343395368911E158
        -0x7368b08c7c8daa8dL
        -0x5042dcaf9bb11531L    # -9.829695628889992E-79
        -0x245393db829d5a7dL    # -4.034867981169851E133
        -0x76b43c6931a2588eL    # -6.888365102720672E-264
        -0x54614b837e0aeeb1L    # -1.4038182494578117E-98
        -0x29799e645d8daa5eL    # -6.570423948865519E108
        -0x79ec02feba788a7bL
        -0x586703be6916ad19L    # -6.192522520045861E-118
        -0x2e80c4ae035c5860L    # -3.7920556530403015E84
        -0x7d107aecc219b73cL
        -0x5c5499a7f2a0250bL    # -7.362733384274391E-137
        -0x3369c011ef482e4dL    # -8.938482931829302E60
        -0x4430166b1a39e1L
        -0x602a9e0e02f0642dL
        -0x3835459183ac7d38L    # -7.105587204257841E37
        -0x64296f5e4979c85L    # -2.606727418585585E278
        -0x63e99e59aedec1d3L    # -2.262302158509049E-173
        -0x3ce405f01a967248L    # -1.968692637885294E15
        -0xc1d076c213c0edaL    # -1.697840085096286E250
        -0x679224a394c58949L
        -0x4176adcc79f6eb9bL    # -1.886568865729765E-7
        -0x11d4593f9874a681L    # -4.997623318009539E222
        -0x6b24b7c7bf48e811L    # -3.319410310016823E-208
        -0x45ede5b9af1b2215L    # -5.712184551053407E-29
        -0x17695f281ae1ea9aL    # -6.607375936263068E195
        -0x6ea1db7910cd32a0L
        -0x4a4a525755007f48L    # -5.794114199993178E-50
        -0x1cdce6ed2a409f1aL    # -3.60374608604958E169
        -0x720a10543a686371L
        -0x4e8c946949027c4dL    # -1.7586371893815533E-70
        -0x222fb9839b431b60L    # -7.938672702714974E143
        -0x755dd3f24109f11cL    # -1.891030221028348E-257
        -0x52b548eed14c6d63L    # -1.6393368995076519E-90
        -0x27629b2a859f88bcL    # -7.412338797459408E118
        -0x789da0fa9383b575L    # -4.244933697818544E-273
        -0x56c509393864a2d3L
        -0x2c764b87867dcb87L    # -2.6809310723421745E94
        -0x7bc9ef34b40e9f35L    # -2.264226892526611E-288
        -0x5abc6b01e1124702L    # -3.531254122593853E-129
        -0x316b85c25956d8c2L    # -3.5332633259813355E70
        -0x7ee3339977d64779L
        -0x5e9c007fd5cbd958L    # -7.81987434012338E-148
        -0x3643009fcb3ecfaeL    # -1.6554681233961724E47
        -0x3d3c0c7be0e8399L    # -1.376377093940513E290
        -0x6264587cd6c91240L    # -4.689707759854767E-166
        -0x3afd6e9c0c7b56cfL    # -2.8059064585098496E24
        -0x9bcca430f9a2c83L
        -0x6615fe69e9c05bd2L    # -7.650494300149225E-184
        -0x3f9b7e04643072c7L    # -164.0619639447921
        -0xf825d857d3c8f78L    # -7.361340761139362E233
        -0x69b17a736e45d9abL    # -3.11516668503665E-201
        -0x441dd91049d75016L    # -3.075084540592284E-20
        -0x15254f545c4d241bL    # -5.355592850562549E206
        -0x6d375194b9b03691L
        -0x488525f9e81c4435L    # -1.9265117995022904E-41
        -0x1aa66f7862235543L    # -1.6575090392540976E180
        -0x70a805ab3d56154aL    # -9.426570840378619E-235
        -0x4cd207160cab9a9cL    # -3.6429336726023506E-62
        -0x200688db8fd68143L    # -2.133969929569866E154
        -0x7404158939e610caL    # -6.092210032796252E-251
        -0x51051aeb885f94fdL    # -2.2150840970348252E-82
        -0x254661a66a777a3cL    # -1.1098717112051163E129
        -0x774bfd08028aac65L    # -9.697182933550511E-267
        -0x551efc4a032d577fL    # -3.798311329820229E-102
        -0x2a66bb5c83f8ad5eL    # -2.2637655185397596E104
        -0x7a803519d27b6c5bL    # -3.420816487377427E-282
        -0x59204260471a4772L
        -0x2f6852f858e0d94eL    # -1.7545482858394268E80
        -0x7da133db378c87d1L
        -0x5d0980d2056fa9c5L    # -2.951771168868781E-140
        -0x344be10686cb9436L    # -4.933653413175474E56
        -0x15ed948287e7944L
        -0x60db47cd194f0bcaL
        -0x391219c05fa2cebdL    # -4.8514563784641434E33
        -0x756a030778b826cL    # -1.715850627682332E273
        -0x6496241e4ab73184L
        -0x3dbbad25dd64fde5L    # -1.7457874667801645E11
        -0xd2a986f54be3d5eL
        -0x683a9f4594f6e65bL
        -0x42494716fa349ff1L    # -2.0665816594579857E-11
        -0x12db98dcb8c1c7edL    # -5.62676012875663E217
        -0x6bc93f89f3791cf5L    # -2.703328596162517E-211
        -0x46bb8f6c70576432L    # -7.873105934271012E-33
        -0x186a73478c6d3d3eL    # -9.601482294807489E190
        -0x6f42880cb7c44647L
        -0x4b132a0fe5b557d8L    # -9.408084447079519E-54
        -0x1dd7f493df22adceL    # -6.923178660188577E164
        -0x72a6f8dc6b75aca1L
        -0x4f50b713865317c9L    # -3.4583207645581175E-74
        -0x2324e4d867e7ddbcL    # -2.0174585296211378E139
        -0x75f70f0740f0ea95L
        -0x5374d2c9112d253bL    # -4.071428375184504E-94
        -0x2852077b55786e89L    # -2.3064621789943268E114
        -0x793344ad156b4516L    # -6.483295567559164E-276
        -0x578015d85ac6165bL
        -0x2d601b4e71779bf2L    # -1.015122959015144E90
        -0x7c5c111106eac177L
        -0x5b73155548a571d5L
        -0x324fdaaa9acece4aL    # -1.7003548087794113E66
        -0x7f71e8aaa0c140efL
        -0x5f4e62d548f1912aL    # -3.363090282378452E-151
        -0x3721fb8a9b2df575L    # -1.0459543002343301E43
        -0x4ea7a6d41f972d2L    # -8.00080910627939E284
        -0x63128c84493be7c3L
        -0x3bd72fa55b8ae1b4L    # -2.2886767544987432E20
        -0xaccfb8eb26d9a21L
        -0x66c01d392f848055L
        -0x407024877b65a06aL    # -0.01555532602951341
        -0x108c2da95a3f0884L    # -7.513048435222771E228
        -0x6a579c89d8676553L
        -0x44ed83ac4e813ea7L    # -3.822743248406986E-24
        -0x1628e49762218e51L    # -7.074925965514456E201
        -0x6dd98ede9d54f8f3L    # -3.104224496482009E-221
        -0x494ff29644aa372fL    # -2.8117744857690374E-45
        -0x1ba3ef3bd5d4c4fbL    # -2.77657988385178E175
        -0x7146758565a4fb1dL    # -9.805736000716434E-238
        -0x4d9812e6bf0e39e4L    # -7.099766742452511E-66
        -0x20fe17a06ed1c85dL    # -4.579603434102136E149
        -0x749ecec445431d3aL    # -7.328044376232147E-254
        -0x51c682755693e489L    # -5.1255190176239E-86
        -0x26382312ac38ddabL    # -3.154955230978169E124
        -0x77e315ebaba38a8bL
        -0x55dbdb66968c6d2eL    # -1.09782962913561E-105
        -0x2b52d2403c2f8879L    # -7.977643599982008E99
        -0x7b13c368259db54cL    # -5.934005342521509E-285
        -0x59d8b4422f05229fL    # -6.882887184349591E-125
        -0x304ee152bac66b46L    # -7.743519706277178E75
        -0x7e314cd3b4bc030cL    # -5.73021894868644E-300
        -0x5dbda008a1eb03cfL
        -0x352d080aca65c4c2L    # -2.838796138942133E52
        -0x2784a0d7cff35f3L
        -0x618b2e486e1f81b8L    # -5.784509398855561E-162
        -0x39edf9da89a76226L    # -3.570022811112362E29
        -0x86978512c113aafL
        -0x6541eb32bb8ac4aeL    # -7.249341913008139E-180
        -0x3e9265ff6a6d75d9L    # -1.5519748674138142E7
        -0xe36ff7f4508d34fL    # -1.302448895282266E240
        -0x68e25faf8b258412L    # -2.477075301317849E-197
        -0x431af79b6deee516L    # -2.335108171843346E-15
        -0x13e1b582496a9e5bL    # -6.373387009546244E212
        -0x6c6d11716de2a2f9L
        -0x478855cdc95b4bb7L    # -1.1127148978342658E-36
        -0x196a6b413bb21ea5L    # -1.4672010336254255E186
        -0x6fe28308c54f5327L
        -0x4bdb23caf6a327f1L    # -1.6616095415724542E-57
        -0x1ed1ecbdb44bf1edL    # -1.321346373645089E160
        -0x734333f690af7735L    # -2.574133729335956E-247
        -0x501400f434db5502L    # -7.55564183220603E-78
        -0x2419013142122a42L    # -5.223095356057009E134
        -0x768fa0bec94b5a69L
        -0x543388ee7b9e3104L    # -1.0411284163254362E-97
        -0x29406b2a1a85bd44L    # -7.417023641993661E109
        -0x79c842fa5093964bL
        -0x583a53b8e4b87bddL    # -4.297243118942857E-117
        -0x2e48e8a71de69ad5L    # -4.485855592416275E85
        -0x7ced916872b020c5L    # -7.215006096032301E-294
        -0x5c28f5c28f5c28f6L    # -4.952955696587063E-136
        -0x3333333333333334L    # -9.255963134931783E61
        -0x8000000000000000L
        -0x6000000000000000L
        -0x3800000000000000L    # -6.805647338418769E38
        -0x600000000000000L    # -4.538015467766672E279
        -0x63c0000000000000L
        -0x3cb0000000000000L    # -1.8014398509481984E16
        -0xbdc000000000000L    # -2.863890391847496E251
        -0x6769800000000000L
        -0x4143e00000000000L    # -1.6763806343078613E-6
        -0x1194d80000000000L    # -7.853018016375811E223
        -0x6afd070000000000L
        -0x45bc48c000000000L    # -4.97697275484594E-28
        -0x172b5af000000000L    # -9.645113526668761E196
        -0x6e7b18d600000000L
        -0x4a19df0b80000000L    # -4.731591255334399E-49
        -0x1ca056ce60000000L    # -4.779483910460847E170
        -0x71e43640fc000000L
        -0x4e5d43d13b000000L    # -1.3572716023622086E-69
        -0x21f494c589c00000L    # -1.069934862234205E145
        -0x7538dcfb76180000L    # -9.630676049668687E-257
        -0x5287143a539e0000L    # -1.2233944464302153E-89
        -0x2728d948e8858000L    # -9.340978764544633E119
        -0x787987cd91537000L
        -0x5697e9c0f5a84c00L    # -3.205032825044713E-109
        -0x2c3de43133125f00L    # -3.021858335174706E95
        -0x7ba6ae9ebfeb7b60L
        -0x5a905a466fe65a38L
        -0x313470d80bdff0c6L    # -3.8041326268683686E71
        -0x7ec0c687076bf67cL
        -0x5e70f828c946f41bL
        -0x360d3632fb98b122L    # -1.7161942908287877E48
        -0x39083bfba7edd6aL    # -2.454677424869178E291
        -0x623a5257d48f4a63L
        -0x3ac8e6edc9b31cfbL    # -2.7923688967353326E25
        -0x97b20a93c1fe43aL
        -0x65ecf469c593eea4L    # -4.482182904481222E-183
        -0x3f68318436f8ea4dL    # -1523.6208840472216
        -0xf423de544b724e0L    # -1.1827244941452561E235
        -0x698966af4af2770cL    # -1.845227682443793E-200
        -0x43ebc05b1daf14cfL    # -2.7441983257298517E-19
        -0x14e6b071e51ada03L    # -8.126101588357751E207
        -0x6d102e472f30c842L
        -0x485439d8fafcfa53L    # -1.5941513068120617E-40
        -0x1a69484f39bc38e7L    # -2.3566697635198693E181
        -0x7081cd318415a391L
        -0x4ca2407de51b0c75L    # -2.892542969948045E-61
        -0x1fcad09d5e61cf92L    # -2.840457349432209E155
        -0x73dec2625afd21bbL    # -3.010011619927089E-250
        -0x50d672faf1bc6a2aL
        -0x250c0fb9ae2b84b4L    # -1.3820769270206865E130
        -0x772789d40cdb32f1L
        -0x54f16c491011ffadL
        -0x2a2dc75b54167f98L    # -2.611902547306385E105
        -0x7a5c9c99148e0fbfL
        -0x58f3c3bf59b193afL
        -0x2f30b4af301df89bL    # -1.8552939584107263E81
        -0x7d7e70ed7e12bb61L
        -0x5cde0d28dd976a39L    # -1.884006856172441E-139
        -0x3415907314fd44c7L    # -5.185620452017014E57
        -0x11af48fda3c95f8L
        -0x60b0d8d9e865ddbbL    # -7.090732707359209E-158
        -0x38dd0f10627f552aL    # -4.917405301702E34
        -0x71452d47b1f2a75L    # -2.994445248974216E274
        -0x646cb3c4ccf37a89L    # -7.619559310093541E-176
        -0x3d87e0b60030592bL    # -1.657666534650427E12
        -0xce9d8e3803c6f76L
        -0x6812278e3025c5aaL
        -0x4216b171bc2f3714L    # -1.8413162826742036E-10
        -0x129c5dce2b3b04d9L    # -8.663356847439609E218
        -0x6ba1baa0db04e308L
        -0x468a294911c61bcaL    # -6.729577878613429E-32
        -0x182cb39b5637a2bcL    # -1.3757477218160655E192
        -0x6f1bf04115e2c5b6L
        -0x4ae2ec515b5b7723L    # -7.589420736934303E-53
        -0x1d9ba765b23254ecL
        -0x7281489f8f5f7514L
        -0x4f219ac773375258L
        -0x22ea0179500526eeL    # -2.6191900314657773E140
        -0x75d240ebd2033855L
        -0x5346d126c684066aL    # -3.018205834105619E-93
        -0x2818857078250805L    # -2.890968611262433E115
        -0x790f53664b172503L    # -3.010020884789648E-275
        -0x5753283fdddcee44L
        -0x2d27f24fd55429d5L    # -1.2249445600451667E91
        -0x7c38f771e5549a25L
        -0x5b47354e5ea9c0aeL    # -8.731914874522518E-132
        -0x321902a1f65430daL    # -1.9368797542733192E67
        -0x7f4fa1a539f49e88L    # -2.330962110916397E-305
        -0x5f238a0e8871c62aL
        -0x36ec6c922a8e37b4L    # -1.0913925982460003E44
        -0x4a787b6b531c5a1L    # -1.455484319408515E286
        -0x62e8b4d2313f1b85L
        -0x3ba2e206bd8ee266L    # -2.148461634749893E21
        -0xa8b9a886cf29b00L    # -6.125039379864775E257
        -0x669740954417a0e0L    # -2.843858136366893E-186
        -0x403d10ba951d8918L    # -0.14792697638488694
        -0x104c54e93a64eb5eL    # -1.1927897179334936E230
        -0x6a2fb511c47f131bL    # -1.29913994913683E-203
        -0x44bba256359ed7e1L    # -3.3692509031865867E-23
        -0x15ea8aebc3068ddaL    # -1.0511700511171213E203
        -0x6db296d359e418a8L
        -0x491f3c88305d1ed2L    # -2.349073255841217E-44
        -0x1b670baa3c746686L    # -3.950073660033026E176
        -0x7120674a65c8c014L
        -0x4d68811cff3af019L    # -5.57761371411081E-65
        -0x20c2a1643f09ac1fL    # -6.0086284579968695E150
        -0x7479a4dea7660b94L    # -3.811600019490771E-253
        -0x51980e16513f8e79L    # -3.851816317568754E-85
        -0x25fe119be58f7217L    # -3.793131735537087E125
        -0x77becb016f79a74eL
        -0x55ae7dc1cb581122L    # -7.634084259477558E-105
        -0x2b1a1d323e2e156aL    # -9.574012920552071E100
        -0x7af0523f66dccd62L
        -0x59ac66cf409400bbL    # -4.632361187721374E-124
        -0x3017808310b900eaL    # -8.86460816854104E76
        -0x7e0eb051ea73a092L
        -0x5d925c66651088b7L    # -7.595502866903671E-143
        -0x34f6f37ffe54aae4L    # -2.999001371715303E53
        -0x234b05ffde9d59dL    # -8.930666923325277E297
        -0x6160ee3bfeb22582L
        -0x39b929cafe5eaee3L    # -3.61862689636432E30
        -0x827743dbdf65a9bL
        -0x6518a8a696b9f8a1L    # -4.500035277768788E-179
        -0x3e5ed2d03c6876c9L    # -1.4408700979596874E8
        -0xdf687844b82947cL    # -2.122982238234E241
        -0x68ba14b2af319cceL
        -0x42e899df5afe0401L    # -2.0782429658508768E-14
        -0x13a2c05731bd8501L    # -9.84652650354056E213
        -0x6c45b8367f167321L
        -0x475726441edc0fe9L    # -9.34772783215901E-36
        -0x192cefd5269313e3L    # -2.073633845521974E187
        -0x6fbc15e5381bec6eL    # -2.565441425990914E-230
        -0x4bab1b5e8622e789L    # -1.3313844388339742E-56
        -0x1e95e23627aba16cL    # -1.8358633982783445E161
        -0x731dad61d8cb44e3L    # -1.310278577445099E-246
        -0x4fe518ba4efe161cL    # -5.80855897283587E-77
        -0x23de5ee8e2bd9ba3L    # -6.406814041345106E135
        -0x766afb518db68146L    # -1.668710906059595E-262
        -0x5405ba25f1242197L    # -7.687563790721217E-97
        -0x290728af6d6d29fdL    # -9.33445091000896E110
        -0x79a4796da4643a3eL
        -0x580d97c90d7d48ceL    # -2.919757489253867E-116
        -0x2e10fdbb50dc9b01L    # -4.8191958998426055E86
        -0x7cca9e951289e0e1L    # -3.347671675763368E-293
        -0x5bfd463a572c5919L    # -3.220396710503437E-135
        -0x32fc97c8ecf76f5fL    # -9.979517388966393E62
        -0x7fdddedd941aa59cL    # -5.042415506947481E-308
        -0x5fd55694f9214f03L    # -9.942635473754536E-154
        -0x37caac3a3769a2c3L    # -7.257282579865988E39
        -0x5bd5748c5440b74L    # -8.46750387229515E280
        -0x6396568d7b4a8729L    # -8.300444590450896E-172
        -0x3c7bec30da1d28f3L    # -1.80840958367818144E17
        -0xb9ae73d10a4732fL    # -4.833496521163159E252
        -0x6740d0862a66c7feL
        -0x411104a7b50079fdL    # -1.4773281094396072E-5
        -0x115545d1a240987cL    # -1.2366345590511322E225
        -0x6ad54ba305685f4eL    # -1.039724193699654E-206
        -0x458a9e8bc6c27721L    # -4.317793875878164E-27
        -0x16ed462eb87314e9L    # -1.3997764906528008E198
        -0x6e544bdd3347ed12L
        -0x49e95ed48019e856L    # -3.8709450306569373E-48
        -0x1c63b689a020626cL    # -6.8322517499796245E171
        -0x71be521604143d83L    # -5.302733442307184E-240
        -0x4e2de69b85194ce4L
        -0x21b96042665fa01dL    # -1.4125279610281668E146
        -0x7513dc297ffbc412L    # -4.685302810989504E-256
        -0x5258d333dffab517L    # -9.101455240177566E-89
        -0x26ef0800d7f9625cL    # -1.0954379844330522E121
        -0x7855650086fbdd7aL    # -9.836140140699544E-272
        -0x566abe40a8bad4d8L
        -0x2c056dd0d2e98a0eL    # -3.5472112894847146E96
        -0x7b8364a283d1f649L    # -4.696722167903658E-287
        -0x5a643dcb24c673dbL
        -0x30fd4d3dedf810d2L    # -4.129623768034787E72
        -0x7e9e5046b4bb0a83L    # -5.158154176785036E-302
        -0x5e45e45861e9cd24L
        -0x35d75d6e7a64406dL    # -1.800207052390068E49
        -0x34d34ca18fd5088L    # -4.688675764503728E292
        -0x621040fe4f9e5255L
        -0x3a94513de385e6eaL    # -2.6773015694355815E26
        -0x939658d5c6760a5L
        -0x65c3df7859c09c67L
        -0x3f34d7567030c381L    # -13905.324701218166
        -0xf020d2c0c3cf461L    # -1.904462253553167E236
        -0x6961483b87a618bdL
        -0x43b99a4a698f9eecL    # -2.4283203548753266E-18
        -0x14a800dd03f386a7L    # -1.2326711153135182E209
        -0x6ce9008a22783428L
        -0x482340acab164132L    # -1.320014277353474E-39
        -0x1a2c10d7d5dbd17fL    # -3.308692027820726E182
        -0x705b8a86e5a962f0L
        -0x4c726d289f13bbabL    # -2.300461973499874E-60
        -0x1f8f0872c6d8aa96L    # -3.639844143865021E156
        -0x73b96547bc476a9eL
        -0x50a7be99ab594545L    # -1.2785297080784522E-80
        -0x24d1ae40162f9696L    # -1.681310004664907E131
        -0x77030ce80dddbe1eL
        -0x54c3d02211552da6L    # -2.013585183151064E-100
        -0x29f4c42a95aa790fL    # -3.1230255538781603E106
        -0x7a38fa9a9d8a8baaL    # -7.926468085215063E-281
        -0x58c7394144ed2e94L    # -9.594868424866662E-120
        -0x2ef9079196287a39L    # -2.1789037636325993E82
        -0x7d5ba4bafdd94c64L    # -6.225265011665589E-296
        -0x5cb28de9bd4f9f7cL
        -0x33df31642ca3875bL    # -5.274982909952618E58
        -0xd6fdbd37cc6932L
        -0x60865e9642dfc1bfL    # -4.667020239448139E-157
        -0x38a7f63bd397b22fL    # -4.992528350182309E35
        -0x6d1f3cac87d9ebbL
        -0x6443385ebd4e8335L    # -4.545381814362912E-175
        -0x3d5406766ca22402L    # -1.5379284471533996E13
        -0xca9081407caad02L    # -4.014838080914717E247
        -0x67e9a50c84deac22L
        -0x41e40e4fa616572aL    # -1.6265605317947618E-9
        -0x125d11e38f9becf4L    # -1.3364731800261176E220
        -0x6b7a2b2e39c17419L    # -8.300669911121574E-210
        -0x4658b5f9c831d11fL    # -5.741220553696583E-31
        -0x17eee3783a3e4567L    # -1.9517489889672516E193
        -0x6ef54e2b2466eb60L
        -0x4ab2a1b5ed80a638L    # -6.1323908816244595E-52
        -0x1d5f4a2368e0cfc6L    # -1.2317267793607207E167
        -0x725b8e56218c81dcL    # -5.98824199814921E-243
        -0x4ef271eba9efa253L    # -2.0909419945536056E-72
        -0x22af0e66946b8ae8L
        -0x75ad69001cc336d1L    # -6.045321984246123E-259
        -0x5318c34023f40485L    # -2.2280095717277803E-92
        -0x27def4102cf105a6L    # -3.358356746008672E116
        -0x78eb588a1c16a388L
        -0x57262eaca31c4c6aL    # -6.709633619351549E-112
        -0x2cefba57cbe35f84L    # -1.325873947823267E92
        -0x7c15d476df6e1bb3L    # -8.391873364343598E-290
        -0x5b1b49949749a2a0L
        -0x31e21bf9bd1c0b47L    # -2.014630578983623E68
        -0x7f2d517c1631870dL
        -0x5ef8a5db1bbde8d0L
        -0x36b6cf51e2ad6304L    # -1.1235185355927971E45
        -0x46483265b58bbc4L
        -0x62bed1f7f917755bL    # -9.104388464013683E-168
        -0x3b6e8675f75d52b2L    # -2.0630558155086273E22
        -0xa4a28137534a75eL
        -0x666e590c2940e89bL
        -0x4009ef4f339122c1L    # -1.3790748582521954
        -0x100c6b2300756b72L    # -1.9000392889416066E231
        -0x6a07c2f5e0496327L    # -7.730854854788605E-203
        -0x4489b3b3585bbbf1L    # -2.95112163852019E-22
        -0x15ac20a02e72aaedL    # -1.5576533131578516E204
        -0x6d8b94641d07aad4L    # -9.038706823582197E-220
        -0x48ee797d24499589L    # -1.964669126799188E-43
        -0x1b2a17dc6d5bfaebL    # -5.548253038323992E177
        -0x70fa4ee9c4597cd3L
        -0x4d38e2a4356fdc08L
        -0x20871b4d42cbd30aL    # -8.148566575495638E151
        -0x7454711049bf63e6L    # -1.879432716722633E-252
        -0x51698d545c2f3ce0L    # -2.888800506216769E-84
        -0x25c3f0a9733b0c18L    # -4.748588517238107E126
        -0x779a7669e804e78fL
        -0x5581140462062173L    # -5.392949951062018E-104
        -0x2ae159057a87a9cfL    # -1.0727068517637388E102
        -0x7accd7a36c94ca22L    # -1.288328497558885E-283
        -0x59800d8c47b9fcaaL    # -3.020458908982593E-123
        -0x2fe010ef59a87bd4L    # -9.244217386926419E77
        -0x7dec0a9598094d65L
        -0x5d670d3afe0ba0beL    # -5.114737348422901E-142
        -0x34c0d089bd8e88edL    # -2.986967734644978E54
        -0x1f104ac2cf22b29L
        -0x6136a2eb9c175afaL
        -0x39844ba6831d31b8L    # -3.5119613980931154E31
        -0x7e55e9023e47e26L
        -0x64ef5b1a166eced8L
        -0x3e2b31e09c0a828eL    # -1.3962110878357816E9
        -0xdb5fe58c30d2331L
        -0x6891bef779e835ffL    # -8.094614213354046E-196
        -0x42b62eb55862437eL    # -1.834446933279719E-13
        -0x1363ba62ae7ad45eL    # -1.5228334402122728E215
        -0x6c1e547dad0cc4bbL    # -6.560977904251597E-213
        -0x4725e99d184ff5e9L    # -7.850405424415897E-35
        -0x18ef64045e63f363L    # -2.890738792238544E188
        -0x6f959e82bafe781eL
        -0x4b7b062369be1626L    # -1.0693353983485174E-55
        -0x1e59c7ac442d9bafL    # -2.4991497255037132E162
        -0x72f81ccbaa9c814eL    # -6.832892147364631E-246
        -0x4fb623fe9543a1a1L    # -4.466522158994903E-76
        -0x23a3acfe3a948a09L    # -8.234863466563206E136
        -0x76464c1ee49cd646L    # -8.16247274906238E-262
        -0x53d7df269dc40bd7L    # -5.648048561783085E-96
        -0x28cdd6f045350ecdL    # -1.091851877112153E112
        -0x7980a6562b412940L
        -0x57e0cfebb6117390L    # -1.978821168839089E-115
        -0x2dd903e6a395d074L    # -5.715428107522975E87
        -0x7ca7a270263da249L    # -1.526016142166857E-292
        -0x5bd18b0c2fcd0adbL    # -2.095158408413716E-134
        -0x32c5edcf3bc04d91L    # -1.0725010620274777E64
        -0x7fbbb4a18558307bL
        -0x5faaa1c9e6ae3c9aL
        -0x37954a3c6059cbc0L    # -7.271158034512045E40
        -0x57a9ccb78703eb0L
        -0x636ca1ff2b46272eL    # -5.011518212490925E-171
        -0x3c47ca7ef617b0f9L    # -1.74444231022811725E18
        -0xb59bd1eb39d9d38L    # -8.160483940934139E253
        -0x6718163330428243L
        -0x40de1bbffc5322d4L    # -1.3650208878755157E-4
        -0x1115a2affb67eb88L    # -1.951759657947827E226
        -0x6aad85adfd20f335L    # -5.755374166566275E-206
        -0x4558e7197c693003L    # -3.7315647982659726E-26
        -0x16af20dfdb837c03L    # -2.0178691965616174E199
        -0x6e2d748be9322d82L    # -8.016115556963961E-223
        -0x49b8d1aee37eb8e3L    # -3.1722065263339126E-47
        -0x1c27061a9c5e671bL    # -9.652129378633443E172
        -0x719863d0a1bb0071L
    .end array-data
.end method

.method public static A(LrZ;)[Ljava/lang/String;
    .locals 37

    move-object/from16 v0, p0

    const/16 v1, 0x8

    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    const-wide/16 v3, 0x0

    invoke-static {v0, v2, v3, v4}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v5

    const-wide/32 v7, 0x464c457f

    cmp-long v9, v5, v7

    if-nez v9, :cond_25

    const/4 v5, 0x1

    const-wide/16 v6, 0x4

    invoke-static {v0, v2, v5, v6, v7}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->get()B

    move-result v8

    and-int/lit16 v8, v8, 0xff

    int-to-short v8, v8

    if-ne v8, v5, :cond_0

    move v8, v5

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    :goto_0
    const-wide/16 v10, 0x5

    invoke-static {v0, v2, v5, v10, v11}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->get()B

    move-result v12

    and-int/lit16 v12, v12, 0xff

    int-to-short v12, v12

    const/4 v13, 0x2

    if-ne v12, v13, :cond_1

    sget-object v12, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v12}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    :cond_1
    const-wide/16 v14, 0x20

    move-wide/from16 v16, v3

    const-wide/16 v3, 0x1c

    if-eqz v8, :cond_2

    invoke-static {v0, v2, v3, v4}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v18

    goto :goto_1

    :cond_2
    invoke-static {v0, v2, v1, v14, v15}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v18

    :goto_1
    const v12, 0xffff

    move-wide/from16 v20, v3

    const-wide/16 v3, 0x2c

    if-eqz v8, :cond_3

    invoke-static {v0, v2, v13, v3, v4}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v22

    move-wide/from16 v23, v3

    and-int v3, v22, v12

    :goto_2
    int-to-long v3, v3

    goto :goto_3

    :cond_3
    move-wide/from16 v23, v3

    const-wide/16 v3, 0x38

    invoke-static {v0, v2, v13, v3, v4}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v3

    and-int/2addr v3, v12

    goto :goto_2

    :goto_3
    move-wide/from16 v25, v6

    if-eqz v8, :cond_4

    const-wide/16 v6, 0x2a

    :goto_4
    invoke-static {v0, v2, v13, v6, v7}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v6

    and-int/2addr v6, v12

    goto :goto_5

    :cond_4
    const-wide/16 v6, 0x36

    goto :goto_4

    :goto_5
    const-wide/32 v12, 0xffff

    cmp-long v7, v3, v12

    const-wide/16 v12, 0x28

    if-nez v7, :cond_7

    if-eqz v8, :cond_5

    invoke-static {v0, v2, v14, v15}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v3

    goto :goto_6

    :cond_5
    invoke-static {v0, v2, v1, v12, v13}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v3

    :goto_6
    if-eqz v8, :cond_6

    add-long v3, v3, v20

    invoke-static {v0, v2, v3, v4}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v3

    goto :goto_7

    :cond_6
    add-long v3, v3, v23

    invoke-static {v0, v2, v3, v4}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v3

    :cond_7
    :goto_7
    move-wide/from16 v20, v10

    move-wide/from16 v14, v16

    move-wide/from16 v9, v18

    :goto_8
    cmp-long v11, v14, v3

    const-wide/16 v22, 0x1

    const-wide/16 v27, 0x8

    if-gez v11, :cond_b

    if-eqz v8, :cond_8

    invoke-static {v0, v2, v9, v10}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v29

    goto :goto_9

    :cond_8
    invoke-static {v0, v2, v9, v10}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v29

    :goto_9
    const-wide/16 v31, 0x2

    cmp-long v11, v29, v31

    if-nez v11, :cond_a

    if-eqz v8, :cond_9

    add-long v9, v9, v25

    invoke-static {v0, v2, v9, v10}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v9

    goto :goto_a

    :cond_9
    add-long v9, v9, v27

    invoke-static {v0, v2, v1, v9, v10}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v9

    :goto_a
    move v11, v8

    goto :goto_b

    :cond_a
    move v11, v8

    int-to-long v7, v6

    add-long/2addr v9, v7

    add-long v14, v14, v22

    move v8, v11

    goto :goto_8

    :cond_b
    move-wide/from16 v9, v16

    goto :goto_a

    :goto_b
    cmp-long v7, v9, v16

    if-eqz v7, :cond_24

    move-wide v7, v9

    move-wide/from16 v29, v16

    const/4 v14, 0x0

    :goto_c
    if-eqz v11, :cond_c

    invoke-static {v0, v2, v7, v8}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v31

    goto :goto_d

    :cond_c
    invoke-static {v0, v2, v1, v7, v8}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v31

    :goto_d
    cmp-long v15, v31, v22

    move-wide/from16 v33, v12

    const v12, 0x7fffffff

    const-string v13, "malformed DT_NEEDED section"

    if-nez v15, :cond_f

    if-eq v14, v12, :cond_e

    add-int/lit8 v14, v14, 0x1

    :cond_d
    move-object v15, v13

    goto :goto_f

    :cond_e
    new-instance v0, Lt01;

    invoke-direct {v0, v13}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    cmp-long v15, v31, v20

    if-nez v15, :cond_d

    move-object v15, v13

    if-eqz v11, :cond_10

    add-long v12, v7, v25

    invoke-static {v0, v2, v12, v13}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v12

    :goto_e
    move-wide/from16 v29, v12

    goto :goto_f

    :cond_10
    add-long v12, v7, v27

    invoke-static {v0, v2, v1, v12, v13}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v12

    goto :goto_e

    :goto_f
    if-eqz v11, :cond_11

    move-wide/from16 v35, v27

    goto :goto_10

    :cond_11
    const-wide/16 v35, 0x10

    :goto_10
    add-long v7, v7, v35

    cmp-long v31, v31, v16

    if-nez v31, :cond_23

    cmp-long v7, v29, v16

    if-eqz v7, :cond_22

    move-wide/from16 v7, v18

    const/4 v12, 0x0

    const-wide/16 v31, 0x10

    :goto_11
    move/from16 v35, v6

    int-to-long v5, v12

    cmp-long v5, v5, v3

    if-gez v5, :cond_18

    if-eqz v11, :cond_12

    invoke-static {v0, v2, v7, v8}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v5

    goto :goto_12

    :cond_12
    invoke-static {v0, v2, v7, v8}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v5

    :goto_12
    cmp-long v5, v5, v22

    if-nez v5, :cond_17

    if-eqz v11, :cond_13

    add-long v5, v7, v27

    invoke-static {v0, v2, v5, v6}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v5

    goto :goto_13

    :cond_13
    add-long v5, v7, v31

    invoke-static {v0, v2, v1, v5, v6}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v5

    :goto_13
    if-eqz v11, :cond_14

    const-wide/16 v18, 0x14

    move/from16 v36, v14

    add-long v13, v7, v18

    invoke-static {v0, v2, v13, v14}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v13

    goto :goto_14

    :cond_14
    move/from16 v36, v14

    add-long v13, v7, v33

    invoke-static {v0, v2, v1, v13, v14}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v13

    :goto_14
    cmp-long v18, v5, v29

    if-gtz v18, :cond_16

    add-long/2addr v13, v5

    cmp-long v13, v29, v13

    if-gez v13, :cond_16

    if-eqz v11, :cond_15

    add-long v7, v7, v25

    invoke-static {v0, v2, v7, v8}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v3

    goto :goto_15

    :cond_15
    add-long v7, v7, v27

    invoke-static {v0, v2, v1, v7, v8}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v3

    :goto_15
    sub-long v29, v29, v5

    add-long v29, v29, v3

    goto :goto_18

    :cond_16
    :goto_16
    move/from16 v6, v35

    goto :goto_17

    :cond_17
    move/from16 v36, v14

    goto :goto_16

    :goto_17
    int-to-long v13, v6

    add-long/2addr v7, v13

    add-int/lit8 v12, v12, 0x1

    move/from16 v14, v36

    goto :goto_11

    :cond_18
    move/from16 v36, v14

    move-wide/from16 v29, v16

    :goto_18
    cmp-long v3, v29, v16

    if-eqz v3, :cond_21

    move/from16 v14, v36

    new-array v3, v14, [Ljava/lang/String;

    const/4 v4, 0x0

    :cond_19
    if-eqz v11, :cond_1a

    invoke-static {v0, v2, v9, v10}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v5

    goto :goto_19

    :cond_1a
    invoke-static {v0, v2, v1, v9, v10}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v5

    :goto_19
    cmp-long v7, v5, v22

    if-nez v7, :cond_1e

    if-eqz v11, :cond_1b

    add-long v7, v9, v25

    invoke-static {v0, v2, v7, v8}, Ls81;->R(LrZ;Ljava/nio/ByteBuffer;J)J

    move-result-wide v7

    goto :goto_1a

    :cond_1b
    add-long v7, v9, v27

    invoke-static {v0, v2, v1, v7, v8}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v7

    :goto_1a
    add-long v7, v29, v7

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    :goto_1b
    add-long v18, v7, v22

    const/4 v13, 0x1

    invoke-static {v0, v2, v13, v7, v8}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->get()B

    move-result v7

    and-int/lit16 v7, v7, 0xff

    int-to-short v7, v7

    if-eqz v7, :cond_1c

    int-to-char v7, v7

    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-wide/from16 v7, v18

    goto :goto_1b

    :cond_1c
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    aput-object v7, v3, v4

    const v7, 0x7fffffff

    if-eq v4, v7, :cond_1d

    add-int/lit8 v4, v4, 0x1

    goto :goto_1c

    :cond_1d
    new-instance v0, Lt01;

    invoke-direct {v0, v15}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1e
    const v7, 0x7fffffff

    const/4 v13, 0x1

    :goto_1c
    if-eqz v11, :cond_1f

    move-wide/from16 v18, v27

    goto :goto_1d

    :cond_1f
    move-wide/from16 v18, v31

    :goto_1d
    add-long v9, v9, v18

    cmp-long v5, v5, v16

    if-nez v5, :cond_19

    if-ne v4, v14, :cond_20

    return-object v3

    :cond_20
    new-instance v0, Lt01;

    invoke-direct {v0, v15}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_21
    new-instance v0, Lt01;

    const-string v1, "did not find file offset of DT_STRTAB table"

    invoke-direct {v0, v1}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_22
    new-instance v0, Lt01;

    const-string v1, "Dynamic section string-table not found"

    invoke-direct {v0, v1}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_23
    move-wide/from16 v12, v33

    goto/16 :goto_c

    :cond_24
    new-instance v0, Lt01;

    const-string v1, "ELF file does not contain dynamic linking information"

    invoke-direct {v0, v1}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_25
    new-instance v0, Lt01;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "file is not ELF: magic is 0x"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v5, v6}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", it should be "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v7, v8}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final B(Ljava/lang/annotation/Annotation;)LXD0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    move-result-object p0

    const-string v0, "annotationType(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object p0

    return-object p0
.end method

.method public static final C(LiF;)[Ljava/lang/String;
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LU8;

    iget-object p0, p0, LU8;->b:Ljava/util/Set;

    check-cast p0, Ljava/util/Collection;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    return-object p0
.end method

.method public static final D(Landroid/content/Context;)I
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p0

    const v0, 0x1010099

    filled-new-array {v0}, [I

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p0

    const-string v0, "obtainStyledAttributes(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result p0

    return p0

    :cond_0
    return v0
.end method

.method public static E(Landroid/widget/EdgeEffect;)F
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    invoke-static {p0}, LRY;->b(Landroid/widget/EdgeEffect;)F

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final F(Lmt;)LtI0;
    .locals 3

    invoke-interface {p0}, Lkt;->I()LhK0;

    move-result-object v0

    invoke-interface {p0}, Lkt;->E()LhK0;

    move-result-object v1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LhK0;->getType()LtI0;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    instance-of v2, p0, LzE;

    if-eqz v2, :cond_2

    invoke-virtual {v1}, LhK0;->getType()LtI0;

    move-result-object p0

    return-object p0

    :cond_2
    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object p0

    instance-of v1, p0, Ldx;

    if-eqz v1, :cond_3

    check-cast p0, Ldx;

    goto :goto_0

    :cond_3
    move-object p0, v0

    :goto_0
    if-eqz p0, :cond_4

    invoke-interface {p0}, Ldx;->h()LKU1;

    move-result-object p0

    return-object p0

    :cond_4
    :goto_1
    return-object v0
.end method

.method public static final G(Ljava/lang/Class;Lmt;)Ljava/lang/reflect/Method;
    .locals 3

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    const-string v0, "unbox-impl"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    new-instance v0, LpI0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "No unbox method found in inline class: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " (calling "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final H(LXD0;)Ljava/lang/Class;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LUw;

    invoke-interface {p0}, LUw;->a()Ljava/lang/Class;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final I(LXD0;)Ljava/lang/Class;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LUw;

    invoke-interface {p0}, LUw;->a()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "short"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_0

    :cond_1
    const-class p0, Ljava/lang/Short;

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "float"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const-class p0, Ljava/lang/Float;

    goto :goto_0

    :sswitch_2
    const-string v1, "boolean"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const-class p0, Ljava/lang/Boolean;

    goto :goto_0

    :sswitch_3
    const-string v1, "void"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    const-class p0, Ljava/lang/Void;

    goto :goto_0

    :sswitch_4
    const-string v1, "long"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    const-class p0, Ljava/lang/Long;

    goto :goto_0

    :sswitch_5
    const-string v1, "char"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_0

    :cond_6
    const-class p0, Ljava/lang/Character;

    goto :goto_0

    :sswitch_6
    const-string v1, "byte"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_0

    :cond_7
    const-class p0, Ljava/lang/Byte;

    goto :goto_0

    :sswitch_7
    const-string v1, "int"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_0

    :cond_8
    const-class p0, Ljava/lang/Integer;

    goto :goto_0

    :sswitch_8
    const-string v1, "double"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_0

    :cond_9
    const-class p0, Ljava/lang/Double;

    :goto_0
    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_8
        0x197ef -> :sswitch_7
        0x2e6108 -> :sswitch_6
        0x2e9356 -> :sswitch_5
        0x32c67c -> :sswitch_4
        0x375194 -> :sswitch_3
        0x3db6c28 -> :sswitch_2
        0x5d0225c -> :sswitch_1
        0x685847c -> :sswitch_0
    .end sparse-switch
.end method

.method public static final J(LXD0;)Ljava/lang/Class;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LUw;

    invoke-interface {p0}, LUw;->a()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "java.lang.Double"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_1
    const-string v0, "java.lang.Void"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    sget-object p0, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_2
    const-string v0, "java.lang.Long"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    sget-object p0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_3
    const-string v0, "java.lang.Byte"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    sget-object p0, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_4
    const-string v0, "java.lang.Boolean"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_0

    :cond_5
    sget-object p0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_5
    const-string v0, "java.lang.Character"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto :goto_0

    :cond_6
    sget-object p0, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_6
    const-string v0, "java.lang.Short"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_7

    goto :goto_0

    :cond_7
    sget-object p0, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_7
    const-string v0, "java.lang.Float"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    goto :goto_0

    :cond_8
    sget-object p0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_8
    const-string v0, "java.lang.Integer"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_9

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_9
    sget-object p0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x7a988a96 -> :sswitch_8
        -0x1f76ce78 -> :sswitch_7
        -0x1ec16c58 -> :sswitch_6
        0x9415455 -> :sswitch_5
        0x148d6054 -> :sswitch_4
        0x17c0bc5c -> :sswitch_3
        0x17c521d0 -> :sswitch_2
        0x17c9ace8 -> :sswitch_1
        0x2d605225 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final K(Ljava/lang/Class;)LXD0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p0

    return-object p0
.end method

.method public static final L(LKU1;)Ljava/util/ArrayList;
    .locals 7

    invoke-static {p0}, Lqh2;->k(LtI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, Ls81;->M(LKU1;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "unbox-impl-"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ldx;

    invoke-static {p0}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v2, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p0, v3, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0

    :cond_2
    return-object v1
.end method

.method public static final M(LKU1;)Ljava/util/ArrayList;
    .locals 7

    invoke-static {p0}, Lxw0;->h(LtI0;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ldx;

    sget v0, LIR;->a:I

    invoke-interface {p0}, Ldx;->N()LAl2;

    move-result-object p0

    instance-of v0, p0, LI21;

    if-eqz v0, :cond_0

    move-object v1, p0

    check-cast v1, LI21;

    :cond_0
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p0, v1, LI21;->a:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/Pair;

    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Lo41;

    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, LKU1;

    invoke-static {v1}, Ls81;->M(LKU1;)Ljava/util/ArrayList;

    move-result-object v1

    if-eqz v1, :cond_1

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Lo41;->c()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v6, 0x2d

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Lo41;->c()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    :cond_2
    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_3
    return-object v0

    :cond_4
    return-object v1
.end method

.method public static final N(LB82;)Lwd;
    .locals 3

    iget-object v0, p0, LB82;->a:Lwd;

    iget-wide v1, p0, LB82;->b:J

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v2}, Lv92;->f(J)I

    move-result p0

    invoke-static {v1, v2}, Lv92;->e(J)I

    move-result v1

    invoke-virtual {v0, p0, v1}, Lwd;->b(II)Lwd;

    move-result-object p0

    return-object p0
.end method

.method public static O(LG;ZZLjava/lang/Boolean;ZLty2;Lo01;)LEF1;
    .locals 4

    const-string v0, "container"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LG;->d:Ljava/lang/Object;

    check-cast v0, LIX1;

    const-string v1, "metadataVersion"

    invoke-static {p6, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LTt1;->c:LTt1;

    const/4 v2, 0x0

    if-eqz p1, :cond_4

    if-eqz p3, :cond_3

    instance-of p1, p0, LRu1;

    if-eqz p1, :cond_0

    move-object p1, p0

    check-cast p1, LRu1;

    iget-object v3, p1, LRu1;->h:LTt1;

    if-ne v3, v1, :cond_0

    iget-object p0, p1, LRu1;->g:Lkx;

    const-string p1, "DefaultImpls"

    invoke-static {p1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    invoke-virtual {p0, p1}, Lkx;->d(Lo41;)Lkx;

    move-result-object p0

    invoke-static {p5, p0, p6}, LC90;->B(Lty2;Lkx;Lo01;)LEF1;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    instance-of p1, p0, LSu1;

    if-eqz p1, :cond_4

    instance-of p1, v0, LlD0;

    if-eqz p1, :cond_1

    move-object p1, v0

    check-cast p1, LlD0;

    goto :goto_0

    :cond_1
    move-object p1, v2

    :goto_0
    if-eqz p1, :cond_2

    iget-object p1, p1, LlD0;->b:LYC0;

    goto :goto_1

    :cond_2
    move-object p1, v2

    :goto_1
    if-eqz p1, :cond_4

    new-instance p0, LRc0;

    invoke-virtual {p1}, LYC0;->d()Ljava/lang/String;

    move-result-object p1

    const-string p2, "getInternalName(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p2, 0x2f

    const/16 p3, 0x2e

    invoke-static {p1, p2, p3}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance p1, Lkx;

    invoke-virtual {p0}, LRc0;->b()LRc0;

    move-result-object p2

    iget-object p0, p0, LRc0;->a:LSc0;

    invoke-virtual {p0}, LSc0;->f()Lo41;

    move-result-object p0

    invoke-direct {p1, p2, p0}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static {p5, p1, p6}, LC90;->B(Lty2;Lkx;Lo01;)LEF1;

    move-result-object p0

    return-object p0

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "isConst should not be null for property (container="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    if-eqz p2, :cond_7

    instance-of p1, p0, LRu1;

    if-eqz p1, :cond_7

    move-object p1, p0

    check-cast p1, LRu1;

    iget-object p2, p1, LRu1;->h:LTt1;

    sget-object p3, LTt1;->f:LTt1;

    if-ne p2, p3, :cond_7

    iget-object p1, p1, LRu1;->f:LRu1;

    if-eqz p1, :cond_7

    iget-object p2, p1, LRu1;->h:LTt1;

    sget-object p3, LTt1;->b:LTt1;

    if-eq p2, p3, :cond_5

    sget-object p3, LTt1;->d:LTt1;

    if-eq p2, p3, :cond_5

    if-eqz p4, :cond_7

    if-eq p2, v1, :cond_5

    sget-object p3, LTt1;->e:LTt1;

    if-ne p2, p3, :cond_7

    :cond_5
    iget-object p0, p1, LG;->d:Ljava/lang/Object;

    check-cast p0, LIX1;

    instance-of p1, p0, LoI0;

    if-eqz p1, :cond_6

    check-cast p0, LoI0;

    goto :goto_2

    :cond_6
    move-object p0, v2

    :goto_2
    if-eqz p0, :cond_9

    iget-object p0, p0, LoI0;->a:LEF1;

    return-object p0

    :cond_7
    instance-of p0, p0, LSu1;

    if-eqz p0, :cond_9

    instance-of p0, v0, LlD0;

    if-eqz p0, :cond_9

    const-string p0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource"

    invoke-static {v0, p0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LlD0;

    iget-object p0, v0, LlD0;->c:LEF1;

    if-nez p0, :cond_8

    invoke-virtual {v0}, LlD0;->a()Lkx;

    move-result-object p0

    invoke-static {p5, p0, p6}, LC90;->B(Lty2;Lkx;Lo01;)LEF1;

    move-result-object p0

    :cond_8
    return-object p0

    :cond_9
    return-object v2
.end method

.method public static final P(LB82;I)Lwd;
    .locals 4

    iget-object v0, p0, LB82;->a:Lwd;

    iget-object v1, p0, LB82;->a:Lwd;

    iget-wide v2, p0, LB82;->b:J

    invoke-static {v2, v3}, Lv92;->e(J)I

    move-result p0

    invoke-static {v2, v3}, Lv92;->e(J)I

    move-result v2

    add-int v3, v2, p1

    xor-int/2addr v2, v3

    xor-int/2addr p1, v3

    and-int/2addr p1, v2

    if-gez p1, :cond_0

    iget-object p1, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    :cond_0
    iget-object p1, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-virtual {v0, p0, p1}, Lwd;->b(II)Lwd;

    move-result-object p0

    return-object p0
.end method

.method public static final Q(LB82;I)Lwd;
    .locals 4

    iget-object v0, p0, LB82;->a:Lwd;

    iget-wide v1, p0, LB82;->b:J

    invoke-static {v1, v2}, Lv92;->f(J)I

    move-result p0

    sub-int v3, p0, p1

    xor-int/2addr p1, p0

    xor-int/2addr p0, v3

    and-int/2addr p0, p1

    const/4 p1, 0x0

    if-gez p0, :cond_0

    move v3, p1

    :cond_0
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {v1, v2}, Lv92;->f(J)I

    move-result p1

    invoke-virtual {v0, p0, p1}, Lwd;->b(II)Lwd;

    move-result-object p0

    return-object p0
.end method

.method public static R(LrZ;Ljava/nio/ByteBuffer;J)J
    .locals 1

    const/4 v0, 0x4

    invoke-static {p0, p1, v0, p2, p3}, Ls81;->a0(LrZ;Ljava/nio/ByteBuffer;IJ)V

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p0

    int-to-long p0, p0

    const-wide p2, 0xffffffffL

    and-long/2addr p0, p2

    return-wide p0
.end method

.method public static declared-synchronized S()Ljava/lang/String;
    .locals 3

    const-class v0, Ls81;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ls81;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit v0

    return-object v1

    :cond_0
    :try_start_1
    const-string v1, "HOSTNAME"

    invoke-static {v1}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Ls81;->a:Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    sget-object v1, Ls81;->a:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_1
    :try_start_2
    const-string v1, "COMPUTERNAME"

    invoke-static {v1}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Ls81;->a:Ljava/lang/String;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    sget-object v1, Ls81;->a:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-object v1

    :cond_2
    const/4 v1, 0x0

    :try_start_3
    invoke-static {}, Ljava/net/InetAddress;->getLocalHost()Ljava/net/InetAddress;

    move-result-object v2

    invoke-virtual {v2}, Ljava/net/InetAddress;->getHostName()Ljava/lang/String;

    move-result-object v2

    sput-object v2, Ls81;->a:Ljava/lang/String;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    sget-object v1, Ls81;->a:Ljava/lang/String;
    :try_end_3
    .catch Ljava/net/UnknownHostException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit v0

    return-object v1

    :cond_3
    monitor-exit v0

    return-object v1

    :catch_0
    monitor-exit v0

    return-object v1

    :goto_0
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v1
.end method

.method public static final T(Landroid/view/KeyEvent;)Z
    .locals 4

    invoke-static {p0}, LQF0;->D(Landroid/view/KeyEvent;)J

    move-result-wide v0

    sget p0, LLF0;->F:I

    sget-wide v2, LLF0;->h:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result p0

    if-nez p0, :cond_1

    sget-wide v2, LLF0;->r:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result p0

    if-nez p0, :cond_1

    sget-wide v2, LLF0;->E:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result p0

    if-nez p0, :cond_1

    sget-wide v2, LLF0;->q:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static U(Lte0;)Lv42;
    .locals 1

    const-string v0, "initializer"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lv42;

    invoke-direct {v0, p0}, Lv42;-><init>(Lte0;)V

    return-object v0
.end method

.method public static V(LOM0;Lte0;)Lkotlin/Lazy;
    .locals 2

    sget-object v0, LV81;->m:LV81;

    const-string v1, "initializer"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_2

    const/4 v1, 0x1

    if-eq p0, v1, :cond_1

    const/4 v1, 0x2

    if-ne p0, v1, :cond_0

    new-instance p0, LRj2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRj2;->a:Lte0;

    iput-object v0, p0, LRj2;->b:Ljava/lang/Object;

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    new-instance p0, LiL1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiL1;->a:Lte0;

    iput-object v0, p0, LiL1;->b:Ljava/lang/Object;

    return-object p0

    :cond_2
    new-instance p0, Lv42;

    invoke-direct {p0, p1}, Lv42;-><init>(Lte0;)V

    return-object p0
.end method

.method public static declared-synchronized W(Ljava/net/NetworkInterface;)Ljava/lang/String;
    .locals 6

    const-class v0, Ls81;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ls81;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit v0

    return-object v1

    :cond_0
    const/4 v1, 0x0

    if-eqz p0, :cond_2

    :try_start_1
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getHardwareAddress()[B

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getHardwareAddress()[B

    move-result-object p0

    array-length v2, p0

    new-array v2, v2, [Ljava/lang/String;

    const/4 v3, 0x0

    :goto_0
    array-length v4, p0

    if-ge v3, v4, :cond_1

    const-string v4, "%02X"

    aget-byte v5, p0, v3

    invoke-static {v5}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_1
    const-string p0, "-"

    invoke-static {p0, v2}, Ljava/lang/String;->join(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Ls81;->b:Ljava/lang/String;
    :try_end_1
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-object p0

    :catch_0
    monitor-exit v0

    return-object v1

    :cond_2
    monitor-exit v0

    return-object v1

    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p0
.end method

.method public static final X(IILjava/lang/String;)J
    .locals 32

    move/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    const/high16 v3, 0x7fc00000    # Float.NaN

    const-wide v4, 0xffffffffL

    const/16 v6, 0x20

    if-ne v0, v1, :cond_0

    int-to-long v0, v0

    shl-long/2addr v0, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    return-wide v0

    :cond_0
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0x2d

    if-ne v7, v8, :cond_1

    const/4 v11, 0x1

    goto :goto_0

    :cond_1
    const/4 v11, 0x0

    :goto_0
    const/16 v12, 0x2e

    const/16 v13, 0xa

    if-eqz v11, :cond_4

    add-int/lit8 v7, v0, 0x1

    if-ne v7, v1, :cond_2

    int-to-long v0, v7

    shl-long/2addr v0, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    return-wide v0

    :cond_2
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v14

    add-int/lit8 v15, v14, -0x30

    int-to-char v15, v15

    if-ge v15, v13, :cond_3

    goto :goto_1

    :cond_3
    if-eq v14, v12, :cond_5

    int-to-long v0, v7

    shl-long/2addr v0, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    return-wide v0

    :cond_4
    move v14, v7

    move v7, v0

    :cond_5
    :goto_1
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v15

    const-wide/16 v16, 0x0

    move/from16 v18, v3

    move v3, v7

    move-wide/from16 v19, v16

    :goto_2
    const-wide/16 v21, 0xa

    if-eq v3, v1, :cond_7

    move-wide/from16 v23, v4

    add-int/lit8 v4, v14, -0x30

    int-to-char v5, v4

    if-ge v5, v13, :cond_8

    mul-long v19, v19, v21

    int-to-long v4, v4

    add-long v19, v19, v4

    add-int/lit8 v3, v3, 0x1

    if-ge v3, v15, :cond_6

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    move v14, v4

    goto :goto_3

    :cond_6
    const/4 v14, 0x0

    :goto_3
    move-wide/from16 v4, v23

    goto :goto_2

    :cond_7
    move-wide/from16 v23, v4

    :cond_8
    sub-int v4, v3, v7

    const/16 v25, 0x10

    const/16 v5, 0x30

    if-eq v3, v1, :cond_f

    if-ne v14, v12, :cond_f

    add-int/lit8 v14, v3, 0x1

    move/from16 v26, v6

    move v6, v14

    :goto_4
    sub-int v9, v1, v6

    const/16 v27, 0x1

    const/4 v10, 0x4

    if-lt v9, v10, :cond_a

    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    move-result v9

    int-to-long v9, v9

    add-int/lit8 v12, v6, 0x1

    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    move-wide/from16 v29, v9

    int-to-long v8, v12

    shl-long v8, v8, v25

    or-long v8, v29, v8

    add-int/lit8 v10, v6, 0x2

    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    move/from16 v29, v14

    int-to-long v13, v10

    shl-long v13, v13, v26

    or-long/2addr v8, v13

    add-int/lit8 v10, v6, 0x3

    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    int-to-long v13, v10

    shl-long/2addr v13, v5

    or-long/2addr v8, v13

    const-wide v13, 0x30003000300030L

    sub-long v13, v8, v13

    const-wide v30, 0x46004600460046L    # 2.447700077935472E-307

    add-long v8, v8, v30

    or-long/2addr v8, v13

    const-wide v30, -0x7f007f007f0080L

    and-long v8, v8, v30

    cmp-long v8, v8, v16

    if-eqz v8, :cond_9

    const/4 v8, -0x1

    goto :goto_5

    :cond_9
    const-wide v8, 0x3e80064000a0001L

    mul-long/2addr v13, v8

    ushr-long v8, v13, v5

    long-to-int v8, v8

    :goto_5
    if-ltz v8, :cond_b

    const-wide/16 v9, 0x2710

    mul-long v19, v19, v9

    int-to-long v8, v8

    add-long v19, v19, v8

    add-int/lit8 v6, v6, 0x4

    move/from16 v14, v29

    const/16 v8, 0x2d

    const/16 v12, 0x2e

    const/16 v13, 0xa

    goto :goto_4

    :cond_a
    move/from16 v29, v14

    :cond_b
    if-ge v6, v15, :cond_c

    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    move-result v8

    goto :goto_6

    :cond_c
    const/4 v8, 0x0

    :goto_6
    move v14, v8

    :goto_7
    if-eq v6, v1, :cond_e

    add-int/lit8 v8, v14, -0x30

    int-to-char v9, v8

    const/16 v12, 0xa

    if-ge v9, v12, :cond_e

    mul-long v19, v19, v21

    int-to-long v8, v8

    add-long v19, v19, v8

    add-int/lit8 v6, v6, 0x1

    if-ge v6, v15, :cond_d

    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    move-result v8

    goto :goto_6

    :cond_d
    const/4 v14, 0x0

    goto :goto_7

    :cond_e
    sub-int v8, v29, v6

    sub-int/2addr v4, v8

    move/from16 v9, v29

    goto :goto_8

    :cond_f
    move/from16 v26, v6

    const/16 v27, 0x1

    move v6, v3

    move v9, v6

    const/4 v8, 0x0

    :goto_8
    if-nez v4, :cond_10

    int-to-long v0, v6

    shl-long v0, v0, v26

    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    and-long v2, v2, v23

    or-long/2addr v0, v2

    return-wide v0

    :cond_10
    or-int/lit8 v10, v14, 0x20

    const/16 v13, 0x65

    const/16 v14, 0x400

    if-ne v10, v13, :cond_1a

    add-int/lit8 v10, v6, 0x1

    if-ge v10, v15, :cond_11

    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v13

    :goto_9
    const/16 v12, 0x2d

    goto :goto_a

    :cond_11
    const/4 v13, 0x0

    goto :goto_9

    :goto_a
    if-ne v13, v12, :cond_12

    move/from16 v12, v27

    goto :goto_b

    :cond_12
    const/4 v12, 0x0

    :goto_b
    move/from16 v28, v5

    if-nez v12, :cond_13

    const/16 v5, 0x2b

    if-ne v13, v5, :cond_14

    :cond_13
    add-int/lit8 v10, v6, 0x2

    :cond_14
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/4 v13, 0x0

    :goto_c
    if-eq v10, v1, :cond_17

    add-int/lit8 v5, v5, -0x30

    move/from16 v29, v8

    int-to-char v8, v5

    move/from16 v30, v5

    const/16 v5, 0xa

    if-ge v8, v5, :cond_18

    if-ge v13, v14, :cond_15

    mul-int/lit8 v13, v13, 0xa

    add-int v13, v13, v30

    :cond_15
    add-int/lit8 v10, v10, 0x1

    if-ge v10, v15, :cond_16

    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v8

    goto :goto_d

    :cond_16
    const/4 v8, 0x0

    :goto_d
    move v5, v8

    move/from16 v8, v29

    goto :goto_c

    :cond_17
    move/from16 v29, v8

    :cond_18
    if-eqz v12, :cond_19

    neg-int v13, v13

    :cond_19
    add-int v8, v29, v13

    goto :goto_e

    :cond_1a
    move/from16 v28, v5

    move/from16 v29, v8

    move v10, v6

    const/4 v13, 0x0

    :goto_e
    const/16 v5, 0x13

    if-le v4, v5, :cond_25

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v12

    move/from16 v18, v7

    :goto_f
    if-eq v10, v1, :cond_1f

    move/from16 v14, v28

    const/16 v5, 0x2e

    if-eq v12, v14, :cond_1c

    if-ne v12, v5, :cond_1b

    goto :goto_10

    :cond_1b
    const/16 v1, 0x13

    goto :goto_12

    :cond_1c
    :goto_10
    if-ne v12, v14, :cond_1d

    add-int/lit8 v4, v4, -0x1

    :cond_1d
    add-int/lit8 v12, v18, 0x1

    if-ge v12, v15, :cond_1e

    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    move-result v14

    goto :goto_11

    :cond_1e
    const/4 v14, 0x0

    :goto_11
    move/from16 v18, v12

    move v12, v14

    const/16 v5, 0x13

    const/16 v14, 0x400

    const/16 v28, 0x30

    goto :goto_f

    :cond_1f
    move v1, v5

    :goto_12
    if-le v4, v1, :cond_25

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v1

    move v14, v11

    move-wide/from16 v4, v16

    :goto_13
    const-wide v11, 0xde0b6b3a7640000L

    if-eq v7, v3, :cond_21

    invoke-static {v4, v5, v11, v12}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v8

    if-gez v8, :cond_21

    mul-long v4, v4, v21

    const/16 v28, 0x30

    add-int/lit8 v1, v1, -0x30

    int-to-long v11, v1

    add-long/2addr v4, v11

    add-int/lit8 v7, v7, 0x1

    if-ge v7, v15, :cond_20

    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    move-result v1

    goto :goto_13

    :cond_20
    const/4 v1, 0x0

    goto :goto_13

    :cond_21
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v1

    if-ltz v1, :cond_22

    sub-int/2addr v3, v7

    add-int v8, v3, v13

    :goto_14
    move/from16 v9, v27

    goto :goto_16

    :cond_22
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    move-result v1

    move v3, v9

    :goto_15
    if-eq v3, v6, :cond_24

    invoke-static {v4, v5, v11, v12}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v7

    if-gez v7, :cond_24

    mul-long v4, v4, v21

    const/16 v28, 0x30

    add-int/lit8 v1, v1, -0x30

    int-to-long v7, v1

    add-long/2addr v4, v7

    add-int/lit8 v3, v3, 0x1

    if-ge v3, v15, :cond_23

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v1

    goto :goto_15

    :cond_23
    const/4 v1, 0x0

    goto :goto_15

    :cond_24
    sub-int/2addr v9, v3

    add-int v8, v9, v13

    goto :goto_14

    :cond_25
    move v14, v11

    move-wide/from16 v4, v19

    const/4 v9, 0x0

    :goto_16
    const/16 v1, -0xa

    if-gt v1, v8, :cond_28

    const/16 v1, 0xb

    if-ge v8, v1, :cond_28

    if-nez v9, :cond_28

    const-wide/32 v6, 0x1000000

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v1

    if-gtz v1, :cond_28

    long-to-float v0, v4

    sget-object v1, Ls81;->d:[F

    if-gez v8, :cond_26

    neg-int v2, v8

    aget v1, v1, v2

    div-float/2addr v0, v1

    goto :goto_17

    :cond_26
    aget v1, v1, v8

    mul-float/2addr v0, v1

    :goto_17
    if-eqz v14, :cond_27

    neg-float v0, v0

    :cond_27
    int-to-long v1, v10

    shl-long v1, v1, v26

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    and-long v3, v3, v23

    or-long v0, v1, v3

    return-wide v0

    :cond_28
    cmp-long v1, v4, v16

    if-nez v1, :cond_2a

    if-eqz v14, :cond_29

    const/high16 v0, -0x80000000

    goto :goto_18

    :cond_29
    const/4 v0, 0x0

    :goto_18
    int-to-long v1, v10

    shl-long v1, v1, v26

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    and-long v3, v3, v23

    or-long v0, v1, v3

    return-wide v0

    :cond_2a
    const/16 v1, -0x7e

    const-string v3, "substring(...)"

    if-gt v1, v8, :cond_31

    const/16 v1, 0x80

    if-ge v8, v1, :cond_31

    add-int/lit16 v1, v8, 0x145

    sget-object v6, Ls81;->e:[J

    aget-wide v11, v6, v1

    invoke-static {v4, v5}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v1

    shl-long/2addr v4, v1

    and-long v6, v4, v23

    ushr-long v4, v4, v26

    and-long v18, v11, v23

    ushr-long v11, v11, v26

    mul-long v20, v4, v11

    mul-long/2addr v11, v6

    mul-long v4, v4, v18

    mul-long v6, v6, v18

    ushr-long v6, v6, v26

    add-long/2addr v4, v6

    and-long v6, v11, v23

    add-long/2addr v4, v6

    ushr-long v4, v4, v26

    add-long v20, v20, v4

    ushr-long v4, v11, v26

    add-long v20, v20, v4

    const/16 v4, 0x3f

    ushr-long v5, v20, v4

    long-to-int v5, v5

    add-int/lit8 v6, v5, 0x9

    ushr-long v6, v20, v6

    xor-int/lit8 v5, v5, 0x1

    add-int/2addr v1, v5

    const-wide/16 v11, 0x1ff

    and-long v18, v20, v11

    cmp-long v5, v18, v11

    if-eqz v5, :cond_30

    cmp-long v5, v18, v16

    const-wide/16 v11, 0x1

    if-nez v5, :cond_2b

    const-wide/16 v18, 0x3

    and-long v18, v6, v18

    cmp-long v5, v18, v11

    if-nez v5, :cond_2b

    goto :goto_1a

    :cond_2b
    add-long/2addr v6, v11

    ushr-long v5, v6, v27

    const-wide/high16 v18, 0x20000000000000L

    cmp-long v7, v5, v18

    if-ltz v7, :cond_2c

    add-int/lit8 v1, v1, -0x1

    const-wide/high16 v5, 0x10000000000000L

    :cond_2c
    const-wide v18, -0x10000000000001L

    and-long v5, v5, v18

    const-wide/32 v18, 0x3526a

    int-to-long v7, v8

    mul-long v7, v7, v18

    shr-long v7, v7, v25

    move-wide/from16 v18, v11

    const/16 v9, 0x400

    int-to-long v11, v9

    add-long/2addr v7, v11

    int-to-long v11, v4

    add-long/2addr v7, v11

    int-to-long v11, v1

    sub-long/2addr v7, v11

    cmp-long v1, v7, v18

    if-ltz v1, :cond_2f

    const-wide/16 v11, 0x7fe

    cmp-long v1, v7, v11

    if-lez v1, :cond_2d

    goto :goto_19

    :cond_2d
    const/16 v0, 0x34

    shl-long v0, v7, v0

    or-long/2addr v0, v5

    if-eqz v14, :cond_2e

    const-wide/high16 v16, -0x8000000000000000L

    :cond_2e
    or-long v0, v0, v16

    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v0

    double-to-float v0, v0

    int-to-long v1, v10

    shl-long v1, v1, v26

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    and-long v3, v3, v23

    or-long v0, v1, v3

    return-wide v0

    :cond_2f
    :goto_19
    invoke-virtual {v2, v0, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0

    int-to-long v1, v10

    shl-long v1, v1, v26

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    and-long v3, v3, v23

    or-long v0, v1, v3

    return-wide v0

    :cond_30
    :goto_1a
    invoke-virtual {v2, v0, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0

    int-to-long v1, v10

    shl-long v1, v1, v26

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    and-long v3, v3, v23

    or-long v0, v1, v3

    return-wide v0

    :cond_31
    invoke-virtual {v2, v0, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0

    int-to-long v1, v10

    shl-long v1, v1, v26

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    and-long v3, v3, v23

    or-long v0, v1, v3

    return-wide v0
.end method

.method public static declared-synchronized Y()Ljava/net/NetworkInterface;
    .locals 5

    const-class v0, Ls81;

    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    invoke-static {}, Ls81;->S()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v2

    invoke-static {v2}, Ljava/net/NetworkInterface;->getByInetAddress(Ljava/net/InetAddress;)Ljava/net/NetworkInterface;

    move-result-object v2

    invoke-static {v2}, Ls81;->h(Ljava/net/NetworkInterface;)Z

    move-result v3
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    monitor-exit v0

    return-object v2

    :cond_0
    :try_start_1
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/net/NetworkInterface;

    invoke-static {v3}, Ls81;->h(Ljava/net/NetworkInterface;)Z

    move-result v4
    :try_end_1
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v4, :cond_1

    monitor-exit v0

    return-object v3

    :catchall_0
    move-exception v1

    goto :goto_0

    :cond_2
    monitor-exit v0

    return-object v1

    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1

    :catch_0
    monitor-exit v0

    return-object v1
.end method

.method public static Z(Landroid/widget/EdgeEffect;FF)F
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1, p2}, LRY;->c(Landroid/widget/EdgeEffect;FF)F

    move-result p0

    return p0

    :cond_0
    invoke-static {p0, p1, p2}, LQY;->a(Landroid/widget/EdgeEffect;FF)V

    return p1
.end method

.method public static final a(Ljava/lang/String;)LU8;
    .locals 1

    new-instance v0, LU8;

    invoke-static {p0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    invoke-direct {v0, p0}, LU8;-><init>(Ljava/util/Set;)V

    return-object v0
.end method

.method public static a0(LrZ;Ljava/nio/ByteBuffer;IJ)V
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    :goto_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result p2

    if-lez p2, :cond_1

    invoke-interface {p0, p1, p3, p4}, LrZ;->s(Ljava/nio/ByteBuffer;J)I

    move-result p2

    const/4 v1, -0x1

    if-ne p2, v1, :cond_0

    goto :goto_1

    :cond_0
    int-to-long v1, p2

    add-long/2addr p3, v1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result p0

    if-gtz p0, :cond_2

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    return-void

    :cond_2
    new-instance p0, Lt01;

    const-string p1, "ELF file truncated"

    invoke-direct {p0, p1}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final b(Ljava/lang/String;Ls40;Lte0;Lte0;Lte0;Lte0;LXB;I)V
    .locals 14

    move-object/from16 v8, p6

    check-cast v8, LfC;

    const v0, -0x252a198f

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v8, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p7, v0

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v8, v1}, LfC;->d(I)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    move-object/from16 v1, p3

    invoke-virtual {v8, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x800

    goto :goto_2

    :cond_2
    const/16 v3, 0x400

    :goto_2
    or-int/2addr v0, v3

    const v3, 0x12493

    and-int/2addr v3, v0

    const v4, 0x12492

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-eq v3, v4, :cond_3

    move v3, v12

    goto :goto_3

    :cond_3
    move v3, v11

    :goto_3
    and-int/lit8 v4, v0, 0x1

    invoke-virtual {v8, v4, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_9

    const/16 v3, 0x40

    int-to-float v3, v3

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v3

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v3, v13}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v3

    sget-object v4, LyV0;->o:LBn;

    sget-object v5, LLh;->c:LW81;

    const/16 v6, 0x30

    invoke-static {v5, v4, v8, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v4

    iget-wide v5, v8, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v8, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v9, v8, LfC;->S:Z

    if-eqz v9, :cond_4

    invoke-virtual {v8, v7}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_4
    invoke-virtual {v8}, LfC;->m0()V

    :goto_4
    sget-object v7, LTB;->f:LAb;

    invoke-static {v8, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v8, v6, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LTB;->g:LAb;

    invoke-static {v8, v4, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->h:Li3;

    invoke-static {v8, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v4, LTB;->d:LAb;

    invoke-static {v8, v3, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, Ls40;->a:Ls40;

    if-ne p1, v3, :cond_5

    move v3, v12

    goto :goto_5

    :cond_5
    move v3, v11

    :goto_5
    shl-int/lit8 v4, v0, 0x9

    and-int/lit16 v4, v4, 0x1c00

    const/16 v5, 0x1b0

    or-int v9, v5, v4

    const/16 v10, 0x10

    const/4 v5, 0x1

    const/4 v7, 0x0

    move-object v6, p0

    move-object/from16 v4, p2

    invoke-static/range {v3 .. v10}, Ls81;->g(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;LXB;II)V

    sget-object v3, Ls40;->b:Ls40;

    if-ne p1, v3, :cond_6

    move v3, v12

    goto :goto_6

    :cond_6
    move v3, v11

    :goto_6
    const v4, 0x7f080167

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0x70

    or-int/lit16 v9, v0, 0x180

    const/16 v10, 0x8

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v4, v1

    invoke-static/range {v3 .. v10}, Ls81;->g(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;LXB;II)V

    sget-object v0, Ls40;->c:Ls40;

    if-ne p1, v0, :cond_7

    move v3, v12

    goto :goto_7

    :cond_7
    move v3, v11

    :goto_7
    const v0, 0x7f080173

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/16 v9, 0x1b0

    const/16 v10, 0x8

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v4, p4

    invoke-static/range {v3 .. v10}, Ls81;->g(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;LXB;II)V

    float-to-double v0, v13

    const-wide/16 v3, 0x0

    cmpl-double v0, v0, v3

    if-lez v0, :cond_8

    goto :goto_8

    :cond_8
    const-string v0, "invalid weight; must be greater than zero"

    invoke-static {v0}, Lqw0;->a(Ljava/lang/String;)V

    :goto_8
    new-instance v0, LeK0;

    invoke-direct {v0, v13, v12}, LeK0;-><init>(FZ)V

    invoke-static {v8, v0}, LGz0;->q(LXB;Lh11;)V

    const v0, 0x7f0801a2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/16 v9, 0x1b6

    const/16 v10, 0x8

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v4, p5

    invoke-static/range {v3 .. v10}, Ls81;->g(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;LXB;II)V

    invoke-virtual {v8, v12}, LfC;->p(Z)V

    goto :goto_9

    :cond_9
    invoke-virtual {v8}, LfC;->R()V

    :goto_9
    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_a

    new-instance v0, Lq40;

    move-object v1, p0

    move-object v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Lq40;-><init>(Ljava/lang/String;Ls40;Lte0;Lte0;Lte0;Lte0;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static b0(LMB1;Landroid/widget/FrameLayout;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 2

    const-string v0, "Required value was null."

    if-eqz p1, :cond_5

    const/4 v1, 0x1

    if-eq p2, v1, :cond_3

    const/4 v1, 0x2

    if-eq p2, v1, :cond_1

    const/4 p3, 0x3

    if-ne p2, p3, :cond_0

    invoke-interface {p0, p1}, LMB1;->flashScrollIndicators(Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Unsupported command "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " received by "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "."

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    if-eqz p3, :cond_2

    const/4 p2, 0x0

    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    new-instance p3, LOB1;

    invoke-direct {p3, p2}, LOB1;-><init>(Z)V

    invoke-interface {p0, p1, p3}, LMB1;->scrollToEnd(Ljava/lang/Object;LOB1;)V

    return-void

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    if-eqz p3, :cond_4

    invoke-static {p0, p1, p3}, Ls81;->e0(LMB1;Ljava/lang/Object;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final c(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lte0;LXB;I)V
    .locals 39

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v12, p4

    check-cast v12, LfC;

    const v0, -0x3c3614d3

    invoke-virtual {v12, v0}, LfC;->a0(I)LfC;

    move-object/from16 v1, p0

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p5, v0

    invoke-virtual {v12, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    const/16 v7, 0x20

    if-eqz v5, :cond_1

    move v5, v7

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v0, v5

    move-object/from16 v15, p2

    invoke-virtual {v12, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v0, v5

    invoke-virtual {v12, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x800

    goto :goto_3

    :cond_3
    const/16 v5, 0x400

    :goto_3
    or-int/2addr v0, v5

    and-int/lit16 v5, v0, 0x493

    const/16 v9, 0x492

    const/4 v10, 0x0

    if-eq v5, v9, :cond_4

    const/4 v5, 0x1

    goto :goto_4

    :cond_4
    move v5, v10

    :goto_4
    and-int/lit8 v9, v0, 0x1

    invoke-virtual {v12, v9, v5}, LfC;->O(IZ)Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-static {v12}, Lbz0;->V(LXB;)LN30;

    move-result-object v5

    sget-object v9, LRq;->Companion:LPq;

    const v13, 0xdcccccc

    invoke-static {v13}, LyB2;->e(I)J

    move-result-wide v13

    new-instance v8, Lzz;

    invoke-direct {v8, v13, v14}, Lzz;-><init>(J)V

    const v13, 0x4dcccccc    # 4.29496704E8f

    invoke-static {v13}, LyB2;->e(I)J

    move-result-wide v13

    new-instance v11, Lzz;

    invoke-direct {v11, v13, v14}, Lzz;-><init>(J)V

    filled-new-array {v8, v11}, [Lzz;

    move-result-object v8

    invoke-static {v8}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    invoke-static {v9, v8}, LPq;->c(LPq;Ljava/util/List;)LxO0;

    move-result-object v8

    const/high16 v9, 0x3f800000    # 1.0f

    sget-object v11, Le11;->a:Le11;

    invoke-static {v11, v9}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v17

    sget v18, Lv30;->f:F

    sget v21, Lv30;->g:F

    const/16 v22, 0x4

    const/16 v20, 0x0

    move/from16 v19, v18

    invoke-static/range {v17 .. v22}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v9

    int-to-float v7, v7

    invoke-static {v9, v7}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v7

    sget-object v9, LLh;->f:LHh;

    sget-object v13, LyV0;->l:LCn;

    const/16 v14, 0x36

    invoke-static {v9, v13, v12, v14}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v9

    iget-wide v14, v12, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v12, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    sget-object v18, LUB;->S8:LTB;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v6, v12, LfC;->S:Z

    if-eqz v6, :cond_5

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_5
    invoke-virtual {v12}, LfC;->m0()V

    :goto_5
    sget-object v6, LTB;->f:LAb;

    invoke-static {v12, v9, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->e:LAb;

    invoke-static {v12, v15, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    sget-object v15, LTB;->g:LAb;

    invoke-static {v12, v14, v15}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v14, LTB;->h:Li3;

    invoke-static {v12, v14}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v19, v6

    sget-object v6, LTB;->d:LAb;

    invoke-static {v12, v7, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v7, 0x7f0801bb

    invoke-static {v7, v12, v10}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v7

    const/16 v10, 0x56

    int-to-float v10, v10

    const/16 v1, 0x10

    int-to-float v1, v1

    invoke-static {v11, v10, v1}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v10

    move-object/from16 v18, v14

    const/16 v14, 0x78

    move-object/from16 v21, v6

    const/4 v6, 0x0

    move-object/from16 v22, v8

    const/4 v8, 0x0

    move-object/from16 v23, v9

    const/4 v9, 0x0

    move-object/from16 v24, v5

    move-object v5, v7

    move-object v7, v10

    const/4 v10, 0x0

    move-object/from16 v25, v11

    const/4 v11, 0x0

    move-object/from16 v26, v13

    const/16 v13, 0x1b8

    move/from16 v27, v0

    move/from16 v29, v1

    move-object/from16 v32, v18

    move-object/from16 v4, v19

    move-object/from16 v31, v21

    move-object/from16 v28, v22

    move-object/from16 v1, v23

    move-object/from16 v30, v24

    move-object/from16 v33, v25

    move-object/from16 v0, v26

    const/16 v2, 0x36

    invoke-static/range {v5 .. v14}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    move/from16 v34, v13

    sget v5, Lv30;->e:F

    invoke-static {v5}, LLh;->g(F)LJh;

    move-result-object v5

    invoke-static {v5, v0, v12, v2}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v5

    iget-wide v6, v12, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v7

    move-object/from16 v8, v33

    invoke-static {v12, v8}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v10, v12, LfC;->S:Z

    if-eqz v10, :cond_6

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_6
    invoke-virtual {v12}, LfC;->m0()V

    :goto_6
    invoke-static {v12, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v5, v32

    invoke-static {v6, v12, v15, v12, v5}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v6, v31

    invoke-static {v12, v9, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v7, Lv30;->b:F

    invoke-static {v7}, LLh;->g(F)LJh;

    move-result-object v7

    invoke-static {v7, v0, v12, v2}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v0

    iget-wide v9, v12, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v7

    invoke-static {v12, v8}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v10, v12, LfC;->S:Z

    if-eqz v10, :cond_7

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_7
    invoke-virtual {v12}, LfC;->m0()V

    :goto_7
    invoke-static {v12, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2, v12, v15, v12, v5}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v12, v9, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v0, v30

    iget-object v2, v0, LN30;->h:LF92;

    move-object/from16 v33, v8

    sget-wide v7, Li30;->g:J

    and-int/lit8 v9, v27, 0xe

    or-int/lit16 v9, v9, 0x180

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v31, v6

    const/4 v6, 0x0

    move/from16 v24, v9

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    move-object/from16 v23, v12

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    move-object/from16 v16, v15

    const/4 v15, 0x0

    move-object/from16 v18, v16

    const-wide/16 v16, 0x0

    move-object/from16 v19, v18

    const/16 v18, 0x0

    move-object/from16 v20, v19

    const/16 v19, 0x0

    move-object/from16 v21, v20

    const/16 v20, 0x0

    move-object/from16 v22, v21

    const/16 v21, 0x0

    move-object/from16 v35, v5

    move-object/from16 v30, v22

    move-object/from16 v36, v31

    move-object/from16 v5, p0

    move-object/from16 v22, v2

    move-object/from16 v2, v33

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-wide v15, v7

    move-object/from16 v12, v23

    if-nez p1, :cond_8

    const v5, 0x597d2469

    invoke-virtual {v12, v5}, LfC;->Y(I)V

    const/4 v5, 0x0

    invoke-virtual {v12, v5}, LfC;->p(Z)V

    move-wide/from16 v17, v15

    :goto_8
    const/4 v5, 0x1

    goto :goto_9

    :cond_8
    const/4 v5, 0x0

    const v6, 0x597d246a

    invoke-virtual {v12, v6}, LfC;->Y(I)V

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Number;->intValue()I

    move-result v6

    invoke-static {v6, v12, v5}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v6

    move/from16 v7, v29

    invoke-static {v2, v7}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v7

    const/4 v11, 0x0

    const/16 v14, 0x78

    move/from16 v20, v5

    move-object v5, v6

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-wide/from16 v17, v15

    move/from16 v15, v20

    move/from16 v13, v34

    invoke-static/range {v5 .. v14}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    invoke-virtual {v12, v15}, LfC;->p(Z)V

    goto :goto_8

    :goto_9
    invoke-virtual {v12, v5}, LfC;->p(Z)V

    iget-object v0, v0, LN30;->h:LF92;

    shr-int/lit8 v6, v27, 0x6

    const/16 v7, 0xe

    and-int/2addr v6, v7

    or-int/lit16 v6, v6, 0x180

    const/16 v25, 0x0

    const v26, 0xfffa

    move/from16 v24, v6

    const/4 v6, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    move-object/from16 v23, v12

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-wide/from16 v37, v17

    move/from16 v18, v7

    move-wide/from16 v7, v37

    const-wide/16 v16, 0x0

    move/from16 v19, v18

    const/16 v18, 0x0

    move/from16 v20, v19

    const/16 v19, 0x0

    move/from16 v21, v20

    const/16 v20, 0x0

    move/from16 v22, v21

    const/16 v21, 0x0

    move-object/from16 v22, v0

    move v0, v5

    move-object/from16 v5, p2

    invoke-static/range {v5 .. v26}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v12, v23

    const/16 v5, 0x1e

    int-to-float v5, v5

    invoke-static {v2, v5}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v5

    sget-object v6, LyV0;->f:LDn;

    const/4 v15, 0x0

    invoke-static {v15, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v9

    iget-wide v10, v12, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v12, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v13, v12, LfC;->S:Z

    if-eqz v13, :cond_9

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_9
    invoke-virtual {v12}, LfC;->m0()V

    :goto_a
    invoke-static {v12, v9, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v11, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v9, v30

    move-object/from16 v11, v35

    invoke-static {v10, v12, v9, v12, v11}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v10, v36

    invoke-static {v12, v5, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    sget-object v13, Lr30;->g:LSJ1;

    move-object/from16 v14, v28

    const/4 v15, 0x4

    invoke-static {v5, v14, v13, v15}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object v14

    int-to-float v15, v0

    invoke-static {v14, v15}, LH02;->H(Lh11;F)Lh11;

    move-result-object v14

    sget-object v0, LyV0;->b:LDn;

    move-wide/from16 v17, v7

    const/4 v7, 0x0

    invoke-static {v7, v0}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v7, v12, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v12, v14}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    invoke-virtual {v12}, LfC;->c0()V

    move/from16 v19, v15

    iget-boolean v15, v12, LfC;->S:Z

    if-eqz v15, :cond_a

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_b

    :cond_a
    invoke-virtual {v12}, LfC;->m0()V

    :goto_b
    invoke-static {v12, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v8, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7, v12, v9, v12, v11}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v12, v14, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-wide v7, Li30;->b:J

    invoke-static {v5, v7, v8, v13}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v20

    move/from16 v0, v27

    and-int/lit16 v0, v0, 0x1c00

    const/16 v5, 0x800

    if-ne v0, v5, :cond_b

    const/4 v0, 0x1

    goto :goto_c

    :cond_b
    const/4 v0, 0x0

    :goto_c
    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_d

    sget-object v0, LWB;->a:LZ81;

    if-ne v5, v0, :cond_c

    goto :goto_d

    :cond_c
    move-object/from16 v13, p3

    goto :goto_e

    :cond_d
    :goto_d
    new-instance v5, Li;

    const/4 v0, 0x3

    move-object/from16 v13, p3

    invoke-direct {v5, v13, v0}, Li;-><init>(Lte0;I)V

    invoke-virtual {v12, v5}, LfC;->j0(Ljava/lang/Object;)V

    :goto_e
    move-object/from16 v24, v5

    check-cast v24, Lte0;

    const/16 v25, 0xf

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    invoke-static/range {v20 .. v25}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v0

    const/4 v15, 0x0

    invoke-static {v15, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    iget-wide v6, v12, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v7

    invoke-static {v12, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v8, v12, LfC;->S:Z

    if-eqz v8, :cond_e

    invoke-virtual {v12, v3}, LfC;->k(Lte0;)V

    goto :goto_f

    :cond_e
    invoke-virtual {v12}, LfC;->m0()V

    :goto_f
    invoke-static {v12, v5, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v12, v9, v12, v11}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v12, v0, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x7f080172

    const/4 v15, 0x0

    invoke-static {v0, v12, v15}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v5

    const v0, 0x7f1300b1

    invoke-static {v12, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    const/16 v0, 0xe

    int-to-float v0, v0

    invoke-static {v2, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    move/from16 v1, v19

    invoke-static {v0, v1}, LH02;->H(Lh11;F)Lh11;

    move-result-object v7

    const/16 v11, 0xd88

    move-object v10, v12

    move-wide/from16 v8, v17

    invoke-static/range {v5 .. v11}, Luq0;->b(Lhl1;Ljava/lang/String;Lh11;JLXB;I)V

    const/4 v0, 0x1

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    invoke-virtual {v12, v0}, LfC;->p(Z)V

    goto :goto_10

    :cond_f
    move-object v13, v4

    invoke-virtual {v12}, LfC;->R()V

    :goto_10
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_10

    new-instance v0, Lcn;

    const/4 v6, 0x3

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p5

    move-object v4, v13

    invoke-direct/range {v0 .. v6}, Lcn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method

.method public static c0(LMB1;Landroid/widget/FrameLayout;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 3

    const-string v0, "Required value was null."

    if-eqz p1, :cond_5

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x17f88dd8

    if-eq v1, v2, :cond_2

    const v2, 0x1b1bf01

    if-eq v1, v2, :cond_1

    const v2, 0x7a7e8d93

    if-ne v1, v2, :cond_4

    const-string v1, "scrollToEnd"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    new-instance p3, LOB1;

    invoke-direct {p3, p2}, LOB1;-><init>(Z)V

    invoke-interface {p0, p1, p3}, LMB1;->scrollToEnd(Ljava/lang/Object;LOB1;)V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    const-string p3, "flashScrollIndicators"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p0, p1}, LMB1;->flashScrollIndicators(Ljava/lang/Object;)V

    return-void

    :cond_2
    const-string v1, "scrollTo"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    if-eqz p3, :cond_3

    invoke-static {p0, p1, p3}, Ls81;->e0(LMB1;Ljava/lang/Object;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    const-string p3, " received by "

    const-string v0, "."

    const-string v1, "Unsupported command "

    invoke-static {v1, p2, p3, p0, v0}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(Ljj1;Lgz2;Ljava/lang/String;Ljava/lang/String;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;Lte0;LXB;I)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v5, p1

    move-object/from16 v3, p2

    move-object/from16 v11, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v4, p7

    move-object/from16 v10, p9

    const-string v0, "overlayMetricsManager"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "idleController"

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "gameName"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onCloseExpanded"

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onHideOverlay"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onOpenApp"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onEndConnection"

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v0, p11

    check-cast v0, LfC;

    const v2, -0x6c0e9c8b

    invoke-virtual {v0, v2}, LfC;->a0(I)LfC;

    invoke-virtual {v0, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    const/4 v8, 0x4

    if-eqz v2, :cond_0

    move v2, v8

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int v2, p12, v2

    invoke-virtual {v0, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1

    const/16 v12, 0x20

    goto :goto_1

    :cond_1
    const/16 v12, 0x10

    :goto_1
    or-int/2addr v2, v12

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2

    const/16 v12, 0x100

    goto :goto_2

    :cond_2
    const/16 v12, 0x80

    :goto_2
    or-int/2addr v2, v12

    move-object/from16 v12, p3

    invoke-virtual {v0, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_3

    const/16 v13, 0x800

    goto :goto_3

    :cond_3
    const/16 v13, 0x400

    :goto_3
    or-int/2addr v2, v13

    invoke-virtual {v0, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    const/16 v13, 0x4000

    goto :goto_4

    :cond_4
    const/16 v13, 0x2000

    :goto_4
    or-int/2addr v2, v13

    invoke-virtual {v0, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_5

    const/high16 v13, 0x20000

    goto :goto_5

    :cond_5
    const/high16 v13, 0x10000

    :goto_5
    or-int/2addr v2, v13

    invoke-virtual {v0, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_6

    const/high16 v13, 0x100000

    goto :goto_6

    :cond_6
    const/high16 v13, 0x80000

    :goto_6
    or-int/2addr v2, v13

    invoke-virtual {v0, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_7

    const/high16 v13, 0x800000

    goto :goto_7

    :cond_7
    const/high16 v13, 0x400000

    :goto_7
    or-int/2addr v2, v13

    invoke-virtual {v0, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    const/high16 v13, 0x20000000

    goto :goto_8

    :cond_8
    const/high16 v13, 0x10000000

    :goto_8
    or-int/2addr v2, v13

    move-object/from16 v13, p10

    invoke-virtual {v0, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_9

    goto :goto_9

    :cond_9
    const/4 v8, 0x2

    :goto_9
    const v15, 0x12492493

    and-int/2addr v15, v2

    const v14, 0x12492492

    const/16 v16, 0x1

    if-ne v15, v14, :cond_b

    and-int/lit8 v8, v8, 0x3

    const/4 v14, 0x2

    if-eq v8, v14, :cond_a

    goto :goto_a

    :cond_a
    const/4 v8, 0x0

    goto :goto_b

    :cond_b
    :goto_a
    move/from16 v8, v16

    :goto_b
    and-int/lit8 v14, v2, 0x1

    invoke-virtual {v0, v14, v8}, LfC;->O(IZ)Z

    move-result v8

    if-eqz v8, :cond_27

    iget-object v8, v5, Lgz2;->c:Ljava/lang/Object;

    check-cast v8, LuD1;

    invoke-static {v8, v0}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v32

    iget-object v8, v1, Ljj1;->c:LuD1;

    invoke-static {v8, v0}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v31

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LXh1;

    iget-object v8, v8, LXh1;->o:Ljava/lang/String;

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LXh1;

    iget-object v14, v14, LXh1;->n:Ljava/lang/String;

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LXh1;

    iget-object v15, v15, LXh1;->p:Ljava/lang/Integer;

    const-string v18, "--"

    if-eqz v15, :cond_d

    invoke-virtual {v15}, Ljava/lang/Number;->intValue()I

    move-result v15

    const-string v9, "%"

    invoke-static {v15, v9}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_c

    goto :goto_c

    :cond_c
    move-object/from16 v21, v9

    goto :goto_d

    :cond_d
    :goto_c
    move-object/from16 v21, v18

    :goto_d
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v15, LWB;->a:LZ81;

    const/4 v1, 0x0

    if-ne v9, v15, :cond_e

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v9

    invoke-virtual {v0, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    check-cast v9, LV31;

    move-object/from16 v20, v1

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v15, :cond_f

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v1, LV31;

    move-object/from16 v22, v1

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v15, :cond_10

    invoke-static/range {v20 .. v20}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    check-cast v1, LV31;

    move-object/from16 v23, v1

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v15, :cond_11

    sget-object v1, Ls40;->a:Ls40;

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v1, LV31;

    move-object/from16 v24, v1

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v15, :cond_12

    invoke-static/range {v20 .. v20}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    invoke-virtual {v0, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v1, LV31;

    const/high16 v25, 0x70000000

    and-int v2, v2, v25

    const/high16 v3, 0x20000000

    if-ne v2, v3, :cond_13

    move/from16 v2, v16

    goto :goto_e

    :cond_13
    const/4 v2, 0x0

    :goto_e
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_14

    if-ne v3, v15, :cond_15

    :cond_14
    new-instance v3, Ln40;

    const/4 v2, 0x4

    invoke-direct {v3, v10, v2}, Ln40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, Lkotlin/jvm/functions/Function1;

    sget-object v2, LTi2;->a:LTi2;

    invoke-static {v2, v3, v0}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-interface {v9}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf40;

    if-eqz v2, :cond_16

    move/from16 v2, v16

    goto :goto_f

    :cond_16
    const/4 v2, 0x0

    :goto_f
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v15, :cond_17

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v3

    invoke-virtual {v0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    check-cast v3, LV31;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v0, v2}, LfC;->g(Z)Z

    move-result v25

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v25, :cond_19

    if-ne v5, v15, :cond_18

    goto :goto_10

    :cond_18
    move-object/from16 v6, v20

    goto :goto_11

    :cond_19
    :goto_10
    new-instance v5, Ldi1;

    move-object/from16 v6, v20

    invoke-direct {v5, v2, v3, v6}, Ldi1;-><init>(ZLV31;LyF;)V

    invoke-virtual {v0, v5}, LfC;->j0(Ljava/lang/Object;)V

    :goto_11
    check-cast v5, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v4, v5}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v9}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf40;

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v15, :cond_1a

    new-instance v4, Lei1;

    invoke-direct {v4, v9, v1, v6}, Lei1;-><init>(LV31;LV31;LyF;)V

    invoke-virtual {v0, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v3, v4}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-eqz v2, :cond_1b

    const/high16 v4, 0x3f800000    # 1.0f

    goto :goto_12

    :cond_1b
    const/4 v4, 0x0

    :goto_12
    const/16 v5, 0x12c

    sget-object v6, LPY;->a:LRH;

    move/from16 v17, v2

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v5, v2, v6, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    const-string v5, "sessionEndDialog"

    const/16 v6, 0xc00

    invoke-static {v4, v3, v5, v0, v6}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object v33

    if-nez v17, :cond_1d

    invoke-interface/range {v33 .. v33}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const v4, 0x38d1b717    # 1.0E-4f

    cmpl-float v3, v3, v4

    if-lez v3, :cond_1c

    goto :goto_13

    :cond_1c
    move v3, v2

    goto :goto_14

    :cond_1d
    :goto_13
    move/from16 v3, v16

    :goto_14
    invoke-interface {v9}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf40;

    if-nez v2, :cond_1e

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf40;

    :cond_1e
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v5

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_1f

    if-ne v6, v15, :cond_20

    :cond_1f
    new-instance v6, Lfi1;

    const/4 v5, 0x0

    invoke-direct {v6, v3, v1, v5}, Lfi1;-><init>(ZLV31;LyF;)V

    invoke-virtual {v0, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_20
    check-cast v6, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v4, v6}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXh1;

    iget v1, v1, LXh1;->l:I

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LXh1;

    iget v4, v4, LXh1;->m:I

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LXh1;

    iget-object v5, v5, LXh1;->a:Lvj1;

    iget-object v5, v5, Lvj1;->e:Ljava/lang/String;

    const v6, 0x7f13013c

    invoke-static {v0, v6}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LXh1;

    iget-object v6, v6, LXh1;->c:Lvj1;

    iget-object v6, v6, Lvj1;->e:Ljava/lang/String;

    if-nez v6, :cond_21

    const-string v6, "--%"

    :cond_21
    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LXh1;

    iget-object v15, v15, LXh1;->c:Lvj1;

    iget-object v15, v15, Lvj1;->a:Ljava/lang/Integer;

    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v0

    move-object/from16 v0, v16

    check-cast v0, LXh1;

    iget-object v0, v0, LXh1;->a:Lvj1;

    iget-object v0, v0, Lvj1;->e:Ljava/lang/String;

    if-nez v0, :cond_22

    move-object/from16 v20, v18

    goto :goto_15

    :cond_22
    move-object/from16 v20, v0

    :goto_15
    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXh1;

    iget-object v0, v0, LXh1;->b:Lvj1;

    iget-object v0, v0, Lvj1;->e:Ljava/lang/String;

    if-nez v0, :cond_23

    move-object/from16 v27, v18

    goto :goto_16

    :cond_23
    move-object/from16 v27, v0

    :goto_16
    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXh1;

    iget-object v0, v0, LXh1;->f:Lvj1;

    iget-object v0, v0, Lvj1;->e:Ljava/lang/String;

    if-nez v0, :cond_24

    move-object/from16 v26, v18

    goto :goto_17

    :cond_24
    move-object/from16 v26, v0

    :goto_17
    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXh1;

    iget-object v0, v0, LXh1;->g:Lvj1;

    iget-object v0, v0, Lvj1;->e:Ljava/lang/String;

    if-nez v0, :cond_25

    move-object/from16 v28, v18

    goto :goto_18

    :cond_25
    move-object/from16 v28, v0

    :goto_18
    invoke-interface/range {v31 .. v31}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXh1;

    iget-object v0, v0, LXh1;->e:Lvj1;

    iget-object v0, v0, Lvj1;->e:Ljava/lang/String;

    if-nez v0, :cond_26

    move-object/from16 v25, v18

    goto :goto_19

    :cond_26
    move-object/from16 v25, v0

    :goto_19
    sget-object v0, Le11;->a:Le11;

    move/from16 v16, v1

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v0}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v34

    new-instance v0, Lai1;

    move-object/from16 v29, p0

    move-object v1, v2

    move-object/from16 v19, v7

    move-object v7, v10

    move-object/from16 v30, v13

    move-object/from16 v18, v14

    move-object/from16 v35, v17

    move-object/from16 v14, v24

    move-object/from16 v2, p2

    move-object/from16 v13, p8

    move/from16 v24, v4

    move-object v10, v8

    move-object/from16 v17, v9

    move-object v9, v15

    move-object/from16 v15, v23

    move-object/from16 v4, p7

    move-object v8, v6

    move/from16 v23, v16

    move-object/from16 v16, v22

    move-object/from16 v6, p5

    move/from16 v22, v5

    move-object/from16 v5, p1

    invoke-direct/range {v0 .. v33}, Lai1;-><init>(Lf40;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lgz2;Lte0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lte0;Ljava/lang/String;Lte0;LV31;LV31;LV31;LV31;Ljava/lang/String;Lte0;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljj1;Lte0;LV31;LV31;Ld02;)V

    const v1, -0x26a18421

    move-object/from16 v4, v35

    invoke-static {v1, v0, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xc06

    const/4 v6, 0x6

    const/4 v2, 0x0

    move-object/from16 v1, v34

    invoke-static/range {v1 .. v6}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    goto :goto_1a

    :cond_27
    move-object v4, v0

    invoke-virtual {v4}, LfC;->R()V

    :goto_1a
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_28

    new-instance v0, Lci1;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p12

    invoke-direct/range {v0 .. v12}, Lci1;-><init>(Ljj1;Lgz2;Ljava/lang/String;Ljava/lang/String;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;Lte0;I)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_28
    return-void
.end method

.method public static final d0(Ldg2;LUd;)Ldg2;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LYd;->a(Ldg2;)LUd;

    move-result-object v0

    if-ne v0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object v0, LYd;->b:Ly80;

    sget-object v1, LYd;->a:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0, p0, v1}, Ly80;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXd;

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lej;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, p0, Lej;->a:Lai;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LXd;

    invoke-static {v4, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    iget-object v1, p0, Lej;->a:Lai;

    invoke-virtual {v1}, Lai;->a()I

    move-result v1

    if-ne v0, v1, :cond_4

    :goto_1
    move-object v0, p0

    goto :goto_2

    :cond_4
    sget-object v0, Ldg2;->b:LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object v0

    :goto_2
    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    move-object p0, v0

    :cond_6
    :goto_3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-interface {p1}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_4

    :cond_7
    new-instance v0, LXd;

    invoke-direct {v0, p1}, LXd;-><init>(LUd;)V

    sget-object p1, Ldg2;->b:LhJ1;

    const-class v1, LXd;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v1}, LXD0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, LhJ1;->h(Ljava/lang/String;)I

    move-result p1

    iget-object v1, p0, Lej;->a:Lai;

    invoke-virtual {v1, p1}, Lai;->get(I)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_8

    :goto_4
    return-object p0

    :cond_8
    invoke-virtual {p0}, Lej;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_9

    new-instance p0, Ldg2;

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1}, Ldg2;-><init>(Ljava/util/List;)V

    return-object p0

    :cond_9
    invoke-static {p0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/util/Collection;

    invoke-static {p0, v0}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-static {p0}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object p0

    return-object p0
.end method

.method public static final e(LV31;Z)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public static e0(LMB1;Ljava/lang/Object;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 3

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    const/4 v1, 0x1

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v1

    double-to-float v1, v1

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    const/4 v2, 0x2

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result p2

    new-instance v2, LNB1;

    invoke-direct {v2, v0, v1, p2}, LNB1;-><init>(IIZ)V

    invoke-interface {p0, p1, v2}, LMB1;->scrollTo(Ljava/lang/Object;LNB1;)V

    return-void
.end method

.method public static final f(Lfh0;ILwB;LXB;II)V
    .locals 8

    check-cast p3, LfC;

    const v0, -0x60766059

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    or-int/lit8 v1, p4, 0x6

    goto :goto_1

    :cond_0
    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x4

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, p4

    :goto_1
    or-int/lit8 v2, v1, 0x30

    and-int/lit8 v3, p5, 0x4

    if-eqz v3, :cond_2

    or-int/lit16 v1, v1, 0x1b0

    goto :goto_3

    :cond_2
    invoke-virtual {p3, p1}, LfC;->d(I)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x100

    goto :goto_2

    :cond_3
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v1, v2

    :goto_3
    and-int/lit16 v1, v1, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_5

    invoke-virtual {p3}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_5

    :cond_4
    invoke-virtual {p3}, LfC;->R()V

    :goto_4
    move-object v3, p0

    move v4, p1

    goto :goto_7

    :cond_5
    :goto_5
    if-eqz v0, :cond_6

    sget-object p0, Ldh0;->a:Ldh0;

    :cond_6
    const/4 v0, 0x0

    if-eqz v3, :cond_7

    move p1, v0

    :cond_7
    sget-object v1, LfK1;->b:LfK1;

    const v2, 0x227c4e56

    invoke-virtual {p3, v2}, LfC;->Z(I)V

    const v2, -0x20ad3f64

    invoke-virtual {p3, v2}, LfC;->Z(I)V

    iget-object v2, p3, LfC;->a:LG;

    instance-of v2, v2, Lxh;

    if-eqz v2, :cond_a

    invoke-virtual {p3}, LfC;->W()V

    iget-boolean v2, p3, LfC;->S:Z

    if-eqz v2, :cond_8

    invoke-virtual {p3, v1}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_8
    invoke-virtual {p3}, LfC;->m0()V

    :goto_6
    sget-object v1, Lnr0;->M:Lnr0;

    invoke-static {p3, p0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v1, Lm7;

    invoke-direct {v1, p1}, Lm7;-><init>(I)V

    sget-object v2, LgK1;->j:LgK1;

    invoke-static {p3, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v1, Lk7;

    invoke-direct {v1, v0}, Lk7;-><init>(I)V

    sget-object v2, LgK1;->k:LgK1;

    invoke-static {p3, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v1, 0x36

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LlK1;->a:LlK1;

    invoke-virtual {p2, v2, p3, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x1

    invoke-virtual {p3, v1}, LfC;->p(Z)V

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    invoke-virtual {p3, v0}, LfC;->p(Z)V

    goto :goto_4

    :goto_7
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p0

    if-eqz p0, :cond_9

    new-instance v2, LhK1;

    move-object v5, p2

    move v6, p4

    move v7, p5

    invoke-direct/range {v2 .. v7}, LhK1;-><init>(Lfh0;ILwB;II)V

    iput-object v2, p0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void

    :cond_a
    invoke-static {}, Lrh0;->B()V

    const/4 p0, 0x0

    throw p0
.end method

.method public static f0(Ljava/lang/Object;)Ljava/util/Set;
    .locals 1

    invoke-static {p0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p0

    const-string v0, "singleton(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final g(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;LXB;II)V
    .locals 21

    move/from16 v1, p0

    move/from16 v3, p2

    move/from16 v6, p6

    move-object/from16 v14, p5

    check-cast v14, LfC;

    const v0, 0x66ff86fb

    invoke-virtual {v14, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v14, v1}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v6

    goto :goto_1

    :cond_1
    move v0, v6

    :goto_1
    and-int/lit8 v2, v6, 0x30

    move-object/from16 v12, p1

    if-nez v2, :cond_3

    invoke-virtual {v14, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v6, 0x180

    if-nez v2, :cond_5

    invoke-virtual {v14, v3}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit8 v2, p7, 0x8

    if-eqz v2, :cond_7

    or-int/lit16 v0, v0, 0xc00

    :cond_6
    move-object/from16 v5, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v5, v6, 0xc00

    if-nez v5, :cond_6

    move-object/from16 v5, p3

    invoke-virtual {v14, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x800

    goto :goto_4

    :cond_8
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v0, v7

    :goto_5
    and-int/lit8 v7, p7, 0x10

    if-eqz v7, :cond_a

    or-int/lit16 v0, v0, 0x6000

    :cond_9
    move-object/from16 v8, p4

    goto :goto_7

    :cond_a
    and-int/lit16 v8, v6, 0x6000

    if-nez v8, :cond_9

    move-object/from16 v8, p4

    invoke-virtual {v14, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_b

    const/16 v9, 0x4000

    goto :goto_6

    :cond_b
    const/16 v9, 0x2000

    :goto_6
    or-int/2addr v0, v9

    :goto_7
    and-int/lit16 v9, v0, 0x2493

    const/16 v10, 0x2492

    if-eq v9, v10, :cond_c

    const/4 v9, 0x1

    goto :goto_8

    :cond_c
    const/4 v9, 0x0

    :goto_8
    and-int/lit8 v10, v0, 0x1

    invoke-virtual {v14, v10, v9}, LfC;->O(IZ)Z

    move-result v9

    if-eqz v9, :cond_1e

    if-eqz v2, :cond_d

    const-string v2, ""

    goto :goto_9

    :cond_d
    move-object v2, v5

    :goto_9
    if-eqz v7, :cond_e

    const/4 v5, 0x0

    goto :goto_a

    :cond_e
    move-object v5, v8

    :goto_a
    sget-object v7, LP8;->b:LD02;

    invoke-virtual {v14, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/content/Context;

    const/high16 v8, 0x3f000000    # 0.5f

    if-eqz v1, :cond_f

    sget-wide v9, Li30;->g:J

    goto :goto_b

    :cond_f
    sget-wide v9, Li30;->g:J

    invoke-static {v8, v9, v10}, Lzz;->b(FJ)J

    move-result-wide v9

    :goto_b
    if-eqz v1, :cond_10

    const/high16 v8, 0x3f800000    # 1.0f

    :cond_10
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    sget-object v15, LWB;->a:LZ81;

    if-ne v13, v15, :cond_11

    invoke-static {v14}, Lvk;->d(LfC;)Lt31;

    move-result-object v13

    :cond_11
    check-cast v13, Ls31;

    const/16 v11, 0x40

    int-to-float v11, v11

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v11}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v11

    if-eqz v1, :cond_12

    move-object/from16 p3, v5

    sget-wide v5, Li30;->g:J

    const/high16 v1, 0x3e800000    # 0.25f

    invoke-static {v1, v5, v6}, Lzz;->b(FJ)J

    move-result-wide v5

    goto :goto_c

    :cond_12
    move-object/from16 p3, v5

    sget-wide v5, Lzz;->f:J

    :goto_c
    sget-object v1, LeM;->d:Lcl0;

    invoke-static {v11, v5, v6, v1}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v1

    const/4 v11, 0x0

    move v5, v8

    move-object v8, v13

    const/16 v13, 0x1c

    move-wide/from16 v17, v9

    const/4 v9, 0x0

    const/4 v10, 0x0

    move v6, v5

    move-object v5, v7

    move-wide/from16 v19, v17

    move-object v7, v1

    const/4 v1, 0x0

    invoke-static/range {v7 .. v13}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v7

    sget-object v8, LyV0;->f:LDn;

    invoke-static {v1, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    iget-wide v9, v14, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v14}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v14, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LTB;->b:LQC;

    invoke-virtual {v14}, LfC;->c0()V

    iget-boolean v12, v14, LfC;->S:Z

    if-eqz v12, :cond_13

    invoke-virtual {v14, v11}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_13
    invoke-virtual {v14}, LfC;->m0()V

    :goto_d
    sget-object v11, LTB;->f:LAb;

    invoke-static {v14, v8, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v14, v10, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sget-object v9, LTB;->g:LAb;

    invoke-static {v14, v8, v9}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->h:Li3;

    invoke-static {v14, v8}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v8, LTB;->d:LAb;

    invoke-static {v14, v7, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v7, 0x5

    const/16 v8, 0x1c

    if-eqz v3, :cond_1c

    const v9, 0x34716bbb

    invoke-virtual {v14, v9}, LfC;->Y(I)V

    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_1b

    const v7, 0x3471fadd

    invoke-virtual {v14, v7}, LfC;->Y(I)V

    int-to-float v7, v8

    invoke-static {v4, v7}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v4

    invoke-virtual {v14, v6}, LfC;->c(F)Z

    move-result v7

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_14

    if-ne v8, v15, :cond_15

    :cond_14
    new-instance v8, Ll30;

    const/4 v7, 0x3

    invoke-direct {v8, v6, v7}, Ll30;-><init>(FI)V

    invoke-virtual {v14, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_15
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-static {v4, v8}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v8

    invoke-virtual {v14, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_16

    if-ne v6, v15, :cond_17

    :cond_16
    new-instance v6, LdI0;

    const/4 v4, 0x1

    invoke-direct {v6, v5, v4}, LdI0;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v14, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    move-object v7, v6

    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v14, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit16 v0, v0, 0x1c00

    const/16 v6, 0x800

    if-ne v0, v6, :cond_18

    const/4 v11, 0x1

    goto :goto_e

    :cond_18
    move v11, v1

    :goto_e
    or-int v0, v4, v11

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_19

    if-ne v4, v15, :cond_1a

    :cond_19
    new-instance v4, Li40;

    const/4 v0, 0x1

    invoke-direct {v4, v5, v2, v0}, Li40;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    invoke-virtual {v14, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1a
    move-object v9, v4

    check-cast v9, Lkotlin/jvm/functions/Function1;

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v10, v14

    invoke-static/range {v7 .. v12}, Lpe0;->b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V

    invoke-virtual {v14, v1}, LfC;->p(Z)V

    const/4 v0, 0x1

    goto :goto_f

    :cond_1b
    const v0, 0x34808850

    invoke-virtual {v14, v0}, LfC;->Y(I)V

    const v0, 0x7f080193

    invoke-static {v0, v14, v1}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v0

    int-to-float v5, v8

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v9

    new-instance v13, LPo;

    move-wide/from16 v5, v19

    invoke-direct {v13, v5, v6, v7}, LPo;-><init>(JI)V

    const/16 v15, 0x1b8

    const/16 v16, 0x38

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v7, v0

    const/4 v0, 0x1

    invoke-static/range {v7 .. v16}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    invoke-virtual {v14, v1}, LfC;->p(Z)V

    :goto_f
    invoke-virtual {v14, v1}, LfC;->p(Z)V

    goto :goto_11

    :cond_1c
    move-wide/from16 v5, v19

    const/4 v9, 0x1

    if-eqz p3, :cond_1d

    const v10, 0x34860617

    invoke-virtual {v14, v10}, LfC;->Y(I)V

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Integer;->intValue()I

    move-result v10

    shr-int/lit8 v0, v0, 0xc

    and-int/lit8 v0, v0, 0xe

    invoke-static {v10, v14, v0}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v0

    int-to-float v8, v8

    invoke-static {v4, v8}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v4

    new-instance v13, LPo;

    invoke-direct {v13, v5, v6, v7}, LPo;-><init>(JI)V

    const/16 v15, 0x1b8

    const/16 v16, 0x38

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v7, v0

    move v0, v9

    move-object v9, v4

    invoke-static/range {v7 .. v16}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    :goto_10
    invoke-virtual {v14, v1}, LfC;->p(Z)V

    goto :goto_11

    :cond_1d
    move v0, v9

    const v4, 0x335dd54d

    invoke-virtual {v14, v4}, LfC;->Y(I)V

    goto :goto_10

    :goto_11
    invoke-virtual {v14, v0}, LfC;->p(Z)V

    move-object/from16 v5, p3

    move-object v4, v2

    goto :goto_12

    :cond_1e
    invoke-virtual {v14}, LfC;->R()V

    move-object v4, v5

    move-object v5, v8

    :goto_12
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1f

    new-instance v0, Lbi1;

    move/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v6, p6

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Lbi1;-><init>(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;II)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1f
    return-void
.end method

.method public static final g0(LEg2;)LtI0;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    const-string v1, "getContainingDeclaration(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, v0, LAx;

    const-string v2, "getUpperBounds(...)"

    const-string v3, "getTypeConstructor(...)"

    const/16 v4, 0xa

    if-eqz v1, :cond_1

    check-cast v0, LAx;

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    const-string v1, "getParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LEg2;

    invoke-interface {v4}, Lzx;->o()Lig2;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LIR;->e(LlM;)LhI0;

    move-result-object p0

    invoke-static {v1, v0, p0}, Ls81;->l(Ljava/util/ArrayList;Ljava/util/List;LhI0;)LtI0;

    move-result-object p0

    return-object p0

    :cond_1
    instance-of v1, v0, LWe0;

    if-eqz v1, :cond_3

    check-cast v0, LWe0;

    invoke-interface {v0}, Lkt;->getTypeParameters()Ljava/util/List;

    move-result-object v0

    const-string v1, "getTypeParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LEg2;

    invoke-interface {v4}, Lzx;->o()Lig2;

    move-result-object v4

    invoke-static {v4, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LIR;->e(LlM;)LhI0;

    move-result-object p0

    invoke-static {v1, v0, p0}, Ls81;->l(Ljava/util/ArrayList;Ljava/util/List;LhI0;)LtI0;

    move-result-object p0

    return-object p0

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unsupported descriptor type to build star projection type based on type parameters of it"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static declared-synchronized h(Ljava/net/NetworkInterface;)Z
    .locals 3

    const-class v0, Ls81;

    monitor-enter v0

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    :try_start_0
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->isUp()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->isLoopback()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->isVirtual()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getHardwareAddress()[B

    move-result-object p0

    if-eqz p0, :cond_0

    array-length p0, p0
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x6

    if-ne p0, v2, :cond_0

    monitor-exit v0

    const/4 p0, 0x1

    return p0

    :catchall_0
    move-exception p0

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0

    :catch_0
    monitor-exit v0

    return v1

    :cond_0
    monitor-exit v0

    return v1
.end method

.method public static final h0(LRc0;LRc0;)LRc0;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LRc0;->a:LSc0;

    const-string v1, "prefix"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p1, LRc0;->a:LSc0;

    invoke-virtual {p0, p1}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LSc0;->c()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, v0, LSc0;->a:Ljava/lang/String;

    iget-object v3, v1, LSc0;->a:Ljava/lang/String;

    const/4 v4, 0x0

    invoke-static {v2, v3, v4}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x2e

    if-ne v2, v3, :cond_4

    :goto_0
    invoke-virtual {v1}, LSc0;->c()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p1}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    sget-object p0, LRc0;->c:LRc0;

    return-object p0

    :cond_3
    new-instance p0, LRc0;

    iget-object p1, v0, LSc0;->a:Ljava/lang/String;

    iget-object v0, v1, LSc0;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    const-string v0, "substring(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LRc0;-><init>(Ljava/lang/String;)V

    :cond_4
    :goto_1
    return-object p0
.end method

.method public static final i(Landroid/content/Context;ILjava/lang/String;)Ljg;
    .locals 20

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    move/from16 v2, p1

    move-object/from16 v3, p2

    :try_start_0
    invoke-virtual {v0, v3, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v3, Ljg;

    invoke-virtual {v2, v0}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v0}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const-string v5, ""

    if-nez v0, :cond_0

    goto/16 :goto_9

    :cond_0
    instance-of v6, v0, Landroid/graphics/drawable/BitmapDrawable;

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v6, :cond_1

    move-object v6, v0

    check-cast v6, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v6}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v6

    if-eqz v6, :cond_1

    :goto_0
    move-object v12, v6

    goto :goto_3

    :cond_1
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v6

    if-lez v6, :cond_3

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v6

    if-gtz v6, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v6

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v9

    sget-object v10, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v6, v9, v10}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    goto :goto_2

    :cond_3
    :goto_1
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v7, v7, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    :goto_2
    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, Landroid/graphics/Canvas;

    invoke-direct {v9, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v9}, Landroid/graphics/Canvas;->getWidth()I

    move-result v10

    invoke-virtual {v9}, Landroid/graphics/Canvas;->getHeight()I

    move-result v11

    invoke-virtual {v0, v8, v8, v10, v11}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v0, v9}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_0

    :goto_3
    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v15

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v19

    mul-int v0, v15, v19

    new-array v13, v0, [I

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v14, 0x0

    move/from16 v18, v15

    invoke-virtual/range {v12 .. v19}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    move/from16 v0, v19

    const/4 v6, -0x1

    move v11, v0

    move v9, v6

    move v14, v8

    move v10, v15

    :goto_4
    if-ge v14, v0, :cond_9

    move v1, v8

    const/16 p0, 0x0

    :goto_5
    if-ge v1, v15, :cond_8

    mul-int v16, v14, v15

    add-int v16, v16, v1

    aget v16, v13, v16

    move/from16 p1, v7

    ushr-int/lit8 v7, v16, 0x18

    and-int/lit16 v7, v7, 0xff

    if-lez v7, :cond_7

    if-ge v1, v10, :cond_4

    move v10, v1

    :cond_4
    if-le v1, v6, :cond_5

    move v6, v1

    :cond_5
    if-ge v14, v11, :cond_6

    move v11, v14

    :cond_6
    if-le v14, v9, :cond_7

    move v9, v14

    :cond_7
    add-int/lit8 v1, v1, 0x1

    move/from16 v7, p1

    goto :goto_5

    :cond_8
    move/from16 p1, v7

    add-int/lit8 v14, v14, 0x1

    goto :goto_4

    :cond_9
    move/from16 p1, v7

    const/16 p0, 0x0

    const/4 v0, 0x3

    const/4 v1, 0x2

    if-lt v6, v10, :cond_b

    if-ge v9, v11, :cond_a

    goto :goto_6

    :cond_a
    const/4 v7, 0x4

    new-array v7, v7, [I

    aput v10, v7, v8

    aput v11, v7, p1

    aput v6, v7, v1

    aput v9, v7, v0

    goto :goto_7

    :cond_b
    :goto_6
    move-object/from16 v7, p0

    :goto_7
    if-nez v7, :cond_c

    move-object/from16 v1, p0

    goto :goto_8

    :cond_c
    aget v6, v7, v8

    aget v9, v7, p1

    aget v1, v7, v1

    sub-int/2addr v1, v6

    add-int/lit8 v1, v1, 0x1

    aget v0, v7, v0

    sub-int/2addr v0, v9

    add-int/lit8 v0, v0, 0x1

    invoke-static {v12, v6, v9, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v1

    :goto_8
    if-nez v1, :cond_d

    goto :goto_9

    :cond_d
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    sget-object v5, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v6, 0x64

    invoke-virtual {v1, v5, v6, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    invoke-static {v0, v8}, Landroid/util/Base64;->encode([BI)[B

    move-result-object v0

    const-string v1, "encode(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lfw;->a:Ljava/nio/charset/Charset;

    new-instance v5, Ljava/lang/String;

    invoke-direct {v5, v0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    const-string v0, "data:image/png;base64,"

    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :goto_9
    iget-object v0, v2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const-string v1, "packageName"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v3, v4, v5, v0}, Ljg;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v3

    :catch_0
    const/16 p0, 0x0

    return-object p0
.end method

.method public static final i0(LOB0;Ljava/lang/String;)V
    .locals 3

    const-string v0, "element"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkotlinx/serialization/json/internal/JsonEncodingException;

    const-string v1, "Class with serial name "

    const-string v2, " cannot be serialized polymorphically because it is represented as "

    invoke-static {v1, p1, v2}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, p0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p0

    invoke-interface {p0}, LXD0;->i()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it."

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Lkotlinx/serialization/json/internal/JsonEncodingException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final j(LXq0;)Landroid/graphics/Bitmap;
    .locals 1

    instance-of v0, p0, LG9;

    if-eqz v0, :cond_0

    check-cast p0, LG9;

    iget-object p0, p0, LG9;->a:Landroid/graphics/Bitmap;

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Unable to obtain android.graphics.Bitmap"

    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final j0(I)Landroid/graphics/Bitmap$Config;
    .locals 1

    if-nez p0, :cond_0

    sget-object p0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    sget-object p0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    return-object p0

    :cond_1
    const/4 v0, 0x2

    if-ne p0, v0, :cond_2

    sget-object p0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    return-object p0

    :cond_2
    const/4 v0, 0x3

    if-ne p0, v0, :cond_3

    sget-object p0, Landroid/graphics/Bitmap$Config;->RGBA_F16:Landroid/graphics/Bitmap$Config;

    return-object p0

    :cond_3
    const/4 v0, 0x4

    if-ne p0, v0, :cond_4

    sget-object p0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    return-object p0

    :cond_4
    sget-object p0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    return-object p0
.end method

.method public static k(LaS1;)LaS1;
    .locals 1

    iget-object v0, p0, LaS1;->a:LGV0;

    invoke-virtual {v0}, LGV0;->b()LGV0;

    iget v0, v0, LGV0;->i:I

    if-lez v0, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LaS1;->b:LaS1;

    return-object p0
.end method

.method public static final k0(LUd;)Ldg2;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LUd;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Ldg2;->b:LhJ1;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Ldg2;->c:Ldg2;

    return-object p0

    :cond_0
    sget-object v0, Ldg2;->b:LhJ1;

    new-instance v1, LXd;

    invoke-direct {v1, p0}, LXd;-><init>(LUd;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object p0

    return-object p0
.end method

.method public static final l(Ljava/util/ArrayList;Ljava/util/List;LhI0;)LtI0;
    .locals 2

    new-instance v0, LJZ1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LJZ1;-><init>(Ljava/lang/Object;I)V

    new-instance p0, LQg2;

    invoke-direct {p0, v0}, LQg2;-><init>(LOg2;)V

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    sget-object v0, LRl2;->e:LRl2;

    invoke-virtual {p0, p1, v0}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object p0

    if-nez p0, :cond_0

    invoke-virtual {p2}, LhI0;->n()LKU1;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public static final l0(LlM;)Ljava/lang/Class;
    .locals 4

    instance-of v0, p0, Ldx;

    if-eqz v0, :cond_1

    invoke-static {p0}, Lxw0;->b(LlM;)Z

    move-result v0

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Ldx;

    invoke-static {v0}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object v1

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    new-instance v1, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Class object for the class "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v0}, LlM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " cannot be found (classId="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast p0, Lzx;

    invoke-static {p0}, LIR;->f(Lzx;)Lkx;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, LpI0;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final m(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    const-string v0, "raw"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-static {v3}, Ljava/lang/Character;->toLowerCase(C)C

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final m0(LtI0;)Ljava/lang/Class;
    .locals 2

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    invoke-static {v0}, Ls81;->l0(LlM;)Ljava/lang/Class;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p0}, LUg2;->e(LtI0;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p0}, Lxw0;->i(LtI0;)LKU1;

    move-result-object p0

    if-nez p0, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p0}, LUg2;->e(LtI0;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-static {p0}, LhI0;->G(LtI0;)Z

    move-result p0

    if-nez p0, :cond_3

    :goto_0
    return-object v0

    :cond_3
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final n(LtB0;LAQ1;)Ljava/lang/String;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LAQ1;->getAnnotations()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/annotation/Annotation;

    instance-of v1, v0, LDB0;

    if-eqz v1, :cond_0

    check-cast v0, LDB0;

    invoke-interface {v0}, LDB0;->discriminator()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    iget-object p0, p0, LtB0;->a:LEB0;

    iget-object p0, p0, LEB0;->g:Ljava/lang/String;

    return-object p0
.end method

.method public static n0(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x41

    if-lt v2, v3, :cond_2

    const/16 v4, 0x5a

    if-gt v2, v4, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :goto_1
    if-ge v1, v0, :cond_1

    aget-char v2, p0, v1

    if-lt v2, v3, :cond_0

    if-gt v2, v4, :cond_0

    xor-int/lit8 v2, v2, 0x20

    int-to-char v2, v2

    aput-char v2, p0, v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-object p0
.end method

.method public static final o(Lh11;Ls31;LHu0;ZLqJ1;Lte0;)Lh11;
    .locals 9

    instance-of v0, p2, LNu0;

    const/4 v6, 0x0

    if-eqz v0, :cond_0

    move-object v3, p2

    check-cast v3, LNu0;

    new-instance v1, LKx;

    const/4 v4, 0x0

    move-object v2, p1

    move v5, p3

    move-object v7, p4

    move-object v8, p5

    invoke-direct/range {v1 .. v8}, LKx;-><init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    goto :goto_0

    :cond_0
    move-object v2, p1

    move v5, p3

    move-object v7, p4

    move-object v8, p5

    if-nez p2, :cond_1

    new-instance v1, LKx;

    const/4 v4, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v1 .. v8}, LKx;-><init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    goto :goto_0

    :cond_1
    sget-object p1, Le11;->a:Le11;

    if-eqz v2, :cond_2

    invoke-static {p1, v2, p2}, LJu0;->a(Lh11;LSx0;LHu0;)Lh11;

    move-result-object p1

    new-instance v1, LKx;

    const/4 v4, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v1 .. v8}, LKx;-><init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    invoke-interface {p1, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    goto :goto_0

    :cond_2
    new-instance p3, LLx;

    invoke-direct {p3, p2, v5, v7, v8}, LLx;-><init>(LHu0;ZLqJ1;Lte0;)V

    invoke-static {p1, p3}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v1

    :goto_0
    invoke-interface {p0, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static o0(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x61

    if-lt v2, v3, :cond_2

    const/16 v4, 0x7a

    if-gt v2, v4, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :goto_1
    if-ge v1, v0, :cond_1

    aget-char v2, p0, v1

    if-lt v2, v3, :cond_0

    if-gt v2, v4, :cond_0

    xor-int/lit8 v2, v2, 0x20

    int-to-char v2, v2

    aput-char v2, p0, v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-object p0
.end method

.method public static synthetic p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;
    .locals 6

    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x1

    :cond_0
    move v3, p3

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_1

    const/4 p4, 0x0

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p4

    move-object v5, p5

    invoke-static/range {v0 .. v5}, Ls81;->o(Lh11;Ls31;LHu0;ZLqJ1;Lte0;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static q(Lh11;Lte0;I)Lh11;
    .locals 1

    const/4 v0, 0x1

    and-int/2addr p2, v0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    new-instance p2, LHa;

    invoke-direct {p2, v0, p1}, LHa;-><init>(ZLte0;)V

    new-instance p1, LVB;

    invoke-direct {p1, p2}, LVB;-><init>(LHe0;)V

    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static q0(Landroid/os/Parcel;Landroid/os/Parcelable;)V
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    invoke-interface {p1, p0, v0}, Landroid/os/Parcelable;->writeToParcel(Landroid/os/Parcel;I)V

    return-void

    :cond_0
    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method

.method public static r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;
    .locals 8

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    :cond_0
    move v4, p1

    and-int/lit8 p1, p5, 0x2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    move-object v5, v0

    goto :goto_0

    :cond_1
    move-object v5, p2

    :goto_0
    and-int/lit8 p1, p5, 0x4

    if-eqz p1, :cond_2

    move-object v6, v0

    goto :goto_1

    :cond_2
    move-object v6, p3

    :goto_1
    new-instance v0, LKx;

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v1, 0x0

    move-object v7, p4

    invoke-direct/range {v0 .. v7}, LKx;-><init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Lzt1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LPl2;

    invoke-static {v0}, Lxw0;->e(LPl2;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ls81;->F(Lmt;)LtI0;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, Ls81;->m0(LtI0;)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0, p1}, Ls81;->G(Ljava/lang/Class;Lmt;)Ljava/lang/reflect/Method;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, p0, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :cond_1
    :goto_0
    return-object p0
.end method

.method public static t(Lh11;Ls31;Lte0;)Lh11;
    .locals 1

    new-instance v0, LqA;

    invoke-direct {v0, p2, p1}, LqA;-><init>(Lte0;Ls31;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final u(Ldx;Ljava/util/LinkedHashSet;LaZ0;Z)V
    .locals 5

    sget-object v0, LyR;->o:LyR;

    const/4 v1, 0x2

    invoke-static {p2, v0, v1}, Lrh0;->x(LGH1;LyR;I)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LlM;

    instance-of v2, v1, Ldx;

    if-eqz v2, :cond_0

    check-cast v1, Ldx;

    invoke-interface {v1}, LQY0;->Z()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, LlM;->getName()Lo41;

    move-result-object v1

    const-string v2, "getName(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LT81;->d:LT81;

    invoke-interface {p2, v1, v2}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object v1

    instance-of v2, v1, Ldx;

    if-eqz v2, :cond_1

    check-cast v1, Ldx;

    goto :goto_1

    :cond_1
    instance-of v2, v1, Lag2;

    if-eqz v2, :cond_2

    check-cast v1, Lag2;

    check-cast v1, LlS;

    invoke-virtual {v1}, LlS;->H0()Ldx;

    move-result-object v1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :cond_3
    :goto_1
    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    sget v2, LGR;->a:I

    invoke-interface {v1}, Lzx;->o()Lig2;

    move-result-object v2

    invoke-interface {v2}, Lig2;->b()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LtI0;

    invoke-interface {p0}, Ldx;->a()Ldx;

    move-result-object v4

    invoke-static {v3, v4}, LGR;->o(LtI0;LlM;)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-virtual {p1, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    :cond_6
    if-eqz p3, :cond_0

    invoke-interface {v1}, Ldx;->M()LaZ0;

    move-result-object v1

    const-string v2, "getUnsubstitutedInnerClassesScope(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1, v1, p3}, Ls81;->u(Ldx;Ljava/util/LinkedHashSet;LaZ0;Z)V

    goto :goto_0

    :cond_7
    return-void
.end method

.method public static final v(Lmt;LAt;Z)LAt;
    .locals 3

    const-string v0, "descriptor"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lxw0;->a(Lmt;)Z

    move-result v0

    if-nez v0, :cond_8

    invoke-interface {p0}, Lkt;->f0()Ljava/util/List;

    move-result-object v0

    const-string v1, "getContextReceiverParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LhK0;

    invoke-virtual {v1}, LhK0;->getType()LtI0;

    move-result-object v1

    invoke-static {v1}, Lxw0;->g(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_2

    :cond_2
    :goto_0
    invoke-interface {p0}, Lkt;->z()Ljava/util/List;

    move-result-object v0

    const-string v1, "getValueParameters(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_3

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMl2;

    check-cast v1, LQl2;

    invoke-virtual {v1}, LQl2;->getType()LtI0;

    move-result-object v1

    const-string v2, "getType(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lxw0;->g(LtI0;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_5
    :goto_1
    invoke-interface {p0}, Lkt;->getReturnType()LtI0;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_6

    invoke-static {v0}, Lxw0;->c(LtI0;)Z

    move-result v0

    if-ne v0, v1, :cond_6

    goto :goto_2

    :cond_6
    invoke-static {p0}, Ls81;->F(Lmt;)LtI0;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-static {v0}, Lxw0;->g(LtI0;)Z

    move-result v0

    if-ne v0, v1, :cond_7

    goto :goto_2

    :cond_7
    return-object p1

    :cond_8
    :goto_2
    new-instance v0, Lzl2;

    invoke-direct {v0, p0, p1, p2}, Lzl2;-><init>(Lmt;LAt;Z)V

    return-object v0
.end method

.method public static w(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "TRuntime."

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x3

    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p2, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void
.end method

.method public static x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    const-string v0, "TRuntime."

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x6

    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0, p1, p2}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    return-void
.end method

.method public static y(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-ne p0, p1, :cond_0

    goto :goto_3

    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    goto :goto_2

    :cond_1
    move v1, v2

    :goto_0
    if-ge v1, v0, :cond_4

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-ne v3, v4, :cond_2

    goto :goto_1

    :cond_2
    or-int/lit8 v3, v3, 0x20

    add-int/lit8 v3, v3, -0x61

    int-to-char v3, v3

    const/16 v5, 0x1a

    if-ge v3, v5, :cond_3

    or-int/lit8 v4, v4, 0x20

    add-int/lit8 v4, v4, -0x61

    int-to-char v4, v4

    if-ne v3, v4, :cond_3

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    return v2

    :cond_4
    :goto_3
    const/4 p0, 0x1

    return p0
.end method

.method public static z(LrZ;)[Ljava/lang/String;
    .locals 4

    instance-of v0, p0, LsZ;

    if-eqz v0, :cond_1

    check-cast p0, LsZ;

    const/4 v0, 0x0

    :goto_0
    :try_start_0
    invoke-static {p0}, Ls81;->A(LrZ;)[Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/nio/channels/ClosedByInterruptException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception v1

    add-int/lit8 v0, v0, 0x1

    const/4 v2, 0x4

    if-gt v0, v2, :cond_0

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    const-string v2, "MinElf"

    const-string v3, "retrying extract_DT_NEEDED due to ClosedByInterruptException"

    invoke-static {v2, v3, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v1, Ljava/io/FileInputStream;

    iget-object v2, p0, LsZ;->a:Ljava/io/File;

    invoke-direct {v1, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-static {v1, v2}, Lio/sentry/config/a;->g(Ljava/io/FileInputStream;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v1

    iput-object v1, p0, LsZ;->b:Ljava/io/FileInputStream;

    invoke-virtual {v1}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v1

    iput-object v1, p0, LsZ;->c:Ljava/nio/channels/FileChannel;

    goto :goto_0

    :cond_0
    throw v1

    :cond_1
    invoke-static {p0}, Ls81;->A(LrZ;)[Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract p0(I[BI)V
.end method
