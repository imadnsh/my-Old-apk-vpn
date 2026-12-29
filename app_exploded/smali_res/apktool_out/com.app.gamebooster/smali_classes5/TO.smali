.class public final LTO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHN0;LEL1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LTO;->a:I

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, LTO;->b:Ljava/lang/Object;

    iput-object p2, p0, LTO;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LWN0;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, LTO;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LTO;->b:Ljava/lang/Object;

    .line 6
    sget-object v0, Lwx;->c:Lwx;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    .line 7
    iget-object v1, v0, Lwx;->a:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lux;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p1, v1}, Lwx;->a(Ljava/lang/Class;[Ljava/lang/reflect/Method;)Lux;

    move-result-object v1

    .line 9
    :goto_0
    iput-object v1, p0, LTO;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/DefaultLifecycleObserver;LPN0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LTO;->a:I

    const-string v0, "defaultLifecycleObserver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LTO;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LTO;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 3

    iget v0, p0, LTO;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LTO;->c:Ljava/lang/Object;

    check-cast v0, Lux;

    iget-object v0, v0, Lux;->a:Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    iget-object v2, p0, LTO;->b:Ljava/lang/Object;

    invoke-static {v1, p1, p2, v2}, Lux;->a(Ljava/util/List;LXN0;LEN0;Ljava/lang/Object;)V

    sget-object v1, LEN0;->ON_ANY:LEN0;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v0, p1, p2, v2}, Lux;->a(Ljava/util/List;LXN0;LEN0;Ljava/lang/Object;)V

    return-void

    :pswitch_0
    sget-object p1, LEN0;->ON_START:LEN0;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, LTO;->b:Ljava/lang/Object;

    check-cast p1, LHN0;

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    iget-object p1, p0, LTO;->c:Ljava/lang/Object;

    check-cast p1, LEL1;

    invoke-virtual {p1}, LEL1;->d()V

    :cond_0
    return-void

    :pswitch_1
    iget-object v0, p0, LTO;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/DefaultLifecycleObserver;

    sget-object v1, LSO;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    packed-switch v1, :pswitch_data_1

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "ON_ANY must not been send by anybody"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_3
    invoke-interface {v0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onDestroy(LXN0;)V

    goto :goto_0

    :pswitch_4
    invoke-interface {v0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onStop(LXN0;)V

    goto :goto_0

    :pswitch_5
    invoke-interface {v0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onPause(LXN0;)V

    goto :goto_0

    :pswitch_6
    invoke-interface {v0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onResume(LXN0;)V

    goto :goto_0

    :pswitch_7
    invoke-interface {v0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onStart(LXN0;)V

    goto :goto_0

    :pswitch_8
    invoke-interface {v0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onCreate(LXN0;)V

    :goto_0
    iget-object v0, p0, LTO;->c:Ljava/lang/Object;

    check-cast v0, LPN0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LPN0;->onStateChanged(LXN0;LEN0;)V

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch
.end method
