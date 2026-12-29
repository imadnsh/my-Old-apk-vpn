.class public abstract LRd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo41;

.field public static final b:Lo41;

.field public static final c:Lo41;

.field public static final d:Lo41;

.field public static final e:Lo41;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "message"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LRd;->a:Lo41;

    const-string v0, "replaceWith"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LRd;->b:Lo41;

    const-string v0, "level"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LRd;->c:Lo41;

    const-string v0, "expression"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LRd;->d:Lo41;

    const-string v0, "imports"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LRd;->e:Lo41;

    return-void
.end method

.method public static final a(LhI0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lsr;
    .locals 6

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "replaceWith"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lsr;

    sget-object v1, LFZ1;->o:LRc0;

    new-instance v2, Lw12;

    invoke-direct {v2, p2}, LKD;-><init>(Ljava/lang/Object;)V

    new-instance p2, Lkotlin/Pair;

    sget-object v3, LRd;->d:Lo41;

    invoke-direct {p2, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lki;

    new-instance v3, LQd;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, LQd;-><init>(LhI0;I)V

    sget-object v4, Ls00;->a:Ls00;

    invoke-direct {v2, v4, v3}, Lki;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    new-instance v3, Lkotlin/Pair;

    sget-object v4, LRd;->e:Lo41;

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p2, v3}, [Lkotlin/Pair;

    move-result-object p2

    invoke-static {p2}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p2

    invoke-direct {v0, p0, v1, p2}, Lsr;-><init>(LhI0;LRc0;Ljava/util/Map;)V

    new-instance p2, Lsr;

    sget-object v1, LFZ1;->m:LRc0;

    new-instance v2, Lw12;

    invoke-direct {v2, p1}, LKD;-><init>(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/Pair;

    sget-object v3, LRd;->a:Lo41;

    invoke-direct {p1, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, LSd;

    invoke-direct {v2, v0}, LKD;-><init>(Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    sget-object v3, LRd;->b:Lo41;

    invoke-direct {v0, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, LB10;

    sget-object v3, LFZ1;->n:LRc0;

    const-string v4, "topLevelFqName"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lkx;

    invoke-virtual {v3}, LRc0;->b()LRc0;

    move-result-object v5

    iget-object v3, v3, LRc0;->a:LSc0;

    invoke-virtual {v3}, LSc0;->f()Lo41;

    move-result-object v3

    invoke-direct {v4, v5, v3}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static {p3}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p3

    invoke-direct {v2, v4, p3}, LB10;-><init>(Lkx;Lo41;)V

    new-instance p3, Lkotlin/Pair;

    sget-object v3, LRd;->c:Lo41;

    invoke-direct {p3, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p1, v0, p3}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    invoke-direct {p2, p0, v1, p1}, Lsr;-><init>(LhI0;LRc0;Ljava/util/Map;)V

    return-object p2
.end method
