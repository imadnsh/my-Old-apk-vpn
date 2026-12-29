.class public final Lcom/ironsource/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/cc;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/cc<",
        "Lcom/ironsource/v;",
        "Lcom/ironsource/N0;",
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
.method public a(Lcom/ironsource/v;)Lcom/ironsource/N0;
    .locals 7

    const-string v0, "input"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Lcom/ironsource/N0;

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/v;->f()Lcom/ironsource/Df;

    move-result-object v2

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/v;->d()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/v;->e()Ljava/lang/String;

    move-result-object v4

    .line 6
    invoke-virtual {p1}, Lcom/ironsource/v;->b()Lcom/ironsource/i8;

    move-result-object v5

    .line 7
    invoke-virtual {p1}, Lcom/ironsource/v;->a()Ljava/lang/String;

    move-result-object v6

    .line 8
    invoke-direct/range {v1 .. v6}, Lcom/ironsource/N0;-><init>(Lcom/ironsource/Df;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/i8;Ljava/lang/String;)V

    return-object v1
.end method

.method public bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ironsource/v;

    invoke-virtual {p0, p1}, Lcom/ironsource/w;->a(Lcom/ironsource/v;)Lcom/ironsource/N0;

    move-result-object p1

    return-object p1
.end method
