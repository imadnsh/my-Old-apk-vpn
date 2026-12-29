.class public abstract Lcom/ironsource/wf;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/O;


# direct methods
.method public constructor <init>(Lcom/ironsource/O;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/wf;->a:Lcom/ironsource/O;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/wf;->a:Lcom/ironsource/O;

    return-object v0
.end method

.method public final a(Lcom/ironsource/cc;)Lcom/ironsource/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/cc<",
            "Lcom/ironsource/wf;",
            "Lcom/ironsource/v;",
            ">;)",
            "Lcom/ironsource/v;"
        }
    .end annotation

    const-string v0, "mapper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1, p0}, Lcom/ironsource/cc;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/v;

    return-object p1
.end method

.method public abstract b()Lcom/ironsource/Df;
.end method
