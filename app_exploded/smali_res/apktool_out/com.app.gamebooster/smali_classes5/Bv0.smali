.class public final LBv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LIv0;


# direct methods
.method public constructor <init>(LIv0;LyF;)V
    .locals 0

    iput-object p1, p0, LBv0;->f:LIv0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LBv0;

    iget-object v0, p0, LBv0;->f:LIv0;

    invoke-direct {p1, v0, p2}, LBv0;-><init>(LIv0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LBv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LBv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LBv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LBv0;->f:LIv0;

    iget-object v0, p1, LIv0;->d:Ltv0;

    sget-object v1, Ltv0;->c:Ltv0;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iget-object v1, p1, LIv0;->k:LzZ1;

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iput-object v3, p1, LIv0;->k:LzZ1;

    invoke-virtual {p1}, LIv0;->c()V

    iget-object v1, p1, LIv0;->l:LzZ1;

    if-eqz v1, :cond_2

    invoke-virtual {v1, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iput-object v3, p1, LIv0;->e:LQ51;

    iget-object v1, p1, LIv0;->f:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    sget-object v1, Ltv0;->a:Ltv0;

    iput-object v1, p1, LIv0;->d:Ltv0;

    iput-boolean v2, p1, LIv0;->g:Z

    iput-boolean v2, p1, LIv0;->h:Z

    iput-object v3, p1, LIv0;->l:LzZ1;

    if-eqz v0, :cond_3

    invoke-static {}, Lcom/app/gamebooster/Utils;->appCancelLoad()V

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
