.class public final Lin1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lcom/onesignal/core/activities/PermissionsActivity;

.field public final synthetic h:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Lcom/onesignal/core/activities/PermissionsActivity;Landroid/content/Intent;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/core/activities/PermissionsActivity;",
            "Landroid/content/Intent;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lin1;->g:Lcom/onesignal/core/activities/PermissionsActivity;

    iput-object p2, p0, Lin1;->h:Landroid/content/Intent;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lin1;

    iget-object v0, p0, Lin1;->g:Lcom/onesignal/core/activities/PermissionsActivity;

    iget-object v1, p0, Lin1;->h:Landroid/content/Intent;

    invoke-direct {p1, v0, v1, p2}, Lin1;-><init>(Lcom/onesignal/core/activities/PermissionsActivity;Landroid/content/Intent;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lin1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lin1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lin1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lin1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lin1;->h:Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    iput v2, p0, Lin1;->f:I

    iget-object v1, p0, Lin1;->g:Lcom/onesignal/core/activities/PermissionsActivity;

    invoke-static {v1, p1, p0}, Lcom/onesignal/core/activities/PermissionsActivity;->e(Lcom/onesignal/core/activities/PermissionsActivity;Landroid/os/Bundle;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
