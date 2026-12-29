.class public Lcom/google/android/datatransport/cct/CctBackendFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public create(LpH;)Lue2;
    .locals 3

    new-instance v0, LRu;

    check-cast p1, LKk;

    iget-object v1, p1, LKk;->a:Landroid/content/Context;

    iget-object v2, p1, LKk;->b:LBy;

    iget-object p1, p1, LKk;->c:LBy;

    invoke-direct {v0, v1, v2, p1}, LRu;-><init>(Landroid/content/Context;LBy;LBy;)V

    return-object v0
.end method
