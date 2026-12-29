.class public final LjB;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Landroidx/activity/ComponentActivity;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/ComponentActivity;I)V
    .locals 0

    iput p2, p0, LjB;->i:I

    iput-object p1, p0, LjB;->j:Landroidx/activity/ComponentActivity;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LjB;->i:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LUd1;

    new-instance v1, LWA;

    const/4 v2, 0x1

    iget-object v3, p0, LjB;->j:Landroidx/activity/ComponentActivity;

    invoke-direct {v1, v3, v2}, LWA;-><init>(Landroidx/activity/ComponentActivity;I)V

    invoke-direct {v0, v1}, LUd1;-><init>(Ljava/lang/Runnable;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-lt v1, v2, :cond_1

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Ll;

    const/16 v4, 0x16

    invoke-direct {v2, v4, v3, v0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    invoke-static {v3, v0}, Landroidx/activity/ComponentActivity;->access$addObserverForBackInvoker(Landroidx/activity/ComponentActivity;LUd1;)V

    :cond_1
    :goto_0
    return-object v0

    :pswitch_0
    new-instance v0, Lse0;

    iget-object v1, p0, LjB;->j:Landroidx/activity/ComponentActivity;

    invoke-static {v1}, Landroidx/activity/ComponentActivity;->access$getReportFullyDrawnExecutor$p(Landroidx/activity/ComponentActivity;)LfB;

    move-result-object v2

    new-instance v3, LjB;

    const/4 v4, 0x1

    invoke-direct {v3, v1, v4}, LjB;-><init>(Landroidx/activity/ComponentActivity;I)V

    invoke-direct {v0, v2, v3}, Lse0;-><init>(LfB;LjB;)V

    return-object v0

    :pswitch_1
    iget-object v0, p0, LjB;->j:Landroidx/activity/ComponentActivity;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->reportFullyDrawn()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    new-instance v0, LIL1;

    iget-object v1, p0, LjB;->j:Landroidx/activity/ComponentActivity;

    invoke-virtual {v1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v2

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v3

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    invoke-direct {v0, v2, v1, v3}, LIL1;-><init>(Landroid/app/Application;LHL1;Landroid/os/Bundle;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
