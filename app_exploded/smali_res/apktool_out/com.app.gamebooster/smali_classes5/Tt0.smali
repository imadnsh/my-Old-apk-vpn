.class public final LTt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lbt0;

.field public final synthetic h:LYs0;

.field public final synthetic i:LPt0;


# direct methods
.method public constructor <init>(Lbt0;LYs0;LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbt0;",
            "LYs0;",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LTt0;->g:Lbt0;

    iput-object p2, p0, LTt0;->h:LYs0;

    iput-object p3, p0, LTt0;->i:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LTt0;

    iget-object v1, p0, LTt0;->h:LYs0;

    iget-object v2, p0, LTt0;->i:LPt0;

    iget-object v3, p0, LTt0;->g:Lbt0;

    invoke-direct {v0, v3, v1, v2, p1}, LTt0;-><init>(Lbt0;LYs0;LPt0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LTt0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LTt0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LTt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LTt0;->f:I

    const/4 v2, 0x1

    iget-object v3, p0, LTt0;->h:LYs0;

    const/4 v4, 0x2

    iget-object v5, p0, LTt0;->i:LPt0;

    iget-object v6, p0, LTt0;->g:Lbt0;

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, v3, LYs0;->i:Z

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    goto :goto_0

    :cond_3
    iput-boolean v2, v3, LYs0;->i:Z

    move p1, v2

    :goto_0
    iput-boolean p1, v6, Lbt0;->h:Z

    iput v2, p0, LTt0;->f:I

    invoke-static {v5, v3, v6, p0}, LPt0;->z(LPt0;LYs0;Lbt0;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    iget-object p1, v6, Lbt0;->f:Ljava/util/ArrayList;

    iput v4, p0, LTt0;->f:I

    invoke-static {v5, v3, p1, p0}, LPt0;->v(LPt0;LYs0;Ljava/util/ArrayList;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_2
    return-object v0

    :cond_5
    :goto_3
    invoke-static {v5, v6}, LPt0;->x(LPt0;Lbt0;)V

    iget-object p1, v6, Lbt0;->g:Lqt0;

    iget-object v0, v6, Lbt0;->e:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-eqz p1, :cond_6

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "InAppMessagesManager.logInAppMessagePreviewActions: Tags detected inside of the action click payload, ignoring because action came from IAM preview:: "

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v6, Lbt0;->g:Lqt0;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_7

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "InAppMessagesManager.logInAppMessagePreviewActions: Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: "

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
