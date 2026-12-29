.class public final Lcom/ironsource/Wb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/h6;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/h6<",
        "Lcom/ironsource/Vb;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lcom/ironsource/Zd;

.field private final c:Lcom/ironsource/m1;

.field private final d:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ironsource/Zd;Lcom/ironsource/m1;Z)V
    .locals 1

    const-string v0, "adm"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "providerName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adapterConfigs"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Wb;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/ironsource/Wb;->b:Lcom/ironsource/Zd;

    iput-object p3, p0, Lcom/ironsource/Wb;->c:Lcom/ironsource/m1;

    iput-boolean p4, p0, Lcom/ironsource/Wb;->d:Z

    return-void
.end method


# virtual methods
.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/Wb;->b()Lcom/ironsource/Vb;

    move-result-object v0

    return-object v0
.end method

.method public b()Lcom/ironsource/Vb;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ironsource/Me;,
            Ljava/lang/Exception;
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/Wb;->c:Lcom/ironsource/m1;

    iget-object v1, p0, Lcom/ironsource/Wb;->b:Lcom/ironsource/Zd;

    invoke-interface {v0, v1}, Lcom/ironsource/m1;->a(Lcom/ironsource/Zd;)Lcom/ironsource/H9;

    move-result-object v0

    new-instance v1, Lcom/ironsource/T;

    iget-object v2, p0, Lcom/ironsource/Wb;->a:Ljava/lang/String;

    iget-boolean v3, p0, Lcom/ironsource/Wb;->d:Z

    invoke-direct {v1, v2, v0, v3}, Lcom/ironsource/T;-><init>(Ljava/lang/String;Lcom/ironsource/H9;Z)V

    invoke-virtual {v1}, Lcom/ironsource/T;->a()V

    if-eqz v0, :cond_0

    new-instance v4, Lcom/ironsource/Vb;

    invoke-interface {v0}, Lcom/ironsource/l1;->f()Lcom/ironsource/J9;

    move-result-object v5

    invoke-interface {v0}, Lcom/ironsource/l1;->e()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0}, Lcom/ironsource/u;->b()J

    move-result-wide v7

    invoke-interface {v0}, Lcom/ironsource/l1;->d()Z

    move-result v9

    const/16 v11, 0x10

    const/4 v12, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v4 .. v12}, Lcom/ironsource/Vb;-><init>(Lcom/ironsource/J9;Ljava/lang/String;JZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v4

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
