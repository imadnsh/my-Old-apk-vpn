.class public final LF62;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:LF62;

.field public static final FORCE_CAMPAIGN_ID_FIELD_NUMBER:I = 0x1

.field public static final FORCE_COUNTRY_FIELD_NUMBER:I = 0x2

.field public static final FORCE_COUNTRY_SUBDIVISION_FIELD_NUMBER:I = 0x3

.field public static final FORCE_EXCHANGE_TEST_MODE_FIELD_NUMBER:I = 0x4

.field public static final FORCE_GEO_KEY_FIELD_NUMBER:I = 0x5

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private bitField0_:I

.field private forceCampaignId_:Ljava/lang/String;

.field private forceCountrySubdivision_:Ljava/lang/String;

.field private forceCountry_:Ljava/lang/String;

.field private forceExchangeTestMode_:I

.field private forceGeoKey_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LF62;

    invoke-direct {v0}, LF62;-><init>()V

    sput-object v0, LF62;->DEFAULT_INSTANCE:LF62;

    const-class v1, LF62;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LF62;->forceCampaignId_:Ljava/lang/String;

    iput-object v0, p0, LF62;->forceCountry_:Ljava/lang/String;

    iput-object v0, p0, LF62;->forceCountrySubdivision_:Ljava/lang/String;

    iput-object v0, p0, LF62;->forceGeoKey_:Ljava/lang/String;

    return-void
.end method

.method public static e(LF62;I)V
    .locals 1

    iget v0, p0, LF62;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LF62;->bitField0_:I

    iput p1, p0, LF62;->forceExchangeTestMode_:I

    return-void
.end method

.method public static g()LE62;
    .locals 1

    sget-object v0, LF62;->DEFAULT_INSTANCE:LF62;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LE62;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LF62;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LF62;

    monitor-enter p2

    :try_start_0
    sget-object p1, LF62;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LF62;->PARSER:LWl1;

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
    sget-object p1, LF62;->DEFAULT_INSTANCE:LF62;

    return-object p1

    :pswitch_2
    new-instance p1, LE62;

    sget-object p2, LF62;->DEFAULT_INSTANCE:LF62;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LF62;

    invoke-direct {p1}, LF62;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "forceCampaignId_"

    const-string v2, "forceCountry_"

    const-string v3, "forceCountrySubdivision_"

    const-string v4, "forceExchangeTestMode_"

    const-string v5, "forceGeoKey_"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u1208\u0002\u0004\u100b\u0003\u0005\u1208\u0004"

    sget-object p3, LF62;->DEFAULT_INSTANCE:LF62;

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

.method public final f()Z
    .locals 1

    iget v0, p0, LF62;->bitField0_:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
