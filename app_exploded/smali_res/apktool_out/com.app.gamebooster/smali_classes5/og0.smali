.class public final Log0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final BANNER_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Log0;

.field public static final INTERSTITIAL_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final REWARDED_FIELD_NUMBER:I = 0x1

.field public static final TOKEN_ID_FIELD_NUMBER:I = 0x4


# instance fields
.field private banner_:Lus;

.field private bitField0_:I

.field private interstitial_:Lus;

.field private rewarded_:Lus;

.field private tokenId_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Log0;

    invoke-direct {v0}, Log0;-><init>()V

    sput-object v0, Log0;->DEFAULT_INSTANCE:Log0;

    const-class v1, Log0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Log0;->rewarded_:Lus;

    iput-object v0, p0, Log0;->interstitial_:Lus;

    iput-object v0, p0, Log0;->banner_:Lus;

    iput-object v0, p0, Log0;->tokenId_:Lus;

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Log0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Log0;

    monitor-enter p2

    :try_start_0
    sget-object p1, Log0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Log0;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception p1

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
    sget-object p1, Log0;->DEFAULT_INSTANCE:Log0;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, Log0;->DEFAULT_INSTANCE:Log0;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Log0;

    invoke-direct {p1}, Log0;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "bitField0_"

    const-string p2, "rewarded_"

    const-string p3, "interstitial_"

    const-string v0, "banner_"

    const-string v1, "tokenId_"

    filled-new-array {p1, p2, p3, v0, v1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u100a\u0000\u0002\u100a\u0001\u0003\u100a\u0002\u0004\n"

    sget-object p3, Log0;->DEFAULT_INSTANCE:Log0;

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
