.class public final LFM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final a:LYf0;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lcr0;

.field public final d:LGU1;

.field public final e:LBV;

.field public final f:Z

.field public final g:Lus1;

.field public final h:I

.field public final i:LT41;


# direct methods
.method public constructor <init>(LYf0;Ljava/util/concurrent/Executor;Lcr0;LGU1;LBV;ZLus1;ILT41;)V
    .locals 1

    const-string v0, "byteArrayPool"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "executor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageDecoder"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "progressiveJpegConfig"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "downsampleMode"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inputProducer"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "closeableReferenceFactory"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFM;->a:LYf0;

    iput-object p2, p0, LFM;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, LFM;->c:Lcr0;

    iput-object p4, p0, LFM;->d:LGU1;

    iput-object p5, p0, LFM;->e:LBV;

    iput-boolean p6, p0, LFM;->f:Z

    iput-object p7, p0, LFM;->g:Lus1;

    iput p8, p0, LFM;->h:I

    iput-object p9, p0, LFM;->i:LT41;

    return-void
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 9

    const-string v0, "consumer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lpe0;->F()V

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v0, v0, LDm;->a:LIr0;

    iget-object v1, v0, LIr0;->b:Landroid/net/Uri;

    invoke-static {v1}, LCk2;->c(Landroid/net/Uri;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, v0, LIr0;->b:Landroid/net/Uri;

    invoke-static {v0}, LJr0;->c(Landroid/net/Uri;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, LAM;

    iget v1, p0, LFM;->h:I

    invoke-direct {v0, p0, p1, p2, v1}, LEM;-><init>(LFM;Ljm;Lvs1;I)V

    move-object v3, p0

    move-object v5, p2

    goto :goto_0

    :cond_0
    new-instance v6, LUs1;

    iget-object v0, p0, LFM;->a:LYf0;

    invoke-direct {v6, v0}, LUs1;-><init>(LYf0;)V

    new-instance v2, LBM;

    iget-object v7, p0, LFM;->d:LGU1;

    iget v8, p0, LFM;->h:I

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    invoke-direct/range {v2 .. v8}, LBM;-><init>(LFM;Ljm;Lvs1;LUs1;LGU1;I)V

    move-object v0, v2

    :goto_0
    iget-object p1, v3, LFM;->g:Lus1;

    invoke-interface {p1, v0, v5}, Lus1;->b(Ljm;Lvs1;)V

    return-void
.end method
