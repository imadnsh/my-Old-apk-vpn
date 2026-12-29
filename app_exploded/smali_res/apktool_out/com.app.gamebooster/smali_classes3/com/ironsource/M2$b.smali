.class public final Lcom/ironsource/M2$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/i2$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/M2;->a(Lcom/ironsource/i2;Lcom/ironsource/N2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/M2;

.field final synthetic b:Lcom/ironsource/N2;


# direct methods
.method public constructor <init>(Lcom/ironsource/M2;Lcom/ironsource/N2;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/M2$b;->a:Lcom/ironsource/M2;

    iput-object p2, p0, Lcom/ironsource/M2$b;->b:Lcom/ironsource/N2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/i2;)V
    .locals 2

    const-string v0, "auction"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/M2$b;->a:Lcom/ironsource/M2;

    iget-object v1, p0, Lcom/ironsource/M2$b;->b:Lcom/ironsource/N2;

    invoke-static {v0, p1, v1}, Lcom/ironsource/M2;->a(Lcom/ironsource/M2;Lcom/ironsource/i2;Lcom/ironsource/N2;)V

    return-void
.end method

.method public a(Lcom/ironsource/i2;Ljava/lang/String;)V
    .locals 1

    const-string v0, "auction"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p2, p0, Lcom/ironsource/M2$b;->a:Lcom/ironsource/M2;

    iget-object v0, p0, Lcom/ironsource/M2$b;->b:Lcom/ironsource/N2;

    invoke-static {p2, p1, v0}, Lcom/ironsource/M2;->a(Lcom/ironsource/M2;Lcom/ironsource/i2;Lcom/ironsource/N2;)V

    return-void
.end method
