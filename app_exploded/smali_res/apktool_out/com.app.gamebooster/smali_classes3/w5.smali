.class public final Lw5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_FORMAT_FIELD_NUMBER:I = 0x7

.field public static final AD_UNIT_ID_FIELD_NUMBER:I = 0x5

.field public static final COUNTRY_CODE_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Lw5;

.field public static final EVENT_ID_FIELD_NUMBER:I = 0x1

.field public static final NETWORK_NAME_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final REVENUE_FIELD_NUMBER:I = 0x2

.field public static final THIRD_PARTY_AD_PLACEMENT_ID_FIELD_NUMBER:I = 0x6


# instance fields
.field private adFormat_:I

.field private adUnitId_:Ljava/lang/String;

.field private bitField0_:I

.field private countryCode_:Ljava/lang/String;

.field private eventId_:Lus;

.field private networkName_:Ljava/lang/String;

.field private revenue_:D

.field private thirdPartyAdPlacementId_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lw5;

    invoke-direct {v0}, Lw5;-><init>()V

    sput-object v0, Lw5;->DEFAULT_INSTANCE:Lw5;

    const-class v1, Lw5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lw5;->eventId_:Lus;

    const-string v0, ""

    iput-object v0, p0, Lw5;->countryCode_:Ljava/lang/String;

    iput-object v0, p0, Lw5;->networkName_:Ljava/lang/String;

    iput-object v0, p0, Lw5;->adUnitId_:Ljava/lang/String;

    iput-object v0, p0, Lw5;->thirdPartyAdPlacementId_:Ljava/lang/String;

    return-void
.end method

.method public static e(Lw5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lw5;->eventId_:Lus;

    return-void
.end method

.method public static f(Lw5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw5;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lw5;->bitField0_:I

    iput-object p1, p0, Lw5;->adUnitId_:Ljava/lang/String;

    return-void
.end method

.method public static g(Lw5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw5;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lw5;->bitField0_:I

    iput-object p1, p0, Lw5;->thirdPartyAdPlacementId_:Ljava/lang/String;

    return-void
.end method

.method public static h(Lw5;Le5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Le5;->getNumber()I

    move-result p1

    iput p1, p0, Lw5;->adFormat_:I

    return-void
.end method

.method public static i(Lw5;D)V
    .locals 1

    iget v0, p0, Lw5;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lw5;->bitField0_:I

    iput-wide p1, p0, Lw5;->revenue_:D

    return-void
.end method

.method public static j(Lw5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw5;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lw5;->bitField0_:I

    iput-object p1, p0, Lw5;->countryCode_:Ljava/lang/String;

    return-void
.end method

.method public static k(Lw5;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lw5;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lw5;->bitField0_:I

    iput-object p1, p0, Lw5;->networkName_:Ljava/lang/String;

    return-void
.end method

.method public static l()Lv5;
    .locals 1

    sget-object v0, Lw5;->DEFAULT_INSTANCE:Lw5;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lv5;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lw5;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lw5;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lw5;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lw5;->PARSER:LWl1;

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
    sget-object p1, Lw5;->DEFAULT_INSTANCE:Lw5;

    return-object p1

    :pswitch_2
    new-instance p1, Lv5;

    sget-object p2, Lw5;->DEFAULT_INSTANCE:Lw5;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lw5;

    invoke-direct {p1}, Lw5;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "eventId_"

    const-string v2, "revenue_"

    const-string v3, "countryCode_"

    const-string v4, "networkName_"

    const-string v5, "adUnitId_"

    const-string v6, "thirdPartyAdPlacementId_"

    const-string v7, "adFormat_"

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0002\u1000\u0000\u0003\u1208\u0001\u0004\u1208\u0002\u0005\u1208\u0003\u0006\u1208\u0004\u0007\u000c"

    sget-object p3, Lw5;->DEFAULT_INSTANCE:Lw5;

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
