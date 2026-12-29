.class public final Lvb;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Z

.field public final synthetic h:Lyb;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(ZLyb;JLyF;)V
    .locals 0

    iput-boolean p1, p0, Lvb;->g:Z

    iput-object p2, p0, Lvb;->h:Lyb;

    iput-wide p3, p0, Lvb;->i:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Lvb;

    iget-object v2, p0, Lvb;->h:Lyb;

    iget-wide v3, p0, Lvb;->i:J

    iget-boolean v1, p0, Lvb;->g:Z

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lvb;-><init>(ZLyb;JLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lvb;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lvb;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lvb;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lvb;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v6, p0

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, Lvb;->g:Z

    iget-object v1, p0, Lvb;->h:Lyb;

    if-nez p1, :cond_4

    iget-object v4, v1, Lyb;->a:Lv71;

    iput v3, p0, Lvb;->f:I

    const-wide/16 v5, 0x0

    iget-wide v7, p0, Lvb;->i:J

    move-object v9, p0

    invoke-virtual/range {v4 .. v9}, Lv71;->a(JJLAF;)Ljava/lang/Object;

    move-result-object p1

    move-object v6, v9

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    check-cast p1, Ltm2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_3

    :cond_4
    move-object v6, p0

    iget-object v1, v1, Lyb;->a:Lv71;

    iput v2, v6, Lvb;->f:I

    iget-wide v2, v6, Lvb;->i:J

    const-wide/16 v4, 0x0

    invoke-virtual/range {v1 .. v6}, Lv71;->a(JJLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_1
    return-object v0

    :cond_5
    :goto_2
    check-cast p1, Ltm2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
