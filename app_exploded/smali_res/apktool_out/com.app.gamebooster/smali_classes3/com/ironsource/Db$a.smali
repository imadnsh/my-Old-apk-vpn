.class public final Lcom/ironsource/Db$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/G0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Db;->a(Lcom/ironsource/Y7;)Lcom/ironsource/Db$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Y7;


# direct methods
.method public constructor <init>(Lcom/ironsource/Y7;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Db$a;->a:Lcom/ironsource/Y7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ZLcom/ironsource/g0;)Lcom/ironsource/F0;
    .locals 2

    const-string v0, "adProperties"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/we;->A:Lcom/ironsource/we$a;

    iget-object v1, p0, Lcom/ironsource/Db$a;->a:Lcom/ironsource/Y7;

    invoke-interface {v1}, Lcom/ironsource/Y7;->f()Lcom/ironsource/Y8;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y8;->a()Lcom/ironsource/mb;

    move-result-object v1

    invoke-virtual {v0, p2, v1, p1}, Lcom/ironsource/we$a;->a(Lcom/ironsource/g0;Lcom/ironsource/mb;Z)Lcom/ironsource/we;

    move-result-object p1

    return-object p1
.end method
