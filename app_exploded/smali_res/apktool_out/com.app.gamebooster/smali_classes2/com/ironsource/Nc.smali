.class public final Lcom/ironsource/Nc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/cc;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/cc<",
        "Lcom/ironsource/Mc;",
        "Lcom/ironsource/p1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/Mc;)Lcom/ironsource/p1;
    .locals 3

    const-string v0, "input"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/ironsource/p1;

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/Mc;->d()Lcom/ironsource/Df;

    move-result-object v1

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/Mc;->b()Lcom/ironsource/i8;

    move-result-object v2

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/Mc;->a()Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-direct {v0, v1, v2, p1}, Lcom/ironsource/p1;-><init>(Lcom/ironsource/Df;Lcom/ironsource/i8;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ironsource/Mc;

    invoke-virtual {p0, p1}, Lcom/ironsource/Nc;->a(Lcom/ironsource/Mc;)Lcom/ironsource/p1;

    move-result-object p1

    return-object p1
.end method
