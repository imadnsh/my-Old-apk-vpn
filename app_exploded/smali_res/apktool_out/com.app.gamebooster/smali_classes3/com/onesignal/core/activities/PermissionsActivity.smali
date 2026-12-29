.class public final Lcom/onesignal/core/activities/PermissionsActivity;
.super Landroidx/activity/ComponentActivity;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/onesignal/core/activities/PermissionsActivity;",
        "Landroidx/activity/ComponentActivity;",
        "<init>",
        "()V",
        "com.onesignal.core"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final b:Lpo2;


# direct methods
.method public constructor <init>()V
    .locals 6

    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    new-instance v0, Lcom/onesignal/core/activities/PermissionsActivity$a;

    invoke-direct {v0, p0}, Lcom/onesignal/core/activities/PermissionsActivity$a;-><init>(Landroidx/activity/ComponentActivity;)V

    new-instance v1, Lpo2;

    const-class v2, Lnn1;

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    new-instance v3, Lcom/onesignal/core/activities/PermissionsActivity$b;

    invoke-direct {v3, p0}, Lcom/onesignal/core/activities/PermissionsActivity$b;-><init>(Landroidx/activity/ComponentActivity;)V

    new-instance v4, Lcom/onesignal/core/activities/PermissionsActivity$c;

    const/4 v5, 0x0

    invoke-direct {v4, v5, p0}, Lcom/onesignal/core/activities/PermissionsActivity$c;-><init>(Lte0;Landroidx/activity/ComponentActivity;)V

    invoke-direct {v1, v2, v3, v0, v4}, Lpo2;-><init>(LXD0;Lcom/onesignal/core/activities/PermissionsActivity$b;Lcom/onesignal/core/activities/PermissionsActivity$a;Lcom/onesignal/core/activities/PermissionsActivity$c;)V

    iput-object v1, p0, Lcom/onesignal/core/activities/PermissionsActivity;->b:Lpo2;

    return-void
.end method

.method public static final e(Lcom/onesignal/core/activities/PermissionsActivity;Landroid/os/Bundle;LAF;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Len1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Len1;

    iget v1, v0, Len1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Len1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Len1;

    invoke-direct {v0, p0, p2}, Len1;-><init>(Lcom/onesignal/core/activities/PermissionsActivity;LyF;)V

    :goto_0
    iget-object p2, v0, Len1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Len1;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Len1;->g:Ljava/lang/String;

    iget-object p1, v0, Len1;->f:Lcom/onesignal/core/activities/PermissionsActivity;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p1, :cond_6

    const-string p2, "INTENT_EXTRA_CALLBACK_CLASS"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :try_start_0
    invoke-static {p2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const-string p2, "INTENT_EXTRA_PERMISSION_TYPE"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v2, "INTENT_EXTRA_ANDROID_PERMISSION_STRING"

    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/onesignal/core/activities/PermissionsActivity;->f()Lnn1;

    move-result-object v2

    iput-object p0, v0, Len1;->f:Lcom/onesignal/core/activities/PermissionsActivity;

    iput-object p1, v0, Len1;->g:Ljava/lang/String;

    iput v3, v0, Len1;->j:I

    invoke-virtual {v2, p0, p2, p1, v0}, Lnn1;->b(Lcom/onesignal/core/activities/PermissionsActivity;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v4, p1

    move-object p1, p0

    move-object p0, v4

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_4

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    const p0, 0x7f010043

    const p2, 0x7f010044

    invoke-virtual {p1, p0, p2}, Landroid/app/Activity;->overridePendingTransition(II)V

    goto :goto_2

    :cond_4
    if-eqz p0, :cond_6

    invoke-virtual {p1}, Lcom/onesignal/core/activities/PermissionsActivity;->f()Lnn1;

    move-result-object p2

    iget-object p2, p2, Lnn1;->e:Lg02;

    invoke-virtual {p2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v1, 0x0

    invoke-virtual {p2, v1, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-virtual {p1}, Lcom/onesignal/core/activities/PermissionsActivity;->f()Lnn1;

    move-result-object p2

    invoke-static {p1, p0}, LeM;->n0(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result v0

    iget-object p2, p2, Lnn1;->a:Lv42;

    invoke-virtual {p2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LzH1;

    iput-boolean v0, p2, LzH1;->c:Z

    filled-new-array {p0}, [Ljava/lang/String;

    move-result-object p0

    const/4 p2, 0x2

    invoke-static {p1, p0, p2}, LeM;->l0(Landroid/app/Activity;[Ljava/lang/String;I)V

    goto :goto_2

    :catch_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Could not find callback class for PermissionActivity: "

    invoke-static {p1, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    :goto_2
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "me"    # Landroid/view/MotionEvent;

    const-string v0, "com.onesignal"

    invoke-static {p0, v0, p1}, Lcom/safedk/android/analytics/brandsafety/DetectTouchUtils;->activityOnTouch(Landroid/app/Activity;Ljava/lang/String;Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public final f()Lnn1;
    .locals 1

    iget-object v0, p0, Lcom/onesignal/core/activities/PermissionsActivity;->b:Lpo2;

    invoke-virtual {v0}, Lpo2;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnn1;

    return-object v0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    const p1, 0x7f010043

    const v0, 0x7f010044

    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    return-void

    :cond_0
    invoke-static {p0}, LC90;->N(LXN0;)LKN0;

    move-result-object p1

    new-instance v0, Lgn1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lgn1;-><init>(Lcom/onesignal/core/activities/PermissionsActivity;LyF;)V

    const/4 v2, 0x3

    invoke-static {p1, v1, v1, v0, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    invoke-static {p0}, LC90;->N(LXN0;)LKN0;

    move-result-object p1

    new-instance v0, Lhn1;

    invoke-direct {v0, p0, v1}, Lhn1;-><init>(Lcom/onesignal/core/activities/PermissionsActivity;LyF;)V

    invoke-static {p1, v1, v1, v0, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 3

    const-string v0, "intent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onNewIntent(Landroid/content/Intent;)V

    invoke-static {p0}, LC90;->N(LXN0;)LKN0;

    move-result-object v0

    new-instance v1, Lin1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lin1;-><init>(Lcom/onesignal/core/activities/PermissionsActivity;Landroid/content/Intent;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final onPause()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    invoke-virtual {p0}, Lcom/onesignal/core/activities/PermissionsActivity;->f()Lnn1;

    move-result-object v0

    iget-object v0, v0, Lnn1;->e:Lg02;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 8

    const-string v0, "permissions"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "grantResults"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    array-length p1, p2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    :goto_0
    move v5, v0

    goto :goto_1

    :cond_0
    aget-object p1, p2, v0

    invoke-static {p0, p1}, LeM;->n0(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result v0

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Lcom/onesignal/core/activities/PermissionsActivity;->f()Lnn1;

    move-result-object v4

    iget-object p1, v4, Lnn1;->e:Lg02;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x0

    invoke-virtual {p1, v7, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-static {v4}, Luh0;->z(Lno2;)LUy;

    move-result-object p1

    new-instance v1, Lpn1;

    const/4 v6, 0x0

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, Lpn1;-><init>([Ljava/lang/String;[ILnn1;ZLyF;)V

    const/4 p2, 0x3

    invoke-static {p1, v7, v7, v1, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1
    return-void
.end method
