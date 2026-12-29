.class public final LPJ0;
.super Landroidx/glance/appwidget/protobuf/e;
.source "SourceFile"


# static fields
.field private static final DEFAULT_INSTANCE:LPJ0;

.field public static final LAYOUT_FIELD_NUMBER:I = 0x1

.field public static final LAYOUT_INDEX_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:LVl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVl1;"
        }
    .end annotation
.end field


# instance fields
.field private layoutIndex_:I

.field private layout_:LRJ0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LPJ0;

    invoke-direct {v0}, Landroidx/glance/appwidget/protobuf/e;-><init>()V

    sput-object v0, LPJ0;->DEFAULT_INSTANCE:LPJ0;

    const-class v1, LPJ0;

    invoke-static {v1, v0}, Landroidx/glance/appwidget/protobuf/e;->i(Ljava/lang/Class;Landroidx/glance/appwidget/protobuf/e;)V

    return-void
.end method

.method public static k(LPJ0;LRJ0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LPJ0;->layout_:LRJ0;

    return-void
.end method

.method public static l(LPJ0;I)V
    .locals 0

    iput p1, p0, LPJ0;->layoutIndex_:I

    return-void
.end method

.method public static o()LOJ0;
    .locals 2

    sget-object v0, LPJ0;->DEFAULT_INSTANCE:LPJ0;

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, LPJ0;->b(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGf0;

    check-cast v0, LOJ0;

    return-object v0
.end method


# virtual methods
.method public final b(I)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LPJ0;->PARSER:LVl1;

    if-nez p1, :cond_1

    const-class v0, LPJ0;

    monitor-enter v0

    :try_start_0
    sget-object p1, LPJ0;->PARSER:LVl1;

    if-nez p1, :cond_0

    new-instance p1, LKf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LPJ0;->PARSER:LVl1;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-object p1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, LPJ0;->DEFAULT_INSTANCE:LPJ0;

    return-object p1

    :pswitch_2
    new-instance p1, LOJ0;

    sget-object v0, LPJ0;->DEFAULT_INSTANCE:LPJ0;

    invoke-direct {p1, v0}, LGf0;-><init>(Landroidx/glance/appwidget/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LPJ0;

    invoke-direct {p1}, Landroidx/glance/appwidget/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "layout_"

    const-string v0, "layoutIndex_"

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u0004"

    sget-object v1, LPJ0;->DEFAULT_INSTANCE:LPJ0;

    new-instance v2, Liy1;

    invoke-direct {v2, v1, v0, p1}, Liy1;-><init>(Landroidx/glance/appwidget/protobuf/e;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2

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

.method public final m()LRJ0;
    .locals 1

    iget-object v0, p0, LPJ0;->layout_:LRJ0;

    if-nez v0, :cond_0

    invoke-static {}, LRJ0;->v()LRJ0;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final n()I
    .locals 1

    iget v0, p0, LPJ0;->layoutIndex_:I

    return v0
.end method
