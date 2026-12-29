.class public final Lcom/ironsource/pf;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/pf$a;
    }
.end annotation


# instance fields
.field private a:Lcom/ironsource/p6;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/A7;)V
    .locals 2

    const-string v0, "applicationLifecycleService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/pf$a;

    invoke-direct {v0, p0}, Lcom/ironsource/pf$a;-><init>(Lcom/ironsource/pf;)V

    new-instance v1, Lcom/ironsource/p6;

    invoke-direct {v1, p1, v0}, Lcom/ironsource/p6;-><init>(Lcom/ironsource/A7;Lcom/ironsource/of;)V

    iput-object v1, p0, Lcom/ironsource/pf;->a:Lcom/ironsource/p6;

    return-void
.end method
