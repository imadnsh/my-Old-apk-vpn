.class public final LnT;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_FORMAT_FIELD_NUMBER:I = 0xd

.field public static final AD_TYPE_FIELD_NUMBER:I = 0xa

.field public static final CUSTOM_EVENT_TYPE_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:LnT;

.field public static final ERROR_TOKEN_FIELD_NUMBER:I = 0x10

.field public static final EVENT_ID_FIELD_NUMBER:I = 0x7

.field public static final EVENT_TYPE_FIELD_NUMBER:I = 0x1

.field public static final HEADER_BIDDING_TOKEN_NUMBER_FIELD_NUMBER:I = 0xc

.field public static final IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER:I = 0x8

.field public static final INT_TAGS_FIELD_NUMBER:I = 0x6

.field public static final IS_HEADER_BIDDING_FIELD_NUMBER:I = 0xb

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PLACEMENT_ID_FIELD_NUMBER:I = 0x9

.field public static final REASON_DEBUG_FIELD_NUMBER:I = 0xf

.field public static final REASON_FIELD_NUMBER:I = 0xe

.field public static final STRING_TAGS_FIELD_NUMBER:I = 0x5

.field public static final TAGS_FIELD_NUMBER:I = 0x11

.field public static final TIMESTAMPS_FIELD_NUMBER:I = 0x3

.field public static final TIME_VALUE_FIELD_NUMBER:I = 0x4


# instance fields
.field private adFormat_:I

.field private adType_:I

.field private bitField0_:I

.field private customEventType_:Ljava/lang/String;

.field private errorToken_:Lus;

.field private eventId_:I

.field private eventType_:I

.field private headerBiddingTokenNumber_:I

.field private impressionOpportunityId_:Lus;

.field private intTags_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private isHeaderBidding_:Z

.field private placementId_:Ljava/lang/String;

.field private reasonDebug_:Ljava/lang/String;

.field private reason_:Ljava/lang/String;

.field private stringTags_:LQV0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQV0;"
        }
    .end annotation
.end field

.field private tags_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private timeValue_:D

.field private timestamps_:LUb2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LnT;

    invoke-direct {v0}, LnT;-><init>()V

    sput-object v0, LnT;->DEFAULT_INSTANCE:LnT;

    const-class v1, LnT;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, LQV0;->b:LQV0;

    iput-object v0, p0, LnT;->stringTags_:LQV0;

    iput-object v0, p0, LnT;->intTags_:LQV0;

    const-string v0, ""

    iput-object v0, p0, LnT;->customEventType_:Ljava/lang/String;

    sget-object v1, Lus;->b:Lrs;

    iput-object v1, p0, LnT;->impressionOpportunityId_:Lus;

    iput-object v0, p0, LnT;->placementId_:Ljava/lang/String;

    iput-object v0, p0, LnT;->reason_:Ljava/lang/String;

    iput-object v0, p0, LnT;->reasonDebug_:Ljava/lang/String;

    iput-object v1, p0, LnT;->errorToken_:Lus;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, LnT;->tags_:Lky0;

    return-void
.end method

