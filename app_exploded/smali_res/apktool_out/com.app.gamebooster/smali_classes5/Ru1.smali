.class public final LRu1;
.super LG;
.source "SourceFile"


# instance fields
.field public final e:LUt1;

.field public final f:LRu1;

.field public final g:Lkx;

.field public final h:LTt1;

.field public final i:Z


# direct methods
.method public constructor <init>(LUt1;Lq41;LQU1;LIX1;LRu1;)V
    .locals 1

    const-string v0, "classProto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2, p3, p4}, LG;-><init>(Lq41;LQU1;LIX1;)V

    iput-object p1, p0, LRu1;->e:LUt1;

    iput-object p5, p0, LRu1;->f:LRu1;

    iget p3, p1, LUt1;->e:I

    invoke-static {p2, p3}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object p2

    iput-object p2, p0, LRu1;->g:Lkx;

    sget-object p2, LT80;->f:LR80;

    iget p3, p1, LUt1;->d:I

    invoke-virtual {p2, p3}, LR80;->d(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LTt1;

    if-nez p2, :cond_0

    sget-object p2, LTt1;->b:LTt1;

    :cond_0
    iput-object p2, p0, LRu1;->h:LTt1;

    sget-object p2, LT80;->g:LQ80;

    iget p1, p1, LUt1;->d:I

    invoke-virtual {p2, p1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, LRu1;->i:Z

    sget-object p1, LT80;->h:LQ80;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final j()LRc0;
    .locals 1

    iget-object v0, p0, LRu1;->g:Lkx;

    invoke-virtual {v0}, Lkx;->a()LRc0;

    move-result-object v0

    return-object v0
.end method
