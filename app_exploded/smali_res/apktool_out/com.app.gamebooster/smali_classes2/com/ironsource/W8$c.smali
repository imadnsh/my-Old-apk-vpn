.class public final Lcom/ironsource/W8$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/S8$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/W8;->s()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/W8;


# direct methods
.method public constructor <init>(Lcom/ironsource/W8;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/W8$c;->a:Lcom/ironsource/W8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/Ug;)V
    .locals 1

    const-string v0, "viewVisibilityParams"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/W8$c;->a:Lcom/ironsource/W8;

    invoke-virtual {v0}, Lcom/ironsource/W8;->n()Lcom/ironsource/W8$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/ironsource/W8$a;->a(Lcom/ironsource/Ug;)V

    :cond_0
    return-void
.end method
