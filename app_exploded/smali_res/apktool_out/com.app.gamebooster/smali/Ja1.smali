.class public final LJa1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Landroid/app/Activity;

.field public final synthetic g:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/content/Intent;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Landroid/content/Intent;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LJa1;->f:Landroid/app/Activity;

    iput-object p2, p0, LJa1;->g:Landroid/content/Intent;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LJa1;

    iget-object v0, p0, LJa1;->f:Landroid/app/Activity;

    iget-object v1, p0, LJa1;->g:Landroid/content/Intent;

    invoke-direct {p1, v0, v1, p2}, LJa1;-><init>(Landroid/app/Activity;Landroid/content/Intent;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LJa1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LJa1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LJa1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LJa1;->f:Landroid/app/Activity;

    iget-object v0, p0, LJa1;->g:Landroid/content/Intent;

    invoke-static {p1, v0}, LJa1;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
