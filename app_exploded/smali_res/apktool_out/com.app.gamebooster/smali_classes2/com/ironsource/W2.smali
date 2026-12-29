.class public final Lcom/ironsource/W2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/J;


# instance fields
.field private final a:Lcom/ironsource/Sg;


# direct methods
.method public constructor <init>(Lcom/ironsource/Sg;)V
    .locals 1

    const-string v0, "viewBinder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/W2;->a:Lcom/ironsource/Sg;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/S2;)V
    .locals 1

    const-string v0, "bannerAdInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/W2;->a:Lcom/ironsource/Sg;

    invoke-virtual {p1, v0}, Lcom/ironsource/S2;->a(Lcom/ironsource/Sg;)V

    return-void
.end method
