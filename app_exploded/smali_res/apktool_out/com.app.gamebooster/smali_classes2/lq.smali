.class public final Llq;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final c:Lvs1;

.field public final synthetic d:LW92;


# direct methods
.method public constructor <init>(LW92;Ljm;Lvs1;)V
    .locals 0

    iput-object p1, p0, Llq;->d:LW92;

    invoke-direct {p0, p2}, LKQ;-><init>(Ljm;)V

    iput-object p3, p0, Llq;->c:Lvs1;

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Throwable;)V
    .locals 2

    iget-object p1, p0, Llq;->d:LW92;

    iget-object p1, p1, LW92;->c:Ljava/lang/Object;

    check-cast p1, Lqa2;

    iget-object v0, p0, LKQ;->b:Ljm;

    iget-object v1, p0, Llq;->c:Lvs1;

    invoke-virtual {p1, v0, v1}, Lqa2;->b(Ljm;Lvs1;)V

    return-void
.end method

.method public final h(ILjava/lang/Object;)V
    .locals 5

    check-cast p2, LF00;

    iget-object v0, p0, Llq;->c:Lvs1;

    move-object v1, v0

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->a:LIr0;

    invoke-static {p1}, Ljm;->a(I)Z

    move-result v2

    iget-object v3, v1, LIr0;->h:LFH1;

    invoke-static {p2, v3}, LeM;->V(LF00;LFH1;)Z

    move-result v3

    iget-object v4, p0, LKQ;->b:Ljm;

    if-eqz p2, :cond_2

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    if-eqz v2, :cond_1

    if-eqz v3, :cond_1

    invoke-virtual {v4, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    goto :goto_0

    :cond_1
    and-int/lit8 p1, p1, -0x2

    invoke-virtual {v4, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    :cond_2
    :goto_0
    if-eqz v2, :cond_3

    if-nez v3, :cond_3

    invoke-virtual {v1}, LIr0;->a()Z

    move-result p1

    if-nez p1, :cond_3

    invoke-static {p2}, LF00;->e(LF00;)V

    iget-object p1, p0, Llq;->d:LW92;

    iget-object p1, p1, LW92;->c:Ljava/lang/Object;

    check-cast p1, Lqa2;

    invoke-virtual {p1, v4, v0}, Lqa2;->b(Ljm;Lvs1;)V

    :cond_3
    return-void
.end method
