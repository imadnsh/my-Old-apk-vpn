.class public final Lcom/ironsource/We$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Oe;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/We;->a(Landroid/content/Context;Lcom/ironsource/Qe;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Runnable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/We;

.field final synthetic b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/We;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/We;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ironsource/We$b;->a:Lcom/ironsource/We;

    iput-object p2, p0, Lcom/ironsource/We$b;->b:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/ironsource/We$b;->c:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lkotlin/jvm/functions/Function1;Lcom/ironsource/He;)V
    .locals 0

    .line 2
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final a(Lkotlin/jvm/functions/Function1;Lcom/ironsource/Je;)V
    .locals 0

    .line 4
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Lcom/ironsource/He;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/We$b;->a(Lkotlin/jvm/functions/Function1;Lcom/ironsource/He;)V

    return-void
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function1;Lcom/ironsource/Je;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/We$b;->a(Lkotlin/jvm/functions/Function1;Lcom/ironsource/Je;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/He;)V
    .locals 4

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/We$b;->a:Lcom/ironsource/We;

    invoke-static {v0}, Lcom/ironsource/We;->a(Lcom/ironsource/We;)Lcom/ironsource/bf;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/We$b;->b:Lkotlin/jvm/functions/Function1;

    new-instance v2, Lhr2;

    const/4 v3, 0x3

    invoke-direct {v2, v3, v1, p1}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v2}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/Je;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/We$b;->a:Lcom/ironsource/We;

    invoke-static {v0}, Lcom/ironsource/We;->a(Lcom/ironsource/We;)Lcom/ironsource/bf;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/We$b;->c:Lkotlin/jvm/functions/Function1;

    new-instance v2, Lhr2;

    const/4 v3, 0x2

    invoke-direct {v2, v3, v1, p1}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v2}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method
