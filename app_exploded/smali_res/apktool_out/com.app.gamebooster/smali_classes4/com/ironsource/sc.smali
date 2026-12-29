.class public final Lcom/ironsource/sc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/J;


# instance fields
.field private final a:Lcom/ironsource/kc;


# direct methods
.method public constructor <init>(Lcom/ironsource/kc;)V
    .locals 1

    const-string v0, "nativeAdBinder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/sc;->a:Lcom/ironsource/kc;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/rc;)V
    .locals 1

    const-string v0, "nativeAdInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/sc;->a:Lcom/ironsource/kc;

    invoke-virtual {p1, v0}, Lcom/ironsource/rc;->a(Lcom/ironsource/kc;)V

    return-void
.end method
