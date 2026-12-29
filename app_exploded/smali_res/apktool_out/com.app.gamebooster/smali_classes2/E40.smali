.class public abstract LE40;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    new-instance v0, Lexpo/modules/adapters/react/ReactAdapterPackage;

    invoke-direct {v0}, Lexpo/modules/adapters/react/ReactAdapterPackage;-><init>()V

    new-instance v1, Lexpo/modules/constants/ConstantsPackage;

    invoke-direct {v1}, Lexpo/modules/constants/ConstantsPackage;-><init>()V

    new-instance v2, Lexpo/modules/core/BasePackage;

    invoke-direct {v2}, Lexpo/modules/core/BasePackage;-><init>()V

    new-instance v3, Lexpo/modules/kotlin/edgeToEdge/EdgeToEdgePackage;

    invoke-direct {v3}, Lexpo/modules/kotlin/edgeToEdge/EdgeToEdgePackage;-><init>()V

    new-instance v4, Lexpo/modules/linking/ExpoLinkingPackage;

    invoke-direct {v4}, Lexpo/modules/linking/ExpoLinkingPackage;-><init>()V

    new-instance v5, Lexpo/modules/localization/LocalizationPackage;

    invoke-direct {v5}, Lexpo/modules/localization/LocalizationPackage;-><init>()V

    new-instance v6, Lio/sentry/react/expo/SentryExpoPackage;

    invoke-direct {v6}, Lio/sentry/react/expo/SentryExpoPackage;-><init>()V

    const/4 v7, 0x7

    new-array v7, v7, [LTj1;

    const/4 v8, 0x0

    aput-object v0, v7, v8

    const/4 v0, 0x1

    aput-object v1, v7, v0

    const/4 v0, 0x2

    aput-object v2, v7, v0

    const/4 v0, 0x3

    aput-object v3, v7, v0

    const/4 v0, 0x4

    aput-object v4, v7, v0

    const/4 v0, 0x5

    aput-object v5, v7, v0

    const/4 v0, 0x6

    aput-object v6, v7, v0

    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LE40;->a:Ljava/util/List;

    const-class v12, LZ02;

    const-class v13, Lor2;

    const-class v1, Lz40;

    const-class v2, Ljh;

    const-class v3, Lry;

    const-class v4, LMD;

    const-class v5, Lexpo/modules/crypto/b;

    const-class v6, LbT;

    const-class v7, LyO0;

    const-class v8, LB40;

    const-class v9, LPQ0;

    const-class v10, LSO1;

    const-class v11, LsY1;

    filled-new-array/range {v1 .. v13}, [Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LE40;->b:Ljava/util/List;

    return-void
.end method
