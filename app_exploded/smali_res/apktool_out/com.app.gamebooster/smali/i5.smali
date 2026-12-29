.class public final Li5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_FORMAT_FIELD_NUMBER:I = 0x5

.field public static final CONFIGURATION_TOKEN_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:Li5;

.field public static final EXTRAS_FIELD_NUMBER:I = 0x7

.field public static final IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER:I = 0x4

.field public static final MEDIATION_AD_UNIT_ID_FIELD_NUMBER:I = 0x6

.field public static final MEDIATION_INFO_FIELD_NUMBER:I = 0x8

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PLACEMENT_ID_FIELD_NUMBER:I = 0x2

.field public static final WEBVIEW_VERSION_FIELD_NUMBER:I = 0x9


# instance fields
.field private adFormat_:I

.field private bitField0_:I

.field private configurationToken_:Lus;

.field private extras_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private impressionOpportunityId_:Lus;

.field private mediationAdUnitId_:Ljava/lang/String;

.field private mediationInfo_:LMY0;

.field private placementId_:Ljava/lang/String;

.field private webviewVersion_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Li5;

    invoke-direct {v0}, Li5;-><init>()V

    sput-object v0, Li5;->DEFAULT_INSTANCE:Li5;

    const-class v1, Li5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, LQV0;->b:LQV0;

    iput-object v0, p0, Li5;->extras_:LQV0;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Li5;->configurationToken_:Lus;

    const-string v1, ""

    iput-object v1, p0, Li5;->placementId_:Ljava/lang/String;

    iput-object v0, p0, Li5;->impressionOpportunityId_:Lus;

    iput-object v1, p0, Li5;->mediationAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method public static e(Li5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Li5;->configurationToken_:Lus;

    return-void
.end method

.method public static f(Li5;Le5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Le5;->getNumber()I

    move-result p1

    iput p1, p0, Li5;->adFormat_:I

    iget p1, p0, Li5;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Li5;->bitField0_:I

    return-void
.end method

.method public static g(Li5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Li5;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Li5;->bitField0_:I

    iput-object p1, p0, Li5;->mediationAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method public static h(Li5;)LQV0;
    .locals 2

    iget-object v0, p0, Li5;->extras_:LQV0;

    iget-boolean v1, v0, LQV0;->a:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LQV0;->c()LQV0;

    move-result-object v0

    iput-object v0, p0, Li5;->extras_:LQV0;

    :cond_0
    iget-object p0, p0, Li5;->extras_:LQV0;

    return-object p0
.end method

.method public static i(Li5;LMY0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Li5;->mediationInfo_:LMY0;

    iget p1, p0, Li5;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Li5;->bitField0_:I

    return-void
.end method

.method public static j(Li5;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Li5;->placementId_:Ljava/lang/String;

    return-void
.end method

.method public static k(Li5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Li5;->impressionOpportunityId_:Lus;

    return-void
.end method

.method public static n()Lg5;
    .locals 1

    sget-object v0, Li5;->DEFAULT_INSTANCE:Li5;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lg5;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Li5;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Li5;

    monitor-enter p2

    :try_start_0
    sget-object p1, Li5;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Li5;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object p1

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Li5;->DEFAULT_INSTANCE:Li5;

    return-object p1

    :pswitch_2
    new-instance p1, Lg5;

    sget-object p2, Li5;->DEFAULT_INSTANCE:Li5;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Li5;

    invoke-direct {p1}, Li5;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "configurationToken_"

    const-string v2, "placementId_"

    const-string v3, "impressionOpportunityId_"

    const-string v4, "adFormat_"

    const-string v5, "mediationAdUnitId_"

    const-string v6, "extras_"

    sget-object v7, Lh5;->a:LKV0;

    const-string v8, "mediationInfo_"

    const-string v9, "webviewVersion_"

    filled-new-array/range {v0 .. v9}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0008\u0000\u0001\u0001\t\u0008\u0001\u0000\u0000\u0001\n\u0002\u0208\u0004\n\u0005\u100c\u0001\u0006\u1208\u0002\u00072\u0008\u1009\u0003\t\u1004\u0000"

    sget-object p3, Li5;->DEFAULT_INSTANCE:Li5;

    invoke-static {p3, p2, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_5
    const/4 p1, 0x0

    return-object p1

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final l()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Li5;->extras_:LQV0;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Li5;->mediationAdUnitId_:Ljava/lang/String;

    return-object v0
.end method
