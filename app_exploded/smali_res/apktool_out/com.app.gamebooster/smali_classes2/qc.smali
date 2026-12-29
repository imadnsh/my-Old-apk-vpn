.class public final Lqc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkc;


# instance fields
.field public final a:Lde2;

.field public final b:LOl1;

.field public final c:LO31;


# direct methods
.method public constructor <init>(Lde2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqc;->a:Lde2;

    new-instance p1, LGx0;

    const-wide/16 v0, 0x0

    invoke-direct {p1, v0, v1}, LGx0;-><init>(J)V

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lqc;->b:LOl1;

    sget-object p1, LXL1;->a:[J

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, Lqc;->c:LO31;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lqc;->a:Lde2;

    invoke-virtual {v0}, Lde2;->f()LXd2;

    move-result-object v0

    invoke-interface {v0}, LXd2;->a()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lqc;->a:Lde2;

    invoke-virtual {v0}, Lde2;->f()LXd2;

    move-result-object v0

    invoke-interface {v0}, LXd2;->c()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
