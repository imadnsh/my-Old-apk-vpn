.class public final Lcom/ironsource/rb$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/G0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/rb;->a()Lcom/ironsource/G0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/rb;


# direct methods
.method public constructor <init>(Lcom/ironsource/rb;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/rb$a;->a:Lcom/ironsource/rb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ZLcom/ironsource/g0;)Lcom/ironsource/F0;
    .locals 2

    const-string v0, "adProperties"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/V9;->A:Lcom/ironsource/V9$a;

    iget-object v1, p0, Lcom/ironsource/rb$a;->a:Lcom/ironsource/rb;

    invoke-static {v1}, Lcom/ironsource/rb;->a(Lcom/ironsource/rb;)Lcom/ironsource/Y7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y7;->f()Lcom/ironsource/Y8;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object v1

    invoke-virtual {v0, p2, v1, p1}, Lcom/ironsource/V9$a;->a(Lcom/ironsource/g0;Lcom/ironsource/mb;Z)Lcom/ironsource/V9;

    move-result-object p1

    return-object p1
.end method
