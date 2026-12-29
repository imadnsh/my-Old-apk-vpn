.class public final LQZ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr50;


# instance fields
.field public final a:J

.field public final b:Lr50;


# direct methods
.method public constructor <init>(JLr50;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LQZ1;->a:J

    iput-object p3, p0, LQZ1;->b:Lr50;

    return-void
.end method


# virtual methods
.method public final h(LVO1;)V
    .locals 1

    new-instance v0, LPZ1;

    invoke-direct {v0, p0, p1, p1}, LPZ1;-><init>(LQZ1;LVO1;LVO1;)V

    iget-object p1, p0, LQZ1;->b:Lr50;

    invoke-interface {p1, v0}, Lr50;->h(LVO1;)V

    return-void
.end method

.method public final k()V
    .locals 1

    iget-object v0, p0, LQZ1;->b:Lr50;

    invoke-interface {v0}, Lr50;->k()V

    return-void
.end method

.method public final n(II)LYc2;
    .locals 1

    iget-object v0, p0, LQZ1;->b:Lr50;

    invoke-interface {v0, p1, p2}, Lr50;->n(II)LYc2;

    move-result-object p1

    return-object p1
.end method
