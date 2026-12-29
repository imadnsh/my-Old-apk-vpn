.class public final Lqm2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lr90;

.field public b:Lpd;

.field public c:Lpd;

.field public d:Lpd;

.field public final e:F


# direct methods
.method public constructor <init>(Lr90;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqm2;->a:Lr90;

    invoke-interface {p1}, Lr90;->g()F

    move-result p1

    iput p1, p0, Lqm2;->e:F

    return-void
.end method


# virtual methods
.method public final a(JLpd;Lpd;)Lpd;
    .locals 7

    iget-object v0, p0, Lqm2;->c:Lpd;

    if-nez v0, :cond_0

    invoke-virtual {p3}, Lpd;->c()Lpd;

    move-result-object v0

    iput-object v0, p0, Lqm2;->c:Lpd;

    :cond_0
    iget-object v0, p0, Lqm2;->c:Lpd;

    const/4 v1, 0x0

    const-string v2, "velocityVector"

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lpd;->b()I

    move-result v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_2

    iget-object v4, p0, Lqm2;->c:Lpd;

    if-eqz v4, :cond_1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p4, v3}, Lpd;->a(I)F

    move-result v5

    iget-object v6, p0, Lqm2;->a:Lr90;

    invoke-interface {v6, v5, p1, p2}, Lr90;->d(FJ)F

    move-result v5

    invoke-virtual {v4, v5, v3}, Lpd;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object p1, p0, Lqm2;->c:Lpd;

    if-eqz p1, :cond_3

    return-object p1

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method