.method public static e(LnT;LqT;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LqT;->getNumber()I

    move-result p1

    iput p1, p0, LnT;->eventType_:I

    return-void
.end method

.method public static f(LnT;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LnT;->bitField0_:I

    iput-object p1, p0, LnT;->customEventType_:Ljava/lang/String;

    return-void
.end method

.method public static g(LnT;LUb2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LnT;->timestamps_:LUb2;

    iget p1, p0, LnT;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, LnT;->bitField0_:I

    return-void
.end method

.method public static h(LnT;D)V
    .locals 1

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LnT;->bitField0_:I

    iput-wide p1, p0, LnT;->timeValue_:D

    return-void
.end method

.method public static i(LnT;)LQV0;
    .locals 2

    iget-object v0, p0, LnT;->stringTags_:LQV0;

    iget-boolean v1, v0, LQV0;->a:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LQV0;->c()LQV0;

    move-result-object v0

    iput-object v0, p0, LnT;->stringTags_:LQV0;

    :cond_0
    iget-object p0, p0, LnT;->stringTags_:LQV0;

    return-object p0
.end method

.method public static j(LnT;I)V
    .locals 0

    iput p1, p0, LnT;->eventId_:I

    return-void
.end method

.method public static k(LnT;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LnT;->bitField0_:I

    iput-object p1, p0, LnT;->impressionOpportunityId_:Lus;

    return-void
.end method

.method public static l(LnT;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, LnT;->bitField0_:I

    iput-object p1, p0, LnT;->placementId_:Ljava/lang/String;

    return-void
.end method

.method public static m(LnT;LjT;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LjT;->getNumber()I

    move-result p1

    iput p1, p0, LnT;->adType_:I

    iget p1, p0, LnT;->bitField0_:I

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, LnT;->bitField0_:I

    return-void
.end method

.method public static n(LnT;Z)V
    .locals 1

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, LnT;->bitField0_:I

    iput-boolean p1, p0, LnT;->isHeaderBidding_:Z

    return-void
.end method

.method public static o(LnT;I)V
    .locals 1

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LnT;->bitField0_:I

    iput p1, p0, LnT;->headerBiddingTokenNumber_:I

    return-void
.end method

.method public static p(LnT;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LnT;->bitField0_:I

    iput-object p1, p0, LnT;->reason_:Ljava/lang/String;

    return-void
.end method

.method public static q(LnT;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, LnT;->bitField0_:I

    iput-object p1, p0, LnT;->reasonDebug_:Ljava/lang/String;

    return-void
.end method

.method public static r(LnT;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LnT;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, LnT;->bitField0_:I

    iput-object p1, p0, LnT;->errorToken_:Lus;

    return-void
.end method

.method public static s(LnT;Ljava/lang/Iterable;)V
    .locals 2

    iget-object v0, p0, LnT;->tags_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, LnT;->tags_:Lky0;

    :cond_0
    iget-object p0, p0, LnT;->tags_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static x()LkT;
    .locals 1

    sget-object v0, LnT;->DEFAULT_INSTANCE:LnT;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LkT;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, LnT;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, LnT;

    monitor-enter v1

    :try_start_0
    sget-object v0, LnT;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LnT;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object v0

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    return-object v0

    :pswitch_1
    sget-object v0, LnT;->DEFAULT_INSTANCE:LnT;

    return-object v0

    :pswitch_2
    new-instance v0, LkT;

    sget-object v1, LnT;->DEFAULT_INSTANCE:LnT;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, LnT;

    invoke-direct {v0}, LnT;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "bitField0_"

    const-string v3, "eventType_"

    const-string v4, "customEventType_"

    const-string v5, "timestamps_"

    const-string v6, "timeValue_"

    const-string v7, "stringTags_"

    sget-object v8, LmT;->a:LKV0;

    const-string v9, "intTags_"

    sget-object v10, LlT;->a:LKV0;

    const-string v11, "eventId_"

    const-string v12, "impressionOpportunityId_"

    const-string v13, "placementId_"

    const-string v14, "adType_"

    const-string v15, "isHeaderBidding_"

    const-string v16, "headerBiddingTokenNumber_"

    const-string v17, "adFormat_"

    const-string v18, "reason_"

    const-string v19, "reasonDebug_"

    const-string v20, "errorToken_"

    const-string v21, "tags_"

    const-class v22, LsT;

    filled-new-array/range {v2 .. v22}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0011\u0000\u0001\u0001\u0011\u0011\u0002\u0001\u0000\u0001\u000c\u0002\u1208\u0000\u0003\u1009\u0001\u0004\u1000\u0002\u00052\u00062\u0007\u0004\u0008\u100a\u0003\t\u1208\u0004\n\u100c\u0005\u000b\u1007\u0006\u000c\u1004\u0007\r\u100c\u0008\u000e\u1208\t\u000f\u1208\n\u0010\u100a\u000b\u0011\u001b"

    sget-object v2, LnT;->DEFAULT_INSTANCE:LnT;

    invoke-static {v2, v1, v0}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_5
    const/4 v0, 0x0

    return-object v0

    :pswitch_6
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    nop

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

.method public final t()LqT;
    .locals 1

    iget v0, p0, LnT;->eventType_:I

    invoke-static {v0}, LqT;->a(I)LqT;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, LqT;->y0:LqT;

    :cond_0
    return-object v0
.end method

.method public final u()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LnT;->placementId_:Ljava/lang/String;

    return-object v0
.end method

.method public final v()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LnT;->stringTags_:LQV0;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final w()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LnT;->tags_:Lky0;

    return-object v0
.end method
