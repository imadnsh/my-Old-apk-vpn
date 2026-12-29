.class public final LMb;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lmf2;

.field public final b:Ljava/lang/Object;

.field public final c:Ljd;

.field public final d:LOl1;

.field public final e:LOl1;

.field public final f:Lh41;

.field public final g:Lpd;

.field public final h:Lpd;

.field public final i:Lpd;

.field public final j:Lpd;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lmf2;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LMb;->a:Lmf2;

    .line 3
    iput-object p3, p0, LMb;->b:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljd;

    const/4 v1, 0x0

    const/16 v2, 0x3c

    invoke-direct {v0, p2, p1, v1, v2}, Ljd;-><init>(Lmf2;Ljava/lang/Object;Lpd;I)V

    iput-object v0, p0, LMb;->c:Ljd;

    .line 5
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LMb;->d:LOl1;

    .line 6
    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LMb;->e:LOl1;

    .line 7
    new-instance p1, Lh41;

    invoke-direct {p1}, Lh41;-><init>()V

    iput-object p1, p0, LMb;->f:Lh41;

    .line 8
    new-instance p1, LMY1;

    const/4 p2, 0x3

    invoke-direct {p1, p3, p2}, LMY1;-><init>(Ljava/lang/Object;I)V

    .line 9
    iget-object p1, v0, Ljd;->c:Lpd;

    .line 10
    instance-of p2, p1, Lld;

    if-eqz p2, :cond_0

    sget-object p3, Lrh0;->e:Lld;

    goto :goto_0

    .line 11
    :cond_0
    instance-of p3, p1, Lmd;

    if-eqz p3, :cond_1

    sget-object p3, Lrh0;->f:Lmd;

    goto :goto_0

    .line 12
    :cond_1
    instance-of p3, p1, Lnd;

    if-eqz p3, :cond_2

    sget-object p3, Lrh0;->g:Lnd;

    goto :goto_0

    .line 13
    :cond_2
    sget-object p3, Lrh0;->h:Lod;

    .line 14
    :goto_0
    iput-object p3, p0, LMb;->g:Lpd;

    if-eqz p2, :cond_3

    .line 15
    sget-object p1, Lrh0;->a:Lld;

    goto :goto_1

    .line 16
    :cond_3
    instance-of p2, p1, Lmd;

    if-eqz p2, :cond_4

    sget-object p1, Lrh0;->b:Lmd;

    goto :goto_1

    .line 17
    :cond_4
    instance-of p1, p1, Lnd;

    if-eqz p1, :cond_5

    sget-object p1, Lrh0;->c:Lnd;

    goto :goto_1

    .line 18
    :cond_5
    sget-object p1, Lrh0;->d:Lod;

    .line 19
    :goto_1
    iput-object p1, p0, LMb;->h:Lpd;

    .line 20
    iput-object p3, p0, LMb;->i:Lpd;

    .line 21
    iput-object p1, p0, LMb;->j:Lpd;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lmf2;Ljava/lang/Object;I)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 22
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LMb;-><init>(Ljava/lang/Object;Lmf2;Ljava/lang/Object;)V

    return-void
.end method

.method public static final a(LMb;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LMb;->a:Lmf2;

    iget-object v1, p0, LMb;->j:Lpd;

    iget-object v2, p0, LMb;->i:Lpd;

    iget-object v3, p0, LMb;->g:Lpd;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object p0, p0, LMb;->h:Lpd;

    invoke-static {v1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_1

    :cond_0
    check-cast v0, Lnf2;

    iget-object p0, v0, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lpd;

    invoke-virtual {p0}, Lpd;->b()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v4, v3, :cond_3

    invoke-virtual {p0, v4}, Lpd;->a(I)F

    move-result v6

    invoke-virtual {v2, v4}, Lpd;->a(I)F

    move-result v7

    cmpg-float v6, v6, v7

    if-ltz v6, :cond_1

    invoke-virtual {p0, v4}, Lpd;->a(I)F

    move-result v6

    invoke-virtual {v1, v4}, Lpd;->a(I)F

    move-result v7

    cmpl-float v6, v6, v7

    if-lez v6, :cond_2

    :cond_1
    invoke-virtual {p0, v4}, Lpd;->a(I)F

    move-result v5

    invoke-virtual {v2, v4}, Lpd;->a(I)F

    move-result v6

    invoke-virtual {v1, v4}, Lpd;->a(I)F

    move-result v7

    invoke-static {v5, v6, v7}, Lfk0;->q(FFF)F

    move-result v5

    invoke-virtual {p0, v5, v4}, Lpd;->e(FI)V

    const/4 v5, 0x1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    if-eqz v5, :cond_4

    iget-object p1, v0, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_4
    :goto_1
    return-object p1
.end method

.method public static final b(LMb;)V
    .locals 3

    iget-object v0, p0, LMb;->c:Ljd;

    iget-object v1, v0, Ljd;->c:Lpd;

    invoke-virtual {v1}, Lpd;->d()V

    const-wide/high16 v1, -0x8000000000000000L

    iput-wide v1, v0, Ljd;->d:J

    iget-object p0, p0, LMb;->d:LOl1;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public static c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;
    .locals 11

    iget-object v0, p0, LMb;->a:Lmf2;

    check-cast v0, Lnf2;

    iget-object v0, v0, Lnf2;->b:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LMb;->c:Ljd;

    iget-object v1, v1, Ljd;->c:Lpd;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {p0}, LMb;->d()Ljava/lang/Object;

    move-result-object v8

    iget-object v7, p0, LMb;->a:Lmf2;

    new-instance v5, Lj62;

    move-object v0, v7

    check-cast v0, Lnf2;

    iget-object v0, v0, Lnf2;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Lpd;

    move-object v9, p1

    move-object v6, p2

    invoke-direct/range {v5 .. v10}, Lj62;-><init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V

    iget-object p1, p0, LMb;->c:Ljd;

    iget-wide v6, p1, Ljd;->d:J

    iget-object p1, p0, LMb;->f:Lh41;

    new-instance v2, LJb;

    const/4 v8, 0x0

    move-object v3, p0

    invoke-direct/range {v2 .. v8}, LJb;-><init>(LMb;Ljava/lang/Object;Lj62;JLyF;)V

    invoke-static {p1, v2, p3}, Lh41;->a(Lh41;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LMb;->c:Ljd;

    iget-object v0, v0, Ljd;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final e(LyF;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LKb;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p2, v1}, LKb;-><init>(LMb;Ljava/lang/Object;LyF;)V

    iget-object p2, p0, LMb;->f:Lh41;

    invoke-static {p2, v0, p1}, Lh41;->a(Lh41;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
