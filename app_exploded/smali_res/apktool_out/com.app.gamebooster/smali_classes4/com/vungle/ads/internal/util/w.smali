.class public abstract Lcom/vungle/ads/internal/util/w;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Z

.field public static final b:LcG1;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, LcG1;

    const-string v1, "\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/vungle/ads/internal/util/w;->b:LcG1;

    return-void
.end method

.method public static final synthetic a()Z
    .locals 1

    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    return v0
.end method

.method public static final synthetic b()LcG1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/util/w;->b:LcG1;

    return-object v0
.end method
