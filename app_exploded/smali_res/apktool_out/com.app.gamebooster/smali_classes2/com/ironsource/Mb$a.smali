.class Lcom/ironsource/Mb$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Ca;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/Mb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Mb;


# direct methods
.method public constructor <init>(Lcom/ironsource/Mb;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Mb$a;->a:Lcom/ironsource/Mb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/Mb$a;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->c(Lcom/ironsource/Mb;)Lcom/ironsource/Ag;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/Ag;->c(J)V

    iget-object v0, p0, Lcom/ironsource/Mb$a;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->f(Lcom/ironsource/Mb;)V

    return-void
.end method

.method public b()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/Mb$a;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->c(Lcom/ironsource/Mb;)Lcom/ironsource/Ag;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/Ag;->b(J)V

    iget-object v0, p0, Lcom/ironsource/Mb$a;->a:Lcom/ironsource/Mb;

    invoke-static {v0}, Lcom/ironsource/Mb;->c(Lcom/ironsource/Mb;)Lcom/ironsource/Ag;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Ag;->a()J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lcom/ironsource/Mb;->e(Lcom/ironsource/Mb;J)V

    return-void
.end method

.method public c()V
    .locals 0

    return-void
.end method

.method public d()V
    .locals 0

    return-void
.end method
