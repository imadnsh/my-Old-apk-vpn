.class public final LOc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:Lkotlin/jvm/functions/Function1;

.field public final synthetic j:Lde2;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lde2;)V
    .locals 0

    iput-object p1, p0, LOc;->i:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, LOc;->j:Lde2;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, LpX0;

    check-cast p2, LiX0;

    check-cast p3, LqE;

    iget-wide v0, p3, LqE;->a:J

    invoke-interface {p2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object p2

    invoke-interface {p1}, LTy0;->z()Z

    move-result p3

    const-wide v0, 0xffffffffL

    const/16 v2, 0x20

    if-eqz p3, :cond_0

    iget-object p3, p0, LOc;->j:Lde2;

    iget-object p3, p3, Lde2;->d:LOl1;

    invoke-virtual {p3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p3

    iget-object v3, p0, LOc;->i:Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-nez p3, :cond_0

    const-wide/16 v3, 0x0

    goto :goto_0

    :cond_0
    iget p3, p2, Leo1;->a:I

    iget v3, p2, Leo1;->b:I

    int-to-long v4, p3

    shl-long/2addr v4, v2

    int-to-long v6, v3

    and-long/2addr v6, v0

    or-long v3, v4, v6

    :goto_0
    shr-long v5, v3, v2

    long-to-int p3, v5

    and-long/2addr v0, v3

    long-to-int v0, v0

    new-instance v1, Lk8;

    const/4 v2, 0x2

    invoke-direct {v1, p2, v2}, Lk8;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, v0, p2, v1}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
