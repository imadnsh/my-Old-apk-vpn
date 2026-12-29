.class public final Lcb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LF7;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LF7;Z)V
    .locals 0

    iput-object p1, p0, Lcb2;->i:LF7;

    iput-boolean p2, p0, Lcb2;->j:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_2

    :cond_1
    :goto_0
    sget-object p2, Lvb2;->j:Lo31;

    iget p2, p2, Lo31;->b:I

    const/4 v0, 0x0

    move v1, v0

    :goto_1
    if-ge v1, p2, :cond_4

    sget-object v2, Lvb2;->j:Lo31;

    invoke-virtual {v2, v1}, Lo31;->c(I)I

    move-result v5

    move-object v7, p1

    check-cast v7, LfC;

    invoke-virtual {v7, v1}, LfC;->d(I)Z

    move-result v2

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_3

    :cond_2
    new-instance v3, Lt8;

    const/16 v2, 0x9

    invoke-direct {v3, v1, v2}, Lt8;-><init>(II)V

    invoke-virtual {v7, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function1;

    sget-object v2, Le11;->a:Le11;

    invoke-static {v2, v0, v3}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    const/4 v8, 0x0

    iget-object v4, p0, Lcb2;->i:LF7;

    iget-boolean v6, p0, Lcb2;->j:Z

    invoke-static/range {v3 .. v8}, Lvb2;->m(Lh11;LF7;IZLXB;I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
