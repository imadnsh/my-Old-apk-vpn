.class public final LR82;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LO82;

.field public final b:LUo1;


# direct methods
.method public constructor <init>(LO82;LUo1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR82;->a:LO82;

    iput-object p2, p0, LR82;->b:LUo1;

    return-void
.end method


# virtual methods
.method public final a(LB82;LB82;)V
    .locals 1

    iget-object v0, p0, LR82;->a:LO82;

    iget-object v0, v0, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LR82;

    invoke-static {v0, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LR82;->b:LUo1;

    invoke-interface {v0, p1, p2}, LUo1;->d(LB82;LB82;)V

    :cond_0
    return-void
.end method
