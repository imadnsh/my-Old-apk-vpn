.class public final LZ72;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public f:I

.field public synthetic g:LDr1;

.field public synthetic h:J

.field public final synthetic i:LSG;

.field public final synthetic j:LV31;

.field public final synthetic k:Ls31;


# direct methods
.method public constructor <init>(LSG;LV31;Ls31;LyF;)V
    .locals 0

    iput-object p1, p0, LZ72;->i:LSG;

    iput-object p2, p0, LZ72;->j:LV31;

    iput-object p3, p0, LZ72;->k:Ls31;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, LDr1;

    check-cast p2, Lsd1;

    iget-wide v0, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance p2, LZ72;

    iget-object v2, p0, LZ72;->j:LV31;

    iget-object v3, p0, LZ72;->k:Ls31;

    iget-object v4, p0, LZ72;->i:LSG;

    invoke-direct {p2, v4, v2, v3, p3}, LZ72;-><init>(LSG;LV31;Ls31;LyF;)V

    iput-object p1, p2, LZ72;->g:LDr1;

    iput-wide v0, p2, LZ72;->h:J

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {p2, p1}, LZ72;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LZ72;->f:I

    const/4 v2, 0x3

    iget-object v3, p0, LZ72;->i:LSG;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LZ72;->g:LDr1;

    iget-wide v8, p0, LZ72;->h:J

    new-instance v6, LX72;

    iget-object v10, p0, LZ72;->k:Ls31;

    const/4 v11, 0x0

    iget-object v7, p0, LZ72;->j:LV31;

    invoke-direct/range {v6 .. v11}, LX72;-><init>(LV31;JLs31;LyF;)V

    invoke-static {v3, v4, v4, v6, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    iput v5, p0, LZ72;->f:I

    invoke-virtual {p1, p0}, LDr1;->j(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    new-instance v0, LY72;

    iget-object v1, p0, LZ72;->j:LV31;

    iget-object v5, p0, LZ72;->k:Ls31;

    invoke-direct {v0, v1, p1, v5, v4}, LY72;-><init>(LV31;ZLs31;LyF;)V

    invoke-static {v3, v4, v4, v0, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
