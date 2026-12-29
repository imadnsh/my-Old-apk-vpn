.class public final Lqy0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW01;
.implements LBh0;


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lqy0;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 2

    new-instance p1, LIY0;

    iget-object v0, p0, Lqy0;->a:Landroid/content/Context;

    const/4 v1, 0x2

    invoke-direct {p1, v0, v1}, LIY0;-><init>(Landroid/content/Context;I)V

    return-object p1
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lqy0;->a:Landroid/content/Context;

    const-string v1, "connectivity"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/net/ConnectivityManager;

    return-object v0
.end method
