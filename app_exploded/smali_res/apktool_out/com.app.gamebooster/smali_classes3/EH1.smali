.class public final LEH1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LHw0;

.field public final c:Lus1;

.field public final d:Z

.field public final e:LPr0;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LHw0;Lus1;ZLPr0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LEH1;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p2, p0, LEH1;->b:LHw0;

    iput-object p3, p0, LEH1;->c:Lus1;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p5, p0, LEH1;->e:LPr0;

    iput-boolean p4, p0, LEH1;->d:Z

    return-void
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 6

    new-instance v0, LDH1;

    iget-boolean v4, p0, LEH1;->d:Z

    iget-object v5, p0, LEH1;->e:LPr0;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, LDH1;-><init>(LEH1;Ljm;Lvs1;ZLPr0;)V

    iget-object p1, v1, LEH1;->c:Lus1;

    invoke-interface {p1, v0, v3}, Lus1;->b(Ljm;Lvs1;)V

    return-void
.end method
