.class public final LPS;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CUSTOM_TYPE_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:LPS;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final TYPE_FIELD_NUMBER:I = 0x1

.field public static final VALUE_FIELD_NUMBER:I = 0x3


# instance fields
.field private bitField0_:I

.field private customType_:Ljava/lang/String;

.field private type_:I

.field private value_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LPS;

    invoke-direct {v0}, LPS;-><init>()V

    sput-object v0, LPS;->DEFAULT_INSTANCE:LPS;

    const-class v1, LPS;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LPS;->customType_:Ljava/lang/String;

    return-void
.end method

.method public static e(LPS;LQS;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LQS;->getNumber()I

    move-result p1

    iput p1, p0, LPS;->type_:I

    return-void
.end method

.method public static f(LPS;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LPS;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LPS;->bitField0_:I

    iput-object p1, p0, LPS;->customType_:Ljava/lang/String;

    return-void
.end method

.method public static g(LPS;LNS;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LNS;->getNumber()I

    move-result p1

    iput p1, p0, LPS;->value_:I

    return-void
.end method

.method public static i()LOS;
    .locals 1

    sget-object v0, LPS;->DEFAULT_INSTANCE:LPS;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LOS;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LPS;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LPS;

    monitor-enter p2

    :try_start_0
    sget-object p1, LPS;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LPS;->PARSER:LWl1;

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
    sget-object p1, LPS;->DEFAULT_INSTANCE:LPS;

    return-object p1

    :pswitch_2
    new-instance p1, LOS;

    sget-object p2, LPS;->DEFAULT_INSTANCE:LPS;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LPS;

    invoke-direct {p1}, LPS;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "bitField0_"

    const-string p2, "type_"

    const-string p3, "customType_"

    const-string v0, "value_"

    filled-new-array {p1, p2, p3, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000c\u0002\u1208\u0000\u0003\u000c"

    sget-object p3, LPS;->DEFAULT_INSTANCE:LPS;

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

.method public final h()LQS;
    .locals 1

    iget v0, p0, LPS;->type_:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    goto :goto_0

    :pswitch_0
    sget-object v0, LQS;->k:LQS;

    goto :goto_0

    :pswitch_1
    sget-object v0, LQS;->j:LQS;

    goto :goto_0

    :pswitch_2
    sget-object v0, LQS;->i:LQS;

    goto :goto_0

    :pswitch_3
    sget-object v0, LQS;->h:LQS;

    goto :goto_0

    :pswitch_4
    sget-object v0, LQS;->g:LQS;

    goto :goto_0

    :pswitch_5
    sget-object v0, LQS;->f:LQS;

    goto :goto_0

    :pswitch_6
    sget-object v0, LQS;->e:LQS;

    goto :goto_0

    :pswitch_7
    sget-object v0, LQS;->d:LQS;

    goto :goto_0

    :pswitch_8
    sget-object v0, LQS;->c:LQS;

    goto :goto_0

    :pswitch_9
    sget-object v0, LQS;->b:LQS;

    :goto_0
    if-nez v0, :cond_0

    sget-object v0, LQS;->l:LQS;

    :cond_0
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
