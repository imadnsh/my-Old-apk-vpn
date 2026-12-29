.class public final LZt;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final DATA_FIELD_NUMBER:I = 0x2

.field public static final DATA_VERSION_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:LZt;

.field public static final IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER:I = 0x4

.field public static final LOAD_TIMESTAMP_FIELD_NUMBER:I = 0x5

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PLACEMENT_ID_FIELD_NUMBER:I = 0x3

.field public static final SHOW_TIMESTAMP_FIELD_NUMBER:I = 0x6


# instance fields
.field private bitField0_:I

.field private dataVersion_:I

.field private data_:Lus;

.field private impressionOpportunityId_:Lus;

.field private loadTimestamp_:LUb2;

.field private placementId_:Ljava/lang/String;

.field private showTimestamp_:LUb2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZt;

    invoke-direct {v0}, LZt;-><init>()V

    sput-object v0, LZt;->DEFAULT_INSTANCE:LZt;

    const-class v1, LZt;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, LZt;->data_:Lus;

    const-string v1, ""

    iput-object v1, p0, LZt;->placementId_:Ljava/lang/String;

    iput-object v0, p0, LZt;->impressionOpportunityId_:Lus;

    return-void
.end method

.method public static e(LZt;I)V
    .locals 0

    iput p1, p0, LZt;->dataVersion_:I

    return-void
.end method

.method public static f(LZt;LUb2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LZt;->loadTimestamp_:LUb2;

    iget p1, p0, LZt;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, LZt;->bitField0_:I

    return-void
.end method

.method public static g(LZt;LUb2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LZt;->showTimestamp_:LUb2;

    iget p1, p0, LZt;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, LZt;->bitField0_:I

    return-void
.end method

.method public static h(Lus;LZt;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p0, p1, LZt;->data_:Lus;

    return-void
.end method

.method public static i(LZt;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LZt;->placementId_:Ljava/lang/String;

    return-void
.end method

.method public static j(Lus;LZt;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p0, p1, LZt;->impressionOpportunityId_:Lus;

    return-void
.end method

.method public static l()LYt;
    .locals 1

    sget-object v0, LZt;->DEFAULT_INSTANCE:LZt;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LYt;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LZt;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LZt;

    monitor-enter p2

    :try_start_0
    sget-object p1, LZt;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LZt;->PARSER:LWl1;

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
    sget-object p1, LZt;->DEFAULT_INSTANCE:LZt;

    return-object p1

    :pswitch_2
    new-instance p1, LYt;

    sget-object p2, LZt;->DEFAULT_INSTANCE:LZt;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LZt;

    invoke-direct {p1}, LZt;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "dataVersion_"

    const-string v2, "data_"

    const-string v3, "placementId_"

    const-string v4, "impressionOpportunityId_"

    const-string v5, "loadTimestamp_"

    const-string v6, "showTimestamp_"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\n\u0003\u0208\u0004\n\u0005\u1009\u0000\u0006\u1009\u0001"

    sget-object p3, LZt;->DEFAULT_INSTANCE:LZt;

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

.method public final k()Z
    .locals 1

    iget v0, p0, LZt;->bitField0_:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
