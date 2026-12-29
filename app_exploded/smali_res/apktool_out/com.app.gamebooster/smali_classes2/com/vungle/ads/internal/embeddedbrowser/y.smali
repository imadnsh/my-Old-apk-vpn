.class public abstract Lcom/vungle/ads/internal/embeddedbrowser/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LcG1;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, LcG1;

    sget-object v1, LdG1;->a:[LdG1;

    const-string v1, "^https?://(?:play\\.google\\.com|market\\.android\\.com|play\\.app\\.goo\\.gl)(?:[/:?#]|$)"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LcG1;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/y;->a:LcG1;

    return-void
.end method

.method public static final synthetic a()LcG1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/y;->a:LcG1;

    return-object v0
.end method
