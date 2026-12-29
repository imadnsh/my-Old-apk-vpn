.class public final LyW;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LzW;

.field public final synthetic i:LXV;


# direct methods
.method public constructor <init>(LzW;LXV;LyF;)V
    .locals 0

    iput-object p1, p0, LyW;->h:LzW;

    iput-object p2, p0, LyW;->i:LXV;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LyW;

    iget-object v1, p0, LyW;->h:LzW;

    iget-object v2, p0, LyW;->i:LXV;

    invoke-direct {v0, v1, v2, p2}, LyW;-><init>(LzW;LXV;LyF;)V

    iput-object p1, v0, LyW;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LyW;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LyW;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LyW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LyW;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LyW;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, LyW;->h:LzW;

    iget-object v3, v1, LzW;->y:LHe0;

    iget-object v4, p0, LyW;->i:LXV;

    iget-wide v4, v4, LXV;->a:J

    iget-boolean v6, v1, LzW;->z:Z

    if-eqz v6, :cond_2

    const/high16 v6, -0x40800000    # -1.0f

    :goto_0
    invoke-static {v6, v4, v5}, Ltm2;->f(FJ)J

    move-result-wide v4

    goto :goto_1

    :cond_2
    const/high16 v6, 0x3f800000    # 1.0f

    goto :goto_0

    :goto_1
    iget-object v1, v1, LzW;->v:LFg1;

    sget-object v6, LvW;->a:LuW;

    sget-object v6, LFg1;->a:LFg1;

    if-ne v1, v6, :cond_3

    invoke-static {v4, v5}, Ltm2;->c(J)F

    move-result v1

    goto :goto_2

    :cond_3
    invoke-static {v4, v5}, Ltm2;->b(J)F

    move-result v1

    :goto_2
    new-instance v4, Ljava/lang/Float;

    invoke-direct {v4, v1}, Ljava/lang/Float;-><init>(F)V

    iput v2, p0, LyW;->f:I

    invoke-interface {v3, p1, v4, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
