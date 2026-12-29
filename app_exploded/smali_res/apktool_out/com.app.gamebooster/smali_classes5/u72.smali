.class public final Lu72;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LNC;
.implements Lc72;


# instance fields
.field public c:LhL1;

.field public d:Lg82;

.field public e:Lh82;

.field public f:LbG;

.field public g:LzZ1;

.field public final h:LrR;

.field public i:LiE1;


# direct methods
.method public constructor <init>(LhL1;Lg82;Lh82;LbG;)V
    .locals 0

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, Lu72;->c:LhL1;

    iput-object p2, p0, Lu72;->d:Lg82;

    iput-object p3, p0, Lu72;->e:Lh82;

    iput-object p4, p0, Lu72;->f:LbG;

    new-instance p1, LKN1;

    const/16 p2, 0x9

    invoke-direct {p1, p0, p2}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, Lu72;->h:LrR;

    sget-object p1, LiE1;->e:LiE1;

    iput-object p1, p0, Lu72;->i:LiE1;

    return-void
.end method


# virtual methods
.method public final K(LYI0;)J
    .locals 2

    invoke-virtual {p0, p1}, Lu72;->M(LYI0;)LiE1;

    move-result-object p1

    invoke-virtual {p1}, LiE1;->d()J

    move-result-wide v0

    return-wide v0
.end method

.method public final M(LYI0;)LiE1;
    .locals 1

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p1, p0, Lu72;->i:LiE1;

    return-object p1

    :cond_0
    iget-object v0, p0, Lu72;->f:LbG;

    invoke-virtual {v0, p1}, LbG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LiE1;

    if-nez p1, :cond_1

    iget-object p1, p0, Lu72;->i:LiE1;

    return-object p1

    :cond_1
    iput-object p1, p0, Lu72;->i:LiE1;

    return-object p1
.end method

.method public final onAttach()V
    .locals 2

    invoke-super {p0}, Lg11;->onAttach()V

    iget-object v0, p0, Lu72;->c:LhL1;

    sget-object v1, Ltc2;->c:Ltc2;

    iput-object v1, v0, LhL1;->b:Ljava/lang/Object;

    iput-object p0, v0, LhL1;->a:Ljava/lang/Object;

    return-void
.end method

.method public final onDetach()V
    .locals 2

    iget-object v0, p0, Lu72;->c:LhL1;

    sget-object v1, Ltc2;->b:Ltc2;

    iput-object v1, v0, LhL1;->b:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, v0, LhL1;->a:Ljava/lang/Object;

    invoke-super {p0}, Lg11;->onDetach()V

    return-void
.end method

.method public final x()Lb72;
    .locals 1

    iget-object v0, p0, Lu72;->h:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb72;

    return-object v0
.end method
