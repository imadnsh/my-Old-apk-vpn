.class public final LjR0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh7;


# instance fields
.field public final synthetic a:LcR0;

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public constructor <init>(LcR0;Landroid/app/Activity;)V
    .locals 0

    iput-object p1, p0, LjR0;->a:LcR0;

    iput-object p2, p0, LjR0;->b:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, LjR0;->a:LcR0;

    iget-object v1, v0, LcR0;->b:LWl0;

    new-instance v2, LhR0;

    invoke-direct {v2, v0}, LhR0;-><init>(LcR0;)V

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v1, v2}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    sget-object v0, LY61;->a:LY61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "context"

    iget-object v1, p0, LjR0;->b:Landroid/app/Activity;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/content/Intent;

    const-string v2, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "package:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-static {v1, v0}, LjR0;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, LjR0;->a:LcR0;

    iget-object v1, v0, LcR0;->c:LUq2;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LUq2;->a(Ljava/lang/Object;)V

    iget-object v0, v0, LcR0;->d:LF20;

    sget-object v1, LiR0;->i:LiR0;

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
