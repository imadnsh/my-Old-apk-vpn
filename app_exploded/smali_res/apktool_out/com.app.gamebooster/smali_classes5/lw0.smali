.class public final Llw0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:Llw0;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final REQUEST_TYPE_FIELD_NUMBER:I = 0x1

.field public static final URL_FIELD_NUMBER:I = 0x2


# instance fields
.field private requestType_:I

.field private url_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llw0;

    invoke-direct {v0}, Llw0;-><init>()V

    sput-object v0, Llw0;->DEFAULT_INSTANCE:Llw0;

    const-class v1, Llw0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Llw0;->url_:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Llw0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Llw0;

    monitor-enter p2

    :try_start_0
    sget-object p1, Llw0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Llw0;->PARSER:LWl1;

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
    sget-object p1, Llw0;->DEFAULT_INSTANCE:Llw0;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, Llw0;->DEFAULT_INSTANCE:Llw0;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Llw0;

    invoke-direct {p1}, Llw0;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "requestType_"

    const-string p2, "url_"

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000c\u0002\u0208"

    sget-object p3, Llw0;->DEFAULT_INSTANCE:Llw0;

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

.method public final e()Lkw0;
    .locals 1

    iget v0, p0, Llw0;->requestType_:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    goto :goto_0

    :pswitch_0
    sget-object v0, Lkw0;->p:Lkw0;

    goto :goto_0

    :pswitch_1
    sget-object v0, Lkw0;->o:Lkw0;

    goto :goto_0

    :pswitch_2
    sget-object v0, Lkw0;->n:Lkw0;

    goto :goto_0

    :pswitch_3
    sget-object v0, Lkw0;->m:Lkw0;

    goto :goto_0

    :pswitch_4
    sget-object v0, Lkw0;->l:Lkw0;

    goto :goto_0

    :pswitch_5
    sget-object v0, Lkw0;->k:Lkw0;

    goto :goto_0

    :pswitch_6
    sget-object v0, Lkw0;->j:Lkw0;

    goto :goto_0

    :pswitch_7
    sget-object v0, Lkw0;->i:Lkw0;

    goto :goto_0

    :pswitch_8
    sget-object v0, Lkw0;->h:Lkw0;

    goto :goto_0

    :pswitch_9
    sget-object v0, Lkw0;->g:Lkw0;

    goto :goto_0

    :pswitch_a
    sget-object v0, Lkw0;->f:Lkw0;

    goto :goto_0

    :pswitch_b
    sget-object v0, Lkw0;->e:Lkw0;

    goto :goto_0

    :pswitch_c
    sget-object v0, Lkw0;->d:Lkw0;

    goto :goto_0

    :pswitch_d
    sget-object v0, Lkw0;->c:Lkw0;

    goto :goto_0

    :pswitch_e
    sget-object v0, Lkw0;->b:Lkw0;

    :goto_0
    if-nez v0, :cond_0

    sget-object v0, Lkw0;->q:Lkw0;

    :cond_0
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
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

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Llw0;->url_:Ljava/lang/String;

    return-object v0
.end method
