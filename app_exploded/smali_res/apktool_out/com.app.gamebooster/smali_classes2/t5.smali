.class public final Lt5;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_FIELD_NUMBER:I = 0x6

.field public static final AD_DATA_REFRESH_TOKEN_FIELD_NUMBER:I = 0x5

.field public static final AD_DATA_VERSION_FIELD_NUMBER:I = 0x7

.field public static final CAMPAIGN_METADATA_FIELD_NUMBER:I = 0x9

.field private static final DEFAULT_INSTANCE:Lt5;

.field public static final ERROR_FIELD_NUMBER:I = 0x8

.field public static final IMPRESSION_CONFIGURATION_FIELD_NUMBER:I = 0x2

.field public static final IMPRESSION_CONFIGURATION_VERSION_FIELD_NUMBER:I = 0x3

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final TRACKING_TOKEN_FIELD_NUMBER:I = 0x1

.field public static final WEBVIEW_CONFIGURATION_FIELD_NUMBER:I = 0x4


# instance fields
.field private adDataRefreshToken_:Lus;

.field private adDataVersion_:I

.field private adData_:Lus;

.field private bitField0_:I

.field private campaignMetadata_:LXt;

.field private error_:LL10;

.field private impressionConfigurationVersion_:I

.field private impressionConfiguration_:Lus;

.field private trackingToken_:Lus;

.field private webviewConfiguration_:Lrs2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lt5;

    invoke-direct {v0}, Lt5;-><init>()V

    sput-object v0, Lt5;->DEFAULT_INSTANCE:Lt5;

    const-class v1, Lt5;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lt5;->trackingToken_:Lus;

    iput-object v0, p0, Lt5;->impressionConfiguration_:Lus;

    iput-object v0, p0, Lt5;->adDataRefreshToken_:Lus;

    iput-object v0, p0, Lt5;->adData_:Lus;

    return-void
.end method

.method public static e(Lt5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->trackingToken_:Lus;

    return-void
.end method

.method public static f(Lt5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->adDataRefreshToken_:Lus;

    return-void
.end method

.method public static g(Lt5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->adData_:Lus;

    return-void
.end method

.method public static h(Lt5;I)V
    .locals 0

    iput p1, p0, Lt5;->adDataVersion_:I

    return-void
.end method

.method public static i(Lt5;LL10;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->error_:LL10;

    iget p1, p0, Lt5;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lt5;->bitField0_:I

    return-void
.end method

.method public static j(Lt5;LXt;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->campaignMetadata_:LXt;

    iget p1, p0, Lt5;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lt5;->bitField0_:I

    return-void
.end method

.method public static k(Lt5;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->impressionConfiguration_:Lus;

    return-void
.end method

.method public static l(Lt5;I)V
    .locals 0

    iput p1, p0, Lt5;->impressionConfigurationVersion_:I

    return-void
.end method

.method public static m(Lt5;Lrs2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lt5;->webviewConfiguration_:Lrs2;

    iget p1, p0, Lt5;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lt5;->bitField0_:I

    return-void
.end method

.method public static q()Lt5;
    .locals 1

    sget-object v0, Lt5;->DEFAULT_INSTANCE:Lt5;

    return-object v0
.end method

.method public static x()Ls5;
    .locals 1

    sget-object v0, Lt5;->DEFAULT_INSTANCE:Lt5;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Ls5;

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
    sget-object p1, Lt5;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lt5;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lt5;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lt5;->PARSER:LWl1;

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
    sget-object p1, Lt5;->DEFAULT_INSTANCE:Lt5;

    return-object p1

    :pswitch_2
    new-instance p1, Ls5;

    sget-object p2, Lt5;->DEFAULT_INSTANCE:Lt5;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lt5;

    invoke-direct {p1}, Lt5;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "trackingToken_"

    const-string v2, "impressionConfiguration_"

    const-string v3, "impressionConfigurationVersion_"

    const-string v4, "webviewConfiguration_"

    const-string v5, "adDataRefreshToken_"

    const-string v6, "adData_"

    const-string v7, "adDataVersion_"

    const-string v8, "error_"

    const-string v9, "campaignMetadata_"

    filled-new-array/range {v0 .. v9}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\n\u0002\n\u0003\u0004\u0004\u1009\u0000\u0005\n\u0006\n\u0007\u0004\u0008\u1009\u0001\t\u1009\u0002"

    sget-object p3, Lt5;->DEFAULT_INSTANCE:Lt5;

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

.method public final n()Lus;
    .locals 1

    iget-object v0, p0, Lt5;->adData_:Lus;

    return-object v0
.end method

.method public final o()Lus;
    .locals 1

    iget-object v0, p0, Lt5;->adDataRefreshToken_:Lus;

    return-object v0
.end method

.method public final p()LXt;
    .locals 1

    iget-object v0, p0, Lt5;->campaignMetadata_:LXt;

    if-nez v0, :cond_0

    invoke-static {}, LXt;->j()LXt;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final r()LL10;
    .locals 1

    iget-object v0, p0, Lt5;->error_:LL10;

    if-nez v0, :cond_0

    invoke-static {}, LL10;->f()LL10;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final s()Lus;
    .locals 1

    iget-object v0, p0, Lt5;->impressionConfiguration_:Lus;

    return-object v0
.end method

.method public final t()Lus;
    .locals 1

    iget-object v0, p0, Lt5;->trackingToken_:Lus;

    return-object v0
.end method

.method public final u()Lrs2;
    .locals 1

    iget-object v0, p0, Lt5;->webviewConfiguration_:Lrs2;

    if-nez v0, :cond_0

    invoke-static {}, Lrs2;->e()Lrs2;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final v()Z
    .locals 1

    iget v0, p0, Lt5;->bitField0_:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final w()Z
    .locals 1

    iget v0, p0, Lt5;->bitField0_:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
