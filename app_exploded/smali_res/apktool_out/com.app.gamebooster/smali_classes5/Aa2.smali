.class public final LAa2;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final c:Lvs1;

.field public final d:I

.field public final e:LFH1;

.field public final synthetic f:Lg6;


# direct methods
.method public constructor <init>(Lg6;Ljm;Lvs1;I)V
    .locals 0

    iput-object p1, p0, LAa2;->f:Lg6;

    invoke-direct {p0, p2}, LKQ;-><init>(Ljm;)V

    iput-object p3, p0, LAa2;->c:Lvs1;

    iput p4, p0, LAa2;->d:I

    check-cast p3, LDm;

    iget-object p1, p3, LDm;->a:LIr0;

    iget-object p1, p1, LIr0;->h:LFH1;

    iput-object p1, p0, LAa2;->e:LFH1;

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Throwable;)V
    .locals 4

    iget v0, p0, LAa2;->d:I

    add-int/lit8 v0, v0, 0x1

    iget-object v1, p0, LAa2;->c:Lvs1;

    iget-object v2, p0, LAa2;->f:Lg6;

    iget-object v3, p0, LKQ;->b:Ljm;

    invoke-virtual {v2, v0, v3, v1}, Lg6;->c(ILjm;Lvs1;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v3, p1}, Ljm;->e(Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public final h(ILjava/lang/Object;)V
    .locals 3

    check-cast p2, LF00;

    iget-object v0, p0, LKQ;->b:Ljm;

    if-eqz p2, :cond_1

    invoke-static {p1}, Ljm;->b(I)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, LAa2;->e:LFH1;

    invoke-static {p2, v1}, LeM;->V(LF00;LFH1;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    return-void

    :cond_1
    invoke-static {p1}, Ljm;->a(I)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {p2}, LF00;->e(LF00;)V

    iget p1, p0, LAa2;->d:I

    const/4 p2, 0x1

    add-int/2addr p1, p2

    iget-object v1, p0, LAa2;->c:Lvs1;

    iget-object v2, p0, LAa2;->f:Lg6;

    invoke-virtual {v2, p1, v0, v1}, Lg6;->c(ILjm;Lvs1;)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {v0, p2, p1}, Ljm;->g(ILjava/lang/Object;)V

    :cond_2
    return-void
.end method
