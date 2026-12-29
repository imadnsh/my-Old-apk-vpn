.class public final LS3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, LS3;->i:I

    iput-object p1, p0, LS3;->j:Ljava/lang/Object;

    iput-object p2, p0, LS3;->k:Ljava/lang/Object;

    iput-object p3, p0, LS3;->l:Ljava/lang/Object;

    iput-object p4, p0, LS3;->m:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static safedk_Activity_startActivity_1c49a06a0ef633f5c4105ccd8986fc08(Landroid/app/Activity;Landroid/content/Intent;Landroid/os/Bundle;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # Landroid/os/Bundle;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    iget v0, p0, LS3;->i:I

    const/4 v1, 0x4

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    const/4 v4, 0x2

    iget-object v5, p0, LS3;->m:Ljava/lang/Object;

    iget-object v6, p0, LS3;->j:Ljava/lang/Object;

    iget-object v7, p0, LS3;->k:Ljava/lang/Object;

    iget-object v8, p0, LS3;->l:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v7, Landroid/view/ViewGroup;

    check-cast v6, Landroidx/fragment/app/g;

    invoke-static {v4}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    const-string v1, "FragmentManager"

    if-eqz v0, :cond_0

    const-string v0, "Attempting to create TransitionSeekController"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object v0, v6, Landroidx/fragment/app/g;->f:LFd0;

    invoke-virtual {v0, v7, v8}, LFd0;->i(Landroid/view/ViewGroup;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v6, Landroidx/fragment/app/g;->q:Ljava/lang/Object;

    if-nez v0, :cond_2

    invoke-static {v4}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "TransitionSeekController was not created."

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    iput-boolean v3, v6, Landroidx/fragment/app/g;->r:Z

    goto :goto_0

    :cond_2
    check-cast v5, LYE1;

    new-instance v0, LOP;

    invoke-direct {v0, v6, v8, v7}, LOP;-><init>(Landroidx/fragment/app/g;Ljava/lang/Object;Landroid/view/ViewGroup;)V

    iput-object v0, v5, LYE1;->a:Ljava/lang/Object;

    invoke-static {v4}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Started executing operations from "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v6, Landroidx/fragment/app/g;->d:Landroidx/fragment/app/E;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " to "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v6, Landroidx/fragment/app/g;->e:Landroidx/fragment/app/E;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    :goto_0
    return-object v2

    :pswitch_0
    check-cast v6, Ljava/lang/Long;

    if-eqz v6, :cond_4

    check-cast v7, Lgt;

    check-cast v8, LMK;

    check-cast v5, Ljava/util/Locale;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    iget-object v0, v8, LMK;->c:Ljava/lang/String;

    check-cast v7, Lht;

    sget-object v4, Lht;->d:Ljava/time/ZoneId;

    iget-object v4, v7, Lgt;->a:Ljava/util/LinkedHashMap;

    invoke-static {v2, v3, v0, v5, v4}, LUv2;->A(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    :cond_4
    const-string v0, ""

    :cond_5
    const/4 v2, 0x0

    invoke-static {v2, v2}, Lbv2;->g(II)J

    move-result-wide v2

    new-instance v4, LB82;

    invoke-direct {v4, v0, v2, v3, v1}, LB82;-><init>(Ljava/lang/String;JI)V

    invoke-static {v4}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    return-object v0

    :pswitch_1
    check-cast v6, LET;

    check-cast v7, Lte0;

    check-cast v8, LCT;

    check-cast v5, LbJ0;

    invoke-virtual {v6, v7, v8, v5}, LET;->d(Lte0;LCT;LbJ0;)V

    return-object v2

    :pswitch_2
    check-cast v8, Landroid/content/Intent;

    check-cast v7, Landroid/app/Activity;

    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_f

    const-string v0, "ACTIVITY"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v9, 0x3

    if-eqz v0, :cond_6

    move v0, v3

    goto :goto_1

    :cond_6
    const-string v0, "BROADCAST"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    move v0, v4

    goto :goto_1

    :cond_7
    const-string v0, "SERVICE"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    move v0, v9

    goto :goto_1

    :cond_8
    const-string v0, "FOREGROUND_SERVICE"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    move v0, v1

    goto :goto_1

    :cond_9
    const-string v0, "CALLBACK"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    const/4 v0, 0x5

    :goto_1
    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    if-eqz v0, :cond_d

    if-eq v0, v3, :cond_c

    if-eq v0, v4, :cond_b

    if-eq v0, v9, :cond_a

    if-eq v0, v1, :cond_c

    goto :goto_2

    :cond_a
    sget-object v0, LVO0;->a:LVO0;

    invoke-virtual {v0, v7, v8}, LVO0;->a(Landroid/content/Context;Landroid/content/Intent;)V

    goto :goto_2

    :cond_b
    invoke-virtual {v7, v8}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_2

    :cond_c
    invoke-virtual {v7, v8}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    goto :goto_2

    :cond_d
    check-cast v5, Landroid/os/Bundle;

    invoke-static {v7, v8, v5}, LS3;->safedk_Activity_startActivity_1c49a06a0ef633f5c4105ccd8986fc08(Landroid/app/Activity;Landroid/content/Intent;Landroid/os/Bundle;)V

    :goto_2
    return-object v2

    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "No enum constant androidx.glance.appwidget.action.ActionTrampolineType."

    invoke-virtual {v1, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Name is null"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
