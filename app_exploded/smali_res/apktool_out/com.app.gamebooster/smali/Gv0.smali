.class public final LGv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LIv0;


# direct methods
.method public constructor <init>(LIv0;LyF;)V
    .locals 0

    iput-object p1, p0, LGv0;->g:LIv0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LGv0;

    iget-object v0, p0, LGv0;->g:LIv0;

    invoke-direct {p1, v0, p2}, LGv0;-><init>(LIv0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LGv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LGv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LGv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LGv0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_2
    iget-object p1, p0, LGv0;->g:LIv0;

    iget-object v1, p1, LIv0;->d:Ltv0;

    sget-object v3, Ltv0;->c:Ltv0;

    if-ne v1, v3, :cond_3

    iget-boolean v1, p1, LIv0;->g:Z

    if-eqz v1, :cond_3

    invoke-static {}, Lcom/app/gamebooster/Utils;->appCancelLoad()V

    iput v2, p0, LGv0;->f:I

    const-wide/16 v3, 0x64

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_3
    const/4 v0, 0x0

    iput-boolean v0, p1, LIv0;->h:Z

    const/4 v0, 0x0

    iput-object v0, p1, LIv0;->m:LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
