.class public final LrL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# instance fields
.field public final synthetic i:Lgt;

.field public final synthetic j:Ljt;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Let;

.field public final synthetic m:Ljava/lang/Long;

.field public final synthetic n:LbL;

.field public final synthetic o:LjP1;

.field public final synthetic p:LTK;


# direct methods
.method public constructor <init>(Lgt;Ljt;Lkotlin/jvm/functions/Function1;Let;Ljava/lang/Long;LbL;LjP1;LTK;)V
    .locals 0

    iput-object p1, p0, LrL;->i:Lgt;

    iput-object p2, p0, LrL;->j:Ljt;

    iput-object p3, p0, LrL;->k:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LrL;->l:Let;

    iput-object p5, p0, LrL;->m:Ljava/lang/Long;

    iput-object p6, p0, LrL;->n:LbL;

    iput-object p7, p0, LrL;->o:LjP1;

    iput-object p8, p0, LrL;->p:LTK;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LOK0;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    move-object v8, p3

    check-cast v8, LXB;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p3

    and-int/lit8 p4, p3, 0x6

    if-nez p4, :cond_1

    move-object p4, v8

    check-cast p4, LfC;

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_0

    const/4 p4, 0x4

    goto :goto_0

    :cond_0
    const/4 p4, 0x2

    :goto_0
    or-int/2addr p4, p3

    goto :goto_1

    :cond_1
    move p4, p3

    :goto_1
    and-int/lit8 p3, p3, 0x30

    if-nez p3, :cond_3

    move-object p3, v8

    check-cast p3, LfC;

    invoke-virtual {p3, p2}, LfC;->d(I)Z

    move-result p3

    if-eqz p3, :cond_2

    const/16 p3, 0x20

    goto :goto_2

    :cond_2
    const/16 p3, 0x10

    :goto_2
    or-int/2addr p4, p3

    :cond_3
    and-int/lit16 p3, p4, 0x93

    const/16 p4, 0x92

    if-ne p3, p4, :cond_5

    move-object p3, v8

    check-cast p3, LfC;

    invoke-virtual {p3}, LfC;->A()Z

    move-result p4

    if-nez p4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p3}, LfC;->R()V

    goto/16 :goto_7

    :cond_5
    :goto_3
    iget-object p3, p0, LrL;->i:Lgt;

    check-cast p3, Lht;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p4, p0, LrL;->j:Ljt;

    if-gtz p2, :cond_6

    :goto_4
    move-object v0, p4

    goto :goto_5

    :cond_6
    iget-wide v0, p4, Ljt;->e:J

    invoke-static {v0, v1}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    move-result-object p4

    sget-object v0, Lht;->d:Ljava/time/ZoneId;

    invoke-virtual {p4, v0}, Ljava/time/Instant;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    move-result-object p4

    invoke-virtual {p4}, Ljava/time/ZonedDateTime;->toLocalDate()Ljava/time/LocalDate;

    move-result-object p4

    int-to-long v0, p2

    invoke-virtual {p4, v0, v1}, Ljava/time/LocalDate;->plusMonths(J)Ljava/time/LocalDate;

    move-result-object p2

    invoke-virtual {p3, p2}, Lht;->d(Ljava/time/LocalDate;)Ljt;

    move-result-object p4

    goto :goto_4

    :goto_5
    check-cast p1, LPK0;

    iget-object p1, p1, LPK0;->a:LLl1;

    new-instance p2, LTl1;

    invoke-direct {p2, p1}, LTl1;-><init>(LLl1;)V

    sget-object p1, LyV0;->b:LDn;

    const/4 p3, 0x0

    invoke-static {p3, p1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object p1

    invoke-static {v8}, Lrh0;->y(LXB;)I

    move-result p3

    move-object p4, v8

    check-cast p4, LfC;

    invoke-virtual {p4}, LfC;->l()Lsn1;

    move-result-object v1

    invoke-static {v8, p2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p2

    sget-object v2, LUB;->S8:LTB;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LTB;->b:LQC;

    invoke-virtual {p4}, LfC;->c0()V

    iget-boolean v3, p4, LfC;->S:Z

    if-eqz v3, :cond_7

    invoke-virtual {p4, v2}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_7
    invoke-virtual {p4}, LfC;->m0()V

    :goto_6
    sget-object v2, LTB;->f:LAb;

    invoke-static {v8, p1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTB;->e:LAb;

    invoke-static {v8, v1, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object p1, LTB;->g:LAb;

    iget-boolean v1, p4, LfC;->S:Z

    if-nez v1, :cond_8

    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    :cond_8
    invoke-static {p3, p4, p3, p1}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    sget-object p1, LTB;->d:LAb;

    invoke-static {v8, p2, p1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object p1, p0, LrL;->l:Let;

    iget-wide v2, p1, Let;->d:J

    const v9, 0x36000

    iget-object v1, p0, LrL;->k:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LrL;->m:Ljava/lang/Long;

    iget-object v5, p0, LrL;->n:LbL;

    iget-object v6, p0, LrL;->o:LjP1;

    iget-object v7, p0, LrL;->p:LTK;

    invoke-static/range {v0 .. v9}, LNL;->g(Ljt;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;LbL;LjP1;LTK;LXB;I)V

    const/4 p1, 0x1

    invoke-virtual {p4, p1}, LfC;->p(Z)V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
