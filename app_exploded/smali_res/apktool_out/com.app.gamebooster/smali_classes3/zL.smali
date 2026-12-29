.class public final LzL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lte0;

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Lte0;

.field public final synthetic m:Z

.field public final synthetic n:Lte0;

.field public final synthetic o:Z


# direct methods
.method public constructor <init>(Lte0;ZLjava/lang/String;Lte0;ZLte0;Z)V
    .locals 0

    iput-object p1, p0, LzL;->i:Lte0;

    iput-boolean p2, p0, LzL;->j:Z

    iput-object p3, p0, LzL;->k:Ljava/lang/String;

    iput-object p4, p0, LzL;->l:Lte0;

    iput-boolean p5, p0, LzL;->m:Z

    iput-object p6, p0, LzL;->n:Lte0;

    iput-boolean p7, p0, LzL;->o:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    move-object p1, v5

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    goto/16 :goto_2

    :cond_1
    :goto_0
    new-instance p1, LNK;

    iget-object p2, p0, LzL;->k:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-direct {p1, p2, v0}, LNK;-><init>(Ljava/lang/String;I)V

    const p2, 0x521783e6

    invoke-static {p2, p1, v5}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    move-object v4, v5

    const/16 v5, 0xc00

    iget-object v0, p0, LzL;->i:Lte0;

    iget-boolean v1, p0, LzL;->j:Z

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, LNL;->n(Lte0;ZLh11;LwB;LXB;I)V

    iget-boolean p1, p0, LzL;->j:Z

    if-nez p1, :cond_5

    sget-object p1, LLh;->a:LV81;

    sget-object p2, LyV0;->k:LCn;

    const/4 v0, 0x0

    invoke-static {p1, p2, v4, v0}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object p1

    invoke-static {v4}, Lrh0;->y(LXB;)I

    move-result p2

    move-object v8, v4

    check-cast v8, LfC;

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v0

    sget-object v1, Le11;->a:Le11;

    invoke-static {v4, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v2, LUB;->S8:LTB;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v3, v8, LfC;->S:Z

    if-eqz v3, :cond_2

    invoke-virtual {v8, v2}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v8}, LfC;->m0()V

    :goto_1
    sget-object v2, LTB;->f:LAb;

    invoke-static {v4, p1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTB;->e:LAb;

    invoke-static {v4, v0, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTB;->g:LAb;

    iget-boolean v0, v8, LfC;->S:Z

    if-nez v0, :cond_3

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    invoke-static {p2, v8, p2, p1}, LLz;->s(ILfC;ILAb;)V

    :cond_4
    sget-object p1, LTB;->d:LAb;

    invoke-static {v4, v1, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object v5, v4

    sget-object v4, LAB;->c:LwB;

    const/high16 v6, 0x30000

    const/16 v7, 0x1a

    iget-object v0, p0, LzL;->l:Lte0;

    const/4 v1, 0x0

    iget-boolean v2, p0, LzL;->m:Z

    const/4 v3, 0x0

    invoke-static/range {v0 .. v7}, Lgw2;->c(Lte0;Lh11;ZLqq0;LwB;LXB;II)V

    move-object v4, v5

    sget-object p1, LAB;->d:LwB;

    iget-object v0, p0, LzL;->n:Lte0;

    iget-boolean v2, p0, LzL;->o:Z

    move-object v4, p1

    invoke-static/range {v0 .. v7}, Lgw2;->c(Lte0;Lh11;ZLqq0;LwB;LXB;II)V

    const/4 p1, 0x1

    invoke-virtual {v8, p1}, LfC;->p(Z)V

    :cond_5
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
