.class public final Lcom/ironsource/Ib$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Oe;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Ib;->c(Landroid/content/Context;LtN0;LsN0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LtN0;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Lcom/ironsource/w5;

.field final synthetic d:LsN0;


# direct methods
.method public constructor <init>(LtN0;Landroid/content/Context;Lcom/ironsource/w5;LsN0;)V
    .locals 0

    iput-object p2, p0, Lcom/ironsource/Ib$a;->b:Landroid/content/Context;

    iput-object p3, p0, Lcom/ironsource/Ib$a;->c:Lcom/ironsource/w5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/w5;Lcom/ironsource/Je;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-static {v0, p0, p1}, Lcom/ironsource/Ib$a;->a(LsN0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V

    return-void
.end method

.method private static final a(LsN0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V
    .locals 1

    .line 5
    sget-object v0, Lcom/ironsource/Ib;->a:Lcom/ironsource/Ib;

    invoke-static {v0, p0, p1, p2}, Lcom/ironsource/Ib;->a(Lcom/ironsource/Ib;LsN0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V

    return-void
.end method

.method private static final a(LtN0;Lcom/ironsource/He;Landroid/content/Context;Lcom/ironsource/w5;LsN0;)V
    .locals 6

    .line 3
    sget-object v0, Lcom/ironsource/Ib;->a:Lcom/ironsource/Ib;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-static/range {v0 .. v5}, Lcom/ironsource/Ib;->a(Lcom/ironsource/Ib;LtN0;Lcom/ironsource/He;Landroid/content/Context;Lcom/ironsource/w5;LsN0;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/He;Landroid/content/Context;Lcom/ironsource/w5;)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0, p0, p1, p2, v0}, Lcom/ironsource/Ib$a;->a(LtN0;Lcom/ironsource/He;Landroid/content/Context;Lcom/ironsource/w5;LsN0;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/He;)V
    .locals 5

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/ironsource/Ib;->a()Lcom/ironsource/Kb;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Ib$a;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/ironsource/Ib$a;->c:Lcom/ironsource/w5;

    new-instance v3, LG7;

    const/16 v4, 0x12

    invoke-direct {v3, p1, v1, v2, v4}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v3}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/Je;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Lcom/ironsource/Ib;->a()Lcom/ironsource/Kb;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Ib$a;->c:Lcom/ironsource/w5;

    new-instance v2, LYN;

    const/16 v3, 0xd

    invoke-direct {v2, v3, v1, p1}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
